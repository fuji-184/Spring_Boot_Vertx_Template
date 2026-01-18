
mvn clean package -DskipTests

java --enable-native-access=ALL-UNNAMED --add-opens=java.base/java.lang=ALL-UNNAMED -Xms2G -Xmx2G -server -XX:+UseNUMA -XX:+UseParallelGC -Djava.lang.Integer.IntegerCache.high=10000 -Dvertx.disableMetrics=true -Dvertx.disableWebsockets=true -Dvertx.disableContextTimings=true -Dvertx.disableHttpHeadersValidation=true -Dvertx.cacheImmutableHttpResponseHeaders=true -Dvertx.internCommonHttpRequestHeadersToLowerCase=true -Dio.netty.noUnsafe=false -Dio.netty.buffer.checkBounds=false -Dio.netty.buffer.checkAccessible=false -jar target/fuji-0.0.1-SNAPSHOT.jar
