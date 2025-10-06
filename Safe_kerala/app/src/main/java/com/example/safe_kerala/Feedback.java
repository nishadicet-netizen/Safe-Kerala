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
import android.widget.ListView;
import android.widget.Toast;

public class Feedback extends Activity implements JsonResponse{
	EditText e1;
	Button b1;
	ListView l1;
	String message,log_id;
	String[] date,complaint,reply,val;
	SharedPreferences sh;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_feedback);
		b1=(Button)findViewById(R.id.smessages);
		e1=(EditText)findViewById(R.id.msgs);
		
		sh=PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
		
		
		log_id = sh.getString("logid","");
		l1=(ListView)findViewById(R.id.mview);
		JsonReq jr= new JsonReq();
		jr.json_response=(JsonResponse)Feedback.this;
	
		String q="/viefeedback/?log_id="+log_id; 
		jr.execute(q);
		b1.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				sh=PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
				log_id = sh.getString("logid","");
				message=e1.getText().toString();
				
				JsonReq jr= new JsonReq();
				jr.json_response=(JsonResponse) Feedback.this;
				String q="/sndfeedback/?complaint="+message+"&log_id="+log_id;
				
				q.replace("", "%20");
				jr.execute(q);
			}
		});
	}

//	@Override
//	public boolean onCreateOptionsMenu(Menu menu) {
//		// Inflate the menu; this adds items to the action bar if it is present.
//		getMenuInflater().inflate(R.menu.feedback, menu);
//		return true;
//	}

	@Override
	public void response(JSONObject jo) {
		// TODO Auto-generated method stub
		try
		{
			String status=jo.getString("status");
			Toast.makeText(getApplicationContext(), status, Toast.LENGTH_LONG).show();
			if(status.equalsIgnoreCase("success"))
			{
				Toast.makeText(getApplicationContext(), "Sended Feedback Successfully", Toast.LENGTH_LONG).show();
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
