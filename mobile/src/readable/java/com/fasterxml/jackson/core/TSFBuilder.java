package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.JsonFactory$Feature;
import com.fasterxml.jackson.core.io.InputDecorator;
import com.fasterxml.jackson.core.io.OutputDecorator;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.core.json.JsonWriteFeature;

public abstract class TSFBuilder {
    protected static final int DEFAULT_FACTORY_FEATURE_FLAGS = JsonFactory$Feature.collectDefaults();
    protected static final int DEFAULT_GENERATOR_FEATURE_FLAGS = com.fasterxml.jackson.core.JsonGenerator$Feature.collectDefaults();
    protected static final int DEFAULT_PARSER_FEATURE_FLAGS = com.fasterxml.jackson.core.JsonParser$Feature.collectDefaults();
    protected int _factoryFeatures;
    protected InputDecorator _inputDecorator;
    protected OutputDecorator _outputDecorator;
    protected int _streamReadFeatures;
    protected int _streamWriteFeatures;

    public TSFBuilder() {
        this._factoryFeatures = DEFAULT_FACTORY_FEATURE_FLAGS;
        this._streamReadFeatures = DEFAULT_PARSER_FEATURE_FLAGS;
        this._streamWriteFeatures = DEFAULT_GENERATOR_FEATURE_FLAGS;
        this._inputDecorator = null;
        this._outputDecorator = null;
    }

    public TSFBuilder(int number, int number2, int number3) {
        this._factoryFeatures = number;
        this._streamReadFeatures = number2;
        this._streamWriteFeatures = number3;
    }

    public TSFBuilder(JsonFactory jsonFactory) {
        this(jsonFactory._factoryFeatures, jsonFactory._parserFeatures, jsonFactory._generatorFeatures);
    }

    private TSFBuilder _failNonJSON(Object value) {
        StringBuilder builder = new StringBuilder();
        builder.append("Feature ");
        builder.append(value.getClass().getName());
        builder.append("#");
        builder.append(value.toString());
        builder.append(" not supported for non-JSON backend");
        throw new IllegalArgumentException(builder.toString());
    }

    public void _legacyDisable(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        if (feature != null) {
            int number = this._streamWriteFeatures;
            this._streamWriteFeatures = ~feature.getMask() & number;
        }
    }

    public void _legacyDisable(com.fasterxml.jackson.core.JsonParser$Feature feature) {
        if (feature != null) {
            int number = this._streamReadFeatures;
            this._streamReadFeatures = ~feature.getMask() & number;
        }
    }

    public void _legacyEnable(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        if (feature != null) {
            int number = this._streamWriteFeatures;
            this._streamWriteFeatures = feature.getMask() | number;
        }
    }

    public void _legacyEnable(com.fasterxml.jackson.core.JsonParser$Feature feature) {
        if (feature != null) {
            int number = this._streamReadFeatures;
            this._streamReadFeatures = feature.getMask() | number;
        }
    }

    public final TSFBuilder _this() {
        return this;
    }

    public abstract JsonFactory build();

    public TSFBuilder configure(JsonFactory$Feature feature, boolean flag) {
        TSFBuilder tSFBuilder;
        if (flag) {
            tSFBuilder = this.enable(feature);
        } else {
            tSFBuilder = this.disable(feature);
        }

        return tSFBuilder;
    }

    public TSFBuilder configure(StreamReadFeature streamReadFeature, boolean flag) {
        TSFBuilder tSFBuilder;
        if (flag) {
            tSFBuilder = this.enable(streamReadFeature);
        } else {
            tSFBuilder = this.disable(streamReadFeature);
        }

        return tSFBuilder;
    }

    public TSFBuilder configure(StreamWriteFeature streamWriteFeature, boolean flag) {
        TSFBuilder tSFBuilder;
        if (flag) {
            tSFBuilder = this.enable(streamWriteFeature);
        } else {
            tSFBuilder = this.disable(streamWriteFeature);
        }

        return tSFBuilder;
    }

    public TSFBuilder configure(JsonReadFeature jsonReadFeature, boolean flag) {
        return this._failNonJSON(jsonReadFeature);
    }

    public TSFBuilder configure(JsonWriteFeature jsonWriteFeature, boolean flag) {
        return this._failNonJSON(jsonWriteFeature);
    }

    public TSFBuilder disable(JsonFactory$Feature feature) {
        int number = this._factoryFeatures;
        this._factoryFeatures = ~feature.getMask() & number;
        return this._this();
    }

    public TSFBuilder disable(StreamReadFeature streamReadFeature) {
        int number = this._streamReadFeatures;
        this._streamReadFeatures = ~streamReadFeature.mappedFeature().getMask() & number;
        return this._this();
    }

