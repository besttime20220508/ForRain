package com.tist.service.impl;

import com.google.gson.Gson;
import com.tist.bean.MessageBean;
import com.tist.bean.PinBean;
import com.tist.domain.HCCUser;
import com.tist.repository.HCCUserRepository;
import com.tist.service.HCCUserService;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Transactional
@Service("com.tist.service.impl.HCCuserServiceImpl")
@Slf4j
public class HCCUserServiceImpl extends AbstractEntityServiceImpl<HCCUser, HCCUserRepository> implements HCCUserService {

    @Resource
    private PasswordEncoder passwordEncoder;

    /**
     * 不複製的屬性
     */
    private static final String[] EXCLUDE_PROPERTIES = new String[]{
            "id",
            "createUserId",
            "createTime"
    };

    @Override
    public HCCUser fetchAndUpdateBy(HCCUser source) {
        if (Objects.isNull(source)) {
            return null;
        }

        if (StringUtils.isBlank(source.getId())) {
            source.setId(null);
            return source;
        }
        return prepareMergedEntity(source, EXCLUDE_PROPERTIES);
    }

    @Override
    public MessageBean bindCard(String bindingData) {
        //將拿到的自然人憑證資料存到該帳號
        Gson gson = new Gson();
        PinBean bean = gson.fromJson(bindingData, PinBean.class);
        HCCUser hccUser = findOne("user.userId", bean.getUserId());
        if (hccUser != null) {
            if (StringUtils.isNotBlank(hccUser.getPinCode())) {
                return new MessageBean(false, "該帳號已經綁定，請返回登入頁輸入PINCODE登入");
            }
            HCCUser repeatUser = findOne("sernum", bean.getSerNum());
            if (Objects.nonNull(repeatUser)) {
                return new MessageBean(false, "該自然人憑證已經被綁定，請換卡");
            }
            if (passwordEncoder.matches(bean.getPassword(), hccUser.getUser().getPassword())
                    && StringUtils.isNotBlank(bean.getOidCode()) && StringUtils.isNotBlank(bean.getSerNum())
                    && StringUtils.isNotBlank(bean.getPinCode())) {
                hccUser.setOidCode(bean.getOidCode());
                hccUser.setSernum(bean.getSerNum());
                hccUser.setPinCode(bean.getPinCode());
                hccUser.setDisablePin(false);
                update(hccUser);
                return new MessageBean(true, "綁定成功，請返回登入頁直接登入");
            } else {
                return new MessageBean(false, "帳號密碼輸入錯誤或卡片讀取失敗");
            }
        }
        return new MessageBean(false, "綁定失敗，僅公務帳號才可綁定自然人憑證");
    }

    @Override
    public MessageBean unBindCard(HCCUser hccUser) {
        if (Objects.nonNull(hccUser)) {
            hccUser.setSernum(null);
            hccUser.setOidCode(null);
            hccUser.setPinCode(null);
            hccUser.setDisablePin(true);
            update(hccUser);
            return new MessageBean(Boolean.TRUE, "解綁成功");
        } else {
            return new MessageBean(Boolean.FALSE, "解綁失敗");
        }
    }

    @Override
    public Map<String, Object> pinDataToQueryCondition(String queryString) {
        Gson gson = new Gson();
        PinBean bean = gson.fromJson(queryString, PinBean.class);
        Map<String, Object> result = new HashMap<>();
        result.put("oidCode", bean.getOidCode());
        result.put("sernum", bean.getSerNum());
        result.put("pinCode", bean.getPinCode());
        return result;
    }

    @Override
    public MessageBean nhiCard(String bindingData) {
        //將拿到的健保卡資料存到該帳號
        Gson gson = new Gson();
        PinBean bean = gson.fromJson(bindingData, PinBean.class);
        HCCUser hccUser = findOne("user.userId", bean.getUserId());
        if (hccUser != null) {
            if (StringUtils.isNotBlank(hccUser.getNhiCode())) {
                return new MessageBean(false, "該帳號已經綁定，請返回登入頁輸入PINCODE登入");
            }
            HCCUser repeatUser = findOne("nhiId", bean.getNhiId());
            if (Objects.nonNull(repeatUser)) {
                return new MessageBean(false, "該健保卡已經被綁定，請換卡");
            }
            if (passwordEncoder.matches(bean.getPassword(), hccUser.getUser().getPassword())
                    && StringUtils.isNotBlank(bean.getNhiId()) && StringUtils.isNotBlank(bean.getIdNum())
                    && StringUtils.isNotBlank(bean.getNhiCode())) {
                hccUser.setNhiCode(bean.getNhiCode());
                hccUser.setIdNum(bean.getIdNum());
                hccUser.setNhiId(bean.getNhiId());
                hccUser.setDisableNhi(false);
                update(hccUser);
                return new MessageBean(true, "綁定成功，請返回登入頁直接登入");
            } else {
                return new MessageBean(false, "帳號密碼輸入錯誤或卡片讀取失敗");
            }
        }
        return new MessageBean(false, "綁定失敗，僅公務帳號才可綁定健保卡");
    }

    @Override
    public Map<String, Object> nhiDataToQueryCondition(String queryString) {
        Gson gson = new Gson();
        PinBean bean = gson.fromJson(queryString, PinBean.class);
        Map<String, Object> result = new HashMap<>();
        result.put("nhiCode", bean.getNhiCode());
        result.put("nhiId", bean.getNhiId());
        result.put("idNum", bean.getIdNum());
        return result;
    }

    @Override
    public MessageBean unNhiCard(HCCUser hccUser) {
        if (Objects.nonNull(hccUser)) {
            hccUser.setNhiCode(null);
            hccUser.setNhiId(null);
            hccUser.setIdNum(null);
            hccUser.setDisableNhi(true);
            update(hccUser);
            return new MessageBean(Boolean.TRUE, "解綁成功");
        } else {
            return new MessageBean(Boolean.FALSE, "解綁失敗");
        }
    }
}
