
create table Adhress (
	
	adhressId int primary key auto_increment,
	
	street varchar(100),
	
	city varchar(30),
	 
	state varchar(20),
	
	pincode int 
	
);

create table UserDetails (
	
	userId int Primary Key AUTO_INCREMENT,
	
	username Varchar(50) not null,
	
	emailId Varchar(100) not null unique,
	
	password Varchar(1000) not null,
	
	phoneNumber BigInt not null unique,
	
	adhressId int,
	
	foreign key (adhressId) references Adhress(adhressId)
	
)

