package com.fasterxml.jackson.databind.ser.std;

/** NumberSerializer.java */
final class NumberSerializer$BigDecimalAsStringSerializer extends com.fasterxml.jackson.databind.ser.std.ToStringSerializerBase {
    static final com.fasterxml.jackson.databind.ser.std.NumberSerializer$BigDecimalAsStringSerializer BD_INSTANCE;

    static {
        com.fasterxml.jackson.databind.ser.std.NumberSerializer$BigDecimalAsStringSerializer bigDecimalAsStringSerializer = new com.fasterxml.jackson.databind.ser.std.NumberSerializer$BigDecimalAsStringSerializer();
        BD_INSTANCE = bigDecimalAsStringSerializer;
    }

    public NumberSerializer$BigDecimalAsStringSerializer() {
        super(java.math.BigDecimal.class);
    }

    public boolean _verifyBigDecimalRange(com.fasterxml.jackson.core.JsonGenerator jsonGenerator, java.math.BigDecimal bigDecimal) {
        int value = bigDecimal.scale();
        if (value < -9999) {
            return false;
        }
        if (value > 9999) {
            return false;
        }
        return true;
    }

    public boolean isEmpty(com.fasterxml.jackson.databind.SerializerProvider serializerProvider, Object object) {
        return false;
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.core.JsonGenerator$Feature feature = com.fasterxml.jackson.core.JsonGenerator$Feature.WRITE_BIGDECIMAL_AS_PLAIN;
        boolean flag = jsonGenerator.isEnabled(feature);
        if (!flag) {
            String text = object.toString();
            jsonGenerator.writeString(text);
            return;
        }
        java.math.BigDecimal bigDecimal = (java.math.BigDecimal) object;
        boolean flag2 = this._verifyBigDecimalRange(jsonGenerator, bigDecimal);
        if (flag2) {
            String text2 = bigDecimal.toPlainString();
            jsonGenerator.writeString(text2);
            return;
        }
        int value = bigDecimal.scale();
        Integer integer = Integer.valueOf(value);
        Integer integer2 = Integer.valueOf(9999);
        Integer integer3 = Integer.valueOf(9999);
        Object[] array = new Object[] {integer, integer2, integer3};
        String text3 = String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", array);
        Object[] array2 = new Object[0];
        serializerProvider.reportMappingProblem(text3, array2);
        String text4 = bigDecimal.toPlainString();
        jsonGenerator.writeString(text4);
    }

    public String valueToString(Object object) {
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }
}
