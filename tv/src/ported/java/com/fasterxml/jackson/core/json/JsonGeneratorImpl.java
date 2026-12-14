package com.fasterxml.jackson.core.json;

/** JsonGeneratorImpl.java */
public abstract class JsonGeneratorImpl extends com.fasterxml.jackson.core.base.GeneratorBase {
    protected static final com.fasterxml.jackson.core.util.JacksonFeatureSet JSON_WRITE_CAPABILITIES;
    protected static final int[] sOutputEscapes;
    protected boolean _cfgUnqNames;
    protected com.fasterxml.jackson.core.io.CharacterEscapes _characterEscapes;
    protected final com.fasterxml.jackson.core.io.IOContext _ioContext;
    protected int _maximumNonEscapedChar;
    protected int[] _outputEscapes;
    protected com.fasterxml.jackson.core.SerializableString _rootValueSeparator;

    static {
        int[] array = com.fasterxml.jackson.core.io.CharTypes.get7BitOutputEscapes();
        sOutputEscapes = array;
        com.fasterxml.jackson.core.util.JacksonFeatureSet jacksonFeatureSet = com.fasterxml.jackson.core.JsonGenerator.DEFAULT_TEXTUAL_WRITE_CAPABILITIES;
        JSON_WRITE_CAPABILITIES = jacksonFeatureSet;
    }

    public JsonGeneratorImpl(com.fasterxml.jackson.core.io.IOContext iOContext, int value, com.fasterxml.jackson.core.ObjectCodec objectCodec) {
        super(value, objectCodec);
        int[] array = com.fasterxml.jackson.core.json.JsonGeneratorImpl.sOutputEscapes;
        this._outputEscapes = array;
        com.fasterxml.jackson.core.io.SerializedString serializedString = com.fasterxml.jackson.core.util.DefaultPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR;
        this._rootValueSeparator = serializedString;
        this._ioContext = iOContext;
        com.fasterxml.jackson.core.JsonGenerator$Feature feature = com.fasterxml.jackson.core.JsonGenerator$Feature.ESCAPE_NON_ASCII;
        boolean flag = feature.enabledIn(value);
        if (!flag) {
            com.fasterxml.jackson.core.JsonGenerator$Feature feature2 = com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_FIELD_NAMES;
            boolean flag2 = feature2.enabledIn(value);
            boolean flag3 = (flag2 ^ true);
            this._cfgUnqNames = flag3;
            return;
        }
        this._maximumNonEscapedChar = 127;
        com.fasterxml.jackson.core.JsonGenerator$Feature feature3 = com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_FIELD_NAMES;
        boolean flag4 = feature3.enabledIn(value);
        boolean flag5 = (flag4 ^ true);
        this._cfgUnqNames = flag5;
    }

    public void _checkStdFeatureChanges(int value, int value2) {
        super._checkStdFeatureChanges(value, value2);
        com.fasterxml.jackson.core.JsonGenerator$Feature feature = com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_FIELD_NAMES;
        boolean flag = feature.enabledIn(value);
        boolean flag2 = (flag ^ true);
        this._cfgUnqNames = flag2;
    }

    public void _reportCantWriteValueExpectName(String text) {
        com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext = this._writeContext;
        String text2 = ((com.fasterxml.jackson.core.JsonStreamContext) jsonWriteContext).typeDesc();
        Object[] array = new Object[] {text, text2};
        String text3 = String.format("Can not %s, expecting field name (context: %s)", array);
        this._reportError(text3);
    }

    public void _verifyPrettyValueWrite(String text, int value) {
        if (value == 0) {
            com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext = this._writeContext;
            boolean flag = ((com.fasterxml.jackson.core.JsonStreamContext) jsonWriteContext).inArray();
            if (!flag) {
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext2 = this._writeContext;
                boolean flag2 = ((com.fasterxml.jackson.core.JsonStreamContext) jsonWriteContext2).inObject();
                if (!flag2) {
                    return;
                }
                com.fasterxml.jackson.core.PrettyPrinter prettyPrinter = this._cfgPrettyPrinter;
                prettyPrinter.beforeObjectEntries((com.fasterxml.jackson.core.JsonGenerator) this);
                return;
            }
            com.fasterxml.jackson.core.PrettyPrinter prettyPrinter2 = this._cfgPrettyPrinter;
            prettyPrinter2.beforeArrayValues((com.fasterxml.jackson.core.JsonGenerator) this);
            return;
        }
        if (value == 1) {
            com.fasterxml.jackson.core.PrettyPrinter prettyPrinter3 = this._cfgPrettyPrinter;
            prettyPrinter3.writeArrayValueSeparator((com.fasterxml.jackson.core.JsonGenerator) this);
            return;
        }
        if (value == 2) {
            com.fasterxml.jackson.core.PrettyPrinter prettyPrinter4 = this._cfgPrettyPrinter;
            prettyPrinter4.writeObjectFieldValueSeparator((com.fasterxml.jackson.core.JsonGenerator) this);
            return;
        }
        if (value == 3) {
            com.fasterxml.jackson.core.PrettyPrinter prettyPrinter5 = this._cfgPrettyPrinter;
            prettyPrinter5.writeRootValueSeparator((com.fasterxml.jackson.core.JsonGenerator) this);
            return;
        }
        if (value == 5) {
            this._reportCantWriteValueExpectName(text);
            return;
        }
        this._throwInternal();
    }

    public com.fasterxml.jackson.core.JsonGenerator disable(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        super.disable(feature);
        com.fasterxml.jackson.core.JsonGenerator$Feature feature2 = com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_FIELD_NAMES;
        if (feature != feature2) {
            return this;
        }
        this._cfgUnqNames = true;
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator enable(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        super.enable(feature);
        com.fasterxml.jackson.core.JsonGenerator$Feature feature2 = com.fasterxml.jackson.core.JsonGenerator$Feature.QUOTE_FIELD_NAMES;
        if (feature != feature2) {
            return this;
        }
        this._cfgUnqNames = false;
        return this;
    }

    public com.fasterxml.jackson.core.io.CharacterEscapes getCharacterEscapes() {
        return this._characterEscapes;
    }

    public int getHighestEscapedChar() {
        return this._maximumNonEscapedChar;
    }

    public com.fasterxml.jackson.core.util.JacksonFeatureSet getWriteCapabilities() {
        return com.fasterxml.jackson.core.json.JsonGeneratorImpl.JSON_WRITE_CAPABILITIES;
    }

    public com.fasterxml.jackson.core.JsonGenerator setCharacterEscapes(com.fasterxml.jackson.core.io.CharacterEscapes characterEscapes) {
        this._characterEscapes = characterEscapes;
        if (characterEscapes != null) {
            int[] array = characterEscapes.getEscapeCodesForAscii();
            this._outputEscapes = array;
            return this;
        }
        int[] array2 = com.fasterxml.jackson.core.json.JsonGeneratorImpl.sOutputEscapes;
        this._outputEscapes = array2;
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator setHighestNonEscapedChar(int value) {
        if (value >= 0) {
            this._maximumNonEscapedChar = value;
            return this;
        }
        this._maximumNonEscapedChar = 0;
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator setRootValueSeparator(com.fasterxml.jackson.core.SerializableString serializableString) {
        this._rootValueSeparator = serializableString;
        return this;
    }

    public com.fasterxml.jackson.core.Version version() {
        Class type = this.getClass();
        return com.fasterxml.jackson.core.util.VersionUtil.versionFor(type);
    }
}
