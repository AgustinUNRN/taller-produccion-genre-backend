package com.taller.produccion2.tallerproducciongenre.utils;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "web.host")
public class UrlYmlProperties {
    public static String[] url;

    public String[] getUrl() {
        return url;
    }

    public void setUrl(String[] url) {
        UrlYmlProperties.url = url;
    }

}
