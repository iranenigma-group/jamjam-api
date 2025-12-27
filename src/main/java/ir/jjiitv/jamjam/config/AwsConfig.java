package ir.jjiitv.jamjam.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class AwsConfig {

    // This static field will be populated from the application properties.
    public static String awsUrl;

    @Value("${aws.urlPublic}")
    public void setAwsUrl(String awsUrl) {
        if (!awsUrl.endsWith("/")) {
//            awsUrl = awsUrl + "/jjtest/";
            awsUrl = awsUrl + "/jjtv/";
        }
        AwsConfig.awsUrl = awsUrl;
    }
}
