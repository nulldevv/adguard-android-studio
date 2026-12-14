package com.fasterxml.jackson.databind.introspect;

/** AnnotatedMember.java */
public abstract class AnnotatedMember extends com.fasterxml.jackson.databind.introspect.Annotated implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final transient com.fasterxml.jackson.databind.introspect.AnnotationMap _annotations;
    protected final transient com.fasterxml.jackson.databind.introspect.TypeResolutionContext _typeContext;

    public AnnotatedMember(com.fasterxml.jackson.databind.introspect.AnnotatedMember annotatedMember) {
        super();
        com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeResolutionContext = annotatedMember._typeContext;
        this._typeContext = typeResolutionContext;
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = annotatedMember._annotations;
        this._annotations = annotationMap;
    }

    public AnnotatedMember(com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeResolutionContext, com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap) {
        super();
        this._typeContext = typeResolutionContext;
        this._annotations = annotationMap;
    }

    public Iterable annotations() {
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = this._annotations;
        if (annotationMap != null) {
            return annotationMap.annotations();
        }
        java.util.List list = java.util.Collections.emptyList();
        return list;
    }

    public final void fixAccess(boolean flag) {
        java.lang.reflect.Member member = this.getMember();
        if (member == null) {
            return;
        }
        com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(member, flag);
    }

    public com.fasterxml.jackson.databind.introspect.AnnotationMap getAllAnnotations() {
        return this._annotations;
    }

    public final java.lang.annotation.Annotation getAnnotation(Class type) {
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = this._annotations;
        if (annotationMap != null) {
            return annotationMap.get(type);
        }
        return null;
    }

    public abstract Class getDeclaringClass();

    public String getFullName() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.getDeclaringClass();
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append("#");
        String text2 = this.getName();
        stringBuilder.append(text2);
        return stringBuilder.toString();
    }

    public abstract java.lang.reflect.Member getMember();

    public com.fasterxml.jackson.databind.introspect.TypeResolutionContext getTypeContext() {
        return this._typeContext;
    }

    public abstract Object getValue(Object object);

    public final boolean hasAnnotation(Class type) {
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = this._annotations;
        if (annotationMap != null) {
            return annotationMap.has(type);
        }
        return false;
    }

    public boolean hasOneOf(Class[] array) {
        com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap = this._annotations;
        if (annotationMap != null) {
            return annotationMap.hasOneOf(array);
        }
        return false;
    }

    public abstract void setValue(Object object, Object object2);

    public abstract com.fasterxml.jackson.databind.introspect.Annotated withAnnotations(com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap);
}
