package com.example.png5;


import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

public class MainActivity extends Activity implements OnClickListener {

    CheckBox chk1, chk2, chk3, chk4;
    Button btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        chk1 = (CheckBox) findViewById(R.id.checkBox1);
        chk2 = (CheckBox) findViewById(R.id.checkBox2);
        chk3 = (CheckBox) findViewById(R.id.checkBox3);
        chk4 = (CheckBox) findViewById(R.id.checkBox4);
        btn  = (Button) findViewById(R.id.button1);

        btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        StringBuffer strb = new StringBuffer();

        strb.append("Android: ").append(chk1.isChecked()).append("\n");
        strb.append("Java: ").append(chk2.isChecked()).append("\n");
        strb.append("PHP: ").append(chk3.isChecked()).append("\n");
        strb.append("Shell: ").append(chk4.isChecked());

        Toast.makeText(this, strb.toString(), Toast.LENGTH_LONG).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main, menu);
        return true;
    }
}
