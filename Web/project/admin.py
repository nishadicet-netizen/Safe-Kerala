from flask import *
from database import*
# import uuid
admin=Blueprint('admin',__name__)
@admin.route('/adminhome',methods=['get','post'])
def adminhome():
	return render_template('adminhome.html')
@admin.route('/admanagestation',methods=['get','post'])
def admanagestation():
	data={}
	if 'action' in request.args:
		action=request.args['action']
		id=request.args['id']
	else:
		action=None
	if action=="delete":
		q="delete from police where police_id='%s'"%(id)
		delete(q)	
		q="DELETE FROM login WHERE logid=(SELECT `police_id` FROM `police` WHERE `logid`='%s')"%(id)
		delete(q)
	if action=="update":
		q="select * from police where police_id='%s'"%(id)
		res=select(q)
		data['updateprt']=res
	if 'update' in request.form:
		station_name=request.form['station_name']
		pincode=request.form['pincode']
		place=request.form['place']
		phone=request.form['phone']
		email=request.form['email']
		q="update police set station_name='%s',pincode='%s',place='%s',phone='%s',email='%s' where police_id='%s'"%(station_name,pincode,place,phone,email,id)
		update(q)
	if 'submit' in request.form:
		station_name=request.form['station_name']
		pincode=request.form['pincode']
		place=request.form['place']
		phone=request.form['phone']
		email=request.form['email']
		username=request.form['username']
		password=request.form['password']
		q="insert into login values(null,'%s','%s','police')"%(username,password)
		res=insert(q)
		q="insert into police values(null,'%s','%s','%s','%s','%s','%s')"%(res,station_name,pincode,place,phone,email) 
		insert(q)
	q="select * from police"
	res=select(q)
	data['station_name']=res	
	return render_template('admin_manage_policestation.html',data=data)
@admin.route('/adminmanageskills',methods=['get','post'])
def adminmanageskills():
	data={}

	if 'action' in request.args:
		action=request.args['action']
		id=request.args['id']
	else:
		action=None
	if action=="delete":
		q="delete from skills where skill_id='%s'"%(id)
		delete(q)
	if action=="update":
		q="select * from skills where skill_id='%s'"%(id)
		res=select(q)
		data['updateprt']=res
	if 'update' in request.form:
		skill=request.form['skill_title']
		q="update skills set skill_title='%s' where skill_id='%s'"%(skill,id)
		update(q)
		return redirect(url_for('admin.adminmanageskills'))
	if 'submit' in request.form:
		skill_title=request.form['skill_title']
		q="insert into skills values(null,'%s')"%(skill_title)
		insert(q)
	q="select * from skills"
	res=select(q)
	data['skill_title']=res
	return render_template('adminmanage_skills.html',data=data)
@admin.route('/adminviewlabours',methods=['get','post'])
def adminviewlabours():
	data={}
	q="select *,concat(firstname,' ',lastname)as name from labours"
	res=select(q)
	data['labours']=res
	return render_template('admin_view_labours.html',data=data)
@admin.route('/adminviewcriminals',methods=['get','post'])
def adminviewcriminals():
	data={}
	q="SELECT *,CONCAT(firstname,' ',lastname)AS NAME FROM criminals INNER JOIN labours USING(labour_id) INNER JOIN crimes USING(crime_id)"
	res=select(q)
	data['criminals']=res
	return render_template('admin_view_criminals.html',data=data)
@admin.route('/adminnotification',methods=['get','post'])
def adminnotification():
	data={}
	if 'action' in request.args:
		action=request.args['action']
		id=request.args['id']
	else:
		action=None
	if action=="delete":
		q="delete from notification where noti_id='%s'"%(id)
		res=delete(q)
	if action=="update":
		q="select * from notification where noti_id='%s'"%(id)
		res=select(q)
		data['updateprt']=res
	if 'update' in request.form:
		title=request.form['title']
		description=request.form['description']
		date=request.form['date']
		q="update notification set title='%s',description='%s' where noti_id='%s'"%(title,description,date)
		update(q)
	if 'submit' in request.form:
		title=request.form['title']
		description=request.form['description']
		
		q="insert into notification values(null,'%s','%s',curdate())"%(title,description)
		insert(q)
	q="select * from notification"
	res=select(q)
	data['title']=res
	return render_template('notification.html',data=data)
@admin.route('/adminviewnotification',methods=['get','post'])
def adminviewfeedback():
	data={}
	q="SELECT *,CONCAT(users.firstname,' ',users.lastname)AS NAME FROM `feedback` INNER JOIN `users` USING(`user_id`)"
	result=select(q)
	data['feed']=result
	return render_template('admin_view_feedback.html',data=data)

@admin.route('/admin_view_complaint_status',methods=['get','post'])
def admin_view_complaint_status():
	data={}
	q="SELECT * FROM `complaints`"
	data['view']=select(q)
	return render_template('admin_view_complaint_status.html',data=data)











