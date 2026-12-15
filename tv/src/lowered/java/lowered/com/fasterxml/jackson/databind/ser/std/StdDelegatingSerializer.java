package lowered.com.fasterxml.jackson.databind.ser.std;

/** StdDelegatingSerializer.java (com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) */
public final class StdDelegatingSerializer {
    /** Lcom/fasterxml/jackson/databind/util/Converter; */
    public Object _converter;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _delegateSerializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _delegateType;

    /** <init>(Lcom/fasterxml/jackson/databind/util/Converter;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.java.lang.Object.class;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
        ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._converter = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateType = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/util/Converter;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init$2(arg2);
        ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._converter = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateType = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer = arg3;
        return;
    }

    /** <init>(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/util/Converter;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(arg1, i0);
        ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._converter = arg2;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateType = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer = arg1;
        return;
    }

    /** _findSerializer(Ljava/lang/Object;Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.java.lang.Object) arg1).$getClass();
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).findValueSerializer(arg1);
        return arg1;
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).acceptJsonFormatVisitor(arg1, arg2);
                case 2:
                    return;
            }
        }
    }

    /** convertValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object convertValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._converter;
        arg1 = ((api.com.fasterxml.jackson.databind.util.Converter) o0).convert(arg1);
        return arg1;
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateType;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    if (o1 != null) { block = 3; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._converter;
                    o2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getTypeFactory();
                    o1 = ((api.com.fasterxml.jackson.databind.util.Converter) o1).getOutputType(o2);
                case 3:
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) o1).isJavaLangObject();
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findValueSerializer$2(o1);
                case 5:
                    i2 = (o0 instanceof api.com.fasterxml.jackson.databind.ser.ContextualSerializer ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).handleSecondaryContextualization(o0, arg2);
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer;
                    if (o0 != arg1) { block = 10; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateType;
                    if (o1 != arg1) { block = 10; continue; }
                case 9:
                    return self;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._converter;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self).withDelegate(arg1, o1, o0);
                    return arg1;
            }
        }
    }

    /** getConverter()Lcom/fasterxml/jackson/databind/util/Converter; */
    public static Object getConverter(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._converter;
        return o0;
    }

    /** getDelegatee()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getDelegatee(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer;
        return o0;
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.jsonschema.SchemaAware ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.jsonschema.SchemaAware.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonschema.SchemaAware) o0).getSchema(arg1, arg2);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$parent$getSchema(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;Z)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.jsonschema.SchemaAware ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.jsonschema.SchemaAware.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonschema.SchemaAware) o0).getSchema(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$parent$getSchema(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self).convertValue(arg2);
                    i1 = 1;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer;
                    if (o2 != null) { block = 7; continue; }
                case 3:
                    if (arg2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    return i1;
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o2).isEmpty(arg1, o0);
                    return iA1;
            }
        }
    }

    /** resolve(Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void resolve(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.ser.ResolvableSerializer ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.ResolvableSerializer.class);
                    ((api.com.fasterxml.jackson.databind.ser.ResolvableSerializer) o0).resolve(arg1);
                case 3:
                    return;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self).convertValue(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                    return;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer;
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._findSerializer(arg1, arg3);
                case 4:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(arg1, arg2, arg3);
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self).convertValue(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._delegateSerializer;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) self)._findSerializer(arg1, arg3);
                case 2:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serializeWithType(o0, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** withDelegate(Lcom/fasterxml/jackson/databind/util/Converter;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/ser/std/StdDelegatingSerializer; */
    public static Object withDelegate(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer.class;
        o1 = "withDelegate";
        api.com.fasterxml.jackson.databind.util.ClassUtil.verifyMustOverride(o0, self, o1);
        o0 = api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) o0).$init(arg1, arg2, arg3);
        return o0;
    }
}
