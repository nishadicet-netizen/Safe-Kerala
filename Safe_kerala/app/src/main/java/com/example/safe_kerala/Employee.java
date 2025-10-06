package com.example.safe_kerala;


import org.json.JSONArray;
import org.json.JSONObject;


import com.example.safe_kerala.customemployee;

import android.os.Bundle;
import android.preference.PreferenceManager;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.Menu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.Toast;
import android.widget.AdapterView.OnItemClickListener;
import android.widget.ListView;

public class Employee extends Activity implements OnItemClickListener,JsonResponse {
	ListView l1;
	EditText e1;
	String log_id,amount,architect_id,skill;
	String[] image_path,name,place,phone,val,aadharno,labourid;
	SharedPreferences sh;
	public static String image_path1,id1;
	
	  ProgressDialog mProgressDialog;

	    String seletcedFile = "";
	    String dwnldfilepath = "";


	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_employee);
sh=PreferenceManager.getDefaultSharedPreferences(getApplicationContext());
		
		
		log_id = sh.getString("logid","");
		e1=(EditText)findViewById(R.id.skill);
		l1=(ListView)findViewById(R.id.lvplans);
		l1.setOnItemClickListener(this);
		e1.addTextChangedListener(new TextWatcher() {
			
			@Override
			public void onTextChanged(CharSequence arg0, int arg1, int arg2, int arg3) {
				// TODO Auto-generated method stub
				skill=e1.getText().toString();
				
			}
			
			@Override
			public void beforeTextChanged(CharSequence arg0, int arg1, int arg2,
					int arg3) {
				// TODO Auto-generated method stub
				
			}
			
			@Override
			public void afterTextChanged(Editable arg0) {
				// TODO Auto-generated method stub
				JsonReq jr= new JsonReq();
				jr.json_response=(JsonResponse)Employee.this;
				String q="/viewlabours/?skill="+skill; 
				jr.execute(q);
			}
		});
		
		
	}

//	@Override
//	public boolean onCreateOptionsMenu(Menu menu) {
//		// Inflate the menu; this adds items to the action bar if it is present.
//		getMenuInflater().inflate(R.menu.employee, menu);
//		return true;
//	}

	@Override
	public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
		// TODO Auto-generated method stub
		final CharSequence[] items = {"Hire","Complaint","cancel"};
		final String jid = labourid[arg2];
		
		
		
		

		AlertDialog.Builder builder = new AlertDialog.Builder(Employee.this);
		builder.setTitle("Select Option!");
		builder.setItems(items, new DialogInterface.OnClickListener() {
			@Override
			public void onClick(DialogInterface dialog, int item) {
				
		
				if (items[item].equals("Hire"))
				{
					
						Intent i1=new Intent(getApplicationContext(),Hire.class);
						
						i1.putExtra("labourid", jid);
						startActivity(i1);
					
					
					
				
				}
				if (items[item].equals("Complaint"))
				{
					
						Intent i1=new Intent(getApplicationContext(),Complaint.class);
						
						i1.putExtra("labourid", jid);
						startActivity(i1);
					
					
					
				
				}
				
			
			
			
				if (items[item].equals("Cancel")) {
					dialog.dismiss();
				}
			}

		});
		builder.show();
		
	}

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
					place[i]=ja.getJSONObject(i).getString("state");
					phone[i]=ja.getJSONObject(i).getString("phone");
					aadharno[i]=ja.getJSONObject(i).getString("aadhar no");
					labourid[i]=ja.getJSONObject(i).getString("labour_id");
					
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
