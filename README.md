# Calculator API (Java, Gradle, Tomcat)

A small servlet-based calculator REST API packaged as a WAR for Tomcat 10.1+ (Jakarta Servlet 6.0).

## Build and test

```bash
./gradlew test
./gradlew war        # produces build/libs/calculator.war
```

## Deploy to Tomcat

1. Copy `build/libs/calculator.war` into `$CATALINA_HOME/webapps/`.
2. Start Tomcat (`$CATALINA_HOME/bin/startup.sh`).
3. Call the API.

## Endpoint

`GET /calculator/api/calc?op={add|subtract|multiply|divide}&a={number}&b={number}`

```bash
curl "http://localhost:8080/calculator/api/calc?op=add&a=6&b=3"
# {"operation":"add","a":6.0,"b":3.0,"result":9.0}

curl "http://localhost:8080/calculator/api/calc?op=divide&a=1&b=0"
# HTTP 400 {"error":"Division by zero"}
```

Errors return HTTP 400 with a JSON `error` field for missing parameters, unknown operations, non-numeric or non-finite numbers, and division by zero.
