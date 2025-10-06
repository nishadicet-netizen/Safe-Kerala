package com.example.safe_kerala;

import org.json.JSONArray;
import org.json.JSONObject;

import android.os.Bundle;
import android.app.Activity;
import android.view.Menu;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

public class Notification extends Activity implements JsonResponse{
	ListView l1;
	String[] date,description,title,val;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_notification);
		l1=(ListView)findViewById(R.id.noti);
		JsonReq jr= new JsonReq();
		jr.json_response=(JsonResponse) Notification.this;
		String q="/notification/";
		
		q.replace("", "%20");
		jr.execute(q);
	}


	@Override
	public void response(JSONObject jo) {
		// TODO Auto-generated method stub
try{
			
			String status=jo.getString("status");
			if(status.equalsIgnoreCase("success"))
			{
				JSONArray ja=(JSONArray)jo.getJSONArray("data");
				
				date= new String[ja.length()];
				description=new String[ja.length()];
				title= new String[ja.length()];
			
				val= new String[ja.length()];
				
				
				for(int i=0;i<ja.length();i++)
				{
					date[i]=ja.getJSONObject(i).getString("date");
					description[i]=ja.getJSONObject(i).getString("description");
//					Toast.makeText(getApplicationContext(), validity[i], Toast.LENGTH_LONG).show();
					title[i]=ja.getJSONObject(i).getString("title");
					
					
					val[i]="\nDate : "+date[i]+"\nTitle : "+title[i]+"\nDescription : "+description[i];
				}

			l1.setAdapter(new ArrayAdapter<String>(getApplicationContext(), R.layout.customtext,val));
//				customemployee clist=new customemployee(this,image_path,name,aadharno,phone,place);
//				 l1.setAdapter(clist);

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
