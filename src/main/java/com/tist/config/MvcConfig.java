package com.tist.config;

import com.google.common.collect.ImmutableList;
import com.tist.web.convert.*;
import com.tist.web.interceptor.AdminCommonInterceptor;
import com.tist.web.interceptor.ProgramInfoInterceptor;
import com.tist.web.interceptor.QueryContextInterceptor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;
import org.springframework.http.MediaType;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.*;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;

import javax.annotation.Resource;
import java.util.List;
import java.util.Locale;

@Configuration
public class MvcConfig implements WebMvcConfigurer {

    @Resource
    private QueryContextInterceptor queryContextInterceptor;
    @Resource
    private TistAdminConfig adminConfig;

    public void addFormatters(FormatterRegistry registry) {
        registry.addConverter(new LocalDateConverter());
        registry.addConverter(new LocalDateTimeConverter());
        registry.addConverter(new LocalTimeConverter());
        registry.addConverter(new LocalTimeConverter());
        registry.addConverterFactory(new StringToEncodableConverterFactory());
        registry.addConverter(new ThousandsDigitsToLongConverter());
        registry.addConverter(new ThousandsDigitsToIntegerConverter());
    }

    public void addViewControllers(ViewControllerRegistry registry) {
        registry.addViewController("/").setViewName("redirect:" + this.adminConfig.getRootUrl());
        registry.addViewController("/security/session/timeout").setViewName("/security/session-timeout");
        registry.addViewController("/security/invalid/csrf").setViewName("/security/invalid-csrf");
        registry.addViewController("/security/access/denied").setViewName("/security/access-denied");
        registry.setOrder(Integer.MIN_VALUE);
    }

    @Bean
    public LocaleResolver localeResolver() {
        SessionLocaleResolver sessionLocaleResolver = new SessionLocaleResolver();
        sessionLocaleResolver.setDefaultLocale(Locale.TRADITIONAL_CHINESE);
        return sessionLocaleResolver;
    }

    @Bean
    public LocaleChangeInterceptor localeChangeInterceptor() {
        return new LocaleChangeInterceptor();
    }

    @Bean
    public AdminCommonInterceptor adminCommonInterceptor() {
        return new AdminCommonInterceptor();
    }

    @Bean
    public ProgramInfoInterceptor programInfoInterceptor() {
        return new ProgramInfoInterceptor();
    }

    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this.localeChangeInterceptor());
        registry.addInterceptor(this.adminCommonInterceptor()).addPathPatterns("/admin/**");
        registry.addInterceptor(this.queryContextInterceptor).addPathPatterns("/admin/**");
        registry.addInterceptor(this.programInfoInterceptor()).addPathPatterns("/admin/**");
    }

    public void configureContentNegotiation(ContentNegotiationConfigurer configurer) {
        List<MediaType> defaultMediaTypes = ImmutableList.of(MediaType.APPLICATION_JSON, MediaType.ALL);
        configurer.favorPathExtension(true);
        configurer.defaultContentType(new MediaType[]{MediaType.TEXT_HTML});
        configurer.defaultContentTypeStrategy((request) -> defaultMediaTypes);
        configurer.mediaType("html", MediaType.TEXT_HTML);
        configurer.mediaType("json", MediaType.APPLICATION_JSON);
        configurer.mediaType("xml", MediaType.APPLICATION_XML);
    }

    public void configurePathMatch(PathMatchConfigurer configurer) {
        configurer.setUseRegisteredSuffixPatternMatch(true);
    }
}
