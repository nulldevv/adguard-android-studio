package lowered.com.fasterxml.jackson.databind.deser.std;

/** com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer */
public final class NumberDeserializers$PrimitiveOrWrapperDeserializer {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Object; */
    public Object _emptyValue;
    /** Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public Object _logicalType;
    /** Ljava/lang/Object; */
    public Object _nullValue;
    public boolean _primitive;

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/LogicalType;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._logicalType = arg2;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._nullValue = arg3;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._emptyValue = arg4;
        iA1 = ((api.java.lang.Class) arg1).isPrimitive();
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive = iA1;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.type.LogicalType.OtherScalar;
        ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self).$init(arg1, o0, arg2, arg3);
        return;
    }

    /** getEmptyValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getEmptyValue(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._emptyValue;
        return arg1;
    }

    /** getNullAccessPattern()Lcom/fasterxml/jackson/databind/util/AccessPattern; */
    public static Object getNullAccessPattern(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.DYNAMIC;
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._nullValue;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.ALWAYS_NULL;
                    return o0;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.util.AccessPattern.CONSTANT;
                    return o0;
            }
        }
    }

    /** getNullValue(Lcom/fasterxml/jackson/databind/DeserializationContext;)Ljava/lang/Object; */
    public static Object getNullValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._primitive;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES;
                    i0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).isEnabled$2(o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.std.StdDeserializer) self).handledType();
                    o0 = ((api.java.lang.Class) o0).$toString();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0};
                    o1 = "Cannot map `null` into type %s (set DeserializationConfig.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES to \'false\' to allow)";
                    ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportInputMismatch$4(self, o1, o0);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._nullValue;
                    return arg1;
            }
        }
    }

    /** logicalType()Lcom/fasterxml/jackson/databind/type/LogicalType; */
    public static Object logicalType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.std.NumberDeserializers$PrimitiveOrWrapperDeserializer) self)._logicalType;
        return o0;
    }
}
