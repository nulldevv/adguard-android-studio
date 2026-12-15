package com.fasterxml.jackson.core;

import com.fasterxml.jackson.core.JsonGenerator$Feature;
import com.fasterxml.jackson.core.io.CharacterEscapes;
import com.fasterxml.jackson.core.io.SerializedString;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.core.json.JsonWriteFeature;

public class JsonFactoryBuilder extends TSFBuilder {
    protected CharacterEscapes _characterEscapes;
    protected int _maximumNonEscapedChar;
    protected char _quoteChar = '"';
    protected SerializableString _rootValueSeparator;

    public JsonFactoryBuilder() {
        this._rootValueSeparator = JsonFactory.DEFAULT_ROOT_VALUE_SEPARATOR;
        this._maximumNonEscapedChar = 0;
    }

    public JsonFactoryBuilder(JsonFactory jsonFactory) {
        super(jsonFactory);
        this._characterEscapes = jsonFactory.getCharacterEscapes();
        this._rootValueSeparator = jsonFactory._rootValueSeparator;
        this._maximumNonEscapedChar = jsonFactory._maximumNonEscapedChar;
    }

    public JsonFactory build() {
        return new JsonFactory(this);
    }

    public JsonFactoryBuilder characterEscapes(CharacterEscapes characterEscapes2) {
        this._characterEscapes = characterEscapes2;
        return this;
    }

    public CharacterEscapes characterEscapes() {
        return this._characterEscapes;
    }

    public JsonFactoryBuilder configure(JsonReadFeature jsonReadFeature, boolean flag) {
        JsonFactoryBuilder jsonFactoryBuilder;
        if (flag) {
            jsonFactoryBuilder = this.enable(jsonReadFeature);
        } else {
            jsonFactoryBuilder = this.disable(jsonReadFeature);
        }

        return jsonFactoryBuilder;
    }

    public JsonFactoryBuilder configure(JsonWriteFeature jsonWriteFeature, boolean flag) {
        JsonFactoryBuilder jsonFactoryBuilder;
        if (flag) {
            jsonFactoryBuilder = this.enable(jsonWriteFeature);
        } else {
            jsonFactoryBuilder = this.disable(jsonWriteFeature);
        }

        return jsonFactoryBuilder;
    }

    public JsonFactoryBuilder disable(JsonReadFeature jsonReadFeature) {
        this._legacyDisable(jsonReadFeature.mappedFeature());
        return this;
    }

    public JsonFactoryBuilder disable(JsonReadFeature jsonReadFeature, JsonReadFeature... value) {
        this._legacyDisable(jsonReadFeature.mappedFeature());
        int number = value.length;

        for (int index = 0; index < number; index++) {
            this._legacyEnable(value[index].mappedFeature());
        }

        return this;
    }

    public JsonFactoryBuilder disable(JsonWriteFeature jsonWriteFeature) {
        this._legacyDisable(jsonWriteFeature.mappedFeature());
        return this;
    }

    public JsonFactoryBuilder disable(JsonWriteFeature jsonWriteFeature, JsonWriteFeature... value) {
        this._legacyDisable(jsonWriteFeature.mappedFeature());
        int number = value.length;

        for (int index = 0; index < number; index++) {
            this._legacyDisable(value[index].mappedFeature());
        }

        return this;
    }

    public JsonFactoryBuilder enable(JsonReadFeature jsonReadFeature) {
        this._legacyEnable(jsonReadFeature.mappedFeature());
        return this;
    }

    public JsonFactoryBuilder enable(JsonReadFeature jsonReadFeature, JsonReadFeature... value) {
        this._legacyEnable(jsonReadFeature.mappedFeature());
        this.enable(jsonReadFeature);
        int number = value.length;

        for (int index = 0; index < number; index++) {
            this._legacyEnable(value[index].mappedFeature());
        }

        return this;
    }

    public JsonFactoryBuilder enable(JsonWriteFeature jsonWriteFeature) {
        JsonGenerator$Feature feature = jsonWriteFeature.mappedFeature();
        if (feature != null) {
            this._legacyEnable(feature);
        }

        return this;
    }

    public JsonFactoryBuilder enable(JsonWriteFeature jsonWriteFeature, JsonWriteFeature... value) {
        this._legacyEnable(jsonWriteFeature.mappedFeature());
        int number = value.length;

        for (int index = 0; index < number; index++) {
            this._legacyEnable(value[index].mappedFeature());
        }

        return this;
    }

    public int highestNonEscapedChar() {
        return this._maximumNonEscapedChar;
    }

    public JsonFactoryBuilder highestNonEscapedChar(int number) {
        if (number <= 0) {
            number = 0;
        } else {
            number = Math.max(127, number);
        }

        this._maximumNonEscapedChar = number;
        return this;
    }

    public char quoteChar() {
        return this._quoteChar;
    }

    public JsonFactoryBuilder quoteChar(char character) {
        if (character <= 127) {
            this._quoteChar = character;
            return this;
        } else {
            throw new IllegalArgumentException("Can only use Unicode characters up to 0x7F as quote characters");
        }
    }

    public JsonFactoryBuilder rootValueSeparator(SerializableString serializableString) {
        this._rootValueSeparator = serializableString;
        return this;
    }

    public JsonFactoryBuilder rootValueSeparator(String text) {
        SerializedString serializedString;
        if (text == null) {
            serializedString = null;
        } else {
            serializedString = new SerializedString(text);
        }

        this._rootValueSeparator = serializedString;
        return this;
    }

    public SerializableString rootValueSeparator() {
        return this._rootValueSeparator;
    }
}
