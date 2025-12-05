package com.example.project2;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class CommunicateActivity extends AppCompatActivity {
    private Socket socket = null;
    private PrintWriter out = null;
    private Scanner in = null;
    private TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_communicate);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        int port;
        String hostname;

        Intent intent = getIntent();
        hostname = intent.getStringExtra(MainActivity.HOST_NAME);

        port = intent.getIntExtra(MainActivity.PORT, 4001);

        tv = (TextView) findViewById(R.id.Communicate);

        try {
            socket = new Socket(hostname, port);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new Scanner(new InputStreamReader(socket.getInputStream()));

            tv.setText("Connected to server.");
        } catch (IOException e) {
            tv.setText("Failed to connect to server");
            socket = null;
        }
    }

    public void operationType(View view) {

        if (socket == null) {
            tv.setText("not connected");
        } else {
            EditText et1;
            EditText et2;
            EditText et3;
            TextView tv;
            String operation;
            String genome;
            String sequence;

            tv = (TextView) findViewById(R.id.result);

            et1 = (EditText) findViewById(R.id.edit_operation);
            operation = et1.getText().toString();
            et2 = (EditText) findViewById(R.id.edit_Genome);
            genome = et2.getText().toString();
            et3 = (EditText) findViewById(R.id.edit_sequence);
            sequence = et3.getText().toString();

            try {
                out.println(operation);
                out.println(genome);
                out.println(sequence);

                String result = in.nextLine();
                tv.setText(result);

                out.close();
                in.close();
                socket.close();

            } catch (IOException e) {
                tv.setText("problem with operation");
            }


        }
    }
}