package com.fasterxml.jackson.databind.jsontype;

/** TypeDeserializer.java */
public abstract class TypeDeserializer {
    public TypeDeserializer() {}

    public static Object deserializeIfNatural(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, com.fasterxml.jackson.databind.JavaType javaType) {
        Class type = javaType.getRawClass();
        return com.fasterxml.jackson.databind.jsontype.TypeDeserializer.deserializeIfNatural(jsonParser, deserializationContext, type);
    }

    public static Object deserializeIfNatural(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Class type) {
        com.fasterxml.jackson.core.JsonToken jsonToken = jsonParser.currentToken();
        if (jsonToken != null) {
            int[] array = com.fasterxml.jackson.databind.jsontype.TypeDeserializer$1.$SwitchMap$com$fasterxml$jackson$core$JsonToken;
            int value = ((Enum) jsonToken).ordinal();
            int value2 = array[value];
            if (value2 == 1) {
                Class type2 = String.class;
                boolean flag = type.isAssignableFrom(type2);
                if (!flag) {
                    return null;
                }
                String text = jsonParser.getText();
                return text;
            }
            if (value2 == 2) {
                Class type3 = Integer.class;
                boolean flag2 = type.isAssignableFrom(type3);
                if (!flag2) {
                    return null;
                }
                int value3 = jsonParser.getIntValue();
                Integer integer = Integer.valueOf(value3);
                return integer;
            }
            if (value2 == 3) {
                Class type4 = Double.class;
                boolean flag3 = type.isAssignableFrom(type4);
                if (!flag3) {
                    return null;
                }
                double value4 = jsonParser.getDoubleValue();
                Double item = Double.valueOf(value4);
                return item;
            }
            Class type5 = Boolean.class;
            if (value2 == 4) {
                boolean flag4 = type.isAssignableFrom(type5);
                if (!flag4) {
                    return null;
                }
                Boolean item2 = Boolean.TRUE;
                return item2;
            }
            if (value2 == 5) {
                boolean flag5 = type.isAssignableFrom(type5);
                if (!flag5) {
                    return null;
                }
                Boolean item3 = Boolean.FALSE;
                return item3;
            }
            return null;
        }
        return null;
    }

    public abstract Object deserializeTypedFromAny(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext);

    public abstract Object deserializeTypedFromArray(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext);

    public abstract Object deserializeTypedFromObject(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext);

    public abstract Object deserializeTypedFromScalar(com.fasterxml.jackson.core.JsonParser jsonParser, com.fasterxml.jackson.databind.DeserializationContext deserializationContext);

    public abstract com.fasterxml.jackson.databind.jsontype.TypeDeserializer forProperty(com.fasterxml.jackson.databind.BeanProperty beanProperty);

    public abstract Class getDefaultImpl();

    public abstract String getPropertyName();

    public abstract com.fasterxml.jackson.databind.jsontype.TypeIdResolver getTypeIdResolver();

    public abstract com.fasterxml.jackson.annotation.JsonTypeInfo$As getTypeInclusion();

    public boolean hasDefaultImpl() {
        Class type = this.getDefaultImpl();
        if (type == null) {
            return false;
        }
        return true;
    }
}
