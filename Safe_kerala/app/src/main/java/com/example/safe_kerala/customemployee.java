package com.example.safe_kerala;

import com.squareup.picasso.Picasso;

import android.app.Activity;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class customemployee extends ArrayAdapter<String> {
	
	String[] image_path,name,aadharno,phone,place;

	    //for custom view photo items
	    private Activity context;       //for to get current activity context
	    SharedPreferences sh;
	    public customemployee(Activity context, String[] image_path, String[] name, String[] aadharno, String[] phone,String[] place) {
	        //constructor of this class to get the values from main_activity_class

	        super(context, R.layout.custom_employee, image_path);
	        this.context = context;
	        this.image_path = image_path;
	        this.name= name;
	        this.aadharno= aadharno;
	        this.place= place;
	        this.phone=phone;
	       
	    }
	    public View getView(int position, View convertView, ViewGroup parent) {
	                 //override getView() method

	        LayoutInflater inflater = context.getLayoutInflater();
	        View listViewItem = inflater.inflate(R.layout.custom_employee, null, true);
			//cust_list_view is xml file of layout created in step no.2

	        TextView t1= (TextView) listViewItem.findViewById(R.id.validity);
	        TextView t2= (TextView) listViewItem.findViewById(R.id.amnt);
	        TextView t3= (TextView) listViewItem.findViewById(R.id.stat);
	        TextView t4=(TextView)listViewItem.findViewById(R.id.phone);
	     
	
	        ImageView im = (ImageView) listViewItem.findViewById(R.id.imageView1);
	        
	    
	        t2.setText(aadharno[position]);
	        t1.setText(name[position]);
	        t3.setText(place[position]);
	        t4.setText(phone[position]);
//	        Toast.makeText(getContext(), validity[position], Toast.LENGTH_LONG).show();
	        
	        
	        sh=PreferenceManager.getDefaultSharedPreferences(getContext());
	        
	       String pth = "http://"+sh.getString("ip", "")+"/"+image_path[position];
	       pth = pth.replace("~", "");
	        
	        Log.d("-------------", pth);
	        Picasso.with(context)
	                .load(pth)
	                .placeholder(R.drawable.ic_launcher_background)
	                .error(R.drawable.ic_launcher_background).into(im);
	        
	        return  listViewItem;
	    }

		private TextView setText(String string) {
			// TODO Auto-generated method stub
			return null;
		}
}
