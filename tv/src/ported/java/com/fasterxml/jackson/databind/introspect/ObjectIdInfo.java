package com.fasterxml.jackson.databind.introspect;

/** ObjectIdInfo.java */
public class ObjectIdInfo {
    private static final com.fasterxml.jackson.databind.introspect.ObjectIdInfo EMPTY;
    protected final boolean _alwaysAsId;
    protected final Class _generator;
    protected final com.fasterxml.jackson.databind.PropertyName _propertyName;
    protected final Class _resolver;
    protected final Class _scope;

    static {
        com.fasterxml.jackson.databind.PropertyName propertyName = com.fasterxml.jackson.databind.PropertyName.NO_NAME;
        Class type = Object.class;
        com.fasterxml.jackson.databind.introspect.ObjectIdInfo objectIdInfo = new com.fasterxml.jackson.databind.introspect.ObjectIdInfo(propertyName, type, (Class) null, false, (Class) null);
        EMPTY = objectIdInfo;
    }

    public ObjectIdInfo(com.fasterxml.jackson.databind.PropertyName propertyName, Class type, Class type2, Class type3) {
        this(propertyName, type, type2, false, type3);
    }

    public ObjectIdInfo(com.fasterxml.jackson.databind.PropertyName propertyName, Class type, Class type2, boolean flag) {
        this(propertyName, type, type2, flag, com.fasterxml.jackson.annotation.SimpleObjectIdResolver.class);
    }

    public ObjectIdInfo(com.fasterxml.jackson.databind.PropertyName propertyName, Class type, Class type2, boolean flag, Class type3) {
        this._propertyName = propertyName;
        this._scope = type;
        this._generator = type2;
        this._alwaysAsId = flag;
        if (type3 != null) {
            this._resolver = type3;
            return;
        }
        Class type4 = com.fasterxml.jackson.annotation.SimpleObjectIdResolver.class;
        this._resolver = type4;
    }

    public static com.fasterxml.jackson.databind.introspect.ObjectIdInfo empty() {
        return com.fasterxml.jackson.databind.introspect.ObjectIdInfo.EMPTY;
    }

    public boolean getAlwaysAsId() {
        return this._alwaysAsId;
    }

    public Class getGeneratorType() {
        return this._generator;
    }

    public com.fasterxml.jackson.databind.PropertyName getPropertyName() {
        return this._propertyName;
    }

    public Class getResolverType() {
        return this._resolver;
    }

    public Class getScope() {
        return this._scope;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ObjectIdInfo: propName=");
        com.fasterxml.jackson.databind.PropertyName propertyName = this._propertyName;
        stringBuilder.append((Object) propertyName);
        stringBuilder.append(", scope=");
        Class type = this._scope;
        String text = com.fasterxml.jackson.databind.util.ClassUtil.nameOf(type);
        stringBuilder.append(text);
        stringBuilder.append(", generatorType=");
        Class type2 = this._generator;
        String text2 = com.fasterxml.jackson.databind.util.ClassUtil.nameOf(type2);
        stringBuilder.append(text2);
        stringBuilder.append(", alwaysAsId=");
        boolean flag = this._alwaysAsId;
        stringBuilder.append(flag);
        return stringBuilder.toString();
    }

    public com.fasterxml.jackson.databind.introspect.ObjectIdInfo withAlwaysAsId(boolean flag) {
        boolean flag2 = this._alwaysAsId;
        if (flag2 != flag) {
            com.fasterxml.jackson.databind.PropertyName propertyName = this._propertyName;
            Class type = this._scope;
            Class type2 = this._generator;
            Class type3 = this._resolver;
            com.fasterxml.jackson.databind.introspect.ObjectIdInfo objectIdInfo = new com.fasterxml.jackson.databind.introspect.ObjectIdInfo(propertyName, type, type2, flag, type3);
            return objectIdInfo;
        }
        return this;
    }
}
