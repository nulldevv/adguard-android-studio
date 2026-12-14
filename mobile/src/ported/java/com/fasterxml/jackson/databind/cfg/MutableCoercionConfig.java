package com.fasterxml.jackson.databind.cfg;

/** MutableCoercionConfig.java */
public class MutableCoercionConfig extends com.fasterxml.jackson.databind.cfg.CoercionConfig implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public MutableCoercionConfig() {
        super();
    }

    public MutableCoercionConfig(com.fasterxml.jackson.databind.cfg.MutableCoercionConfig mutableCoercionConfig) {
        super((com.fasterxml.jackson.databind.cfg.CoercionConfig) mutableCoercionConfig);
    }

    public com.fasterxml.jackson.databind.cfg.MutableCoercionConfig copy() {
        return new com.fasterxml.jackson.databind.cfg.MutableCoercionConfig(this);
    }

    public com.fasterxml.jackson.databind.cfg.MutableCoercionConfig setAcceptBlankAsEmpty(Boolean item) {
        this._acceptBlankAsEmpty = item;
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.MutableCoercionConfig setCoercion(com.fasterxml.jackson.databind.cfg.CoercionInputShape coercionInputShape, com.fasterxml.jackson.databind.cfg.CoercionAction coercionAction) {
        com.fasterxml.jackson.databind.cfg.CoercionAction[] array = this._coercionsByShape;
        int value = ((Enum) coercionInputShape).ordinal();
        array[value] = coercionAction;
        return this;
    }
}
