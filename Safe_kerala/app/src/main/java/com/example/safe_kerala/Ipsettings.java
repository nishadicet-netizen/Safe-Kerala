package com.example.safe_kerala;

import android.os.Bundle;
import android.preference.PreferenceManager;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class Ipsettings extends Activity {
	EditText e1;
	Button b1;
	public static String ip;
	SharedPreferences sh;
	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_ipsettings);
		e1=(EditText)findViewById(R.id.ip);
		b1=(Button)findViewById(R.id.butt);
		sh=PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
		e1.setText(sh.getString("ip",""));
		b1.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				ip=e1.getText().toString();
				Editor ed=sh.edit();	
				ed.putString("ip", ip);
				
				ed.commit();
				startActivity(new Intent(getApplicationContext(),Login.class));
				
				
			}
		});
		
	}



}
