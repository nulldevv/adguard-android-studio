package com.fasterxml.jackson.databind;

/** JavaType.java */
public abstract class JavaType extends com.fasterxml.jackson.core.type.ResolvedType implements java.io.Serializable, java.lang.reflect.Type {
    private static final long serialVersionUID = 1L;
    protected final boolean _asStatic;
    protected final Class _class;
    protected final int _hash;
    protected final Object _typeHandler;
    protected final Object _valueHandler;

    public JavaType(com.fasterxml.jackson.databind.JavaType javaType) {
        super();
        Class type = javaType._class;
        this._class = type;
        int value = javaType._hash;
        this._hash = value;
        Object object = javaType._valueHandler;
        this._valueHandler = object;
        Object object2 = javaType._typeHandler;
        this._typeHandler = object2;
        boolean flag = javaType._asStatic;
        this._asStatic = flag;
    }

    public JavaType(Class type, int value, Object object, Object object2, boolean flag) {
        super();
        this._class = type;
        String text = type.getName();
        int value2 = text.hashCode();
        int value3 = (value2 + value);
        this._hash = value3;
        this._valueHandler = object;
        this._typeHandler = object2;
        this._asStatic = flag;
    }

    public abstract com.fasterxml.jackson.databind.JavaType _narrow(Class type);

    public com.fasterxml.jackson.core.type.ResolvedType containedType(int value) {
        com.fasterxml.jackson.databind.JavaType javaType = this.containedTypeTyped(value);
        return javaType;
    }

    public abstract com.fasterxml.jackson.databind.JavaType containedTypeTyped(int value);

    public abstract int containedTypeCount();

    public abstract String containedTypeName(int value);

    public com.fasterxml.jackson.databind.JavaType containedTypeOrUnknown(int value) {
        com.fasterxml.jackson.databind.JavaType javaType = this.containedTypeTyped(value);
        if (javaType != null) {
            return javaType;
        }
        return com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
    }

    public abstract boolean equals(Object object);

    public abstract com.fasterxml.jackson.databind.JavaType findSuperType(Class type);

    public abstract com.fasterxml.jackson.databind.JavaType[] findTypeParameters(Class type);

    public com.fasterxml.jackson.databind.JavaType forcedNarrowBy(Class type) {
        Class type2 = this._class;
        if (type != type2) {
            return this._narrow(type);
        }
        return this;
    }

    public abstract com.fasterxml.jackson.databind.type.TypeBindings getBindings();

    public com.fasterxml.jackson.core.type.ResolvedType getContentType() {
        com.fasterxml.jackson.databind.JavaType javaType = this.getContentTypeTyped();
        return javaType;
    }

    public com.fasterxml.jackson.databind.JavaType getContentTypeTyped() {
        return null;
    }

    public Object getContentTypeHandler() {
        return null;
    }

    public Object getContentValueHandler() {
        return null;
    }

    public String getErasedSignature() {
        StringBuilder stringBuilder = new StringBuilder(40);
        this.getErasedSignature(stringBuilder);
        return stringBuilder.toString();
    }

    public abstract StringBuilder getErasedSignature(StringBuilder stringBuilder);

    public String getGenericSignature() {
        StringBuilder stringBuilder = new StringBuilder(40);
        this.getGenericSignature(stringBuilder);
        return stringBuilder.toString();
    }

    public abstract StringBuilder getGenericSignature(StringBuilder stringBuilder);

    public abstract java.util.List getInterfaces();

    public com.fasterxml.jackson.core.type.ResolvedType getKeyType() {
        com.fasterxml.jackson.databind.JavaType javaType = this.getKeyTypeTyped();
        return javaType;
    }

    public com.fasterxml.jackson.databind.JavaType getKeyTypeTyped() {
        return null;
    }

    public Class getParameterSource() {
        return null;
    }

    public final Class getRawClass() {
        return this._class;
    }

    public com.fasterxml.jackson.core.type.ResolvedType getReferencedType() {
        com.fasterxml.jackson.databind.JavaType javaType = this.getReferencedTypeTyped();
        return javaType;
    }

    public com.fasterxml.jackson.databind.JavaType getReferencedTypeTyped() {
        return null;
    }

    public abstract com.fasterxml.jackson.databind.JavaType getSuperClass();

    public Object getTypeHandler() {
        return this._typeHandler;
    }

    public Object getValueHandler() {
        return this._valueHandler;
    }

    public boolean hasContentType() {
        return true;
    }

    public boolean hasGenericTypes() {
        int value = this.containedTypeCount();
        if (value <= 0) {
            return false;
        }
        return true;
    }

