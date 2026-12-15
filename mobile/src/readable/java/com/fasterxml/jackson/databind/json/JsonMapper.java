package com.fasterxml.jackson.databind.json;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.core.json.JsonWriteFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.cfg.PackageVersion;
import com.fasterxml.jackson.databind.json.JsonMapper$Builder;

public class JsonMapper extends ObjectMapper {
    private static final long serialVersionUID = 1L;

    public JsonMapper() {
        this(new JsonFactory());
    }

    public JsonMapper(JsonFactory jsonFactory) {
        super(jsonFactory);
    }

    public JsonMapper(JsonMapper jsonMapper) {
        super(jsonMapper);
    }

    public static JsonMapper$Builder builder() {
        return new JsonMapper$Builder(new JsonMapper());
    }

    public static JsonMapper$Builder builder(JsonFactory jsonFactory) {
        return new JsonMapper$Builder(new JsonMapper(jsonFactory));
    }

    public JsonMapper copy() {
        this._checkInvalidCopy(JsonMapper.class);
        return new JsonMapper(this);
    }

    public JsonFactory getFactory() {
        return super._jsonFactory;
    }

    public boolean isEnabled(JsonReadFeature jsonReadFeature) {
        return this.isEnabled(jsonReadFeature.mappedFeature());
    }

    public boolean isEnabled(JsonWriteFeature jsonWriteFeature) {
        return this.isEnabled(jsonWriteFeature.mappedFeature());
    }

    public JsonMapper$Builder rebuild() {
        return new JsonMapper$Builder(this.copy());
    }

    public Version version() {
        return PackageVersion.VERSION;
    }
}
