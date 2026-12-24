FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/java:17-anolis

MAINTAINER jeecgos@163.com

# 基础镜像未安装 en_US 语言包，改用自带的 C.UTF-8，否则 AI 脚本的中文文件名会报错
ENV LANG=C.UTF-8 LC_ALL=C.UTF-8

# AI 生成报表、大屏和仪表盘依赖 Python 3 及 requests、pymysql
# 中文字体用于导出 Excel、Word、PDF 时渲染富文本，缺少会显示成方框
# 软件源换成阿里云镜像，官方源下载慢，容易超时导致构建失败
RUN sed -i 's#https\?://mirrors.openanolis.cn#https://mirrors.aliyun.com#' /etc/yum.repos.d/*.repo \
 && dnf install -y --disablerepo='*' --enablerepo=BaseOS,AppStream python3.11 python3.11-pip fontconfig wqy-microhei-fonts \
 && python3 -m pip install --no-cache-dir -i https://mirrors.aliyun.com/pypi/simple/ requests pymysql \
 && dnf clean all

RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime

RUN mkdir -p /jimureport

WORKDIR /jimureport

EXPOSE 8085

ADD ./target/jimureport-example-*.jar ./jimureport-example.jar

CMD java -DMYSQL-HOST=jimureport-mysql -Dfile.encoding=utf-8 -Djava.security.egd=file:/dev/./urandom -jar jimureport-example.jar