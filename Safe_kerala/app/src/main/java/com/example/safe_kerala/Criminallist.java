package com.example.safe_kerala;

import org.json.JSONArray;
import org.json.JSONObject;

import android.os.Bundle;
import android.preference.PreferenceManager;
import android.app.Activity;
import android.app.ProgressDialog;
import android.content.SharedPreferences;
import android.view.Menu;
import android.widget.ListView;
import android.widget.Toast;

public class Criminallist extends Activity implements JsonResponse{
	ListView l1;
	String log_id,amount,architect_id;
	String[] image_path,name,place,phone,val,aadharno,labourid;
	SharedPreferences sh;
	public static String image_path1,id1;
	
	  ProgressDialog mProgressDialog;

	    String seletcedFile = "";
	    String dwnldfilepath = "";

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_criminallist);
sh=PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
		
		
		log_id = sh.getString("logid","");
		
		l1=(ListView)findViewById(R.id.criminal);
	
		
		
		JsonReq jr= new JsonReq();
		jr.json_response=(JsonResponse)Criminallist.this;
		String q="/viewcriminals/?log_id="+log_id; 
		jr.execute(q);
	}

//	@Override
//	public boolean onCreateOptionsMenu(Menu menu) {
//		// Inflate the menu; this adds items to the action bar if it is present.
//		getMenuInflater().inflate(R.menu.criminallist, menu);
//		return true;
//	}

	@Override
	public void response(JSONObject jo) {
		// TODO Auto-generated method stub
try{
			
			String status=jo.getString("status");
			if(status.equalsIgnoreCase("success"))
			{
				JSONArray ja=(JSONArray)jo.getJSONArray("data");
				
				image_path= new String[ja.length()];
				name=new String[ja.length()];
				phone= new String[ja.length()];
				aadharno=new String[ja.length()];
				place=new String[ja.length()];
				labourid=new String[ja.length()];
				val= new String[ja.length()];
				
				
				for(int i=0;i<ja.length();i++)
				{
					image_path[i]=ja.getJSONObject(i).getString("photo");
					name[i]=ja.getJSONObject(i).getString("NAME");
//					Toast.makeText(getApplicationContext(), validity[i], Toast.LENGTH_LONG).show();
					place[i]=ja.getJSONObject(i).getString("crime_title");
					phone[i]=ja.getJSONObject(i).getString("phone");
					aadharno[i]=ja.getJSONObject(i).getString("aadhar no");
					
					
//					val[i]="\nBooking ID : "+image_path[i]+"\nDate : "+validity[i]+"\nUsage Type : "+architect_ids[i]+"\nStatus : "+proposal_ids[i]+"\nStatus : "+amounts[i];
				}

//				l1.setAdapter(new ArrayAdapter<String>(getApplicationContext(), R.layout.customtext,val));
				customemployee clist=new customemployee(this,image_path,name,aadharno,phone,place);
				 l1.setAdapter(clist);

			}
			else
			{
				Toast.makeText(getApplicationContext(), "No Data", Toast.LENGTH_LONG).show();
			}
		}
		catch(Exception e){
			e.printStackTrace();
			Toast.makeText(getApplicationContext(), "haii"+e, Toast.LENGTH_LONG).show();
		}
	}

}
