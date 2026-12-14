package com.fasterxml.jackson.core.base;

/** GeneratorBase.java */
public abstract class GeneratorBase extends com.fasterxml.jackson.core.JsonGenerator {
    protected static final int DERIVED_FEATURES_MASK;
    protected static final int MAX_BIG_DECIMAL_SCALE = 9999;
    public static final int SURR1_FIRST = 55296;
    public static final int SURR1_LAST = 56319;
    public static final int SURR2_FIRST = 56320;
    public static final int SURR2_LAST = 57343;
    protected static final String WRITE_BINARY = "write a binary value";
    protected static final String WRITE_BOOLEAN = "write a boolean value";
    protected static final String WRITE_NULL = "write a null";
    protected static final String WRITE_NUMBER = "write a number";
    protected static final String WRITE_RAW = "write a raw (unencoded) value";
    protected static final String WRITE_STRING = "write a string";
    protected boolean _cfgNumbersAsStrings;
    protected boolean _closed;
    protected int _features;
    protected com.fasterxml.jackson.core.ObjectCodec _objectCodec;
    protected com.fasterxml.jackson.core.json.JsonWriteContext _writeContext;

    static {
        com.fasterxml.jackson.core.JsonGenerator$Feature feature = com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_NUMBERS_AS_STRINGS;
        int value = feature.getMask();
        com.fasterxml.jackson.core.JsonGenerator$Feature feature2 = com.fasterxml.jackson.core.JsonGenerator$Feature.ESCAPE_NON_ASCII;
        int value2 = feature2.getMask();
        int value3 = (value | value2);
        com.fasterxml.jackson.core.JsonGenerator$Feature feature3 = com.fasterxml.jackson.core.JsonGenerator$Feature.STRICT_DUPLICATE_DETECTION;
        int value4 = feature3.getMask();
        int value5 = (value3 | value4);
        DERIVED_FEATURES_MASK = value5;
    }

    public GeneratorBase(int value, com.fasterxml.jackson.core.ObjectCodec objectCodec) {
        super();
        this._features = value;
        this._objectCodec = objectCodec;
        com.fasterxml.jackson.core.JsonGenerator$Feature feature = com.fasterxml.jackson.core.JsonGenerator$Feature.STRICT_DUPLICATE_DETECTION;
        boolean flag = feature.enabledIn(value);
        if (!flag) {
            com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext = com.fasterxml.jackson.core.json.JsonWriteContext.createRootContext((com.fasterxml.jackson.core.json.DupDetector) null);
            this._writeContext = jsonWriteContext;
            com.fasterxml.jackson.core.JsonGenerator$Feature feature2 = com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_NUMBERS_AS_STRINGS;
            boolean flag2 = feature2.enabledIn(value);
            this._cfgNumbersAsStrings = flag2;
            return;
        }
        com.fasterxml.jackson.core.json.DupDetector dupDetector = com.fasterxml.jackson.core.json.DupDetector.rootDetector((com.fasterxml.jackson.core.JsonGenerator) this);
        com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext2 = com.fasterxml.jackson.core.json.JsonWriteContext.createRootContext(dupDetector);
        this._writeContext = jsonWriteContext2;
        com.fasterxml.jackson.core.JsonGenerator$Feature feature3 = com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_NUMBERS_AS_STRINGS;
        boolean flag3 = feature3.enabledIn(value);
        this._cfgNumbersAsStrings = flag3;
    }

    public GeneratorBase(int value, com.fasterxml.jackson.core.ObjectCodec objectCodec, com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext) {
        super();
        this._features = value;
        this._objectCodec = objectCodec;
        this._writeContext = jsonWriteContext;
        com.fasterxml.jackson.core.JsonGenerator$Feature feature = com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_NUMBERS_AS_STRINGS;
        boolean flag = feature.enabledIn(value);
        this._cfgNumbersAsStrings = flag;
    }

    public String _asString(java.math.BigDecimal bigDecimal) {
        com.fasterxml.jackson.core.JsonGenerator$Feature feature = com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_BIGDECIMAL_AS_PLAIN;
        int value = this._features;
        boolean flag = feature.enabledIn(value);
        if (!flag) {
            return bigDecimal.toString();
        }
        int value2 = bigDecimal.scale();
        if (value2 < -9999) {
            Integer integer = Integer.valueOf(value2);
            Integer integer2 = Integer.valueOf(9999);
            Integer integer3 = Integer.valueOf(9999);
            Object[] array = new Object[] {integer, integer2, integer3};
            String text = String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", array);
            this._reportError(text);
            return bigDecimal.toPlainString();
        }
        if (value2 <= 9999) {
            return bigDecimal.toPlainString();
        }
        Integer integer4 = Integer.valueOf(value2);
        Integer integer5 = Integer.valueOf(9999);
        Integer integer6 = Integer.valueOf(9999);
        Object[] array2 = new Object[] {integer4, integer5, integer6};
        String text2 = String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", array2);
        this._reportError(text2);
        return bigDecimal.toPlainString();
    }

