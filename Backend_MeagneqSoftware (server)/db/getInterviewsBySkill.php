<?php
include 'db_connection.php';

$skillid = $_POST['id'];
// $skillid = 2;

$qry = "SELECT interview_id, job_role, skills, post_date, last_date_of_aply ,last_time_to_apply, job_description FROM interview_list WHERE skillid = ?";
$stmt = $conn->prepare($qry);
$stmt->bind_param("i", $skillid);
$stmt->execute();
$result = $stmt->get_result();

$response = array();

if ($result->num_rows > 0) {
    while($row = $result->fetch_assoc()) {
        $response[] = $row;
    }
    echo json_encode(array(
        "status" => "success",
        "response" => $response
    ));
} else {
    echo json_encode(array(
        "status" => "not_found",
        "message" => "No interviews found for this skill."
    ));
}

$stmt->close();
$conn->close();
?>


<!-- http://localhost/magneqsoftdb/getInterviewsBySkill.php -->
