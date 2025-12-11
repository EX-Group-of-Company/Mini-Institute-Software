<?php
header('Content-Type: application/json; charset=utf-8');

require 'db_connection.php';
require __DIR__ . '/vendor/autoload.php'; // ✅ JWT Autoload

use Firebase\JWT\JWT;
use Firebase\JWT\Key;

$secret_key = "MySecretKey123"; // ✅ Change later

$email = trim($_POST['email'] ?? '');
$password = $_POST['password'] ?? '';

if ($email === '' || $password === '') {
    echo json_encode(["status" => "failed", "message" => "All fields required"]);
    exit;
}

$stmt = $conn->prepare("SELECT user_id, password, role FROM users WHERE email = ? LIMIT 1");
$stmt->bind_param("s", $email);
$stmt->execute();
$stmt->store_result();

if ($stmt->num_rows === 1) {
    $stmt->bind_result($user_id, $hashed_password, $role);
    $stmt->fetch();

    if (password_verify($password, $hashed_password)) {

        // ✅ Create JWT Token
        $payload = [
            "user_id" => $user_id,
            "role" => $role,
            "exp" => time() + (60 * 60 * 24) // ✅ 24 hours expiry
        ];

        $jwt = JWT::encode($payload, $secret_key, 'HS256');

        echo json_encode([
            "status" => "success",
            "message" => "Login successful",
            "token" => $jwt, // ✅ Token Added
            "user_id" => (string)$user_id,
            "role" => $role
        ]);

    } else {
        echo json_encode(["status" => "failed", "message" => "Invalid credentials"]);
    }

} else {
    echo json_encode(["status" => "failed", "message" => "Invalid credentials"]);
}

$stmt->close();
$conn->close();
?>