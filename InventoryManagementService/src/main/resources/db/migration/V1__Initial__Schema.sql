create table inventory(
	
	inventory_id int primary key auto_increment,
	product_id int not null,
	seller_id int not null,
	warehouse_id int not null,
	available_quantity int,
	reserved_quantity int,
	reordered_level int,
	created_At datetime default current_timestamp,
	update_At timestamp default current_timestamp,
	unique(product_id,seller_id,warehouse_id)
	
);

create table inventory_audit(
	
	audit_id int primary key auto_increment,
	inventory_id int not null,
	product_id int not null,
	sellet_id int not null,
	warehouse_id int not null,
	quantity_before int,
	quantity_after int,
	quantity_changed int,
	created_At datetime default current_timestamp,
	update_At timestamp default current_timestamp,
	created_By Varchar(20) not null,
	updated_By Varchar(20) not null,
	
	foreign key(inventory_id) references inventory(inventory_id)
	
)