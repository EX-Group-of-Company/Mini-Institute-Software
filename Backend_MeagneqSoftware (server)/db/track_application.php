<?php
header('Content-Type: application/json');
error_reporting(0); // suppress warnings/notices

include 'db_connection.php';

// Select only the needed columns
$qry = "SELECT interview_id, job_role, skills, applied_date, last_day_of_apply FROM applied_candidates";

$result = mysqli_query($conn, $qry);
$rows = [];

if($result){
    while($row = mysqli_fetch_assoc($result)){
        $rows[] = $row;
    }
}

mysqli_close($conn);
echo json_encode($rows);
?>
