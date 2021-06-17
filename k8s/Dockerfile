FROM harbor.dcos.ncmp.unicom.local/platpublic/adoptopenjdk/openjdk8:latest

RUN rm -f /etc/localtime \
&& ln -sv /usr/share/zoneinfo/Asia/Shanghai /etc/localtime \
&& echo "Asia/Shanghai" > /etc/timezone

ADD target/atp-reporting-1.0-SNAPSHOT.jar app.jar
ENV JAVA_OPTS="-Duser.timezone=GMT+08"
ENV SPRING_PROFILES_ACTIVE="test"
ENTRYPOINT ["java", "-jar", "/app.jar"]
EXPOSE 9507
