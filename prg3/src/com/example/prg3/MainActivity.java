package com.example.prg3;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends Activity implements OnClickListener {

    EditText t1, t2;
    Button b1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        t1 = (EditText) findViewById(R.id.editText1);
        t2 = (EditText) findViewById(R.id.editText2);
        b1 = (Button) findViewById(R.id.button1);

        b1.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {

        int value1 = Integer.parseInt(t1.getText().toString());
        int value2 = Integer.parseInt(t2.getText().toString());

        int result = value1 + value2;

        Toast.makeText(this, "Result = " + result, Toast.LENGTH_LONG).show();
    }
}
