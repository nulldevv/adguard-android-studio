package com.fasterxml.jackson.databind.introspect;

/** VirtualAnnotatedMember.java */
public class VirtualAnnotatedMember extends com.fasterxml.jackson.databind.introspect.AnnotatedMember implements java.io.Serializable {
    private static final long serialVersionUID = 1L;
    protected final Class _declaringClass;
    protected final String _name;
    protected final com.fasterxml.jackson.databind.JavaType _type;

    public VirtualAnnotatedMember(com.fasterxml.jackson.databind.introspect.TypeResolutionContext typeResolutionContext, Class type, String text, com.fasterxml.jackson.databind.JavaType javaType) {
        super(typeResolutionContext, (com.fasterxml.jackson.databind.introspect.AnnotationMap) null);
        this._declaringClass = type;
        this._type = javaType;
        this._name = text;
    }

    public boolean equals(Object object) {
        if (object != this) {
            Class type = this.getClass();
            boolean flag = com.fasterxml.jackson.databind.util.ClassUtil.hasClass(object, type);
            if (flag) {
                com.fasterxml.jackson.databind.introspect.VirtualAnnotatedMember virtualAnnotatedMember = (com.fasterxml.jackson.databind.introspect.VirtualAnnotatedMember) object;
                Class type2 = virtualAnnotatedMember._declaringClass;
                Class type3 = this._declaringClass;
                if (type2 != type3) {
                    return false;
                }
                String text = virtualAnnotatedMember._name;
                String text2 = this._name;
                boolean flag2 = text.equals((Object) text2);
                if (!flag2) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public java.lang.reflect.AnnotatedElement getAnnotated() {
        java.lang.reflect.Field field = this.getAnnotatedTyped();
        return field;
    }

    public java.lang.reflect.Field getAnnotatedTyped() {
        return null;
    }

    public int getAnnotationCount() {
        return 0;
    }

    public Class getDeclaringClass() {
        return this._declaringClass;
    }

    public java.lang.reflect.Member getMember() {
        return null;
    }

    public int getModifiers() {
        return 0;
    }

    public String getName() {
        return this._name;
    }

    public Class getRawType() {
        com.fasterxml.jackson.databind.JavaType javaType = this._type;
        return javaType.getRawClass();
    }

    public com.fasterxml.jackson.databind.JavaType getType() {
        return this._type;
    }

    public Object getValue(Object object) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot get virtual property \'");
        String text = this._name;
        stringBuilder.append(text);
        stringBuilder.append("\'");
        String text2 = stringBuilder.toString();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
        throw illegalArgumentException;
    }

    public int hashCode() {
        String text = this._name;
        return text.hashCode();
    }

    public void setValue(Object object, Object object2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Cannot set virtual property \'");
        String text = this._name;
        stringBuilder.append(text);
        stringBuilder.append("\'");
        String text2 = stringBuilder.toString();
        IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text2);
        throw illegalArgumentException;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[virtual ");
        String text = this.getFullName();
        stringBuilder.append(text);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public com.fasterxml.jackson.databind.introspect.Annotated withAnnotations(com.fasterxml.jackson.databind.introspect.AnnotationMap annotationMap) {
        return this;
    }
}
