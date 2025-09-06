<?php 

    class DbOperation{
        private $con;

        function __construct(){
            require_once dirname(__FILE__).'/dbcon.php'; 
            $d = new DbConnect();

             $this->con = $db->connect();
        }
    
    }