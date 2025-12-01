package com.tist.config;

import com.tist.security.authentication.MgovAuthenticationProvider;
import com.tist.security.firewall.CustomStrictHttpFirewall;
import com.tist.security.otp.NhiAuthenticationDetails;
import com.tist.security.otp.PinAuthenticationDetails;
import com.tist.security.service.MgovAuthenticationDetails;
import com.tist.security.web.CsrfRequestMatcher;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.access.AccessDecisionVoter;
import org.springframework.security.access.vote.AffirmativeBased;
import org.springframework.security.authentication.AuthenticationDetailsSource;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.ObjectPostProcessor;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.FilterInvocation;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.security.web.access.intercept.FilterInvocationSecurityMetadataSource;
import org.springframework.security.web.access.intercept.FilterSecurityInterceptor;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.firewall.StrictHttpFirewall;
import org.springframework.security.web.util.matcher.RequestMatcher;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;

@EnableWebSecurity
public class WebSecurityConfig {

    @Configuration
    @Order(1)
    public static class BackWebSecurityConfigurer extends WebSecurityConfigurerAdapter {

        @Resource(name = "userDetailsService")
        private UserDetailsService userDetailsService;
        @Resource
        private FilterInvocationSecurityMetadataSource securityMetadataSource;
        @Resource
        private AccessDecisionVoter<FilterInvocation> accessDecisionVoter;
        @Resource
        private AccessDeniedHandler customBackAccessDeniedHandler;
        @Resource
        private AuthenticationSuccessHandler authenticationSuccessHandler;
        @Resource
        private AuthenticationFailureHandler authenticationFailureHandler;
        @Resource(name = "mgovAuthenticationDetailsSource")
        private AuthenticationDetailsSource<HttpServletRequest, MgovAuthenticationDetails> detailsSource;
        @Resource(name = "mgovAuthenticationProvider")
        private MgovAuthenticationProvider provider;

        public BackWebSecurityConfigurer() {
            SecurityContextHolder.setStrategyName("MODE_INHERITABLETHREADLOCAL");
        }

        public void configure(WebSecurity web) {
            StrictHttpFirewall firewall = new CustomStrictHttpFirewall();
            firewall.setAllowSemicolon(true);
            web.httpFirewall(firewall);
            web.ignoring().antMatchers("/favicon.ico");
            web.ignoring().antMatchers("/js/**", "/css/**", "/images/**", "/fontawesome/**", "/webfonts/**");
            web.ignoring().antMatchers("/security/**");
            web.ignoring().antMatchers("/webjars/**");
        }

        protected void configure(HttpSecurity http) throws Exception {
            http
                    .antMatcher("/admin/**")
                    .authorizeRequests()
                    .anyRequest()
                    .authenticated()
                    .withObjectPostProcessor(
                            new ObjectPostProcessor<FilterSecurityInterceptor>() {
                                @Override
                                public <O extends FilterSecurityInterceptor> O postProcess(O object) {
                                    object.setSecurityMetadataSource(BackWebSecurityConfigurer.this.securityMetadataSource);
                                    object.setAccessDecisionManager(BackWebSecurityConfigurer.this.affirmativeBased());
                                    return object;
                                }
                            })
                    .and()
                    .formLogin()
                    .loginPage("/admin/login")
                    .permitAll()
                    .loginProcessingUrl("/admin/login/process")
                    .defaultSuccessUrl("/admin/index")
                    .failureUrl("/admin/login")
                    .authenticationDetailsSource(this.detailsSource)
                    .successHandler(this.authenticationSuccessHandler)
                    .failureHandler(this.authenticationFailureHandler)
                    .and()
                    .logout()
                    .logoutUrl("/admin/logout")
                    .logoutSuccessUrl("/admin/login")
                    .and()
                    .exceptionHandling()
                    .accessDeniedHandler(this.customBackAccessDeniedHandler);

            http.csrf().requireCsrfProtectionMatcher(this.requestMatcher());
            http.headers().frameOptions().sameOrigin();
            http.headers().xssProtection().block(true);
        }

        protected void configure(AuthenticationManagerBuilder auth) throws Exception {
            auth.authenticationProvider(this.provider);
        }

        @ConditionalOnMissingBean
        @Bean(name = {"backAuthenticationManager"})
        public AuthenticationManager authenticationManagerBean() throws Exception {
            return super.authenticationManagerBean();
        }

        @ConditionalOnMissingBean
        @Bean
        public AffirmativeBased affirmativeBased() {
            List<AccessDecisionVoter<?>> accessDecisionVoters = new ArrayList<>();
            accessDecisionVoters.add(this.accessDecisionVoter);
            return new AffirmativeBased(accessDecisionVoters);
        }

