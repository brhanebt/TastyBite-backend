docker run -p 3307:3306 --name container_name -e MYSQL_ROOT_PASSWORD=Mysql@root_pass -e MYSQL_DATABASE=db_name -e MYSQL_USER=user_name -e MYSQL_PASSWORD=pass_name -d mysql:latest

docker ps --all
docker ps -n 1