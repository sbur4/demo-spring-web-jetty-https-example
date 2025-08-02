package org.example.config;

import org.eclipse.jetty.http.HttpCompliance;
import org.eclipse.jetty.server.HttpConfiguration;
import org.eclipse.jetty.server.HttpConnectionFactory;
import org.eclipse.jetty.server.SecureRequestCustomizer;
import org.eclipse.jetty.server.ServerConnector;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.embedded.jetty.JettyServletWebServerFactory;
import org.springframework.boot.web.server.WebServerFactoryCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;

@Configuration
public class JettyConfiguration {

    @Value("${server.http.port:8989}")
    private int httpPort;

    @Value("${server.port:8778}")
    private int httpsPort;

    @Bean
    public WebServerFactoryCustomizer<JettyServletWebServerFactory> jettyCustomizer() {
        return factory -> factory.addServerCustomizers(server -> {
//
//            Arrays.stream(server.getConnectors())
//                    .filter(c -> c instanceof ServerConnector)
//                    .forEach(c -> ((ServerConnector) c).setReuseAddress(false));

            SecureRequestCustomizer customizer = new SecureRequestCustomizer();
            customizer.setSniHostCheck(false);
            HttpConfiguration httpsConfig = new HttpConfiguration();
            httpsConfig.addCustomizer(customizer);
            httpsConfig.setHttpCompliance(HttpCompliance.RFC7230);
            HttpConnectionFactory httpConnection = new HttpConnectionFactory(httpsConfig);

            ServerConnector httpConnector = new ServerConnector(server);
            httpConnector.setPort(httpPort);
            httpConnector.addConnectionFactory(httpConnection);
            server.addConnector(httpConnector);

        });
    }
}
