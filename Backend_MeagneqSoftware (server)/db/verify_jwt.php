<?php
require __DIR__ . '/vendor/autoload.php';
use Firebase\JWT\JWT;
use Firebase\JWT\Key;

$secret_key = "MySecretKey123";

$headers = getallheaders();
$authHeader = $headers['Authorization'] ?? '';

if (!$authHeader || !preg_match('/Bearer\s(\S+)/', $authHeader, $matches)) {
    http_response_code(401);
    echo json_encode(["status" => "failed", "message" => "Token missing"]);
    exit;
}

$token = $matches[1];

try {
    $decoded = JWT::decode($token, new Key($secret_key, 'HS256'));

    // ✅ Extract user details from JWT
    $user_id = $decoded->user_id;
    $role = $decoded->role;

} catch (Exception $e) {
    http_response_code(401);
    echo json_encode(["status" => "failed", "message" => "Invalid or expired token"]);
    exit;
}
?>