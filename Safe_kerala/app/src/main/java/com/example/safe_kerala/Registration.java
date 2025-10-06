package com.example.safe_kerala;

import org.json.JSONObject;



import android.os.Bundle;
import android.app.Activity;
import android.content.Intent;
import android.util.Patterns;
import android.view.Menu;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

public class Registration extends Activity  implements JsonResponse{
	String fname,lname,aadhar,hname,place,pincode,phone,email,username,password;
	
	EditText e1,e2,e3,e4,e5,e6,e7,e8,e11,e12;
	Button b1;

	@Override
	protected void onCreate(Bundle savedInstanceState) {
		super.onCreate(savedInstanceState);
		setContentView(R.layout.activity_registration);
		e1=(EditText)findViewById(R.id.fname);
		e2=(EditText)findViewById(R.id.lname);
		e3=(EditText)findViewById(R.id.adhar);
		e4=(EditText)findViewById(R.id.hname);
		e5=(EditText)findViewById(R.id.place);
		e6=(EditText)findViewById(R.id.pincode);
		e7=(EditText)findViewById(R.id.phone);
		e8=(EditText)findViewById(R.id.email);
		e11=(EditText)findViewById(R.id.username);
		b1=(Button)findViewById(R.id.register);
		e12=(EditText)findViewById(R.id.password);
		b1.setOnClickListener(new View.OnClickListener() {
			
			@Override
			public void onClick(View arg0) {
				// TODO Auto-generated method stub
				fname = e1.getText().toString();
				lname = e2.getText().toString();
				aadhar = e3.getText().toString();
				hname = e4.getText().toString();
				place = e5.getText().toString();
				pincode = e6.getText().toString();
				phone = e7.getText().toString();
				email = e8.getText().toString();
				username = e11.getText().toString();
				password = e12.getText().toString();

				if (fname.equalsIgnoreCase("")) {
					e1.setError("Please Enter name");
					e1.setFocusable(true);
				} else if (lname.equalsIgnoreCase("")) {
					e2.setError("Enter Your last name");
					e2.setFocusable(true);
				}
				else if (aadhar.equalsIgnoreCase("")) {
					e3.setError("Enter You valid aadhar number");
					e3.setFocusable(true);
				}

				else if (hname.equalsIgnoreCase("")) {
					e4.setError("Enter valid information");
					e4.setFocusable(true);
				} else if (place.equalsIgnoreCase("")) {
					e5.setError("Enter Your place");
					e5.setFocusable(true);
				} else if (pincode.length()!=6){
					e6.setError("Enter Difficulties");
					e6.setFocusable(true);
				}
				else if (phone.length()!=10){
					e7.setError("Enter phone number");
					e7.setFocusable(true);
				}
				else if(!Patterns.EMAIL_ADDRESS.matcher(email).matches())
				{
					e8.setError("please enter email");
					e8.setFocusable(true);
				}
				else if (username.equalsIgnoreCase("")) {
					e11.setError("Enter Your Username");
					e11.setFocusable(true);
				}
//				else if(password.equalsIgnoreCase("")&&password.length()!=6)
//				{
//					e12.setError("please enter your password..Password should be 6 characters");
//					e12.setFocusable(true);
//				}
				else if (password.equalsIgnoreCase("")) {
					e12.setError("Enter Your Password");
					e12.setFocusable(true);
				} else {


					JsonReq jr = new JsonReq();
					jr.json_response = (JsonResponse) Registration.this;
					String q = "/registers?username=" + username + "&password=" + password + "&fname=" + fname + "&lname=" + lname + "&aadhar=" + aadhar + "&hname=" + hname + "&place=" + place + "&pincode=" + pincode + "&phone=" + phone + "&email=" + email;

					q.replace("", "%20");
					jr.execute(q);

				}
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
				Toast.makeText(getApplicationContext(), "Registered Successfully", Toast.LENGTH_LONG).show();
				startActivity(new Intent(getApplicationContext(),Login.class));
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
