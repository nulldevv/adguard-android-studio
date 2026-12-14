package com.fasterxml.jackson.databind.deser.std;

/** JsonLocationInstantiator.java */
public class JsonLocationInstantiator extends com.fasterxml.jackson.databind.deser.ValueInstantiator$Base {
    private static final long serialVersionUID = 1L;

    public JsonLocationInstantiator() {
        super(com.fasterxml.jackson.core.JsonLocation.class);
    }

    private static final int _int(Object object) {
        if (object != null) {
            Number number = (Number) object;
            return number.intValue();
        }
        return 0;
    }

    private static final long _long(Object object) {
        if (object != null) {
            Number number = (Number) object;
            return number.longValue();
        }
        return 0L;
    }

    private static com.fasterxml.jackson.databind.deser.CreatorProperty creatorProp(String text, com.fasterxml.jackson.databind.JavaType javaType, int value) {
        com.fasterxml.jackson.databind.PropertyName propertyName = com.fasterxml.jackson.databind.PropertyName.construct(text);
        com.fasterxml.jackson.databind.PropertyMetadata propertyMetadata = com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED;
        return com.fasterxml.jackson.databind.deser.CreatorProperty.construct(propertyName, javaType, (com.fasterxml.jackson.databind.PropertyName) null, (com.fasterxml.jackson.databind.jsontype.TypeDeserializer) null, (com.fasterxml.jackson.databind.util.Annotations) null, (com.fasterxml.jackson.databind.introspect.AnnotatedParameter) null, value, (com.fasterxml.jackson.annotation.JacksonInject$Value) null, propertyMetadata);
    }

    public boolean canCreateFromObjectWith() {
        return true;
    }

    public Object createFromObjectWith(com.fasterxml.jackson.databind.DeserializationContext deserializationContext, Object[] array) {
        Object object = array[0];
        Object object2 = array[1];
        long value = com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator._long(object2);
        Object object3 = array[2];
        long value2 = com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator._long(object3);
        Object object4 = array[3];
        int value3 = com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator._int(object4);
        Object object5 = array[4];
        int value4 = com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator._int(object5);
        com.fasterxml.jackson.core.JsonLocation jsonLocation = new com.fasterxml.jackson.core.JsonLocation(object, value, value2, value3, value4);
        return jsonLocation;
    }

    public com.fasterxml.jackson.databind.deser.SettableBeanProperty[] getFromObjectArguments(com.fasterxml.jackson.databind.DeserializationConfig deserializationConfig) {
        Class type = Integer.TYPE;
        com.fasterxml.jackson.databind.JavaType javaType = ((com.fasterxml.jackson.databind.cfg.MapperConfig) deserializationConfig).constructType(type);
        Class type2 = Long.TYPE;
        com.fasterxml.jackson.databind.JavaType javaType2 = ((com.fasterxml.jackson.databind.cfg.MapperConfig) deserializationConfig).constructType(type2);
        Class type3 = Object.class;
        com.fasterxml.jackson.databind.JavaType javaType3 = ((com.fasterxml.jackson.databind.cfg.MapperConfig) deserializationConfig).constructType(type3);
        com.fasterxml.jackson.databind.deser.CreatorProperty creatorProperty = com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator.creatorProp("sourceRef", javaType3, 0);
        com.fasterxml.jackson.databind.deser.CreatorProperty creatorProperty2 = com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator.creatorProp("byteOffset", javaType2, 1);
        com.fasterxml.jackson.databind.deser.CreatorProperty creatorProperty3 = com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator.creatorProp("charOffset", javaType2, 2);
        com.fasterxml.jackson.databind.deser.CreatorProperty creatorProperty4 = com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator.creatorProp("lineNr", javaType, 3);
        com.fasterxml.jackson.databind.deser.CreatorProperty creatorProperty5 = com.fasterxml.jackson.databind.deser.std.JsonLocationInstantiator.creatorProp("columnNr", javaType, 4);
        com.fasterxml.jackson.databind.deser.SettableBeanProperty[] array = new com.fasterxml.jackson.databind.deser.SettableBeanProperty[5];
        array[0] = creatorProperty;
        array[1] = creatorProperty2;
        array[2] = creatorProperty3;
        array[3] = creatorProperty4;
        array[4] = creatorProperty5;
        return array;
    }
}
