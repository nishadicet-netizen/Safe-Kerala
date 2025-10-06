from flask import*
from database import*
import uuid
police=Blueprint('police',__name__)
@police.route('/policehome',methods=['get','post'])
def policehome():
	return render_template('policehome.html')
@police.route('/policemanagelabours',methods=['get','post'])
def policemanagelabours():
	data={}
	q="select * from skills"
	res=select(q)
	data['skills']=res
	if 'action' in request.args:
		action=request.args['action']
		id=request.args['id']
	else:
		action=None
	if action=="delete":
		q="delete from labours where labour_id ='%s'"%(id)
		delete(q)
		return redirect(url_for('police.policemanagelabours'))
	if action=="update":
		q="select * from labours"
		res=select(q)
		data['updateprt']=res
	if 'update' in request.form:
		fname=request.form['firstname']
		lname=request.form['lastname']
		state=request.form['state']
		phone=request.form['phone']
		dob=request.form['dob']
		
		image=request.files['image']
		path='static/uploads/'+str(uuid.uuid4())+image.filename
		image.save(path)
		
		q="update labours set firstname='%s',lastname='%s',state='%s',phone='%s',dob='%s',photo='%s' where labour_id ='%s'"%(fname,lname,state,phone,dob,path,id)
		update(q)
		return redirect(url_for('police.policemanagelabours'))
	if 'submit' in request.form:
		fname=request.form['firstname']
		lname=request.form['lastname']
		state=request.form['state']
		phone=request.form['phone']
		dob=request.form['dob']
		gender=request.form['gender']
		image=request.files['image']
		path='static/uploads/'+str(uuid.uuid4())+image.filename
		image.save(path)
		ano=request.form['aadharno']
		skill=request.form['skill']
		q="insert into labours values(null,'%s','%s','%s','%s','%s','%s','%s','%s','labour')"%(fname,lname,state,phone,dob,gender,path,ano)
		id=insert(q)
		q="insert into labourskills values(null,'%s','%s')"%(skill,id)
		insert(q)
	q="select *,concat(firstname,' ',lastname)as NAME from labours"
	res=select(q)
	data['firstname']=res
	return render_template('police_manage_labours.html',data=data)
@police.route('/policemanagecrimes',methods=['get','post'])
def policemanagecrimes():
	data={}
	ids=session['log_id']
	if 'action' in request.args:
		action=request.args['action']
		id=request.args['id']
	else:
		action=None 	
	
	if action=="update":
		q="select * from crimes inner join police using(police_id) where crime_id='%s'"%(id)
		res=select(q)
		data['updateprt']=res
	if 'update' in request.form:
	 	crime_title=request.form['crime_title']
	 	description=request.form['description']
	 	q="update crimes set crime_title='%s',decription='%s' where crime_id='%s'"%(crime_title,description,id)
	 	update(q)
	 	return redirect(url_for('police.policemanagecrimes'))	
	if action=="delete":
		q="delete from crimes where crime_id='%s'"%(id)
		delete(q)
		return redirect(url_for('police.policemanagecrimes'))	
 
	if 'submit' in request.form:
		crime_title=request.form['crime_title']
		description=request.form['description']
		q="insert into crimes values(null,'%s',Curdate(),(select police_id from police where logid='%s'),'%s')"%(crime_title,ids,description)
		print(q)
		insert(q)
	q="select * from crimes inner join police using(police_id)"
	res=select(q)
	data['crime_title']=res	
	return render_template('police_manage_crimes.html',data=data)
@police.route('/policemanagecriminals',methods=['get','post'])
def policemanagecriminals():
	data={}
	id=request.args['id']
	if 'submit' in request.form:
		lb=request.form['lb']
		q="insert into criminals values(null,'%s',Curdate(),'%s','criminal')"%(lb,id)
		insert(q)
	q="select *,concat(firstname,' ',lastname)as NAME from labours"
	res=select(q)
	data['lbs']=res	
	q="select * from crimes where crime_id='%s'"%(id)
	res=select(q)
	data['cr']=res
	q="select *,concat(firstname,' ',lastname)as NAME,criminals.date,criminals.status from criminals inner join labours using(labour_id)inner join crimes using(crime_id)"
	res=select(q)
	data['cri']=res
	return render_template('police_manage_criminals.html',data=data)
@police.route('/policeviewnotify',methods=['get','post'])
def policeviewnotify():
	data={}
	q="SELECT * FROM notification"
	res=select(q)
	data['notify']=res
	return render_template('policeviewnotification.html',data=data)

@police.route('/policeviewcomplaint',methods=['get','post'])
def policeviewcomplaint():
	data={}
	q="SELECT *,CONCAT(users.firstname,' ',users.lastname)AS UNAME,CONCAT(labours.`firstname`,' ',labours.`lastname`)AS LNAME FROM complaints INNER JOIN users USING(user_id) INNER JOIN labours USING(labour_id)"
	res=select(q)
	data['comp']=res
	j=0
	for i in range(1,len(res)+1):
		print('submit'+str(i))
		if 'submit' + str(i) in request.form:
			reply=request.form['reply'+str(i)]
			print(reply)
			print(j)
			print(res[j]['complaint_id'])
			q="UPDATE complaints SET reply='%s' WHERE complaint_id='%s'" %(reply,res[j]['complaint_id'])
			print(q)
			update(q)
			return redirect(url_for('police.policeviewcomplaint')) 	
		j=j+1
	return render_template('policeviewcomplaints.html',data=data)	