        RequestMatcher requestMatcher() {
            CsrfRequestMatcher csrfRequestMatcher = new CsrfRequestMatcher();
            csrfRequestMatcher.addExcludeUrl("/admin/sso", "/admin/country-code/query", "/admin/country-code/queryHsinchuCity");
            return csrfRequestMatcher;
        }
    }

    @Configuration
    @Order(2)
    public static class FrontWebSecurityConfigurer extends WebSecurityConfigurerAdapter {

        @Resource
        private TistHomeSecurityConfig securityConfig;
        @Resource(name = "userDetailsService")
        private UserDetailsService userDetailsService;
        @Resource(name = "customFrontAccessDeniedHandler")
        private AccessDeniedHandler customFrontAccessDeniedHandler;
        @Resource(name = "frontAuthenticationFailureHandler")
        private AuthenticationFailureHandler frontAuthenticationFailureHandler;

        public FrontWebSecurityConfigurer() {
            SecurityContextHolder.setStrategyName("MODE_INHERITABLETHREADLOCAL");
        }

        public void configure(WebSecurity web) {
            web.ignoring().antMatchers("/js/**", "/css/**", "/images/**");
            web.ignoring().antMatchers("/security/**");
        }

        protected void configure(HttpSecurity http) throws Exception {
            http
                    .antMatcher("/home/**")
                    .authorizeRequests()
                    .and()
                    .formLogin()
                    .loginPage(this.securityConfig.getLoginPage()).permitAll()
                    .loginProcessingUrl(this.securityConfig.getLoginProcessingUrl())
                    .defaultSuccessUrl(this.securityConfig.getSuccessUrl())
                    .failureUrl(this.securityConfig.getFailureUrl())
                    .failureHandler(this.frontAuthenticationFailureHandler)
                    .and()
                    .logout().logoutUrl(this.securityConfig.getLogoutUrl())
                    .logoutSuccessUrl(this.securityConfig.getLogoutSuccessUrl())
                    .and()
                    .exceptionHandling()
                    .accessDeniedHandler(this.customFrontAccessDeniedHandler);
            //http.csrf().requireCsrfProtectionMatcher(this.requestMatcher());
            http.csrf().ignoringAntMatchers(
                    "/",
                    "/home",
                    "/home/index",
                    "/home/card-api/**",
                    "/home/api/**",
                    "/home/pincode-login/bind-card",
                    "/home/pincode-login/checkData",
                    "/home/pincode-login/nhi-card",
                    "/home/pincode-login/nhi-checkData");
            http.headers().frameOptions().sameOrigin();
        }

        protected void configure(AuthenticationManagerBuilder auth) throws Exception {
            auth.userDetailsService(this.userDetailsService);
        }

        RequestMatcher requestMatcher() {
            CsrfRequestMatcher csrfRequestMatcher = new CsrfRequestMatcher();
            csrfRequestMatcher.addExcludeUrl("/", "/home", "/home/index", "/home/card-api/**", "/home/api/**");
            return csrfRequestMatcher;
        }
    }

    /**
     * 後台自然人憑證登入相關設定
     */
    @Configuration
    @Order(-2)
    public static class PinWebSecurityConfigurer extends WebSecurityConfigurerAdapter {

        /**
         * 使用者服務，實現取得使用者登入資訊
         */
        @Resource(name = "userDetailsService")
        private UserDetailsService userDetailsService;

        @Resource(name = "com.tist.security.authentication.PinAuthenticationProvider")
        private AuthenticationProvider authenticationProvider;

        @Resource
        private AuthenticationDetailsSource<HttpServletRequest, PinAuthenticationDetails> authenticationDetailsSource;

        /**
         * 訪問拒絕處理器
         */
        @Resource(name = "customFrontAccessDeniedHandler")
        private AccessDeniedHandler customFrontAccessDeniedHandler;

        /**
         * 認證失敗處理器
         */
        @Resource
        private AuthenticationFailureHandler authenticationFailureHandler;

        /**
         * 認證成功處理器
         */
        @Resource
        private AuthenticationSuccessHandler authenticationSuccessHandler;

        public PinWebSecurityConfigurer() {
            super();
            SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
        }

        @Override
        public void configure(WebSecurity web) {
            /*
             * 靜態資源
             */
            web.ignoring().antMatchers("/js/**", "/css/**", "/images/**");
            web.ignoring().antMatchers("/security/**");
        }

