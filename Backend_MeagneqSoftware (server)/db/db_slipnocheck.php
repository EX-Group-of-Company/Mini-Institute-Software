
<?php

include 'db_connection.php';

$slipno = $_POST['slipno'];
$userid = $_POST['id'];
// $slipno = 235434;
// $userid = 1;

$qry = "SELECT id, slipno FROM candidate WHERE id='$userid' AND slipno='$slipno';";
$result = mysqli_query($conn, $qry);

if (mysqli_num_rows($result) > 0) {
    echo json_encode(array('response' => "SlipNo Matched"));
} else {
    echo json_encode(array('response' => "SlipNo Not Matched"));
}

mysqli_close($conn);
?>
