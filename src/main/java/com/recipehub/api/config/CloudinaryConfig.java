package com.recipehub.api.config;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CloudinaryConfig {

    @Bean
    public Cloudinary cloudinary() {
        return new Cloudinary(ObjectUtils.asMap(
                "cloud_name", "dgjbj9ox0",
                "api_key", "919536427689272",
                "api_secret", "PzFMbjfimNk2eisIK-NWDh7LqXo",
                "secure", true
        ));
    }
}