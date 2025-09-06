<?php
// $data = parse_ini_file('app.ini');

// try {
//     $dbconnection = new PDO('mysql:host='.$data['host'].
//                             ';dbname='.$data['dbname'].
//                             ';port='.$data['port'],
//                              $data['username'],
//                              $data['password']);
//     // Set PDO error mod e to exception
//     $dbconnection->setAttribute(PDO::ATTR_ERRMODE, PDO::ERRMODE_EXCEPTION);
//     echo "Connected successfully";
// } catch(PDOException $e){
//     echo "Connection failed: " . $e->getMessage();
// }

define('DB_NAME','heartsync');
define('DB_USER','root');
define('DB_PASSWORD','root');
define('DB_HOST','localhost');
