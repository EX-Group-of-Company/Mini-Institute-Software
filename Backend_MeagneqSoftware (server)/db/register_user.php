<?php
header("Content-Type: application/json");
include "db_connection.php";

// Generate Secure Unique User ID (MG+timestamp+rand)
function generateUID() {
    return "MG" . time() . rand(1000, 9999);
}

$userID = generateUID();

// Collect POST data safely
$role = $_POST['role'] ?? '';
$username = $_POST['username'] ?? '';
$phoneNumber = $_POST['phone_number'] ?? '';
$email = $_POST['email'] ?? '';
$password = $_POST['password'] ?? '';
$city = $_POST['city'] ?? '';
$state = $_POST['state'] ?? '';

// Validate required fields
if (!$role || !$username || !$phoneNumber || !$email || !$password || !$city || !$state) {
    echo json_encode(["status"=>"error", "message"=>"All fields are required"]);
    exit;
}

// Check duplicate phone or email using prepared statement
$checkQuery = $conn->prepare("SELECT user_id FROM users WHERE email = ? OR phone_number = ?");
$checkQuery->bind_param("ss", $email, $phoneNumber);
$checkQuery->execute();
$checkQuery->store_result();

if ($checkQuery->num_rows > 0) {
    echo json_encode(["status"=>"error", "message"=>"Email or Phone Number already registered"]);
    exit;
}

// Strong password hashing
$hashedPassword = password_hash($password, PASSWORD_DEFAULT);

// Insert securely with prepared statement
$insertQuery = $conn->prepare("
    INSERT INTO users (user_id, role, username, phone_number, email, password, city, state)
    VALUES (?, ?, ?, ?, ?, ?, ?, ?)
");
$insertQuery->bind_param("ssssssss", $userID, $role, $username, $phoneNumber, $email, $hashedPassword, $city, $state);

if ($insertQuery->execute()) {
    echo json_encode([
        "status" => "success",
        "message" => "Registration successful",
        "user_id" => $userID
    ]);
} else {
    echo json_encode(["status"=>"error", "message"=>"Database insert failed"]);
}

$conn->close();
?>
