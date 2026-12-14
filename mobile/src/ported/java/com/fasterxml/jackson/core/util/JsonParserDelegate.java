package com.fasterxml.jackson.core.util;

/** JsonParserDelegate.java */
public class JsonParserDelegate extends com.fasterxml.jackson.core.JsonParser {
    protected com.fasterxml.jackson.core.JsonParser delegate;

    public JsonParserDelegate(com.fasterxml.jackson.core.JsonParser jsonParser) {
        super();
        this.delegate = jsonParser;
    }

    public boolean canReadObjectId() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.canReadObjectId();
    }

    public boolean canReadTypeId() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.canReadTypeId();
    }

    public boolean canUseSchema(com.fasterxml.jackson.core.FormatSchema formatSchema) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.canUseSchema(formatSchema);
    }

    public void clearCurrentToken() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.clearCurrentToken();
    }

    public void close() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.close();
    }

    public com.fasterxml.jackson.core.JsonToken currentToken() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.currentToken();
    }

    public int currentTokenId() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.currentTokenId();
    }

    public com.fasterxml.jackson.core.JsonParser delegate() {
        return this.delegate;
    }

    public com.fasterxml.jackson.core.JsonParser disable(com.fasterxml.jackson.core.JsonParser$Feature feature) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.disable(feature);
        return this;
    }

    public com.fasterxml.jackson.core.JsonParser enable(com.fasterxml.jackson.core.JsonParser$Feature feature) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.enable(feature);
        return this;
    }

    public void finishToken() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.finishToken();
    }

    public java.math.BigInteger getBigIntegerValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getBigIntegerValue();
    }

    public byte[] getBinaryValue(com.fasterxml.jackson.core.Base64Variant base64Variant) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getBinaryValue(base64Variant);
    }

    public boolean getBooleanValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getBooleanValue();
    }

    public byte getByteValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getByteValue();
    }

    public com.fasterxml.jackson.core.ObjectCodec getCodec() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getCodec();
    }

    public com.fasterxml.jackson.core.JsonLocation getCurrentLocation() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getCurrentLocation();
    }

    public String getCurrentName() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getCurrentName();
    }

    public com.fasterxml.jackson.core.JsonToken getCurrentToken() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getCurrentToken();
    }

    public int getCurrentTokenId() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getCurrentTokenId();
    }

    public Object getCurrentValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getCurrentValue();
    }

    public java.math.BigDecimal getDecimalValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getDecimalValue();
    }

    public double getDoubleValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getDoubleValue();
    }

    public Object getEmbeddedObject() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getEmbeddedObject();
    }

    public int getFeatureMask() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getFeatureMask();
    }

    public float getFloatValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getFloatValue();
    }

    public Object getInputSource() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getInputSource();
    }

    public int getIntValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getIntValue();
    }

    public com.fasterxml.jackson.core.JsonToken getLastClearedToken() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getLastClearedToken();
    }

    public long getLongValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getLongValue();
    }

    public com.fasterxml.jackson.core.JsonParser$NumberType getNumberType() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getNumberType();
    }

    public Number getNumberValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getNumberValue();
    }

    public Number getNumberValueExact() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getNumberValueExact();
    }

    public Object getObjectId() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getObjectId();
    }

    public com.fasterxml.jackson.core.JsonStreamContext getParsingContext() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getParsingContext();
    }

    public com.fasterxml.jackson.core.util.JacksonFeatureSet getReadCapabilities() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getReadCapabilities();
    }

    public com.fasterxml.jackson.core.FormatSchema getSchema() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getSchema();
    }

    public short getShortValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getShortValue();
    }

    public int getText(java.io.Writer writer) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getText(writer);
    }

    public String getText() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getText();
    }

    public char[] getTextCharacters() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getTextCharacters();
    }

    public int getTextLength() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getTextLength();
    }

    public int getTextOffset() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getTextOffset();
    }

    public com.fasterxml.jackson.core.JsonLocation getTokenLocation() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getTokenLocation();
    }

    public Object getTypeId() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getTypeId();
    }

    public boolean getValueAsBoolean() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getValueAsBoolean();
    }

    public boolean getValueAsBoolean(boolean flag) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getValueAsBoolean(flag);
    }

    public double getValueAsDouble() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getValueAsDouble();
    }

    public double getValueAsDouble(double value) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getValueAsDouble(value);
    }

    public int getValueAsInt() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getValueAsInt();
    }

    public int getValueAsInt(int value) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getValueAsInt(value);
    }

    public long getValueAsLong() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getValueAsLong();
    }

    public long getValueAsLong(long value) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getValueAsLong(value);
    }

    public String getValueAsString() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getValueAsString();
    }

    public String getValueAsString(String text) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.getValueAsString(text);
    }

    public boolean hasCurrentToken() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.hasCurrentToken();
    }

    public boolean hasTextCharacters() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.hasTextCharacters();
    }

    public boolean hasToken(com.fasterxml.jackson.core.JsonToken jsonToken) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.hasToken(jsonToken);
    }

    public boolean hasTokenId(int value) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.hasTokenId(value);
    }

    public boolean isClosed() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.isClosed();
    }

    public boolean isEnabled(com.fasterxml.jackson.core.JsonParser$Feature feature) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.isEnabled(feature);
    }

    public boolean isExpectedNumberIntToken() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.isExpectedNumberIntToken();
    }

    public boolean isExpectedStartArrayToken() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.isExpectedStartArrayToken();
    }

    public boolean isExpectedStartObjectToken() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.isExpectedStartObjectToken();
    }

    public boolean isNaN() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.isNaN();
    }

    public com.fasterxml.jackson.core.JsonToken nextToken() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.nextToken();
    }

    public com.fasterxml.jackson.core.JsonToken nextValue() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.nextValue();
    }

    public void overrideCurrentName(String text) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.overrideCurrentName(text);
    }

    public com.fasterxml.jackson.core.JsonParser overrideFormatFeatures(int value, int value2) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.overrideFormatFeatures(value, value2);
        return this;
    }

    public com.fasterxml.jackson.core.JsonParser overrideStdFeatures(int value, int value2) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.overrideStdFeatures(value, value2);
        return this;
    }

    public int readBinaryValue(com.fasterxml.jackson.core.Base64Variant base64Variant, java.io.OutputStream outputStream) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.readBinaryValue(base64Variant, outputStream);
    }

    public boolean requiresCustomCodec() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.requiresCustomCodec();
    }

    public void setCodec(com.fasterxml.jackson.core.ObjectCodec objectCodec) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.setCodec(objectCodec);
    }

    public void setCurrentValue(Object object) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.setCurrentValue(object);
    }

    public com.fasterxml.jackson.core.JsonParser setFeatureMask(int value) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.setFeatureMask(value);
        return this;
    }

    public void setSchema(com.fasterxml.jackson.core.FormatSchema formatSchema) {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.setSchema(formatSchema);
    }

    public com.fasterxml.jackson.core.JsonParser skipChildren() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        jsonParser.skipChildren();
        return this;
    }

    public com.fasterxml.jackson.core.Version version() {
        com.fasterxml.jackson.core.JsonParser jsonParser = this.delegate;
        return jsonParser.version();
    }
}
