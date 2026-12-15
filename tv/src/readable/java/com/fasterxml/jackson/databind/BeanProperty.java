package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.JsonFormat$Value;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor;
import com.fasterxml.jackson.databind.util.Named;
import java.lang.annotation.Annotation;
import java.util.List;

public interface BeanProperty extends Named {
    JsonFormat$Value EMPTY_FORMAT = new JsonFormat$Value();
    com.fasterxml.jackson.annotation.JsonInclude$Value EMPTY_INCLUDE = com.fasterxml.jackson.annotation.JsonInclude$Value.empty();

    void depositSchemaProperty(JsonObjectFormatVisitor jsonObjectFormatVisitor, SerializerProvider serializerProvider);

    List findAliases(MapperConfig mapperConfig);

    JsonFormat$Value findFormatOverrides(AnnotationIntrospector annotationIntrospector);

    JsonFormat$Value findPropertyFormat(MapperConfig mapperConfig, Class type);

    com.fasterxml.jackson.annotation.JsonInclude$Value findPropertyInclusion(MapperConfig mapperConfig, Class type);

    Annotation getAnnotation(Class type);

    Annotation getContextAnnotation(Class type);

    PropertyName getFullName();

    AnnotatedMember getMember();

    PropertyMetadata getMetadata();

    String getName();

    JavaType getType();

    PropertyName getWrapperName();

    boolean isRequired();

    boolean isVirtual();
}
