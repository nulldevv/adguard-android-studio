package lowered.com.fasterxml.jackson.databind.ser.std;

/** EnumSerializer.java (com.fasterxml.jackson.databind.ser.std.EnumSerializer) */
public final class EnumSerializer {
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Boolean; */
    public Object _serializeAsIndex;
    /** Lcom/fasterxml/jackson/databind/util/EnumValues; */
    public Object _values;

    /** <init>(Lcom/fasterxml/jackson/databind/util/EnumValues;Ljava/lang/Boolean;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.util.EnumValues) arg1).getEnumClass();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.StdScalarSerializer) self).$init(o0, i1);
        ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._values = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._serializeAsIndex = arg2;
        return;
    }

    /** _isShapeWrittenUsingIndex(Ljava/lang/Class;Lcom/fasterxml/jackson/annotation/JsonFormat$Value;ZLjava/lang/Boolean;)Ljava/lang/Boolean; */
    public static Object _isShapeWrittenUsingIndex(Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg2 = null;
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg2).getShape();
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    return arg4;
                case 5:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ANY;
                    if (arg2 == o0) { block = 20; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.SCALAR;
                    if (arg2 != o0) { block = 8; continue; }
                case 7:
                    block = 20; continue;
                case 8:
                    arg4 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.STRING;
                    if (arg2 == arg4) { block = 19; continue; }
                case 9:
                    arg4 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.NATURAL;
                    if (arg2 != arg4) { block = 11; continue; }
                case 10:
                    block = 19; continue;
                case 11:
                    iA3 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) arg2).isNumeric();
                    if (iA3 != 0) { block = 18; continue; }
                case 12:
                    arg4 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.ARRAY;
                    if (arg2 != arg4) { block = 14; continue; }
                case 13:
                    block = 18; continue;
                case 14:
                    arg4 = api.java.lang.IllegalArgumentException.$allocate();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    if (arg3 == 0) { block = 16; continue; }
                case 15:
                    oA2 = "class";
                    block = 17; continue;
                case 16:
                    oA2 = "property";
                case 17:
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg1, (api.java.lang.Object) oA2};
                    arg2 = "Unsupported serialization shape (%s) for Enum %s, not supported as %s annotation";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) arg4).$init(arg1);
                    throw (Throwable) arg4;
                case 18:
                    arg1 = api.java.lang.Boolean.TRUE;
                    return arg1;
                case 19:
                    arg1 = api.java.lang.Boolean.FALSE;
                    return arg1;
                case 20:
                    return arg4;
            }
        }
    }

    /** construct(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/annotation/JsonFormat$Value;)Lcom/fasterxml/jackson/databind/ser/std/EnumSerializer; */
    public static Object construct(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        arg2 = api.com.fasterxml.jackson.databind.util.EnumValues.constructFromName(arg2, arg1);
        iA2 = 1;
        i0 = 0;
        o0 = null;
        arg1 = api.com.fasterxml.jackson.databind.ser.std.EnumSerializer._isShapeWrittenUsingIndex(arg1, arg4, iA2, o0);
        arg3 = api.com.fasterxml.jackson.databind.ser.std.EnumSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) arg3).$init(arg2, arg1);
        return arg3;
    }

    /** _serializeAsIndex(Lcom/fasterxml/jackson/databind/SerializerProvider;)Z */
    public static int _serializeAsIndex(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._serializeAsIndex;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Boolean) o0).booleanValue();
                    return iA1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUMS_USING_INDEX;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled(o0);
                    return iA1;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    i1 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._serializeAsIndex(o0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.core.JsonParser$NumberType.INT;
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).visitIntFormat(arg1, arg2, o0);
                    return;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectStringFormat(arg2);
                    if (arg1 == null) { block = 12; continue; }
                case 3:
                    arg2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) arg2).$init();
                    if (o0 == null) { block = 8; continue; }
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUMS_USING_TO_STRING;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o0).isEnabled(o1);
                    if (i0 == 0) { block = 8; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._values;
                    o0 = ((api.com.fasterxml.jackson.databind.util.EnumValues) o0).enums();
                    o0 = ((api.java.util.List) o0).iterator();
                case 6:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 7:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Enum.class);
                    o1 = ((api.java.lang.Enum) o1).$toString();
                    ((api.java.util.Set) arg2).add(o1);
                    block = 6; continue;
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._values;
                    o0 = ((api.com.fasterxml.jackson.databind.util.EnumValues) o0).values();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 9:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.core.SerializableString.class);
                    o1 = ((api.com.fasterxml.jackson.core.SerializableString) o1).getValue();
                    ((api.java.util.Set) arg2).add(o1);
                    block = 9; continue;
                case 11:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) arg1).enumTypes(arg2);
                case 12:
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, o0);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._serializeAsIndex;
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.EnumSerializer._isShapeWrittenUsingIndex(arg2, arg1, i0, o1);
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._serializeAsIndex;
                    iA2 = api.java.util.Objects.$equals(arg1, arg2);
                    if (iA2 != 0) { block = 3; continue; }
                case 2:
                    arg2 = api.com.fasterxml.jackson.databind.ser.std.EnumSerializer.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._values;
                    ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) arg2).$init(o0, arg1);
                    return arg2;
                case 3:
                    return self;
            }
        }
    }

    /** getEnumValues()Lcom/fasterxml/jackson/databind/util/EnumValues; */
    public static Object getEnumValues(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._values;
        return o0;
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._serializeAsIndex(arg1);
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = "integer";
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1, i1);
                    return arg1;
                case 2:
                    o0 = "string";
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(o0, i1);
                    if (arg2 == null) { block = 7; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).constructType(arg2);
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isEnumType();
                    if (iA1 == 0) { block = 7; continue; }
                case 4:
                    arg1 = "enum";
                    arg1 = ((api.com.fasterxml.jackson.databind.node.ObjectNode) o0).putArray(arg1);
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._values;
                    arg2 = ((api.com.fasterxml.jackson.databind.util.EnumValues) arg2).values();
                    arg2 = ((api.java.util.Collection) arg2).iterator();
                case 5:
                    i1 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.util.Iterator) arg2).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.core.SerializableString.class);
                    o1 = ((api.com.fasterxml.jackson.core.SerializableString) o1).getValue();
                    ((api.com.fasterxml.jackson.databind.node.ArrayNode) arg1).add$2(o1);
                    block = 5; continue;
                case 7:
                    return o0;
            }
        }
    }

    /** serialize(Ljava/lang/Enum;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._serializeAsIndex(arg3);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNumber(iA1);
                    return;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_ENUMS_USING_TO_STRING;
                    iA3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(o0);
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.java.lang.Enum) arg1).$toString();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString(arg1);
                    return;
                case 4:
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self)._values;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.EnumValues) arg3).serializedValueFor(arg1);
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeString$2(arg1);
                    return;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.java.lang.Enum.class);
        ((api.com.fasterxml.jackson.databind.ser.std.EnumSerializer) self).serialize(arg1, arg2, arg3);
        return;
    }
}
