<?php

include 'db_connection.php';

$query = "SELECT id, skill_name FROM skills";
$result = mysqli_query($conn, $query);

$skills = array();
while ($row = mysqli_fetch_assoc($result)) {
    $skills[] = $row;
}

echo json_encode($skills);
mysqli_close($conn);
?>
