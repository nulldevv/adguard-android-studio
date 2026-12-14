package com.fasterxml.jackson.databind.cfg;

/** ConfigOverride.java */
public abstract class ConfigOverride {
    protected com.fasterxml.jackson.annotation.JsonFormat$Value _format;
    protected com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value _ignorals;
    protected com.fasterxml.jackson.annotation.JsonInclude$Value _include;
    protected com.fasterxml.jackson.annotation.JsonInclude$Value _includeAsProperty;
    protected Boolean _isIgnoredType;
    protected Boolean _mergeable;
    protected com.fasterxml.jackson.annotation.JsonSetter$Value _setterInfo;
    protected com.fasterxml.jackson.annotation.JsonAutoDetect$Value _visibility;

    public ConfigOverride() {}

    public ConfigOverride(com.fasterxml.jackson.databind.cfg.ConfigOverride configOverride) {
        com.fasterxml.jackson.annotation.JsonFormat$Value value = configOverride._format;
        this._format = value;
        com.fasterxml.jackson.annotation.JsonInclude$Value value2 = configOverride._include;
        this._include = value2;
        com.fasterxml.jackson.annotation.JsonInclude$Value value3 = configOverride._includeAsProperty;
        this._includeAsProperty = value3;
        com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value value4 = configOverride._ignorals;
        this._ignorals = value4;
        com.fasterxml.jackson.annotation.JsonSetter$Value value5 = configOverride._setterInfo;
        this._setterInfo = value5;
        com.fasterxml.jackson.annotation.JsonAutoDetect$Value value6 = configOverride._visibility;
        this._visibility = value6;
        Boolean item = configOverride._isIgnoredType;
        this._isIgnoredType = item;
        Boolean item2 = configOverride._mergeable;
        this._mergeable = item2;
    }

    public static com.fasterxml.jackson.databind.cfg.ConfigOverride empty() {
        com.fasterxml.jackson.databind.cfg.ConfigOverride$Empty empty = com.fasterxml.jackson.databind.cfg.ConfigOverride$Empty.INSTANCE;
        return empty;
    }

    public com.fasterxml.jackson.annotation.JsonFormat$Value getFormat() {
        return this._format;
    }

    public com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value getIgnorals() {
        return this._ignorals;
    }

    public com.fasterxml.jackson.annotation.JsonInclude$Value getInclude() {
        return this._include;
    }

    public com.fasterxml.jackson.annotation.JsonInclude$Value getIncludeAsProperty() {
        return this._includeAsProperty;
    }

    public Boolean getIsIgnoredType() {
        return this._isIgnoredType;
    }

    public Boolean getMergeable() {
        return this._mergeable;
    }

    public com.fasterxml.jackson.annotation.JsonSetter$Value getSetterInfo() {
        return this._setterInfo;
    }

    public com.fasterxml.jackson.annotation.JsonAutoDetect$Value getVisibility() {
        return this._visibility;
    }
}
