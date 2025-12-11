<?php
header('Content-Type: application/json');

if ($_SERVER['REQUEST_METHOD'] !== 'GET') {
    echo json_encode([
        "status" => "error",
        "message" => "Invalid request method"
    ]);
    exit;
}

include 'db_connection.php';

// Get interview_id from GET request
$interview_id = isset($_GET['interview_id']) ? trim($_GET['interview_id']) : null;

if (!$interview_id) {
    echo json_encode([
        "status" => "error",
        "message" => "Missing interview_id"
    ]);
    exit;
}

// Prepare SQL query to fetch minimal fields + job_description
$qry = "SELECT 
            ac.interview_id,
            ac.job_role,
            ac.applied_date,
            ac.last_day_of_apply AS last_date_of_apply,
            ac.status,
            il.job_description
        FROM applied_candidates ac
        LEFT JOIN interview_list il 
            ON ac.interview_id = il.interview_id
        WHERE ac.interview_id = ?
        LIMIT 1";

if ($stmt = $conn->prepare($qry)) {
    $stmt->bind_param("s", $interview_id);
    $stmt->execute();
    $result = $stmt->get_result();

    if ($result && $result->num_rows > 0) {
        $row = $result->fetch_assoc();

        $response = [
            "status"             => "success",
            "interview_id"       => $row['interview_id'],
            "job_role"           => $row['job_role'],
            "applied_date"       => $row['applied_date'],
            "last_date_of_apply" => $row['last_date_of_apply'],
            "status_text"        => $row['status'],
            "job_description"    => $row['job_description'] ?? ""
        ];

        echo json_encode($response);
    } else {
        echo json_encode([
            "status" => "error",
            "message" => "No record found for this interview_id"
        ]);
    }

    $stmt->close();
} else {
    echo json_encode([
        "status" => "error",
        "message" => "Database query failed"
    ]);
}

$conn->close();
?>
