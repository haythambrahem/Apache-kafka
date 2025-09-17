FROM ubuntu:latest
LABEL authors="hayth"

ENTRYPOINT ["top", "-b"]