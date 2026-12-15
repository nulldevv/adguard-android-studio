package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.annotation.JsonInclude$Include;
import com.fasterxml.jackson.annotation.JsonInclude$Value;
import com.fasterxml.jackson.databind.AnnotationIntrospector;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyMetadata;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.util.Collections;
import java.util.Iterator;

public class SimpleBeanPropertyDefinition extends BeanPropertyDefinition {
    protected final AnnotationIntrospector _annotationIntrospector;
    protected final PropertyName _fullName;
    protected final JsonInclude$Value _inclusion;
    protected final AnnotatedMember _member;
    protected final PropertyMetadata _metadata;

    public SimpleBeanPropertyDefinition(AnnotationIntrospector annotationIntrospector, AnnotatedMember annotatedMember, PropertyName propertyName, PropertyMetadata propertyMetadata, JsonInclude$Value value) {
        this._annotationIntrospector = annotationIntrospector;
        this._member = annotatedMember;
        this._fullName = propertyName;
        PropertyMetadata propertyMetadata2 = propertyMetadata;
        if (propertyMetadata == null) {
            propertyMetadata2 = PropertyMetadata.STD_OPTIONAL;
        }

        this._metadata = propertyMetadata2;
        this._inclusion = value;
    }

    public static SimpleBeanPropertyDefinition construct(MapperConfig mapperConfig, AnnotatedMember annotatedMember) {
        return new SimpleBeanPropertyDefinition(
            mapperConfig.getAnnotationIntrospector(), annotatedMember, PropertyName.construct(annotatedMember.getName()), null, BeanPropertyDefinition.EMPTY_INCLUDE
        );
    }

    public static SimpleBeanPropertyDefinition construct(MapperConfig mapperConfig, AnnotatedMember annotatedMember, PropertyName propertyName) {
        return construct(mapperConfig, annotatedMember, propertyName, null, BeanPropertyDefinition.EMPTY_INCLUDE);
    }

    public static SimpleBeanPropertyDefinition construct(MapperConfig mapperConfig, AnnotatedMember annotatedMember, PropertyName propertyName, PropertyMetadata propertyMetadata, JsonInclude$Include include) {
        JsonInclude$Value value;
        if (include != null && include != JsonInclude$Include.USE_DEFAULTS) {
            value = JsonInclude$Value.construct(include, null);
        } else {
            value = BeanPropertyDefinition.EMPTY_INCLUDE;
        }

        return new SimpleBeanPropertyDefinition(mapperConfig.getAnnotationIntrospector(), annotatedMember, propertyName, propertyMetadata, value);
    }

    public static SimpleBeanPropertyDefinition construct(MapperConfig mapperConfig, AnnotatedMember annotatedMember, PropertyName propertyName, PropertyMetadata propertyMetadata, JsonInclude$Value value) {
        return new SimpleBeanPropertyDefinition(mapperConfig.getAnnotationIntrospector(), annotatedMember, propertyName, propertyMetadata, value);
    }

    public JsonInclude$Value findInclusion() {
        return this._inclusion;
    }

    public AnnotatedParameter getConstructorParameter() {
        AnnotatedMember annotatedMember = this._member;
        AnnotatedParameter annotatedParameter;
        if (annotatedMember instanceof AnnotatedParameter) {
            annotatedParameter = (AnnotatedParameter)annotatedMember;
        } else {
            annotatedParameter = null;
        }

        return annotatedParameter;
    }

    public Iterator getConstructorParameters() {
        AnnotatedParameter constructorParameter = this.getConstructorParameter();
        return constructorParameter == null ? ClassUtil.emptyIterator() : Collections.singleton(constructorParameter).iterator();
    }

    public AnnotatedField getField() {
        AnnotatedMember annotatedMember = this._member;
        AnnotatedField annotatedField;
        if (annotatedMember instanceof AnnotatedField) {
            annotatedField = (AnnotatedField)annotatedMember;
        } else {
            annotatedField = null;
        }

        return annotatedField;
    }

    public PropertyName getFullName() {
        return this._fullName;
    }

    public AnnotatedMethod getGetter() {
        AnnotatedMember annotatedMember = this._member;
        return annotatedMember instanceof AnnotatedMethod && ((AnnotatedMethod)annotatedMember).getParameterCount() == 0 ? (AnnotatedMethod)this._member : null;
    }

    public String getInternalName() {
        return this.getName();
    }

    public PropertyMetadata getMetadata() {
        return this._metadata;
    }

    public String getName() {
        return this._fullName.getSimpleName();
    }

    public AnnotatedMember getPrimaryMember() {
        return this._member;
    }

    public JavaType getPrimaryType() {
        AnnotatedMember annotatedMember = this._member;
        return annotatedMember == null ? TypeFactory.unknownType() : annotatedMember.getType();
    }

    public Class getRawPrimaryType() {
        AnnotatedMember annotatedMember = this._member;
        return annotatedMember == null ? Object.class : annotatedMember.getRawType();
    }

    public AnnotatedMethod getSetter() {
        AnnotatedMember annotatedMember = this._member;
        return annotatedMember instanceof AnnotatedMethod && ((AnnotatedMethod)annotatedMember).getParameterCount() == 1 ? (AnnotatedMethod)this._member : null;
    }

    public PropertyName getWrapperName() {
        AnnotationIntrospector annotationIntrospector = this._annotationIntrospector;
        if (annotationIntrospector != null) {
            AnnotatedMember annotatedMember = this._member;
            if (annotatedMember != null) {
                return annotationIntrospector.findWrapperName(annotatedMember);
            }
        }

        return null;
    }

    public boolean hasConstructorParameter() {
        return this._member instanceof AnnotatedParameter;
    }

    public boolean hasField() {
        return this._member instanceof AnnotatedField;
    }

    public boolean hasGetter() {
        boolean flag = this.getGetter() != null;

        return flag;
    }

    public boolean hasName(PropertyName propertyName) {
        return this._fullName.equals(propertyName);
    }

    public boolean hasSetter() {
        boolean flag = this.getSetter() != null;

        return flag;
    }

    public boolean isExplicitlyIncluded() {
        return false;
    }

    public boolean isExplicitlyNamed() {
        return false;
    }

    public BeanPropertyDefinition withInclusion(JsonInclude$Value value) {
        return this._inclusion == value
            ? this
            : new SimpleBeanPropertyDefinition(this._annotationIntrospector, this._member, this._fullName, this._metadata, value);
    }

    public BeanPropertyDefinition withMetadata(PropertyMetadata propertyMetadata) {
        return propertyMetadata.equals(this._metadata)
            ? this
            : new SimpleBeanPropertyDefinition(this._annotationIntrospector, this._member, this._fullName, propertyMetadata, this._inclusion);
    }

    public BeanPropertyDefinition withName(PropertyName propertyName) {
        return this._fullName.equals(propertyName)
            ? this
            : new SimpleBeanPropertyDefinition(this._annotationIntrospector, this._member, propertyName, this._metadata, this._inclusion);
    }

    public BeanPropertyDefinition withSimpleName(String text) {
        return this._fullName.hasSimpleName(text) && !this._fullName.hasNamespace()
            ? this
            : new SimpleBeanPropertyDefinition(this._annotationIntrospector, this._member, new PropertyName(text), this._metadata, this._inclusion);
    }
}
