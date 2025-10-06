package com.example.safe_kerala;



import org.json.JSONArray;
import org.json.JSONObject;





import android.os.Bundle;
import android.preference.PreferenceManager;
import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.view.Menu;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

public class Complaint extends Activity implements JsonResponse{
	ListView l1;
	
	EditText e1;
	Button b1;
	String s_id,complaint,log_id,labourid;
	String[] placename,stationid,date,complaints,reply,val;
	SharedPreferences sh;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_complaint);
		l1=(ListView)findViewById(R.id.views);
		
		
		e1=(EditText)findViewById(R.id.complaint);
		b1=(Button)findViewById(R.id.adcom);
		labourid = getIntent().getExtras().getString("labourid");
		sh=PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
		log_id = sh.getString("logid","");
		JsonReq jr1= new JsonReq();
		jr1.json_response=(JsonResponse)Complaint.this;
		String q1="/vcomp/?log_id="+log_id+"&labourid="+labourid; 
		jr1.execute(q1);
		
		b1.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				complaint=e1.getText().toString();
				labourid = getIntent().getExtras().getString("labourid");
				sh=PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
				log_id = sh.getString("logid","");
				JsonReq jr= new JsonReq();
				jr.json_response=(JsonResponse)Complaint.this;
				String q="/scomp/?complaint="+complaint+"&log_id="+log_id+"&labourid="+labourid; 
				jr.execute(q);
			}
		});
	}

//	@Override
//	public boolean onCreateOptionsMenu(Menu menu) {
//		// Inflate the menu; this adds items to the action bar if it is present.
//		getMenuInflater().inflate(R.menu.complaint, menu);
//		return true;
//	}

	@Override
	public void response(JSONObject jo) {
		// TODO Auto-generated method stub
		try
		{
			String method=jo.getString("method");
			if(method.equalsIgnoreCase("scomp"))
			{
					
					
				String status=jo.getString("status");
				if(status.equalsIgnoreCase("success"))
				{
					Toast.makeText(getApplicationContext(), "Sended Successfully", Toast.LENGTH_LONG).show();
					startActivity(new Intent(getApplicationContext(),Home.class));
				}
//				else if(status.equalsIgnoreCase("duplicate"))
//				{
//					Toast.makeText(getApplicationContext(), "Duplicate", Toast.LENGTH_LONG).show();
//				}
				else
				{
					Toast.makeText(getApplicationContext(), "Not Successfull", Toast.LENGTH_LONG).show();
				}
			}
			else if(method.equalsIgnoreCase("vcomp"))
			{
				String status=jo.getString("status");
				if(status.equalsIgnoreCase("success"))
				{
					JSONArray ja=(JSONArray)jo.getJSONArray("data");
					
					
					date=new String[ja.length()];
					complaints= new String[ja.length()];
					reply= new String[ja.length()];
					
					
					val= new String[ja.length()];
					
					
					for(int i=0;i<ja.length();i++)
					{
					
						date[i]=ja.getJSONObject(i).getString("date");
						complaints[i]=ja.getJSONObject(i).getString("desrcription");
						reply[i]=ja.getJSONObject(i).getString("reply");
					
						val[i]="\nDate : "+date[i]+"\nCompliants : "+complaints[i]+"\nReply : "+reply[i];
					}
					l1.setAdapter(new ArrayAdapter<String>(getApplicationContext(), R.layout.customtext,val));
//				customproduct clist=new customproduct(this,pro_image,pro_name,description,amount,aval_quantity);
//					 l1.setAdapter(clist);
//					s1.setAdapter(new ArrayAdapter<String>(getApplicationContext(),android.R.layout.simple_list_item_1,placename));
				}
				
				
				
			}
			
			
				
		}
				catch(Exception e){
					e.printStackTrace();
					Toast.makeText(getApplicationContext(), "haii"+e, Toast.LENGTH_LONG).show();
				}
	}

}