    public void _checkStdFeatureChanges(int value, int value2) {
        int value3 = com.fasterxml.jackson.core.base.GeneratorBase.DERIVED_FEATURES_MASK;
        int value4 = (value3 & value2);
        if (value4 != 0) {
            com.fasterxml.jackson.core.JsonGenerator$Feature feature = com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_NUMBERS_AS_STRINGS;
            boolean flag = feature.enabledIn(value);
            this._cfgNumbersAsStrings = flag;
            com.fasterxml.jackson.core.JsonGenerator$Feature feature2 = com.fasterxml.jackson.core.JsonGenerator$Feature.ESCAPE_NON_ASCII;
            boolean flag2 = feature2.enabledIn(value2);
            if (!flag2) {
                com.fasterxml.jackson.core.JsonGenerator$Feature feature3 = com.fasterxml.jackson.core.JsonGenerator$Feature.STRICT_DUPLICATE_DETECTION;
                boolean flag3 = feature3.enabledIn(value2);
                if (!flag3) {
                    return;
                }
                boolean flag4 = feature3.enabledIn(value);
                if (!flag4) {
                    com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext = this._writeContext;
                    com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext2 = jsonWriteContext.withDupDetector((com.fasterxml.jackson.core.json.DupDetector) null);
                    this._writeContext = jsonWriteContext2;
                    return;
                }
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext3 = this._writeContext;
                com.fasterxml.jackson.core.json.DupDetector dupDetector = jsonWriteContext3.getDupDetector();
                if (dupDetector != null) {
                    return;
                }
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext4 = this._writeContext;
                com.fasterxml.jackson.core.json.DupDetector dupDetector2 = com.fasterxml.jackson.core.json.DupDetector.rootDetector((com.fasterxml.jackson.core.JsonGenerator) this);
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext5 = jsonWriteContext4.withDupDetector(dupDetector2);
                this._writeContext = jsonWriteContext5;
                return;
            }
            boolean flag5 = feature2.enabledIn(value);
            if (!flag5) {
                this.setHighestNonEscapedChar(0);
                com.fasterxml.jackson.core.JsonGenerator$Feature feature4 = com.fasterxml.jackson.core.JsonGenerator$Feature.STRICT_DUPLICATE_DETECTION;
                boolean flag6 = feature4.enabledIn(value2);
                if (!flag6) {
                    return;
                }
                boolean flag7 = feature4.enabledIn(value);
                if (!flag7) {
                    com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext6 = this._writeContext;
                    com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext7 = jsonWriteContext6.withDupDetector((com.fasterxml.jackson.core.json.DupDetector) null);
                    this._writeContext = jsonWriteContext7;
                    return;
                }
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext8 = this._writeContext;
                com.fasterxml.jackson.core.json.DupDetector dupDetector3 = jsonWriteContext8.getDupDetector();
                if (dupDetector3 != null) {
                    return;
                }
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext9 = this._writeContext;
                com.fasterxml.jackson.core.json.DupDetector dupDetector4 = com.fasterxml.jackson.core.json.DupDetector.rootDetector((com.fasterxml.jackson.core.JsonGenerator) this);
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext10 = jsonWriteContext9.withDupDetector(dupDetector4);
                this._writeContext = jsonWriteContext10;
                return;
            }
            this.setHighestNonEscapedChar(127);
            com.fasterxml.jackson.core.JsonGenerator$Feature feature5 = com.fasterxml.jackson.core.JsonGenerator$Feature.STRICT_DUPLICATE_DETECTION;
            boolean flag8 = feature5.enabledIn(value2);
            if (!flag8) {
                return;
            }
            boolean flag9 = feature5.enabledIn(value);
            if (!flag9) {
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext11 = this._writeContext;
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext12 = jsonWriteContext11.withDupDetector((com.fasterxml.jackson.core.json.DupDetector) null);
                this._writeContext = jsonWriteContext12;
                return;
            }
            com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext13 = this._writeContext;
            com.fasterxml.jackson.core.json.DupDetector dupDetector5 = jsonWriteContext13.getDupDetector();
            if (dupDetector5 != null) {
                return;
            }
            com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext14 = this._writeContext;
            com.fasterxml.jackson.core.json.DupDetector dupDetector6 = com.fasterxml.jackson.core.json.DupDetector.rootDetector((com.fasterxml.jackson.core.JsonGenerator) this);
            com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext15 = jsonWriteContext14.withDupDetector(dupDetector6);
            this._writeContext = jsonWriteContext15;
            return;
        }
    }

