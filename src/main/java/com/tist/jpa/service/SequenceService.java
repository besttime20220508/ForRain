package com.tist.jpa.service;

import org.springframework.stereotype.Service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import java.math.BigInteger;

/**
 * 使用資料庫序列功能來設置
 * <h1>重要：記得先至DB建立序列</h1>
 * <p>範例，tableName + "_serial_num_" </p>
 * <p>
 * 建立序列SQL：
 * CREATE SEQUENCE [tableName]_serial_num_
 * START WITH 1   -- 設定序列從1開始
 * INCREMENT BY 1 -- 設定序列每次增加1
 * MINVALUE 0;    -- 最小值為0
 * </p>
 */
@Service("com.tist.jpa.service.SequenceService")
public class SequenceService {

    @PersistenceContext
    private EntityManager entityManager;

    public Integer getNextSequence(String tableName) {
        Query query = entityManager.createNativeQuery("SELECT NEXT VALUE FOR " + tableName + "_serial_num_");
        return ((BigInteger) query.getSingleResult()).intValue();
    }
}
