package com.fasterxml.jackson.databind.ser.std;

/** StdKeySerializers.java */
public class StdKeySerializers$EnumKeySerializer extends com.fasterxml.jackson.databind.ser.std.StdSerializer {
    protected final com.fasterxml.jackson.databind.util.EnumValues _values;

    public StdKeySerializers$EnumKeySerializer(Class type, com.fasterxml.jackson.databind.util.EnumValues enumValues) {
        super(type, false);
        this._values = enumValues;
    }

    public static com.fasterxml.jackson.databind.ser.std.StdKeySerializers$EnumKeySerializer construct(Class type, com.fasterxml.jackson.databind.util.EnumValues enumValues) {
        return new com.fasterxml.jackson.databind.ser.std.StdKeySerializers$EnumKeySerializer(type, enumValues);
    }

    public void serialize(Object object, com.fasterxml.jackson.core.JsonGenerator jsonGenerator, com.fasterxml.jackson.databind.SerializerProvider serializerProvider) {
        com.fasterxml.jackson.databind.SerializationFeature serializationFeature = com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUMS_USING_TO_STRING;
        boolean flag = serializerProvider.isEnabled(serializationFeature);
        if (!flag) {
            Enum item = (Enum) object;
            com.fasterxml.jackson.databind.SerializationFeature serializationFeature2 = com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUM_KEYS_USING_INDEX;
            boolean flag2 = serializerProvider.isEnabled(serializationFeature2);
            if (!flag2) {
                com.fasterxml.jackson.databind.util.EnumValues enumValues = this._values;
                com.fasterxml.jackson.core.SerializableString serializableString = enumValues.serializedValueFor(item);
                jsonGenerator.writeFieldName(serializableString);
                return;
            }
            int value = item.ordinal();
            String text = String.valueOf(value);
            jsonGenerator.writeFieldName(text);
            return;
        }
        String text2 = object.toString();
        jsonGenerator.writeFieldName(text2);
    }
}
