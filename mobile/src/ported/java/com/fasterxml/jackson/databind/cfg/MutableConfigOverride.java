package com.fasterxml.jackson.databind.cfg;

/** MutableConfigOverride.java */
public class MutableConfigOverride extends com.fasterxml.jackson.databind.cfg.ConfigOverride implements java.io.Serializable {
    private static final long serialVersionUID = 1L;

    public MutableConfigOverride() {
        super();
    }

    public MutableConfigOverride(com.fasterxml.jackson.databind.cfg.MutableConfigOverride mutableConfigOverride) {
        super((com.fasterxml.jackson.databind.cfg.ConfigOverride) mutableConfigOverride);
    }

    public com.fasterxml.jackson.databind.cfg.MutableConfigOverride copy() {
        return new com.fasterxml.jackson.databind.cfg.MutableConfigOverride(this);
    }

    public com.fasterxml.jackson.databind.cfg.MutableConfigOverride setFormat(com.fasterxml.jackson.annotation.JsonFormat$Value value) {
        this._format = value;
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.MutableConfigOverride setIgnorals(com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value value) {
        this._ignorals = value;
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.MutableConfigOverride setInclude(com.fasterxml.jackson.annotation.JsonInclude$Value value) {
        this._include = value;
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.MutableConfigOverride setIncludeAsProperty(com.fasterxml.jackson.annotation.JsonInclude$Value value) {
        this._includeAsProperty = value;
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.MutableConfigOverride setIsIgnoredType(Boolean item) {
        this._isIgnoredType = item;
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.MutableConfigOverride setMergeable(Boolean item) {
        this._mergeable = item;
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.MutableConfigOverride setSetterInfo(com.fasterxml.jackson.annotation.JsonSetter$Value value) {
        this._setterInfo = value;
        return this;
    }

    public com.fasterxml.jackson.databind.cfg.MutableConfigOverride setVisibility(com.fasterxml.jackson.annotation.JsonAutoDetect$Value value) {
        this._visibility = value;
        return this;
    }
}
