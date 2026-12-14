package com.fasterxml.jackson.databind;

/** BeanDescription.java */
public abstract class BeanDescription {
    protected final com.fasterxml.jackson.databind.JavaType _type;

    public BeanDescription(com.fasterxml.jackson.databind.JavaType javaType) {
        this._type = javaType;
    }

    public abstract com.fasterxml.jackson.databind.type.TypeBindings bindingsForBeanType();

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedMember findAnyGetter();

    public com.fasterxml.jackson.databind.introspect.AnnotatedMethod findAnySetter() {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this.findAnySetterAccessor();
        boolean flag = annotatedMember instanceof com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
        if (!flag) {
            return null;
        }
        return (com.fasterxml.jackson.databind.introspect.AnnotatedMethod) annotatedMember;
    }

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedMember findAnySetterAccessor();

    public com.fasterxml.jackson.databind.introspect.AnnotatedMember findAnySetterField() {
        com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember = this.findAnySetterAccessor();
        boolean flag = annotatedMember instanceof com.fasterxml.jackson.databind.introspect.AnnotatedField;
        if (!flag) {
            return null;
        }
        return annotatedMember;
    }

    public abstract java.util.Map findBackReferenceProperties();

    public abstract java.util.List findBackReferences();

    public String findClassDescription() {
        return null;
    }

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedConstructor findDefaultConstructor();

    public abstract Class[] findDefaultViews();

    public abstract com.fasterxml.jackson.databind.util.Converter findDeserializationConverter();

    public abstract com.fasterxml.jackson.annotation.JsonFormat$Value findExpectedFormat(com.fasterxml.jackson.annotation.JsonFormat$Value value);

    public abstract java.lang.reflect.Method findFactoryMethod(Class[] array);

    public abstract java.util.Map findInjectables();

    public com.fasterxml.jackson.databind.introspect.AnnotatedMember findJsonKeyAccessor() {
        return null;
    }

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedMember findJsonValueAccessor();

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedMethod findJsonValueMethod();

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedMethod findMethod(String text, Class[] array);

    public abstract Class findPOJOBuilder();

    public abstract com.fasterxml.jackson.databind.annotation.JsonPOJOBuilder$Value findPOJOBuilderConfig();

    public abstract java.util.List findProperties();

    public abstract com.fasterxml.jackson.annotation.JsonInclude$Value findPropertyInclusion(com.fasterxml.jackson.annotation.JsonInclude$Value value);

    public abstract com.fasterxml.jackson.databind.util.Converter findSerializationConverter();

    public abstract java.lang.reflect.Constructor findSingleArgConstructor(Class[] array);

    public Class getBeanClass() {
        com.fasterxml.jackson.databind.JavaType javaType = this._type;
        return javaType.getRawClass();
    }

    public abstract com.fasterxml.jackson.databind.util.Annotations getClassAnnotations();

    public abstract com.fasterxml.jackson.databind.introspect.AnnotatedClass getClassInfo();

    public abstract java.util.List getConstructors();

    public abstract java.util.List getFactoryMethods();

    public abstract java.util.Set getIgnoredPropertyNames();

    public abstract com.fasterxml.jackson.databind.introspect.ObjectIdInfo getObjectIdInfo();

    public com.fasterxml.jackson.databind.JavaType getType() {
        return this._type;
    }

    public abstract boolean hasKnownClassAnnotations();

    public abstract Object instantiateBean(boolean flag);

    public boolean isNonStaticInnerClass() {
        com.fasterxml.jackson.databind.introspect.AnnotatedClass annotatedClass = this.getClassInfo();
        return annotatedClass.isNonStaticInnerClass();
    }

    public abstract com.fasterxml.jackson.databind.JavaType resolveType(java.lang.reflect.Type type);
}
