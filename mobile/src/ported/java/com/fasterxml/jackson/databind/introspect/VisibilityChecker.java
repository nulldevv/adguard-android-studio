package com.fasterxml.jackson.databind.introspect;

/** VisibilityChecker.java */
public interface VisibilityChecker {
    boolean isCreatorVisible(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember);

    boolean isCreatorVisible(java.lang.reflect.Member member);

    boolean isFieldVisible(com.fasterxml.jackson.databind.introspect.AnnotatedField annotatedField);

    boolean isFieldVisible(java.lang.reflect.Field field);

    boolean isGetterVisible(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod);

    boolean isGetterVisible(java.lang.reflect.Method method);

    boolean isIsGetterVisible(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod);

    boolean isIsGetterVisible(java.lang.reflect.Method method);

    boolean isSetterVisible(com.fasterxml.jackson.databind.introspect.AnnotatedMethod annotatedMethod);

    boolean isSetterVisible(java.lang.reflect.Method method);

    com.fasterxml.jackson.databind.introspect.VisibilityChecker with(com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility visibility);

    com.fasterxml.jackson.databind.introspect.VisibilityChecker with(com.fasterxml.jackson.annotation.JsonAutoDetect jsonAutoDetect);

    com.fasterxml.jackson.databind.introspect.VisibilityChecker withCreatorVisibility(com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility visibility);

    com.fasterxml.jackson.databind.introspect.VisibilityChecker withFieldVisibility(com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility visibility);

    com.fasterxml.jackson.databind.introspect.VisibilityChecker withGetterVisibility(com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility visibility);

    com.fasterxml.jackson.databind.introspect.VisibilityChecker withIsGetterVisibility(com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility visibility);

    com.fasterxml.jackson.databind.introspect.VisibilityChecker withOverrides(com.fasterxml.jackson.annotation.JsonAutoDetect$Value value);

    com.fasterxml.jackson.databind.introspect.VisibilityChecker withSetterVisibility(com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility visibility);

    com.fasterxml.jackson.databind.introspect.VisibilityChecker withVisibility(com.fasterxml.jackson.annotation.PropertyAccessor propertyAccessor, com.fasterxml.jackson.annotation.JsonAutoDetect$Visibility visibility);
}