    public boolean hasHandlers() {
        Object object = this._typeHandler;
        if (object != null) {
            return true;
        }
        Object object2 = this._valueHandler;
        if (object2 == null) {
            return false;
        }
        return true;
    }

    public final boolean hasRawClass(Class type) {
        Class type2 = this._class;
        if (type2 != type) {
            return false;
        }
        return true;
    }

    public boolean hasValueHandler() {
        Object object = this._valueHandler;
        if (object == null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this._hash;
    }

    public boolean isAbstract() {
        Class type = this._class;
        int value = type.getModifiers();
        return java.lang.reflect.Modifier.isAbstract(value);
    }

    public boolean isArrayType() {
        return false;
    }

    public boolean isCollectionLikeType() {
        return false;
    }

    public boolean isConcrete() {
        Class type = this._class;
        int value = type.getModifiers();
        int value2 = (value & 1536);
        if (value2 != 0) {
            Class type2 = this._class;
            return type2.isPrimitive();
        }
        return true;
    }

    public abstract boolean isContainerType();

    public final boolean isEnumImplType() {
        Class type = this._class;
        boolean flag = com.fasterxml.jackson.databind.util.ClassUtil.isEnumType(type);
        if (!flag) {
            return false;
        }
        Class type2 = this._class;
        Class type3 = Enum.class;
        if (type2 == type3) {
            return false;
        }
        return true;
    }

    public final boolean isEnumType() {
        Class type = this._class;
        return com.fasterxml.jackson.databind.util.ClassUtil.isEnumType(type);
    }

    public final boolean isFinal() {
        Class type = this._class;
        int value = type.getModifiers();
        return java.lang.reflect.Modifier.isFinal(value);
    }

    public final boolean isInterface() {
        Class type = this._class;
        return type.isInterface();
    }

    public final boolean isJavaLangObject() {
        Class type = this._class;
        Class type2 = Object.class;
        if (type != type2) {
            return false;
        }
        return true;
    }

    public boolean isMapLikeType() {
        return false;
    }

    public final boolean isPrimitive() {
        Class type = this._class;
        return type.isPrimitive();
    }

    public final boolean isRecordType() {
        Class type = this._class;
        return com.fasterxml.jackson.databind.util.ClassUtil.isRecordType(type);
    }

    public boolean isThrowable() {
        Class type = Throwable.class;
        Class type2 = this._class;
        return type.isAssignableFrom(type2);
    }

    public final boolean isTypeOrSubTypeOf(Class type) {
        Class type2 = this._class;
        if (type2 == type) {
            return true;
        }
        boolean flag = type.isAssignableFrom(type2);
        if (!flag) {
            return false;
        }
        return true;
    }

    public final boolean isTypeOrSuperTypeOf(Class type) {
        Class type2 = this._class;
        if (type2 == type) {
            return true;
        }
        boolean flag = type2.isAssignableFrom(type);
        if (!flag) {
            return false;
        }
        return true;
    }

    public abstract com.fasterxml.jackson.databind.JavaType refine(Class type, com.fasterxml.jackson.databind.type.TypeBindings typeBindings, com.fasterxml.jackson.databind.JavaType javaType, com.fasterxml.jackson.databind.JavaType[] array);

    public abstract String toString();

    public final boolean useStaticType() {
        return this._asStatic;
    }

    public abstract com.fasterxml.jackson.databind.JavaType withContentType(com.fasterxml.jackson.databind.JavaType javaType);

    public abstract com.fasterxml.jackson.databind.JavaType withContentTypeHandler(Object object);

    public abstract com.fasterxml.jackson.databind.JavaType withContentValueHandler(Object object);

    public com.fasterxml.jackson.databind.JavaType withHandlersFrom(com.fasterxml.jackson.databind.JavaType javaType) {
        Object object = javaType.getTypeHandler();
        Object object2 = this._typeHandler;
        if (object == object2) {
            Object object3 = javaType.getValueHandler();
            Object object4 = this._valueHandler;
            if (object3 == object4) {
                return this;
            }
            return this.withValueHandler(object3);
        }
        com.fasterxml.jackson.databind.JavaType javaType2 = this.withTypeHandler(object);
        Object object5 = javaType.getValueHandler();
        Object object6 = this._valueHandler;
        if (object5 == object6) {
            return javaType2;
        }
        return javaType2.withValueHandler(object5);
    }

    public abstract com.fasterxml.jackson.databind.JavaType withStaticTyping();

    public abstract com.fasterxml.jackson.databind.JavaType withTypeHandler(Object object);

    public abstract com.fasterxml.jackson.databind.JavaType withValueHandler(Object object);
}
