/*
SQLyog Community v13.1.6 (64 bit)
MySQL - 10.4.25-MariaDB : Database - safe
*********************************************************************
*/

/*!40101 SET NAMES utf8 */;

/*!40101 SET SQL_MODE=''*/;

/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;
CREATE DATABASE /*!32312 IF NOT EXISTS*/`safe` /*!40100 DEFAULT CHARACTER SET latin1 */;

USE `safe`;

/*Table structure for table `complaints` */

DROP TABLE IF EXISTS `complaints`;

CREATE TABLE `complaints` (
  `complaint_id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) DEFAULT NULL,
  `labour_id` int(11) DEFAULT NULL,
  `desrcription` varchar(100) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  `reply` varchar(100) DEFAULT NULL,
  PRIMARY KEY (`complaint_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `complaints` */

insert  into `complaints`(`complaint_id`,`user_id`,`labour_id`,`desrcription`,`date`,`reply`) values 
(1,1,2,'jhvf','2023-01-20','axjh xna'),
(2,1,2,'ghh','2023-01-20','pending');

/*Table structure for table `crimes` */

DROP TABLE IF EXISTS `crimes`;

CREATE TABLE `crimes` (
  `crime_id` int(11) NOT NULL AUTO_INCREMENT,
  `crime_title` varchar(50) DEFAULT NULL,
  `date` date DEFAULT NULL,
  `police_id` int(11) DEFAULT NULL,
  `decription` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`crime_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `crimes` */

insert  into `crimes`(`crime_id`,`crime_title`,`date`,`police_id`,`decription`) values 
(1,'voilenss','2023-01-20',1,'a violent crime is when someone physically hurts o'),
(2,'zzz','2023-03-08',1,'xxx');

/*Table structure for table `criminals` */

DROP TABLE IF EXISTS `criminals`;

CREATE TABLE `criminals` (
  `criminal_id` int(11) NOT NULL AUTO_INCREMENT,
  `labour_id` int(11) DEFAULT NULL,
  `date` varchar(55) DEFAULT NULL,
  `crime_id` varchar(55) DEFAULT NULL,
  `status` varchar(55) DEFAULT NULL,
  PRIMARY KEY (`criminal_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=latin1;

/*Data for the table `criminals` */

insert  into `criminals`(`criminal_id`,`labour_id`,`date`,`crime_id`,`status`) values 
(1,2,'2023-01-20','1','criminal'),
(2,2,'2023-03-08','1','criminal'),
(3,2,'2023-03-08','2','criminal');

/*Table structure for table `feedback` */

DROP TABLE IF EXISTS `feedback`;

CREATE TABLE `feedback` (
  `feedback_id` int(11) NOT NULL AUTO_INCREMENT,
  `description` varchar(50) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  `user_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`feedback_id`)
) ENGINE=MyISAM AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `feedback` */

insert  into `feedback`(`feedback_id`,`description`,`date`,`user_id`) values 
(1,'huu','2023-01-20',1),
(2,'hhh','2023-01-20',1);

/*Table structure for table `hiring` */

DROP TABLE IF EXISTS `hiring`;

CREATE TABLE `hiring` (
  `hire_id` int(11) NOT NULL AUTO_INCREMENT,
  `user_id` int(11) DEFAULT NULL,
  `labour_id` int(11) DEFAULT NULL,
  `description` varchar(50) DEFAULT NULL,
  `status` varchar(50) DEFAULT NULL,
  `date` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`hire_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

/*Data for the table `hiring` */

insert  into `hiring`(`hire_id`,`user_id`,`labour_id`,`description`,`status`,`date`) values 
(1,1,2,'hhgg','hired','2023-01-20');

/*Table structure for table `labours` */

DROP TABLE IF EXISTS `labours`;

CREATE TABLE `labours` (
  `labour_id` int(11) NOT NULL AUTO_INCREMENT,
  `firstname` varchar(55) DEFAULT NULL,
  `lastname` varchar(55) DEFAULT NULL,
  `state` varchar(55) DEFAULT NULL,
  `phone` varchar(55) DEFAULT NULL,
  `dob` varchar(55) DEFAULT NULL,
  `gender` varchar(55) DEFAULT NULL,
  `photo` varchar(500) DEFAULT NULL,
  `aadhar no` varchar(55) DEFAULT NULL,
  `status` varchar(55) DEFAULT NULL,
  PRIMARY KEY (`labour_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `labours` */

insert  into `labours`(`labour_id`,`firstname`,`lastname`,`state`,`phone`,`dob`,`gender`,`photo`,`aadhar no`,`status`) values 
(2,'arjun','ar','kerala','7894561202','2023-01-03','male','static/uploads/857ab706-e03f-4388-86b6-cfe005c4a6c1img.jpg','78945612369','labour');

/*Table structure for table `labourskills` */

DROP TABLE IF EXISTS `labourskills`;

CREATE TABLE `labourskills` (
  `labourskill_id` int(11) NOT NULL AUTO_INCREMENT,
  `skill_id` int(11) DEFAULT NULL,
  `labour_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`labourskill_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `labourskills` */

insert  into `labourskills`(`labourskill_id`,`skill_id`,`labour_id`) values 
(1,2,1),
(2,2,2);

/*Table structure for table `login` */

DROP TABLE IF EXISTS `login`;

CREATE TABLE `login` (
  `logid` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(55) DEFAULT NULL,
  `password` varchar(55) DEFAULT NULL,
  `type` varchar(55) DEFAULT NULL,
  PRIMARY KEY (`logid`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=latin1;

/*Data for the table `login` */

insert  into `login`(`logid`,`username`,`password`,`type`) values 
(1,'admin','admin','admin'),
(2,'police','police','police'),
(4,'sam','sam','user');

/*Table structure for table `notification` */

DROP TABLE IF EXISTS `notification`;

CREATE TABLE `notification` (
  `noti_id` int(11) NOT NULL AUTO_INCREMENT,
  `title` varchar(55) DEFAULT NULL,
  `description` varchar(55) DEFAULT NULL,
  `date` varchar(55) DEFAULT NULL,
  PRIMARY KEY (`noti_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

/*Data for the table `notification` */

insert  into `notification`(`noti_id`,`title`,`description`,`date`) values 
(1,'very iportent notification','notification\r\nnote','2023-01-20');

/*Table structure for table `police` */

DROP TABLE IF EXISTS `police`;

CREATE TABLE `police` (
  `police_id` int(11) NOT NULL AUTO_INCREMENT,
  `logid` int(11) DEFAULT NULL,
  `station_name` varchar(50) DEFAULT NULL,
  `pincode` varchar(50) DEFAULT NULL,
  `place` varchar(50) DEFAULT NULL,
  `phone` varchar(55) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`police_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

/*Data for the table `police` */

insert  into `police`(`police_id`,`logid`,`station_name`,`pincode`,`place`,`phone`,`email`) values 
(1,2,'kochi city police','678999','thevara','9874561230','city@gmail.com');

/*Table structure for table `skills` */

DROP TABLE IF EXISTS `skills`;

CREATE TABLE `skills` (
  `skill_id` int(11) NOT NULL AUTO_INCREMENT,
  `skill_title` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`skill_id`)
) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=latin1;

/*Data for the table `skills` */

insert  into `skills`(`skill_id`,`skill_title`) values 
(2,'skill kerala');

/*Table structure for table `users` */

DROP TABLE IF EXISTS `users`;

CREATE TABLE `users` (
  `user_id` int(11) NOT NULL AUTO_INCREMENT,
  `logid` int(11) DEFAULT NULL,
  `firstname` varchar(50) DEFAULT NULL,
  `lastname` varchar(50) DEFAULT NULL,
  `housename` varchar(50) DEFAULT NULL,
  `place` varchar(50) DEFAULT NULL,
  `pincode` varchar(50) DEFAULT NULL,
  `phone` varchar(50) DEFAULT NULL,
  `email` varchar(50) DEFAULT NULL,
  `aadharno` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=latin1;

/*Data for the table `users` */

insert  into `users`(`user_id`,`logid`,`firstname`,`lastname`,`housename`,`place`,`pincode`,`phone`,`email`,`aadharno`) values 
(1,4,'sam','s','house','kollam','691333','9874561208','abc@abc.com','123456789');

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;