        // @formatter:off
        @Override
        protected void configure(HttpSecurity http) throws Exception {
            http
                    .antMatcher("/pincode-admin/login/**")
                    .authorizeRequests()
                    .anyRequest()
                    .authenticated()
                    .and()
                    .formLogin()
                    .loginPage("/home/pincode-login/pin-login")
                    .permitAll()
                    .loginProcessingUrl("/pincode-admin/login/process")
                    .defaultSuccessUrl("/admin/index")
                    .successHandler(authenticationSuccessHandler)
                    .failureUrl("/home/pincode-login/pin-login")
                    .failureHandler(authenticationFailureHandler)
                    .authenticationDetailsSource(authenticationDetailsSource)
                    .and()
                    .logout()
                    .logoutUrl("/admin/logout")
                    .logoutSuccessUrl("/admin/login")
                    .and()
                    .exceptionHandling()
                    .accessDeniedHandler(customFrontAccessDeniedHandler);

            http.csrf().requireCsrfProtectionMatcher(requestMatcher());
        }
        // @formatter:on

        @Override
        protected void configure(AuthenticationManagerBuilder auth) throws Exception {
            auth.userDetailsService(this.userDetailsService);
            auth.authenticationProvider(authenticationProvider);
        }

        /**
         * CSRF例外網址
         *
         * @return CSRF例外網址
         */
        public RequestMatcher requestMatcher() {
            CsrfRequestMatcher csrfRequestMatcher = new CsrfRequestMatcher();
            csrfRequestMatcher.addExcludeUrl("/");
            csrfRequestMatcher.addExcludeUrl("/admin");
            return csrfRequestMatcher;
        }
    }

    /**
     * 後台健保卡登入相關設定
     */
    @Configuration
    @Order(-3)
    public static class NhiWebSecurityConfigurer extends WebSecurityConfigurerAdapter {

        /**
         * 使用者服務，實現取得使用者登入資訊
         */
        @Resource(name = "userDetailsService")
        private UserDetailsService userDetailsService;

        @Resource(name = "com.tist.security.authentication.NhiAuthenticationProvider")
        private AuthenticationProvider authenticationProvider;

        @Resource
        private AuthenticationDetailsSource<HttpServletRequest, NhiAuthenticationDetails> authenticationDetailsSource;

        /**
         * 訪問拒絕處理器
         */
        @Resource(name = "customFrontAccessDeniedHandler")
        private AccessDeniedHandler customFrontAccessDeniedHandler;

        /**
         * 認證失敗處理器
         */
        @Resource
        private AuthenticationFailureHandler authenticationFailureHandler;

        /**
         * 認證成功處理器
         */
        @Resource
        private AuthenticationSuccessHandler authenticationSuccessHandler;

        public NhiWebSecurityConfigurer() {
            super();
            SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
        }

        @Override
        public void configure(WebSecurity web) {
            /*
             * 靜態資源
             */
            web.ignoring().antMatchers("/js/**", "/css/**", "/images/**");
            web.ignoring().antMatchers("/security/**");
        }

        // @formatter:off
        @Override
        protected void configure(HttpSecurity http) throws Exception {
            http
                    .antMatcher("/nhicode-admin/login/**")
                    .authorizeRequests()
                    .anyRequest()
                    .authenticated()
                    .and()
                    .formLogin()
                    .loginPage("/home/pincode-login/nhi-login")
                    .permitAll()
                    .loginProcessingUrl("/nhicode-admin/login/process")
                    .defaultSuccessUrl("/admin/index")
                    .successHandler(authenticationSuccessHandler)
                    .failureUrl("/home/pincode-login/nhi-login")
                    .failureHandler(authenticationFailureHandler)
                    .authenticationDetailsSource(authenticationDetailsSource)
                    .and()
                    .logout()
                    .logoutUrl("/admin/logout")
                    .logoutSuccessUrl("/admin/login")
                    .and()
                    .exceptionHandling()
                    .accessDeniedHandler(customFrontAccessDeniedHandler);

            http.csrf().requireCsrfProtectionMatcher(requestMatcher());
        }
        // @formatter:on

        @Override
        protected void configure(AuthenticationManagerBuilder auth) throws Exception {
            auth.userDetailsService(this.userDetailsService);
            auth.authenticationProvider(authenticationProvider);
        }

        /**
         * CSRF例外網址
         *
         * @return CSRF例外網址
         */
        public RequestMatcher requestMatcher() {
            CsrfRequestMatcher csrfRequestMatcher = new CsrfRequestMatcher();
            csrfRequestMatcher.addExcludeUrl("/");
            csrfRequestMatcher.addExcludeUrl("/admin");
            return csrfRequestMatcher;
        }
    }
}