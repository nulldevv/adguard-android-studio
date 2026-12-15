package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.JsonInclude$Value;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker;
import com.fasterxml.jackson.databind.introspect.VisibilityChecker$Std;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class ConfigOverrides implements Serializable {
    private static final long serialVersionUID = 1L;
    protected JsonInclude$Value _defaultInclusion;
    protected Boolean _defaultLeniency;
    protected Boolean _defaultMergeable;
    protected com.fasterxml.jackson.annotation.JsonSetter$Value _defaultSetterInfo;
    protected Map _overrides;
    protected VisibilityChecker _visibilityChecker;

    public ConfigOverrides() {
        this(null, JsonInclude$Value.empty(), com.fasterxml.jackson.annotation.JsonSetter$Value.empty(), VisibilityChecker$Std.defaultInstance(), null, null);
    }

    public ConfigOverrides(Map map, JsonInclude$Value value, com.fasterxml.jackson.annotation.JsonSetter$Value value2, VisibilityChecker visibilityChecker, Boolean value3) {
        this(map, value, value2, visibilityChecker, value3, null);
    }

    public ConfigOverrides(Map map, JsonInclude$Value value, com.fasterxml.jackson.annotation.JsonSetter$Value value2, VisibilityChecker visibilityChecker, Boolean value3, Boolean value4) {
        this._overrides = map;
        this._defaultInclusion = value;
        this._defaultSetterInfo = value2;
        this._visibilityChecker = visibilityChecker;
        this._defaultMergeable = value3;
        this._defaultLeniency = value4;
    }

    public Map _newMap() {
        return new HashMap();
    }

    public ConfigOverrides copy() {
        Map map;
        if (this._overrides == null) {
            map = null;
        } else {
            Map map2 = this._newMap();
            Iterator iterator = this._overrides.entrySet().iterator();

            while (true) {
                map = map2;
                if (!iterator.hasNext()) {
                    break;
                }

                Entry entry = (Entry)iterator.next();
                map2.put(entry.getKey(), ((MutableConfigOverride)entry.getValue()).copy());
            }
        }

        return new ConfigOverrides(
            map, this._defaultInclusion, this._defaultSetterInfo, this._visibilityChecker, this._defaultMergeable, this._defaultLeniency
        );
    }

    public com.fasterxml.jackson.annotation.JsonFormat$Value findFormatDefaults(Class type) {
        Map map = this._overrides;
        if (map != null) {
            ConfigOverride configOverride = (ConfigOverride)map.get(type);
            if (configOverride != null) {
                com.fasterxml.jackson.annotation.JsonFormat$Value format = configOverride.getFormat();
                if (format != null) {
                    com.fasterxml.jackson.annotation.JsonFormat$Value value = format;
                    if (!format.hasLenient()) {
                        value = format.withLenient(this._defaultLeniency);
                    }

                    return value;
                }
            }
        }

        Boolean value2 = this._defaultLeniency;
        return value2 == null ? com.fasterxml.jackson.annotation.JsonFormat$Value.empty() : com.fasterxml.jackson.annotation.JsonFormat$Value.forLeniency(value2);
    }

    public MutableConfigOverride findOrCreateOverride(Class type) {
        if (this._overrides == null) {
            this._overrides = this._newMap();
        }

        MutableConfigOverride mutableConfigOverride = (MutableConfigOverride)this._overrides.get(type);
        MutableConfigOverride mutableConfigOverride2 = mutableConfigOverride;
        if (mutableConfigOverride == null) {
            mutableConfigOverride2 = new MutableConfigOverride();
            this._overrides.put(type, mutableConfigOverride2);
        }

        return mutableConfigOverride2;
    }

    public ConfigOverride findOverride(Class type) {
        Map map = this._overrides;
        return map == null ? null : (ConfigOverride)map.get(type);
    }

    public JsonInclude$Value getDefaultInclusion() {
        return this._defaultInclusion;
    }

    public Boolean getDefaultLeniency() {
        return this._defaultLeniency;
    }

    public Boolean getDefaultMergeable() {
        return this._defaultMergeable;
    }

    public com.fasterxml.jackson.annotation.JsonSetter$Value getDefaultSetterInfo() {
        return this._defaultSetterInfo;
    }

    public VisibilityChecker getDefaultVisibility() {
        return this._visibilityChecker;
    }

    public void setDefaultInclusion(JsonInclude$Value value) {
        this._defaultInclusion = value;
    }

    public void setDefaultLeniency(Boolean value) {
        this._defaultLeniency = value;
    }

    public void setDefaultMergeable(Boolean value) {
        this._defaultMergeable = value;
    }

    public void setDefaultSetterInfo(com.fasterxml.jackson.annotation.JsonSetter$Value value) {
        this._defaultSetterInfo = value;
    }

    public void setDefaultVisibility(VisibilityChecker visibilityChecker) {
        this._visibilityChecker = visibilityChecker;
    }
}
