package lowered.com.fasterxml.jackson.databind.ser.std;

/** StdSerializer.java (com.fasterxml.jackson.databind.ser.std.StdSerializer) */
public abstract class StdSerializer {
    /** Ljava/lang/Object; */
    public static Object KEY_CONTENT_CONVERTER_LOCK;
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/Class; */
    public Object _handledType;

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public abstract void serialize(Object arg1, Object arg2, Object arg3);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.com.fasterxml.jackson.databind.ser.std.StdSerializer.KEY_CONTENT_CONVERTER_LOCK = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonSerializer) self).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self)._handledType = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/StdSerializer;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonSerializer) self).$init();
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) arg1)._handledType;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self)._handledType = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonSerializer) self).$init();
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self)._handledType = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;Z)V */
    public static void initialize$4(Object self, Object arg1, int arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.JsonSerializer) self).$init();
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self)._handledType = arg1;
        return;
    }

    /** _neitherNull(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int _neitherNull(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** _nonEmpty(Ljava/util/Collection;)Z */
    public static int _nonEmpty(Object arg1) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    iA0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectAnyFormat(arg2);
        return;
    }

    /** createSchemaNode(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object createSchemaNode(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.node.JsonNodeFactory.instance;
        o0 = ((api.com.fasterxml.jackson.databind.node.JsonNodeFactory) o0).objectNode();
        o1 = "type";
        ((api.com.fasterxml.jackson.databind.node.ObjectNode) o0).put(o1, arg1);
        return o0;
    }

    /** createSchemaNode(Ljava/lang/String;Z)Lcom/fasterxml/jackson/databind/node/ObjectNode; */
    public static Object createSchemaNode$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1);
                    if (arg2 != 0) { block = 2; continue; }
                case 1:
                    arg2 = arg2 ^ 1;
                    o0 = "required";
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1).put(o0, arg2);
                case 2:
                    return arg1;
            }
        }
    }

    /** findAnnotatedContentSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findAnnotatedContentSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 4; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findContentSerializer(arg2);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(arg2, o0);
                    return arg1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findContextualConvertingSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findContextualConvertingSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.StdSerializer.KEY_CONTENT_CONVERTER_LOCK;
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAttribute(o0);
                    o1 = bridge.Runtime.cast(o1, api.java.util.Map.class);
                    if (o1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.util.Map) o1).get(arg2);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    return arg3;
                case 3:
                    o1 = api.java.util.IdentityHashMap.$allocate();
                    ((api.java.util.IdentityHashMap) o1).$init();
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).setAttribute(o0, o1);
                case 4:
                    o0 = api.java.lang.Boolean.TRUE;
                    ((api.java.util.Map) o1).put(arg2, o0);
                case 5:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findConvertingContentSerializer(arg1, arg2, arg3);
                        if (o0 == null) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).handleSecondaryContextualization(o0, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    ((api.java.util.Map) o1).remove(arg2);
                    return arg1;
                case 8:
                    arg1 = caughtError;
                    block = 10; continue;
                case 9:
                    ((api.java.util.Map) o1).remove(arg2);
                    return arg3;
                case 10:
                    ((api.java.util.Map) o1).remove(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** findConvertingContentSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findConvertingContentSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    i1 = api.com.fasterxml.jackson.databind.ser.std.StdSerializer._neitherNull(o0, arg2);
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    if (o1 == null) { block = 7; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSerializationContentConverter(o1);
                    if (o0 == null) { block = 7; continue; }
                case 3:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    arg2 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).converterInstance(arg2, o0);
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getTypeFactory();
                    o0 = ((api.com.fasterxml.jackson.databind.util.Converter) arg2).getOutputType(o0);
                    if (arg3 != null) { block = 6; continue; }
                case 4:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isJavaLangObject();
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findValueSerializer$2(o0);
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) arg1).$init(arg2, o0, arg3);
                    return arg1;
                case 7:
                    return arg3;
            }
        }
    }

    /** findFormatFeature(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Class;Lcom/fasterxml/jackson/annotation/JsonFormat$Feature;)Ljava/lang/Boolean; */
    public static Object findFormatFeature(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findFormatOverrides(arg1, arg2, arg3);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getFeature(arg4);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findFormatOverrides(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonFormat$Value; */
    public static Object findFormatOverrides(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).findPropertyFormat(arg1, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getDefaultPropertyFormat(arg3);
                    return arg1;
            }
        }
    }

    /** findIncludeOverrides(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object findIncludeOverrides(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).findPropertyInclusion(arg1, arg3);
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getDefaultPropertyInclusion(arg3);
                    return arg1;
            }
        }
    }

    /** findPropertyFilter(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;Ljava/lang/Object;)Lcom/fasterxml/jackson/databind/ser/PropertyFilter; */
    public static Object findPropertyFilter(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getFilterProvider();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    o3 = "Cannot resolve PropertyFilter with id \'";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    ((api.java.lang.StringBuilder) o2).append$2(arg2);
                    o3 = "\'; no FilterProvider configured";
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o2 = ((api.java.lang.StringBuilder) o2).$toString();
                    ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).reportBadDefinition$2(o1, o2);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.FilterProvider) o0).findPropertyFilter(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = "string";
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).createSchemaNode(arg1);
        return arg1;
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;Z)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema$2(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).getSchema(arg1, arg2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.node.ObjectNode.class);
                    if (arg3 != 0) { block = 2; continue; }
                case 1:
                    iA2 = arg3 ^ 1;
                    oA3 = "required";
                    ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1).put(oA3, iA2);
                case 2:
                    return arg1;
            }
        }
    }

    /** handledType()Ljava/lang/Class; */
    public static Object handledType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self)._handledType;
        return o0;
    }

    /** isDefaultSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)Z */
    public static int isDefaultSerializer(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJacksonStdImpl(arg1);
        return iA1;
    }

    /** visitArrayFormat(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void visitArrayFormat(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectArrayFormat(arg2);
                    iA2 = api.com.fasterxml.jackson.databind.ser.std.StdSerializer._neitherNull(arg1, arg3);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor) arg1).itemsFormat(arg3, arg4);
                case 2:
                    return;
            }
        }
    }

    /** visitArrayFormat(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatTypes;)V */
    public static void visitArrayFormat$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectArrayFormat(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonArrayFormatVisitor) arg1).itemsFormat(arg3);
                case 2:
                    return;
            }
        }
    }

    /** visitFloatFormat(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/JsonParser$NumberType;)V */
    public static void visitFloatFormat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectNumberFormat(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonNumberFormatVisitor) arg1).numberType(arg3);
                case 2:
                    return;
            }
        }
    }

    /** visitIntFormat(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/JsonParser$NumberType;)V */
    public static void visitIntFormat(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectIntegerFormat(arg2);
                    iA2 = api.com.fasterxml.jackson.databind.ser.std.StdSerializer._neitherNull(arg1, arg3);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor) arg1).numberType(arg3);
                case 2:
                    return;
            }
        }
    }

    /** visitIntFormat(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/core/JsonParser$NumberType;Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonValueFormat;)V */
    public static void visitIntFormat$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectIntegerFormat(arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    if (arg3 == null) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonIntegerFormatVisitor) arg1).numberType(arg3);
                case 3:
                    if (arg4 == null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) arg1).format(arg4);
                case 5:
                    return;
            }
        }
    }

    /** visitStringFormat(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void visitStringFormat(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectStringFormat(arg2);
        return;
    }

    /** visitStringFormat(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonValueFormat;)V */
    public static void visitStringFormat$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectStringFormat(arg2);
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) arg1).format(arg3);
                case 2:
                    return;
            }
        }
    }

    /** wrapAndThrow(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Throwable;Ljava/lang/Object;I)V */
    public static void wrapAndThrow(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.java.lang.reflect.InvocationTargetException ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.Throwable) arg2).getCause();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.lang.Throwable) arg2).getCause();
                    block = 0; continue;
                case 3:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(arg2);
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_EXCEPTIONS;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled(o0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                case 8:
                    i0 = (arg2 instanceof api.java.io.IOException ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    iA1 = (arg2 instanceof api.com.fasterxml.jackson.databind.JsonMappingException ? 1 : 0);
                    if (iA1 != 0) { block = 14; continue; }
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, api.java.io.IOException.class);
                    throw (Throwable) arg2;
                case 12:
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg2);
                case 14:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg2, arg3, arg4);
                    throw (Throwable) arg1;
            }
        }
    }

    /** wrapAndThrow(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Throwable;Ljava/lang/Object;Ljava/lang/String;)V */
    public static void wrapAndThrow$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.java.lang.reflect.InvocationTargetException ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.Throwable) arg2).getCause();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.lang.Throwable) arg2).getCause();
                    block = 0; continue;
                case 3:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(arg2);
                    if (arg1 == null) { block = 7; continue; }
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.SerializationFeature.WRAP_EXCEPTIONS;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled(o0);
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    block = 8; continue;
                case 7:
                    iA1 = 1;
                case 8:
                    i0 = (arg2 instanceof api.java.io.IOException ? 1 : 0);
                    if (i0 == 0) { block = 12; continue; }
                case 9:
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    iA1 = (arg2 instanceof api.com.fasterxml.jackson.databind.JsonMappingException ? 1 : 0);
                    if (iA1 != 0) { block = 14; continue; }
                case 11:
                    arg2 = bridge.Runtime.cast(arg2, api.java.io.IOException.class);
                    throw (Throwable) arg2;
                case 12:
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg2);
                case 14:
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg2, arg3, arg4);
                    throw (Throwable) arg1;
            }
        }
    }
}