    public TSFBuilder disable(StreamReadFeature streamReadFeature, StreamReadFeature... value) {
        int number = this._streamReadFeatures;
        this._streamReadFeatures = ~streamReadFeature.mappedFeature().getMask() & number;

        for (Object elementOfvar6 : value) {
            StreamReadFeature streamReadFeature2 = (StreamReadFeature) elementOfvar6;
            int number2 = this._streamReadFeatures;
            this._streamReadFeatures = ~streamReadFeature2.mappedFeature().getMask() & number2;
        }

        return this._this();
    }

    public TSFBuilder disable(StreamWriteFeature streamWriteFeature) {
        int number = this._streamWriteFeatures;
        this._streamWriteFeatures = ~streamWriteFeature.mappedFeature().getMask() & number;
        return this._this();
    }

    public TSFBuilder disable(StreamWriteFeature streamWriteFeature, StreamWriteFeature... value) {
        int number = this._streamWriteFeatures;
        this._streamWriteFeatures = ~streamWriteFeature.mappedFeature().getMask() & number;

        for (Object elementOfvar6 : value) {
            StreamWriteFeature streamWriteFeature2 = (StreamWriteFeature) elementOfvar6;
            int number2 = this._streamWriteFeatures;
            this._streamWriteFeatures = ~streamWriteFeature2.mappedFeature().getMask() & number2;
        }

        return this._this();
    }

    public TSFBuilder disable(JsonReadFeature jsonReadFeature) {
        return this._failNonJSON(jsonReadFeature);
    }

    public TSFBuilder disable(JsonReadFeature jsonReadFeature, JsonReadFeature... value) {
        return this._failNonJSON(jsonReadFeature);
    }

    public TSFBuilder disable(JsonWriteFeature jsonWriteFeature) {
        return this._failNonJSON(jsonWriteFeature);
    }

    public TSFBuilder disable(JsonWriteFeature jsonWriteFeature, JsonWriteFeature... value) {
        return this._failNonJSON(jsonWriteFeature);
    }

    public TSFBuilder enable(JsonFactory$Feature feature) {
        int number = this._factoryFeatures;
        this._factoryFeatures = feature.getMask() | number;
        return this._this();
    }

    public TSFBuilder enable(StreamReadFeature streamReadFeature) {
        int number = this._streamReadFeatures;
        this._streamReadFeatures = streamReadFeature.mappedFeature().getMask() | number;
        return this._this();
    }

    public TSFBuilder enable(StreamReadFeature streamReadFeature, StreamReadFeature... value) {
        int number = this._streamReadFeatures;
        this._streamReadFeatures = streamReadFeature.mappedFeature().getMask() | number;

        for (Object elementOfvar6 : value) {
            StreamReadFeature streamReadFeature2 = (StreamReadFeature) elementOfvar6;
            int number2 = this._streamReadFeatures;
            this._streamReadFeatures = streamReadFeature2.mappedFeature().getMask() | number2;
        }

        return this._this();
    }

    public TSFBuilder enable(StreamWriteFeature streamWriteFeature) {
        int number = this._streamWriteFeatures;
        this._streamWriteFeatures = streamWriteFeature.mappedFeature().getMask() | number;
        return this._this();
    }

    public TSFBuilder enable(StreamWriteFeature streamWriteFeature, StreamWriteFeature... value) {
        int number = this._streamWriteFeatures;
        this._streamWriteFeatures = streamWriteFeature.mappedFeature().getMask() | number;

        for (Object elementOfvar6 : value) {
            StreamWriteFeature streamWriteFeature2 = (StreamWriteFeature) elementOfvar6;
            int number2 = this._streamWriteFeatures;
            this._streamWriteFeatures = streamWriteFeature2.mappedFeature().getMask() | number2;
        }

        return this._this();
    }

    public TSFBuilder enable(JsonReadFeature jsonReadFeature) {
        return this._failNonJSON(jsonReadFeature);
    }

    public TSFBuilder enable(JsonReadFeature jsonReadFeature, JsonReadFeature... value) {
        return this._failNonJSON(jsonReadFeature);
    }

    public TSFBuilder enable(JsonWriteFeature jsonWriteFeature) {
        return this._failNonJSON(jsonWriteFeature);
    }

    public TSFBuilder enable(JsonWriteFeature jsonWriteFeature, JsonWriteFeature... value) {
        return this._failNonJSON(jsonWriteFeature);
    }

    public int factoryFeaturesMask() {
        return this._factoryFeatures;
    }

    public TSFBuilder inputDecorator(InputDecorator inputDecorator2) {
        this._inputDecorator = inputDecorator2;
        return this._this();
    }

    public InputDecorator inputDecorator() {
        return this._inputDecorator;
    }

    public TSFBuilder outputDecorator(OutputDecorator outputDecorator2) {
        this._outputDecorator = outputDecorator2;
        return this._this();
    }

    public OutputDecorator outputDecorator() {
        return this._outputDecorator;
    }

    public int streamReadFeatures() {
        return this._streamReadFeatures;
    }

    public int streamWriteFeatures() {
        return this._streamWriteFeatures;
    }
}
