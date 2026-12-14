package com.fasterxml.jackson.databind.cfg;

/** CoercionConfig.java */
public class CoercionConfig implements java.io.Serializable {
    private static final int INPUT_SHAPE_COUNT;
    private static final long serialVersionUID = 1L;
    protected Boolean _acceptBlankAsEmpty;
    protected final com.fasterxml.jackson.databind.cfg.CoercionAction[] _coercionsByShape;

    static {
        com.fasterxml.jackson.databind.cfg.CoercionInputShape[] array = com.fasterxml.jackson.databind.cfg.CoercionInputShape.values();
        int length = array.length;
        INPUT_SHAPE_COUNT = length;
    }

    public CoercionConfig() {
        int value = com.fasterxml.jackson.databind.cfg.CoercionConfig.INPUT_SHAPE_COUNT;
        com.fasterxml.jackson.databind.cfg.CoercionAction[] array = new com.fasterxml.jackson.databind.cfg.CoercionAction[value];
        this._coercionsByShape = array;
        Boolean item = Boolean.FALSE;
        this._acceptBlankAsEmpty = item;
    }

    public CoercionConfig(com.fasterxml.jackson.databind.cfg.CoercionConfig coercionConfig) {
        Boolean item = coercionConfig._acceptBlankAsEmpty;
        this._acceptBlankAsEmpty = item;
        com.fasterxml.jackson.databind.cfg.CoercionAction[] array = coercionConfig._coercionsByShape;
        int length = array.length;
        Object[] array2 = java.util.Arrays.copyOf((Object[]) array, length);
        com.fasterxml.jackson.databind.cfg.CoercionAction[] array3 = (com.fasterxml.jackson.databind.cfg.CoercionAction[]) array2;
        this._coercionsByShape = array3;
    }

    public com.fasterxml.jackson.databind.cfg.CoercionAction findAction(com.fasterxml.jackson.databind.cfg.CoercionInputShape coercionInputShape) {
        com.fasterxml.jackson.databind.cfg.CoercionAction[] array = this._coercionsByShape;
        int value = ((Enum) coercionInputShape).ordinal();
        return array[value];
    }

    public Boolean getAcceptBlankAsEmpty() {
        return this._acceptBlankAsEmpty;
    }
}
