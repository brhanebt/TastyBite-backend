drop table if exists recipe;

create table recipe (
    recipe_id bigint auto_increment primary key,
    title varchar(255) not null,
    description varchar(255),
    ingredients text,
    instructions text,
    image_url varchar(512),
    created_at timestamp default current_timestamp,
    updated_at timestamp default current_timestamp
);