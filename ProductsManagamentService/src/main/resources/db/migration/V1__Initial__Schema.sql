create table products_details(
	
	product_id int primary key auto_increment,
	product_name Varchar(50) not null,
	brand varchar(20) not null,
	price decimal(10,2) not null,
	rating float check(rating >=0 and rating <=5)
	
)