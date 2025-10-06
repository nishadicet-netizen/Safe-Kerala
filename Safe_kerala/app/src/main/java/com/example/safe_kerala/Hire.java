package com.example.safe_kerala;

import org.json.JSONObject;

import android.os.Bundle;
import android.preference.PreferenceManager;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class Hire extends Activity implements JsonResponse{
	EditText e1;
	Button b1;
	SharedPreferences sh;
	String log_id,labourid,complaint;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_hire);
		e1=(EditText)findViewById(R.id.descri);
		b1=(Button)findViewById(R.id.hir);
		sh=PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
		log_id = sh.getString("logid","");
		labourid = getIntent().getExtras().getString("labourid");
		b1.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				complaint=e1.getText().toString();
				labourid = getIntent().getExtras().getString("labourid");
				sh=PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
				log_id = sh.getString("logid","");
				JsonReq jr= new JsonReq();
				jr.json_response=(JsonResponse)Hire.this;
				String q="/hire/?complaint="+complaint+"&log_id="+log_id+"&labourid="+labourid; 
				jr.execute(q);
			}
		});
		
	}


	@Override
	public void response(JSONObject jo) {
		// TODO Auto-generated method stub
		try
		{
			String status=jo.getString("status");
			Toast.makeText(getApplicationContext(), status, Toast.LENGTH_LONG).show();
			if(status.equalsIgnoreCase("success"))
			{
				Toast.makeText(getApplicationContext(), "Hired Successfully", Toast.LENGTH_LONG).show();
				startActivity(new Intent(getApplicationContext(),Home.class));
			}
//			else if(status.equalsIgnoreCase("duplicate"))
//			{
//				Toast.makeText(getApplicationContext(), "Duplicate", Toast.LENGTH_LONG).show();
//			}
			else
			{
				Toast.makeText(getApplicationContext(), "Not Successfull", Toast.LENGTH_LONG).show();
			}
		
		}
		catch(Exception e)
		{
			e.printStackTrace();
			Toast.makeText(getApplicationContext(), "Hai"+e, Toast.LENGTH_LONG).show();
		}	
	}

}
