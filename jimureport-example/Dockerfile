FROM registry.cn-hangzhou.aliyuncs.com/dockerhub_mirror/java:17-anolis

MAINTAINER jeecgos@163.com

# 基础镜像未安装 en_US 语言包，改用自带的 C.UTF-8，否则 AI 脚本的中文文件名会报错
ENV LANG=C.UTF-8 LC_ALL=C.UTF-8

# 中文字体用于导出 Excel、Word、PDF 时渲染富文本，缺少会显示成方框
# 软件源换成阿里云镜像，官方源下载慢，容易超时导致构建失败
RUN sed -i 's#https\?://mirrors.openanolis.cn#https://mirrors.aliyun.com#' /etc/yum.repos.d/*.repo \
 && dnf install -y --disablerepo='*' --enablerepo=BaseOS,AppStream tar gzip fontconfig wqy-microhei-fonts \
 && dnf clean all

# AI 生成报表、大屏和仪表盘约定使用 Python 3.12+，并依赖 requests、pymysql
# 系统源最高只有 3.11，这里用 python-build-standalone 预编译包（国内镜像）
RUN curl -fSL --retry 3 -o /tmp/python.tar.gz https://registry.npmmirror.com/-/binary/python-build-standalone/20261215/cpython-3.12.16+20261215-x86_64-unknown-linux-gnu-install_only_stripped.tar.gz \
 && echo "482ab7e324d42b0701f9ae88a8a86e9591b84a9a89d69e91d760796474609aad  /tmp/python.tar.gz" | sha256sum -c - \
 && mkdir -p /opt/python && tar -xzf /tmp/python.tar.gz -C /opt/python --strip-components=1 \
 && rm -f /tmp/python.tar.gz \
 && ln -sf /opt/python/bin/python3 /usr/local/bin/python3 \
 && ln -sf /opt/python/bin/python3 /usr/local/bin/python \
 && python3 -m pip install --no-cache-dir -i https://mirrors.aliyun.com/pypi/simple/ requests pymysql

RUN ln -sf /usr/share/zoneinfo/Asia/Shanghai /etc/localtime

RUN mkdir -p /jimureport

WORKDIR /jimureport

EXPOSE 8085

ADD ./target/jimureport-example-*.jar ./jimureport-example.jar

CMD java -DMYSQL-HOST=jimureport-mysql -Dfile.encoding=utf-8 -Djava.security.egd=file:/dev/./urandom -jar jimureport-example.jar