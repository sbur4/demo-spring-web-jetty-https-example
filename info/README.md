http://localhost:8989/api/hello?message=hello

https://localhost:8448/api/hello?message=hello

keytool -genkeypair -alias springboot -keyalg RSA -keysize 2048 -storetype PKCS12 -keystore springboot.p12 -validity 3650
or
https://csrgenerator.com/

1.
keytool -genkeypair -alias baeldung -keyalg RSA -keysize 2048 -keystore baeldung.jks -validity 3650
2.
keytool -importkeystore -srckeystore baeldung.jks -destkeystore baeldung.p12 -deststoretype pkcs12


keytool -list -v -keystore src/main/resources/springboot.p12 -storepass <your-keystore-password>
keytool -list -v -keystore src/main/resources/keystore/springboot.p12 -storepass password