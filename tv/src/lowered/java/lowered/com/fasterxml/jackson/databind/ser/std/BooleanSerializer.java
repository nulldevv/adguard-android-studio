package lowered.com.fasterxml.jackson.databind.ser.std;

/** BooleanSerializer.java (com.fasterxml.jackson.databind.ser.std.BooleanSerializer) */
public final class BooleanSerializer {
    public static final long serialVersionUID = 1L;
    public boolean _forPrimitive;

    /** <init>(Z)V */
    public static void initialize(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.Boolean.TYPE;
                    block = 3; continue;
                case 2:
                    o0 = api.java.lang.Boolean.class;
                case 3:
                    i1 = 0;
                    o1 = null;
                    ((api.com.fasterxml.jackson.databind.ser.std.StdScalarSerializer) self).$init(o0, i1);
                    ((api.com.fasterxml.jackson.databind.ser.std.BooleanSerializer) self)._forPrimitive = arg1;
                    return;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectBooleanFormat(arg2);
        return;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.Boolean.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, o0);
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getShape();
                    iA1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Shape) arg1).isNumeric();
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.BooleanSerializer$AsNumber.$allocate();
                    iA2 = ((api.com.fasterxml.jackson.databind.ser.std.BooleanSerializer) self)._forPrimitive;
                    ((api.com.fasterxml.jackson.databind.ser.std.BooleanSerializer$AsNumber) arg1).$init(iA2);
                    return arg1;
                case 3:
                    return self;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.fasterxml.jackson.databind.ser.std.BooleanSerializer) self)._forPrimitive;
        iA1 = iA1 ^ 1;
        arg2 = "boolean";
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg2, iA1);
        return arg1;
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        arg3 = api.java.lang.Boolean.TRUE;
        iA1 = ((api.java.lang.Boolean) arg3).$equals(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeBoolean(iA1);
        return;
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        arg3 = api.java.lang.Boolean.TRUE;
        iA1 = ((api.java.lang.Boolean) arg3).$equals(arg1);
        ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeBoolean(iA1);
        return;
    }
}
