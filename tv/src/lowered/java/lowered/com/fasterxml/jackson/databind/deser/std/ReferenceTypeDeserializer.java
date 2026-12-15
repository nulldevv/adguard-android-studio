package lowered.com.fasterxml.jackson.databind.deser.std;

/** ReferenceTypeDeserializer.java (com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) */
public abstract class ReferenceTypeDeserializer {
    public static final long serialVersionUID = 2L;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _fullType;
    /** Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public Object _valueDeserializer;
    /** Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public Object _valueInstantiator;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public Object _valueTypeDeserializer;

    /** getNullValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public abstract Object getNullValue(Object arg1);

    /** getReferenced(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object getReferenced(Object arg1);

    /** referenceValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object referenceValue(Object arg1);

    /** updateReference(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object updateReference(Object arg1, Object arg2);

    /** withResolved(Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/deser/std/ReferenceTypeDeserializer; */
    public abstract Object withResolved(Object arg1, Object arg2);

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/deser/ValueInstantiator;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueInstantiator = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._fullType = arg1;
        ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer = arg4;
        ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueTypeDeserializer = arg3;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;Lcom/fasterxml/jackson/databind/JsonDeserializer;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).$init(arg1, o0, arg2, arg3);
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._fullType;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getReferencedType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).findContextualValueDeserializer(o0, arg2);
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._fullType;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getReferencedType();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).handleSecondaryContextualization(o0, arg2, o1);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueTypeDeserializer;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) o0).forProperty(arg2);
                case 5:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    if (arg1 != arg2) { block = 8; continue; }
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueTypeDeserializer;
                    if (o0 != arg2) { block = 8; continue; }
                case 7:
                    return self;
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).withResolved(o0, arg1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object deserialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueInstantiator;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.ValueInstantiator) o0).createUsingDefault(arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).deserialize(arg1, arg2, o0);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueTypeDeserializer;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    block = 5; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o0);
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).referenceValue(arg1);
                    return arg1;
            }
        }
    }

    /** deserialize(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object deserialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).supportsUpdate(o1);
                    o1 = api.java.lang.Boolean.FALSE;
                    i0 = ((api.java.lang.Boolean) o0).$equals(o1);
                    if (i0 != 0) { block = 9; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueTypeDeserializer;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 9; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).getReferenced(arg3);
                    if (o0 != null) { block = 8; continue; }
                case 4:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueTypeDeserializer;
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg3).deserialize(arg1, arg2);
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserializeWithType(arg1, arg2, arg3);
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).referenceValue(arg1);
                    return arg1;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserialize(arg1, arg2, o0);
                    block = 12; continue;
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueTypeDeserializer;
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).deserialize(arg1, arg2);
                    block = 12; continue;
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o1).deserializeWithType(arg1, arg2, o0);
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).updateReference(arg3, arg1);
                    return arg1;
            }
        }
    }

    /** deserializeWithType(Lcom/fasterxml/jackson/core/JsonParser;Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer;)Ljava/lang/Object; */
    public static Object deserializeWithType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.com.fasterxml.jackson.core.JsonToken.VALUE_NULL;
                    iA3 = ((api.com.fasterxml.jackson.core.JsonParser) arg1).hasToken(arg3);
                    if (iA3 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).getNullValue(arg2);
                    return arg1;
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueTypeDeserializer;
                    if (arg3 != null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).deserialize(arg1, arg2);
                    return arg1;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeDeserializer) arg3).deserializeTypedFromAny(arg1, arg2);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).referenceValue(arg1);
                    return arg1;
            }
        }
    }

    /** getEmptyAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getEmptyAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.DYNAMIC;
        return o0;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self).getNullValue(arg1);
        return arg1;
    }

    /** getNullAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getNullAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.DYNAMIC;
        return o0;
    }

    /** getValueInstantiator()Lcom/fasterxml/jackson/databind/deser/ValueInstantiator; */
    public static Object getValueInstantiator(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueInstantiator;
        return o0;
    }

    /** getValueType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getValueType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._fullType;
        return o0;
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).logicalType();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) self).$parent$logicalType();
                    return o0;
            }
        }
    }

    /** supportsUpdate(Lcom/fasterxml/jackson/databind/DeserializationConfig;)Ljava/lang/Boolean; */
    public static Object supportsUpdate(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.ReferenceTypeDeserializer) self)._valueDeserializer;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) o0).supportsUpdate(arg1);
                case 3:
                    return arg1;
            }
        }
    }
}
