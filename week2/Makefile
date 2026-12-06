build:
	JAVA_HOME=/usr/lib/jvm/java-17-openjdk mvn clean package

run:
	java -jar target/motor-vehicles-0.0.1-SNAPSHOT.jar

run-db:
	sudo docker run --rm --name db \
	-e POSTGRES_PASSWORD=1554 \
	-e POSTGRES_DB=motor-vehicles \
	-p 5432:5432 -v postgres_data:/var/lib/postgresql -d postgres

dockerfile:
	sudo docker run --rm -p 8081:8081 --add-host=host.docker.internal:host-gateway \
		-e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/motor-vehicles \
		-e SPRING_DATASOURCE_USERNAME=postgres \
		-e SPRING_DATASOURCE_PASSWORD=1554 \
		motor-vehicles
