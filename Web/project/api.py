from flask import Blueprint,render_template,redirect,url_for,session,request
from database import*
import uuid
import demjson
api=Blueprint('api',__name__)
@api.route('/login/',methods=['get','post'])
def login():
	data={}
	data.update(request.args)
	username = request.args['username']
	password = request.args['password']
	q="SELECT * FROM `login` WHERE `username`='%s' AND `password`='%s'"%(username,password)
	res = select(q)
	if(len(res) > 0):
		data['status']  = 'success'
		data['data'] = res
	else:
		data['status']	= 'failed'
	return  demjson.encode(data)
@api.route('/registers')
def registers():
	data={}
	# data.update(request.args)
	fname = request.args['fname']
	lname = request.args['lname']
	aadhar = request.args['aadhar']
	hname = request.args['hname']
	place = request.args['place']
	pincode = request.args['pincode']
	phone = request.args['phone']
	email = request.args['email']
	username = request.args['username']
	password = request.args['password']
	q="INSERT INTO `login` VALUES(NULL,'%s','%s','user')"%(username,password)
	id=insert(q)
	q="INSERT INTO `users` VALUES(NULL,'%s','%s','%s','%s','%s','%s','%s','%s','%s')"%(id,fname,lname,hname,place,pincode,phone,email,aadhar)
	insert(q)
	
	

	data['status']  = 'success'
	

	
	return  demjson.encode(data)
@api.route('/viewlabours/',methods=['get','post'])
def viewlabours():
	data={}
	skill=request.args['skill']
	sskil="%"+skill+"%"
	q="SELECT *,CONCAT(`firstname`,' ',`lastname`)AS NAME FROM `labours` INNER JOIN `labourskills` USING(`labour_id`) INNER JOIN `skills` USING(`skill_id`) WHERE `skill_title` LIKE '%s'"%(sskil)
	print(q)
	res = select(q)
	if(len(res) > 0):
		data['status']  = 'success'
		data['data'] = res
	else:
		data['status']	= 'failed'
	return  demjson.encode(data)
@api.route('/hire/',methods=['get','post'])
def hire():
	data={}

	complaint = request.args['complaint']
	log_id = request.args['log_id']
	labourid = request.args['labourid']
	
	q="INSERT INTO `hiring` VALUES(NULL,(SELECT `user_id` FROM `users` WHERE `logid`='%s'),'%s','%s','hired',CURDATE())"%(log_id,labourid,complaint)
	insert(q)
	

	data['status']  = 'success'
	

	
	return  demjson.encode(data)
	
@api.route('/notification/',methods=['get','post'])
def notification():
	data={}
	data.update(request.args)
	
	q="SELECT * FROM `notification`"
	res = select(q)
	if(len(res) > 0):
		data['status']  = 'success'
		data['data'] = res
	else:
		data['status']	= 'failed'
	return  demjson.encode(data)
@api.route('/sndfeedback/',methods=['get','post'])
def sndfeedback():
	data={}

	complaint = request.args['complaint']
	log_id = request.args['log_id']

	
	q="INSERT INTO `feedback` VALUES(NULL,'%s',CURDATE(),(SELECT `user_id` FROM `users` WHERE `logid`='%s'))"%(complaint,log_id)
	insert(q)
	

	data['status']  = 'success'
	

	
	return  demjson.encode(data)
@api.route('/scomp/',methods=['get','post'])
def scomp():
	data={}
	log_id=request.args['log_id']
	
	message=request.args['complaint']
	labourid=request.args['labourid']
	q="INSERT INTO `complaints` VALUES(NULL,(SELECT `user_id` FROM `users` WHERE `logid`='%s'),'%s','%s',CURDATE(),'pending')"%(log_id,labourid,message)
	insert(q)
	data['status']  = 'success'
	data['method']='scomp'
	return demjson.encode(data)
@api.route('/vcomp/',methods=['get','post'])
def vcomp():
	data={}
	log_id=request.args['log_id']
	labourid=request.args['labourid']
	q="SELECT * FROM `complaints` WHERE `user_id`=(SELECT `user_id` FROM `users` WHERE `logid`='%s') AND `labour_id`='%s'"%(log_id,labourid)
	print(q)
	res = select(q)

	if(len(res) > 0):
		data['status']  = 'success'
		
		data['data'] = res
	else:
		data['status']	= 'failed'
	data['method']='vcomp'
	
	return demjson.encode(data)

@api.route('/viewcriminals/',methods=['get','post'])
def viewcriminals():
	data={}
	
	q="SELECT *,CONCAT(`firstname`,' ',`lastname`)AS NAME FROM `criminals` INNER JOIN `labours` USING(`labour_id`) INNER JOIN `crimes` USING(`crime_id`)"
	print(q)
	res = select(q)

	if(len(res) > 0):
		data['status']  = 'success'
		
		data['data'] = res
	else:
		data['status']	= 'failed'
	
	
	return demjson.encode(data)