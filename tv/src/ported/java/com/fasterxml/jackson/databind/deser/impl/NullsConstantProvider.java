package com.fasterxml.jackson.databind.deser.impl;

/** NullsConstantProvider.java */
public class NullsConstantProvider implements com.fasterxml.jackson.databind.deser.NullValueProvider, java.io.Serializable {
    private static final com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider NULLER;
    private static final com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider SKIPPER;
    private static final long serialVersionUID = 1L;
    protected final com.fasterxml.jackson.databind.util.AccessPattern _access;
    protected final Object _nullValue;

    static {
        com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider nullsConstantProvider = new com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider((Object) null);
        SKIPPER = nullsConstantProvider;
        com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider nullsConstantProvider2 = new com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider((Object) null);
        NULLER = nullsConstantProvider2;
    }

    public NullsConstantProvider(Object object) {
        this._nullValue = object;
        if (object != null) {
            com.fasterxml.jackson.databind.util.AccessPattern accessPattern = com.fasterxml.jackson.databind.util.AccessPattern.CONSTANT;
            this._access = accessPattern;
            return;
        }
        com.fasterxml.jackson.databind.util.AccessPattern accessPattern2 = com.fasterxml.jackson.databind.util.AccessPattern.ALWAYS_NULL;
        this._access = accessPattern2;
    }

    public static com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider forValue(Object object) {
        if (object != null) {
            return new com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider(object);
        }
        return com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.NULLER;
    }

    public static boolean isNuller(com.fasterxml.jackson.databind.deser.NullValueProvider nullValueProvider) {
        com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider nullsConstantProvider = com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.NULLER;
        if (nullValueProvider != nullsConstantProvider) {
            return false;
        }
        return true;
    }

    public static boolean isSkipper(com.fasterxml.jackson.databind.deser.NullValueProvider nullValueProvider) {
        com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider nullsConstantProvider = com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.SKIPPER;
        if (nullValueProvider != nullsConstantProvider) {
            return false;
        }
        return true;
    }

    public static com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider nuller() {
        return com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.NULLER;
    }

    public static com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider skipper() {
        return com.fasterxml.jackson.databind.deser.impl.NullsConstantProvider.SKIPPER;
    }

    public com.fasterxml.jackson.databind.util.AccessPattern getNullAccessPattern() {
        return this._access;
    }

    public Object getNullValue(com.fasterxml.jackson.databind.DeserializationContext deserializationContext) {
        return this._nullValue;
    }
}
