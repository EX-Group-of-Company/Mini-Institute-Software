<?php


$conn = mysqli_connect("localhost", "root", "", "magneq_db");

// Check connection
if (!$conn) {
    die(json_encode(array('response' => 'Database connection failed')));
}

?>

