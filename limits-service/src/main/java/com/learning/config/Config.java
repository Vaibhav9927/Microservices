package com.learning.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import lombok.Data;
import lombok.NoArgsConstructor;


@RefreshScope
@NoArgsConstructor
@Data
@Component
@ConfigurationProperties("limits-service")
public class Config {
private int minimum;
private int maximum;
}
