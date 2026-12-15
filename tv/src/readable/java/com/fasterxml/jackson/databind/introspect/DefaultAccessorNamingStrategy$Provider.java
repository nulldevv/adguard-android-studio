package com.fasterxml.jackson.databind.introspect;

import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.BeanDescription;
import com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider;
import com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$BaseNameValidator;
import com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$FirstCharBasedValidator;
import com.fasterxml.jackson.databind.introspect.DefaultAccessorNamingStrategy$RecordNaming;
import java.io.Serializable;

/** DefaultAccessorNamingStrategy.java */
public class DefaultAccessorNamingStrategy$Provider extends AccessorNamingStrategy$Provider implements Serializable {
    private static final long serialVersionUID = 1L;
    protected final DefaultAccessorNamingStrategy$BaseNameValidator _baseNameValidator;
    protected final String _getterPrefix;
    protected final String _isGetterPrefix;
    protected final String _setterPrefix;
    protected final String _withPrefix;

    public DefaultAccessorNamingStrategy$Provider() {
        this("set", "with", "get", "is", null);
    }

    public DefaultAccessorNamingStrategy$Provider(DefaultAccessorNamingStrategy$Provider provider, DefaultAccessorNamingStrategy$BaseNameValidator baseNameValidator) {
        this(provider._setterPrefix, provider._withPrefix, provider._getterPrefix, provider._isGetterPrefix, baseNameValidator);
    }

    public DefaultAccessorNamingStrategy$Provider(DefaultAccessorNamingStrategy$Provider provider, String text, String text2, String text3, String text4) {
        this(text, text2, text3, text4, provider._baseNameValidator);
    }

    public DefaultAccessorNamingStrategy$Provider(String text, String text2, String text3, String text4, DefaultAccessorNamingStrategy$BaseNameValidator baseNameValidator) {
        this._setterPrefix = text;
        this._withPrefix = text2;
        this._getterPrefix = text3;
        this._isGetterPrefix = text4;
        this._baseNameValidator = baseNameValidator;
    }

    public AccessorNamingStrategy forBuilder(MapperConfig mapperConfig, AnnotatedClass annotatedClass, BeanDescription beanDescription) {
        boolean flag = mapperConfig.isAnnotationProcessingEnabled();
        Object value = null;
        AnnotationIntrospector annotationIntrospector;
        if (flag) {
            annotationIntrospector = mapperConfig.getAnnotationIntrospector();
        } else {
            annotationIntrospector = null;
        }

        JsonPOJOBuilder$Value value2;
        if (annotationIntrospector == null) {
            value2 = (JsonPOJOBuilder$Value)value;
        } else {
            value2 = annotationIntrospector.findPOJOBuilderConfig(annotatedClass);
        }

        String text;
        if (value2 == null) {
            text = this._withPrefix;
        } else {
            text = value2.withPrefix;
        }

        return new DefaultAccessorNamingStrategy(mapperConfig, annotatedClass, text, this._getterPrefix, this._isGetterPrefix, this._baseNameValidator);
    }

    public AccessorNamingStrategy forPOJO(MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
        return new DefaultAccessorNamingStrategy(mapperConfig, annotatedClass, this._setterPrefix, this._getterPrefix, this._isGetterPrefix, this._baseNameValidator);
    }

    public AccessorNamingStrategy forRecord(MapperConfig mapperConfig, AnnotatedClass annotatedClass) {
        return new DefaultAccessorNamingStrategy$RecordNaming(mapperConfig, annotatedClass);
    }

    public DefaultAccessorNamingStrategy$Provider withBaseNameValidator(DefaultAccessorNamingStrategy$BaseNameValidator baseNameValidator) {
        return new DefaultAccessorNamingStrategy$Provider(this, baseNameValidator);
    }

    public DefaultAccessorNamingStrategy$Provider withBuilderPrefix(String text) {
        return new DefaultAccessorNamingStrategy$Provider(this, this._setterPrefix, text, this._getterPrefix, this._isGetterPrefix);
    }

    public DefaultAccessorNamingStrategy$Provider withFirstCharAcceptance(boolean flag, boolean flag2) {
        return this.withBaseNameValidator(DefaultAccessorNamingStrategy$FirstCharBasedValidator.forFirstNameRule(flag, flag2));
    }

    public DefaultAccessorNamingStrategy$Provider withGetterPrefix(String text) {
        return new DefaultAccessorNamingStrategy$Provider(this, this._setterPrefix, this._withPrefix, text, this._isGetterPrefix);
    }

    public DefaultAccessorNamingStrategy$Provider withIsGetterPrefix(String text) {
        return new DefaultAccessorNamingStrategy$Provider(this, this._setterPrefix, this._withPrefix, this._getterPrefix, text);
    }

    public DefaultAccessorNamingStrategy$Provider withSetterPrefix(String text) {
        return new DefaultAccessorNamingStrategy$Provider(this, text, this._withPrefix, this._getterPrefix, this._isGetterPrefix);
    }
}
