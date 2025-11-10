package com.tist.security.authentication;

import com.tist.domain.HCCUser;
import com.tist.domain.User;
import com.tist.security.otp.OtpInvalidException;
import com.tist.security.otp.PinAuthenticationDetails;
import com.tist.service.HCCUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.authentication.dao.AbstractUserDetailsAuthenticationProvider;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component("com.tist.security.authentication.PinAuthenticationProvider")
@Slf4j
public class PinAuthenticationProvider extends AbstractUserDetailsAuthenticationProvider {

    @Resource
    private UserDetailsService userDetailsService;
    @Resource
    private HCCUserService hccUserService;

    // ~ Instance fields
    // ================================================================================================
    private PasswordEncoder passwordEncoder;

    public PinAuthenticationProvider() {
        setPasswordEncoder(new BCryptPasswordEncoder());
    }

    @PostConstruct
    public void init() {
        setUserDetailsService(userDetailsService);
    }

    @Override
    protected void additionalAuthenticationChecks(
            UserDetails userDetails,
            UsernamePasswordAuthenticationToken authentication) throws AuthenticationException {

        log.debug("authentication.getName()=" + authentication.getName());

        PinAuthenticationDetails details = (PinAuthenticationDetails) authentication.getDetails();
        User user;
        Map<String, Object> contain = setPinQueryCondition(details);
        List<HCCUser> hccUsers = hccUserService.findAll(contain);
        if (hccUsers != null && hccUsers.size() > 0) {
            user = hccUsers.get(0).getUser();
        } else {
            throw new OtpInvalidException("自然人憑證驗證失敗!");
        }
    }

    /**
     * 取得UserDetail前，先驗證，如果通過且帳號不存在則建立帳號
     */
    @Override
    protected UserDetails retrieveUser(
            String username,
            UsernamePasswordAuthenticationToken authentication) throws AuthenticationException {

        UserDetails loadedUser;

        // 用自然人憑證資料找到HCCUser
        PinAuthenticationDetails authenticationDetails =
                (PinAuthenticationDetails) authentication.getDetails();

        Map<String, Object> contain = setPinQueryCondition(authenticationDetails);
        List<HCCUser> hccUsers = hccUserService.findAll(contain);
        if (hccUsers != null && hccUsers.size() > 0) {
            username = hccUsers.get(0).getUser().getUserId();
        } else {
            throw new OtpInvalidException("自然人憑證驗證失敗!");
        }

        try {
            loadedUser = getUserDetailsService().loadUserByUsername(username);
        } catch (UsernameNotFoundException notFound) {
            throw notFound;
        } catch (Exception repositoryProblem) {
            throw new InternalAuthenticationServiceException(repositoryProblem.getMessage(), repositoryProblem);
        }

        if (loadedUser == null) {
            throw new InternalAuthenticationServiceException(
                    "UserDetailsService returned null, which is an interface contract violation");
        }
        return loadedUser;
    }

    private PasswordEncoder getPasswordEncoder() {
        return passwordEncoder;
    }

    private void setPasswordEncoder(BCryptPasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    private UserDetailsService getUserDetailsService() {
        return userDetailsService;
    }

    private void setUserDetailsService(UserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    private Map<String, Object> setPinQueryCondition(PinAuthenticationDetails authenticationDetails) {
        Map<String, Object> contain = new HashMap<>();
        contain.put("pinCode", authenticationDetails.getPinCode());
        contain.put("sernum", authenticationDetails.getSernum());
        contain.put("oidCode", authenticationDetails.getOidCode());
        return contain;
    }
}
