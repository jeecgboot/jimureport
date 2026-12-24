FROM registry.cn-hangzhou.aliyuncs.com/jeecgdocker/mysql:8.0.19

MAINTAINER jeecgos@163.com

ENV TZ=Asia/Shanghai

RUN ln -sf /usr/share/zoneinfo/$TZ /etc/localtime && echo $TZ > /etc/timezone

COPY ./jimureport.mysql5.7.create.sql /docker-entrypoint-initdb.d

# 示例数据源地址改为容器内的 MySQL 服务名（只影响镜像，不改 SQL 源文件）
RUN sed -i '/INSERT INTO `jimu_report_data_source`/s#//127\.0\.0\.1:3306/#//jimureport-mysql:3306/#' /docker-entrypoint-initdb.d/jimureport.mysql5.7.create.sql
