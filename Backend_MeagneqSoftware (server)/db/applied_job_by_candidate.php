<?php
include 'db_connection.php';
header('Content-Type: application/json');

$response = [];

// Only accept POST
if ($_SERVER['REQUEST_METHOD'] !== 'POST') {
    echo json_encode(["status" => "error", "message" => "Invalid request method"]);
    exit;
}

// Required fields
$required = ['interview_id', 'job_role', 'skills', 'last_day_of_apply', 'candidate_name', 'phone_number', 'candidate_email'];
foreach ($required as $field) {
    if (!isset($_POST[$field]) || empty($_POST[$field])) {
        echo json_encode(["status" => "error", "message" => "Missing field: $field"]);
        exit;
    }
}

// Assign values
$interview_id = $_POST['interview_id'];
$job_role = $_POST['job_role'];
$skills = $_POST['skills'];
$last_day_of_apply = $_POST['last_day_of_apply'];
$candidate_name = $_POST['candidate_name'];
$phone_number = $_POST['phone_number'];
$candidate_email = $_POST['candidate_email'];
$status = "applied";

// Validate file
if (!isset($_FILES['uploaded_resume']) || $_FILES['uploaded_resume']['error'] !== 0) {
    echo json_encode(["status" => "error", "message" => "Resume file missing or upload error"]);
    exit;
}

// Read file content
$fileTmpPath = $_FILES['uploaded_resume']['tmp_name'];
$fileData = file_get_contents($fileTmpPath);

// Insert query (BLOB handled as string)
$query = "INSERT INTO applied_candidates 
    (interview_id, job_role, skills, last_day_of_apply, candidate_name, phone_number, candidate_email, uploaded_resume, status)
    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

$stmt = $conn->prepare($query);

if (!$stmt) {
    echo json_encode(["status" => "error", "message" => "Prepare failed: " . $conn->error]);
    exit;
}

// Bind parameters (all as string, blob included)
$stmt->bind_param(
    "sssssssss", 
    $interview_id,
    $job_role,
    $skills,
    $last_day_of_apply,
    $candidate_name,
    $phone_number,
    $candidate_email,
    $fileData,
    $status
);

if ($stmt->execute()) {
    echo json_encode(["status" => "success", "message" => "Application submitted successfully"]);
} else {
    echo json_encode(["status" => "error", "message" => "Database error: " . $stmt->error]);
}

$stmt->close();
$conn->close();
?>
