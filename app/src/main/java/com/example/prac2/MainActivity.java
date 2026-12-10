package com.example.prac2;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;
import java.util.*;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText value1,value2;
    Button add,sub,mul,divide,show,clear;
    TextView result,history;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        value1=findViewById(R.id.value1);
        value2=findViewById(R.id.value2);
        add=findViewById(R.id.add);
        sub=findViewById(R.id.sub);
        mul=findViewById(R.id.mul);
        divide=findViewById(R.id.divide);
        result=findViewById(R.id.result);
        show=findViewById(R.id.show);
        clear=findViewById(R.id.clear);
        history=findViewById(R.id.history);

        ArrayList<String> his=new ArrayList<>();

        add.setOnClickListener(v ->{
            String val1=value1.getText().toString();
            String val2=value2.getText().toString();

            his.add(val1);
            his.add("+");
            his.add(val2);

            int v1=Integer.parseInt(val1);
            int v2=Integer.parseInt(val2);

            result.setText(String.valueOf(v1+v2));

        });

        sub.setOnClickListener(v ->{
            String val1=value1.getText().toString();
            String val2=value2.getText().toString();

            his.add(val1);
            his.add("-");
            his.add(val2);

            int v1=Integer.parseInt(val1);
            int v2=Integer.parseInt(val2);

            result.setText(String.valueOf(v1-v2));

        });

        mul.setOnClickListener(v ->{
            String val1=value1.getText().toString();
            String val2=value2.getText().toString();

            his.add(val1);
            his.add("*");
            his.add(val2);

            int v1=Integer.parseInt(val1);
            int v2=Integer.parseInt(val2);

            result.setText(String.valueOf(v1*v2));

        });

        divide.setOnClickListener(v ->{
            String val1=value1.getText().toString();
            String val2=value2.getText().toString();

            his.add(val1);
            his.add("/");
            his.add(val2);

            int v1=Integer.parseInt(val1);
            int v2=Integer.parseInt(val2);

            result.setText(String.valueOf(v1/v2));

        });

        show.setOnClickListener(v ->{
            StringBuilder sb=new StringBuilder();

            for(int i=0;i<his.size();i++) {
                sb.append(his.get(i));
            }

            history.setText(sb.toString());

        });

        clear.setOnClickListener(v ->{
            his.clear();
            history.setText("");
            value1.setText("");
            value2.setText("");

        });
    }
}