FROM openjdk:21-slim
ARG HOME=/root
EXPOSE 5002
WORKDIR $HOME
RUN apt-get update
RUN apt-get -y install libfreetype6 fontconfig fonts-dejavu
COPY run.sh $HOME/app/run.sh
COPY target/app.jar $HOME/app/app.jar
WORKDIR $HOME/app
RUN ls
RUN chmod +x run.sh
ENTRYPOINT ["sh", "run.sh"]
