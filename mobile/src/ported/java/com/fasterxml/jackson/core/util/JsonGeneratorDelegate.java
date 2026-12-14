package com.fasterxml.jackson.core.util;

/** JsonGeneratorDelegate.java */
public class JsonGeneratorDelegate extends com.fasterxml.jackson.core.JsonGenerator {
    protected com.fasterxml.jackson.core.JsonGenerator delegate;
    protected boolean delegateCopyMethods;

    public JsonGeneratorDelegate(com.fasterxml.jackson.core.JsonGenerator jsonGenerator) {
        this(jsonGenerator, true);
    }

    public JsonGeneratorDelegate(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, boolean flag) {
        super();
        this.delegate = jsonGenerator;
        this.delegateCopyMethods = flag;
    }

    public boolean canOmitFields() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.canOmitFields();
    }

    public boolean canUseSchema(com.fasterxml.jackson.core.FormatSchema formatSchema) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.canUseSchema(formatSchema);
    }

    public boolean canWriteBinaryNatively() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.canWriteBinaryNatively();
    }

    public boolean canWriteFormattedNumbers() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.canWriteFormattedNumbers();
    }

    public boolean canWriteObjectId() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.canWriteObjectId();
    }

    public boolean canWriteTypeId() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.canWriteTypeId();
    }

    public void close() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.close();
    }

    public void copyCurrentEvent(com.fasterxml.jackson.core.JsonParser jsonParser) {
        boolean flag = this.delegateCopyMethods;
        if (!flag) {
            super.copyCurrentEvent(jsonParser);
            return;
        }
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.copyCurrentEvent(jsonParser);
    }

    public void copyCurrentStructure(com.fasterxml.jackson.core.JsonParser jsonParser) {
        boolean flag = this.delegateCopyMethods;
        if (!flag) {
            super.copyCurrentStructure(jsonParser);
            return;
        }
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.copyCurrentStructure(jsonParser);
    }

    public com.fasterxml.jackson.core.JsonGenerator delegate() {
        return this.delegate;
    }

    public com.fasterxml.jackson.core.JsonGenerator disable(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.disable(feature);
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator enable(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.enable(feature);
        return this;
    }

    public void flush() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.flush();
    }

    public com.fasterxml.jackson.core.io.CharacterEscapes getCharacterEscapes() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getCharacterEscapes();
    }

    public com.fasterxml.jackson.core.ObjectCodec getCodec() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getCodec();
    }

    public Object getCurrentValue() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getCurrentValue();
    }

    public com.fasterxml.jackson.core.JsonGenerator getDelegate() {
        return this.delegate;
    }

    public int getFeatureMask() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getFeatureMask();
    }

    public int getHighestEscapedChar() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getHighestEscapedChar();
    }

    public int getOutputBuffered() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getOutputBuffered();
    }

    public com.fasterxml.jackson.core.JsonStreamContext getOutputContext() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getOutputContext();
    }

    public Object getOutputTarget() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getOutputTarget();
    }

    public com.fasterxml.jackson.core.PrettyPrinter getPrettyPrinter() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getPrettyPrinter();
    }

    public com.fasterxml.jackson.core.FormatSchema getSchema() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getSchema();
    }

    public com.fasterxml.jackson.core.util.JacksonFeatureSet getWriteCapabilities() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.getWriteCapabilities();
    }

    public boolean isClosed() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.isClosed();
    }

    public boolean isEnabled(com.fasterxml.jackson.core.JsonGenerator$Feature feature) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.isEnabled(feature);
    }

    public com.fasterxml.jackson.core.JsonGenerator overrideFormatFeatures(int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.overrideFormatFeatures(value, value2);
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator overrideStdFeatures(int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.overrideStdFeatures(value, value2);
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator setCharacterEscapes(com.fasterxml.jackson.core.io.CharacterEscapes characterEscapes) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.setCharacterEscapes(characterEscapes);
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator setCodec(com.fasterxml.jackson.core.ObjectCodec objectCodec) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.setCodec(objectCodec);
        return this;
    }

    public void setCurrentValue(Object object) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.setCurrentValue(object);
    }

    public com.fasterxml.jackson.core.JsonGenerator setFeatureMask(int value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.setFeatureMask(value);
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator setHighestNonEscapedChar(int value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.setHighestNonEscapedChar(value);
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator setPrettyPrinter(com.fasterxml.jackson.core.PrettyPrinter prettyPrinter) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.setPrettyPrinter(prettyPrinter);
        return this;
    }

    public com.fasterxml.jackson.core.JsonGenerator setRootValueSeparator(com.fasterxml.jackson.core.SerializableString serializableString) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.setRootValueSeparator(serializableString);
        return this;
    }

    public void setSchema(com.fasterxml.jackson.core.FormatSchema formatSchema) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.setSchema(formatSchema);
    }

    public com.fasterxml.jackson.core.JsonGenerator useDefaultPrettyPrinter() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.useDefaultPrettyPrinter();
        return this;
    }

    public com.fasterxml.jackson.core.Version version() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.version();
    }

    public void writeArray(double[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeArray(array, value, value2);
    }

    public void writeArray(int[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeArray(array, value, value2);
    }

    public void writeArray(long[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeArray(array, value, value2);
    }

    public void writeArray(String[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeArray(array, value, value2);
    }

    public int writeBinary(com.fasterxml.jackson.core.Base64Variant base64Variant, java.io.InputStream inputStream, int value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        return jsonGenerator.writeBinary(base64Variant, inputStream, value);
    }

    public void writeBinary(com.fasterxml.jackson.core.Base64Variant base64Variant, byte[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeBinary(base64Variant, array, value, value2);
    }

    public void writeBoolean(boolean flag) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeBoolean(flag);
    }

    public void writeEmbeddedObject(Object object) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeEmbeddedObject(object);
    }

    public void writeEndArray() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeEndArray();
    }

    public void writeEndObject() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeEndObject();
    }

    public void writeFieldId(long value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeFieldId(value);
    }

    public void writeFieldName(com.fasterxml.jackson.core.SerializableString serializableString) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeFieldName(serializableString);
    }

    public void writeFieldName(String text) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeFieldName(text);
    }

    public void writeNull() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeNull();
    }

    public void writeNumber(double value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeNumber(value);
    }

    public void writeNumber(float value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeNumber(value);
    }

    public void writeNumber(int value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeNumber(value);
    }

    public void writeNumber(long value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeNumber(value);
    }

    public void writeNumber(String text) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeNumber(text);
    }

    public void writeNumber(java.math.BigDecimal bigDecimal) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeNumber(bigDecimal);
    }

    public void writeNumber(java.math.BigInteger bigInteger) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeNumber(bigInteger);
    }

    public void writeNumber(short value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeNumber(value);
    }

    public void writeNumber(char[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeNumber(array, value, value2);
    }

    public void writeObject(Object object) {
        boolean flag = this.delegateCopyMethods;
        if (!flag) {
            if (object != null) {
                com.fasterxml.jackson.core.ObjectCodec objectCodec = this.getCodec();
                if (objectCodec == null) {
                    this._writeSimpleObject(object);
                    return;
                }
                objectCodec.writeValue((com.fasterxml.jackson.core.JsonGenerator) this, object);
                return;
            }
            this.writeNull();
            return;
        }
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeObject(object);
    }

    public void writeObjectId(Object object) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeObjectId(object);
    }

    public void writeObjectRef(Object object) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeObjectRef(object);
    }

    public void writeOmittedField(String text) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeOmittedField(text);
    }

    public void writeRaw(char value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeRaw(value);
    }

    public void writeRaw(com.fasterxml.jackson.core.SerializableString serializableString) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeRaw(serializableString);
    }

    public void writeRaw(String text) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeRaw(text);
    }

    public void writeRaw(String text, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeRaw(text, value, value2);
    }

    public void writeRaw(char[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeRaw(array, value, value2);
    }

    public void writeRawUTF8String(byte[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeRawUTF8String(array, value, value2);
    }

    public void writeRawValue(String text) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeRawValue(text);
    }

    public void writeRawValue(String text, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeRawValue(text, value, value2);
    }

    public void writeRawValue(char[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeRawValue(array, value, value2);
    }

    public void writeStartArray() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeStartArray();
    }

    public void writeStartArray(int value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeStartArray(value);
    }

    public void writeStartArray(Object object) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeStartArray(object);
    }

    public void writeStartArray(Object object, int value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeStartArray(object, value);
    }

    public void writeStartObject() {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeStartObject();
    }

    public void writeStartObject(Object object) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeStartObject(object);
    }

    public void writeStartObject(Object object, int value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeStartObject(object, value);
    }

    public void writeString(com.fasterxml.jackson.core.SerializableString serializableString) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeString(serializableString);
    }

    public void writeString(java.io.Reader reader, int value) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeString(reader, value);
    }

    public void writeString(String text) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeString(text);
    }

    public void writeString(char[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeString(array, value, value2);
    }

    public void writeTree(com.fasterxml.jackson.core.TreeNode treeNode) {
        boolean flag = this.delegateCopyMethods;
        if (!flag) {
            if (treeNode != null) {
                com.fasterxml.jackson.core.ObjectCodec objectCodec = this.getCodec();
                if (objectCodec == null) {
                    IllegalStateException illegalStateException = new IllegalStateException("No ObjectCodec defined");
                    throw illegalStateException;
                }
                objectCodec.writeTree((com.fasterxml.jackson.core.JsonGenerator) this, treeNode);
                return;
            }
            this.writeNull();
            return;
        }
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeTree(treeNode);
    }

    public void writeTypeId(Object object) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeTypeId(object);
    }

    public void writeUTF8String(byte[] array, int value, int value2) {
        com.fasterxml.jackson.core.JsonGenerator jsonGenerator = this.delegate;
        jsonGenerator.writeUTF8String(array, value, value2);
    }
}
