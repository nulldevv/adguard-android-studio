package com.fasterxml.jackson.databind.json;

import com.fasterxml.jackson.core.JsonParser$Feature;
import com.fasterxml.jackson.core.JsonGenerator$Feature;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.core.json.JsonWriteFeature;
import com.fasterxml.jackson.databind.cfg.MapperBuilder;

/** JsonMapper.java */
public class JsonMapper$Builder extends MapperBuilder {
    public JsonMapper$Builder(JsonMapper jsonMapper) {
        super(jsonMapper);
    }

    public JsonMapper$Builder configure(JsonReadFeature jsonReadFeature, boolean flag) {
        if (flag) {
            ((JsonMapper)super._mapper).enable(new JsonParser$Feature[]{jsonReadFeature.mappedFeature()});
        } else {
            ((JsonMapper)super._mapper).disable(new JsonParser$Feature[]{jsonReadFeature.mappedFeature()});
        }

        return this;
    }

    public JsonMapper$Builder configure(JsonWriteFeature jsonWriteFeature, boolean flag) {
        if (flag) {
            ((JsonMapper)super._mapper).enable(new JsonGenerator$Feature[]{jsonWriteFeature.mappedFeature()});
        } else {
            ((JsonMapper)super._mapper).disable(new JsonGenerator$Feature[]{jsonWriteFeature.mappedFeature()});
        }

        return this;
    }

    public JsonMapper$Builder disable(JsonReadFeature... value) {
        for (Object elementOfvar4 : value) {
            JsonReadFeature jsonReadFeature = (JsonReadFeature) elementOfvar4;
            ((JsonMapper)super._mapper).disable(new JsonParser$Feature[]{jsonReadFeature.mappedFeature()});
        }

        return this;
    }

    public JsonMapper$Builder disable(JsonWriteFeature... value) {
        for (Object elementOfvar4 : value) {
            JsonWriteFeature jsonWriteFeature = (JsonWriteFeature) elementOfvar4;
            ((JsonMapper)super._mapper).disable(new JsonGenerator$Feature[]{jsonWriteFeature.mappedFeature()});
        }

        return this;
    }

    public JsonMapper$Builder enable(JsonReadFeature... value) {
        for (Object elementOfvar4 : value) {
            JsonReadFeature jsonReadFeature = (JsonReadFeature) elementOfvar4;
            ((JsonMapper)super._mapper).enable(new JsonParser$Feature[]{jsonReadFeature.mappedFeature()});
        }

        return this;
    }

    public JsonMapper$Builder enable(JsonWriteFeature... value) {
        for (Object elementOfvar4 : value) {
            JsonWriteFeature jsonWriteFeature = (JsonWriteFeature) elementOfvar4;
            ((JsonMapper)super._mapper).enable(new JsonGenerator$Feature[]{jsonWriteFeature.mappedFeature()});
        }

        return this;
    }
}
