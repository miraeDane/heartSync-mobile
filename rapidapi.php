<?php

// Include the necessary HTTP client library
require_once 'path/to/httpful/Httpful.php';

use Httpful\Request;

// Set up OAuth 2.0 parameters
$clientId = '<YOUR_CLIENT_ID>'; // Replace with your actual client ID
$clientSecret = '<YOUR_CLIENT_SECRET>'; // Replace with your actual client secret
$redirectUri = 'https://rapidapi.com/authentication/oauth-proxy/callback'; // Redirect URI as per your configuration
$authCode = '<AUTHORIZATION_CODE>'; // This needs to be obtained through the OAuth authorization flow

// Get access token using authorization code
$accessTokenRequest = Request::init()
    ->method(HTTP_METH_POST)
    ->uri('https://user.humanapi.co/oauth/token')
    ->body("grant_type=authorization_code&client_id=$clientId&client_secret=$clientSecret&code=$authCode&redirect_uri=$redirectUri")
    ->addHeader('Content-Type', 'application/x-www-form-urlencoded');

try {
    // Send the access token request
    $accessTokenResponse = $accessTokenRequest->send();

    // Extract access token from response
    $accessToken = $accessTokenResponse->body->access_token;

    // Use the access token to make API requests
    $apiRequest = Request::init()
        ->method(HTTP_METH_GET)
        ->uri('https://human.p.rapidapi.com/human/heart_rate')
        ->header('X-RapidAPI-Key', '9f3bc78ea8msh479d5e047de1400p12397cjsne87b72e5e146')
        ->header('X-RapidAPI-Host', 'human.p.rapidapi.com')
        ->header('Authorization', "Bearer $accessToken");

    // Send the API request
    $apiResponse = $apiRequest->send();

    // Output the response body
    echo $apiResponse->body;
} catch (HttpException $ex) {
    echo $ex;
}
