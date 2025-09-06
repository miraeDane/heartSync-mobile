package com.example.heartsync_mobile;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.StrictMode;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class MainActivity extends AppCompatActivity {

    Connection con;
    CardView cardName;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);



//
//        Button btnget=(Button)findViewById(R.id.button);
//        EditText patientid=(EditText)findViewById(R.id.patientID);
//        EditText patientfname=(EditText)findViewById(R.id.firstName);
//        EditText patientlname=(EditText)findViewById(R.id.lastName);
//
//        btnget.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                con = SQLConnection();
//
//                try{
//                    if(con!=null){
//                        String Q="select * from Patient where patientID='"+patientid.getText().toString()+"'";
//                        Statement st=con.createStatement();
//                        ResultSet rs=st.executeQuery(Q);
//                        while(rs.next()){
//                            patientfname.setText(rs.getString(2));
//                            patientlname.setText(rs.getString(3));
//                        }
//                    }
//
//                } catch(Exception e){
//                    Log.e("Error",e.getMessage());
//
//                }
//
//
//            }
//        });
//

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//
//        });
    }

//    @SuppressLint("NewApi")
//    public Connection SQLConnection() {
//        String ip = "127.0.0.1", port = "3306", dbname = "heartsync", un = "root", pw = "root";
//        StrictMode.ThreadPolicy tp = new StrictMode.ThreadPolicy.Builder().permitAll().build();
//        StrictMode.setThreadPolicy(tp);
//        String ConURL = null;
//
//        try {
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            ConURL = "jdbc:mysql://" + ip + ":" + port + "/" + dbname + "?user=" + un + "&password=" + pw;
//            con = DriverManager.getConnection(ConURL);
//        } catch (Exception e) {
//            Log.e("Error", e.getMessage());
//        }
//        return con;
//    }
}