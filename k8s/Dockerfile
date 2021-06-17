FROM harbor.dcos.ncmp.unicom.local/platpublic/adoptopenjdk/openjdk8:latest

RUN rm -f /etc/localtime \
&& ln -sv /usr/share/zoneinfo/Asia/Shanghai /etc/localtime \
&& echo "Asia/Shanghai" > /etc/timezone

ADD target/mocker-server-1.0.jar app.jar
ENV JAVA_OPTS="-Duser.timezone=GMT+08"
ENV SPRING_PROFILES_ACTIVE="test"
ENTRYPOINT ["java", "-jar", "/app.jar"]
EXPOSE 9507
