package com.tist.service.impl;

import com.tist.domain.AbstractEntity;
import com.tist.repository.BaseRepository;
import com.tist.service.AbstractEntityService;

import javax.persistence.Table;
import java.lang.reflect.ParameterizedType;

public abstract class AbstractEntityServiceImpl<T extends AbstractEntity, R extends BaseRepository<T, String>>
        extends SimpleAbstractEntityServiceImpl<T, R> implements AbstractEntityService<T, R> {

    private final Class<T> entityClass;

    public AbstractEntityServiceImpl() {
        // 透過反射獲取泛型類型 T
        this.entityClass = (Class<T>) ((ParameterizedType) getClass()
                .getGenericSuperclass()).getActualTypeArguments()[0];
    }

    protected String getRawTableName() {
        if (entityClass.isAnnotationPresent(Table.class)) {
            Table tableAnnotation = entityClass.getAnnotation(Table.class);
            return tableAnnotation.name(); // 獲取表名
        }
        return null;
    }
}
