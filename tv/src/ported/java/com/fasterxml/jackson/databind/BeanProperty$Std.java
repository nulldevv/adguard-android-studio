package com.fasterxml.jackson.databind;

/** BeanProperty.java */
public class BeanProperty$Std implements com.fasterxml.jackson.databind.BeanProperty, java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.introspect.AnnotatedMember _member;
    protected final com.fasterxml.jackson.databind.PropertyMetadata _metadata;
    protected final com.fasterxml.jackson.databind.PropertyName _name;
    protected final com.fasterxml.jackson.databind.JavaType _type;
    protected final com.fasterxml.jackson.databind.PropertyName _wrapperName;

    public BeanProperty$Std(com.fasterxml.jackson.databind.BeanProperty$Std std, com.fasterxml.jackson.databind.JavaType javaType) {
        this(std._name, javaType, std._wrapperName, std._member, std._metadata);
    }

    public BeanProperty$Std(com.fasterxml.jackson.databind.PropertyName propertyName, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.PropertyName propertyName2, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, com.fasterxml.jackson.databind.PropertyMetadata propertyMetadata) {
        this._name = propertyName;
        this._type = javaType;
        this._wrapperName = propertyName2;
        this._metadata = propertyMetadata;
        this._member = annotatedMember;
    }

    public BeanProperty$Std(com.fasterxml.jackson.databind.PropertyName propertyName, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.PropertyName propertyName2, com.fasterxml.jackson.databind.util.Annotations annotations, com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember, com.fasterxml.jackson.databind.PropertyMetadata propertyMetadata) {
        this(propertyName, javaType, propertyName2, annotatedMember, propertyMetadata);
    }

    public void depositSchemaProperty(com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor jsonObjectFormatVisitor, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Instances of ");
        Class type = this.getClass();
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append(" should not get visited");
        String text2 = stringBuilder.toString();
        UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text2);
        throw unsupportedOperationException;
    }

    public java.util.List findAliases(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig) {
        return java.util.Collections.emptyList();
    }

    public com.fasterxml.jackson.annotation.JsonFormat$Value findFormatOverrides(com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector) {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this._member;
        if (annotatedMember == null) {
            return com.fasterxml.jackson.databind.BeanProperty.EMPTY_FORMAT;
        }
        if (annotationIntrospector == null) {
            return com.fasterxml.jackson.databind.BeanProperty.EMPTY_FORMAT;
        }
        com.fasterxml.jackson.annotation.JsonFormat$Value value = annotationIntrospector.findFormat((com.fasterxml.jackson.databind.introspect.Annotated) annotatedMember);
        if (value == null) {
            return com.fasterxml.jackson.databind.BeanProperty.EMPTY_FORMAT;
        }
        return value;
    }

    public com.fasterxml.jackson.annotation.JsonFormat$Value findPropertyFormat(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, Class type) {
        com.fasterxml.jackson.annotation.JsonFormat$Value value = mapperConfig.getDefaultPropertyFormat(type);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = mapperConfig.getAnnotationIntrospector();
        if (annotationIntrospector == null) {
            return value;
        }
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this._member;
        if (annotatedMember != null) {
            com.fasterxml.jackson.annotation.JsonFormat$Value value2 = annotationIntrospector.findFormat((com.fasterxml.jackson.databind.introspect.Annotated) annotatedMember);
            if (value2 != null) {
                return value.withOverrides(value2);
            }
            return value;
        }
        return value;
    }

    public com.fasterxml.jackson.annotation.JsonInclude$Value findPropertyInclusion(com.fasterxml.jackson.databind.cfg.MapperConfig mapperConfig, Class type) {
        com.fasterxml.jackson.databind.JavaType javaType = this._type;
        Class type2 = javaType.getRawClass();
        com.fasterxml.jackson.annotation.JsonInclude$Value value = mapperConfig.getDefaultInclusion(type, type2);
        com.fasterxml.jackson.databind.AnnotationIntrospector annotationIntrospector = mapperConfig.getAnnotationIntrospector();
        if (annotationIntrospector == null) {
            return value;
        }
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this._member;
        if (annotatedMember != null) {
            com.fasterxml.jackson.annotation.JsonInclude$Value value2 = annotationIntrospector.findPropertyInclusion((com.fasterxml.jackson.databind.introspect.Annotated) annotatedMember);
            if (value2 != null) {
                return value.withOverrides(value2);
            }
            return value;
        }
        return value;
    }

    public java.lang.annotation.Annotation getAnnotation(Class type) {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this._member;
        if (annotatedMember != null) {
            return annotatedMember.getAnnotation(type);
        }
        return null;
    }

    public java.lang.annotation.Annotation getContextAnnotation(Class type) {
        return null;
    }

    public com.fasterxml.jackson.databind.PropertyName getFullName() {
        return this._name;
    }

    public com.fasterxml.jackson.databind.introspect.AnnotatedMember getMember() {
        return this._member;
    }

    public com.fasterxml.jackson.databind.PropertyMetadata getMetadata() {
        return this._metadata;
    }

    public String getName() {
        com.fasterxml.jackson.databind.PropertyName propertyName = this._name;
        return propertyName.getSimpleName();
    }

    public com.fasterxml.jackson.databind.JavaType getType() {
        return this._type;
    }

    public com.fasterxml.jackson.databind.PropertyName getWrapperName() {
        return this._wrapperName;
    }

    public boolean isRequired() {
        com.fasterxml.jackson.databind.PropertyMetadata propertyMetadata = this._metadata;
        return propertyMetadata.isRequired();
    }

    public boolean isVirtual() {
        return false;
    }

    public com.fasterxml.jackson.databind.BeanProperty$Std withType(com.fasterxml.jackson.databind.JavaType javaType) {
        return new com.fasterxml.jackson.databind.BeanProperty$Std(this, javaType);
    }
}
