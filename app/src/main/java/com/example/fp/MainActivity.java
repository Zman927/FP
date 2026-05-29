package com.example.fp;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btn;
    EditText pwd;
    ImageView imgv;
    TextView tv;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        btn = (Button) findViewById(R.id.button);
        imgv = (ImageView) findViewById(R.id.imageView);
        tv = (TextView) findViewById(R.id.textView6);

        btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                View dialogView = View.inflate(MainActivity.this, R.layout.dialog1, null);
                AlertDialog.Builder dialog = new AlertDialog.Builder(MainActivity.this);
                dialog.setView(dialogView);

                dialog.setPositiveButton("확인", new DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(DialogInterface dialogInterface, int i) {
                        pwd = (EditText) dialogView.findViewById(R.id.editTextTextPassword3);
                        Intent intent = new Intent(getApplicationContext(), com.example.fp.LoginActivity.class);
                        intent.putExtra("pwd", pwd.getText().toString());
                        startActivity(intent);
                    }
                });
                dialog.show();
            }
        });
    }
}