    public com.fasterxml.jackson.core.PrettyPrinter _constructDefaultPrettyPrinter() {
        com.fasterxml.jackson.core.util.DefaultPrettyPrinter defaultPrettyPrinter = new com.fasterxml.jackson.core.util.DefaultPrettyPrinter();
        return defaultPrettyPrinter;
    }

    public final int _decodeSurrogate(int value, int value2) {
        if (value2 < 56320) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Incomplete surrogate pair: first char 0x");
            String text = Integer.toHexString(value);
            stringBuilder.append(text);
            stringBuilder.append(", second 0x");
            String text2 = Integer.toHexString(value2);
            stringBuilder.append(text2);
            String text3 = stringBuilder.toString();
            this._reportError(text3);
            int value3 = (value - 55296);
            int value4 = (value3 << 10);
            int value5 = (value4 + 0x10000);
            int value6 = (value2 - 56320);
            return (value5 + value6);
        }
        if (value2 <= 57343) {
            int value7 = (value - 55296);
            int value8 = (value7 << 10);
            int value9 = (value8 + 0x10000);
            int value10 = (value2 - 56320);
            return (value9 + value10);
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("Incomplete surrogate pair: first char 0x");
        String text4 = Integer.toHexString(value);
        stringBuilder2.append(text4);
        stringBuilder2.append(", second 0x");
        String text5 = Integer.toHexString(value2);
        stringBuilder2.append(text5);
        String text6 = stringBuilder2.toString();
        this._reportError(text6);
        int value11 = (value - 55296);
        int value12 = (value11 << 10);
        int value13 = (value12 + 0x10000);
        int value14 = (value2 - 56320);
        return (value13 + value14);
    }

    public abstract void _releaseBuffers();

    public abstract void _verifyValueWrite(String text);

    public void close() {
        this._closed = true;
    }

    public com.fasterxml.jackson.core.JsonGenerator disable(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        int value = feature.getMask();
        int value2 = this._features;
        int value3 = ~value;
        int value4 = (value2 & value3);
        this._features = value4;
        int value5 = com.fasterxml.jackson.core.base.GeneratorBase.DERIVED_FEATURES_MASK;
        int value6 = (value & value5);
        if (value6 == 0) {
            return this;
        }
        com.fasterxml.jackson.core.JsonGenerator$Feature feature2 = com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_NUMBERS_AS_STRINGS;
        if (feature != feature2) {
            com.fasterxml.jackson.core.JsonGenerator$Feature feature3 = com.fasterxml.jackson.core.JsonGenerator$Feature.ESCAPE_NON_ASCII;
            if (feature != feature3) {
                com.fasterxml.jackson.core.JsonGenerator$Feature feature4 = com.fasterxml.jackson.core.JsonGenerator$Feature.STRICT_DUPLICATE_DETECTION;
                if (feature != feature4) {
                    return this;
                }
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext = this._writeContext;
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext2 = jsonWriteContext.withDupDetector((com.fasterxml.jackson.core.json.DupDetector) null);
                this._writeContext = jsonWriteContext2;
                return this;
            }
            this.setHighestNonEscapedChar(0);
            return this;
        }
        this._cfgNumbersAsStrings = false;
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator enable(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        int value = feature.getMask();
        int value2 = this._features;
        int value3 = (value2 | value);
        this._features = value3;
        int value4 = com.fasterxml.jackson.core.base.GeneratorBase.DERIVED_FEATURES_MASK;
        int value5 = (value & value4);
        if (value5 == 0) {
            return this;
        }
        com.fasterxml.jackson.core.JsonGenerator$Feature feature2 = com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_NUMBERS_AS_STRINGS;
        if (feature != feature2) {
            com.fasterxml.jackson.core.JsonGenerator$Feature feature3 = com.fasterxml.jackson.core.JsonGenerator$Feature.ESCAPE_NON_ASCII;
            if (feature != feature3) {
                com.fasterxml.jackson.core.JsonGenerator$Feature feature4 = com.fasterxml.jackson.core.JsonGenerator$Feature.STRICT_DUPLICATE_DETECTION;
                if (feature != feature4) {
                    return this;
                }
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext = this._writeContext;
                com.fasterxml.jackson.core.json.DupDetector dupDetector = jsonWriteContext.getDupDetector();
                if (dupDetector != null) {
                    return this;
                }
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext2 = this._writeContext;
                com.fasterxml.jackson.core.json.DupDetector dupDetector2 = com.fasterxml.jackson.core.json.DupDetector.rootDetector((com.fasterxml.jackson.core.JsonGenerator) this);
                com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext3 = jsonWriteContext2.withDupDetector(dupDetector2);
                this._writeContext = jsonWriteContext3;
                return this;
            }
            this.setHighestNonEscapedChar(127);
            return this;
        }
        this._cfgNumbersAsStrings = true;
        return this;
    }

    public abstract void flush();

    public com.fasterxml.jackson.core.ObjectCodec getCodec() {
        return this._objectCodec;
    }

    public Object getCurrentValue() {
        com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext = this._writeContext;
        return jsonWriteContext.getCurrentValue();
    }

    public int getFeatureMask() {
        return this._features;
    }

    public com.fasterxml.jackson.core.JsonStreamContext getOutputContext() {
        com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext = this._writeContext;
        return jsonWriteContext;
    }

    public boolean isClosed() {
        return this._closed;
    }

    public final boolean isEnabled(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        int value = this._features;
        int value2 = feature.getMask();
        int value3 = (value2 & value);
        if (value3 == 0) {
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.core.JsonGenerator overrideStdFeatures(int value, int value2) {
        int value3 = this._features;
        int value4 = ~value2;
        int value5 = (value4 & value3);
        int value6 = (value & value2);
        int value7 = (value6 | value5);
        int value8 = (value3 ^ value7);
        if (value8 == 0) {
            return this;
        }
        this._features = value7;
        this._checkStdFeatureChanges(value7, value8);
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator setCodec(com.fasterxml.jackson.core.ObjectCodec objectCodec) {
        this._objectCodec = objectCodec;
        return this;
    }

    public void setCurrentValue(Object object) {
        com.fasterxml.jackson.core.json.JsonWriteContext jsonWriteContext = this._writeContext;
        if (jsonWriteContext == null) {
            return;
        }
        jsonWriteContext.setCurrentValue(object);
    }

    public com.fasterxml.jackson.core.JsonGenerator setFeatureMask(int value) {
        int value2 = this._features;
        int value3 = (value2 ^ value);
        this._features = value;
        if (value3 == 0) {
            return this;
        }
        this._checkStdFeatureChanges(value, value3);
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator useDefaultPrettyPrinter() {
        com.fasterxml.jackson.core.PrettyPrinter prettyPrinter = this.getPrettyPrinter();
        if (prettyPrinter == null) {
            com.fasterxml.jackson.core.PrettyPrinter prettyPrinter2 = this._constructDefaultPrettyPrinter();
            return this.setPrettyPrinter(prettyPrinter2);
        }
        return this;
    }

    public com.fasterxml.jackson.core.Version version() {
        return com.fasterxml.jackson.core.json.PackageVersion.VERSION;
    }

    public int writeBinary(com.fasterxml.jackson.core.Base64Variant base64Variant, java.io.InputStream inputStream, int value) {
        this._reportUnsupportedOperation();
        return 0;
    }

    public void writeFieldName(com.fasterxml.jackson.core.SerializableString serializableString) {
        String text = serializableString.getValue();
        this.writeFieldName(text);
    }

    public void writeObject(Object object) {
        if (object != null) {
            com.fasterxml.jackson.core.ObjectCodec objectCodec = this._objectCodec;
            if (objectCodec == null) {
                this._writeSimpleObject(object);
                return;
            }
            objectCodec.writeValue((com.fasterxml.jackson.core.JsonGenerator) this, object);
            return;
        }
        this.writeNull();
    }

    public void writeRawValue(com.fasterxml.jackson.core.SerializableString serializableString) {
        this._verifyValueWrite("write raw value");
        this.writeRaw(serializableString);
    }

    public void writeRawValue(String text) {
        this._verifyValueWrite("write raw value");
        this.writeRaw(text);
    }

    public void writeRawValue(String text, int value, int value2) {
        this._verifyValueWrite("write raw value");
        this.writeRaw(text, value, value2);
    }

    public void writeRawValue(char[] array, int value, int value2) {
        this._verifyValueWrite("write raw value");
        this.writeRaw(array, value, value2);
    }

    public void writeStartObject(Object object) {
        this.writeStartObject();
        if (object == null) {
            return;
        }
        this.setCurrentValue(object);
    }

    public void writeString(com.fasterxml.jackson.core.SerializableString serializableString) {
        String text = serializableString.getValue();
        this.writeString(text);
    }

    public void writeTree(com.fasterxml.jackson.core.TreeNode treeNode) {
        if (treeNode != null) {
            com.fasterxml.jackson.core.ObjectCodec objectCodec = this._objectCodec;
            if (objectCodec == null) {
                IllegalStateException illegalStateException = new IllegalStateException("No ObjectCodec defined");
                throw illegalStateException;
            }
            objectCodec.writeValue((com.fasterxml.jackson.core.JsonGenerator) this, (Object) treeNode);
            return;
        }
        this.writeNull();
    }
}
