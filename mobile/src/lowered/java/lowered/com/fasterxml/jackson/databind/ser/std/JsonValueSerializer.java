package lowered.com.fasterxml.jackson.databind.ser.std;

/** JsonValueSerializer.java (com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) */
public final class JsonValueSerializer {
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public Object _accessor;
    /** Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap; */
    public transient Object _dynamicSerializers;
    public boolean _forceTypeInformation;
    /** Lcom/fasterxml/jackson/databind/BeanProperty; */
    public Object _property;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _valueSerializer;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _valueType;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public Object _valueTypeSerializer;

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self).$init(arg1, o0, arg2);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getType();
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init$2(o0);
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor = arg1;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getType();
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueType = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueTypeSerializer = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueSerializer = arg3;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._property = arg1;
        iA1 = 1;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._forceTypeInformation = iA1;
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._dynamicSerializers = arg1;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/JsonValueSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Z)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) arg1).handledType();
        o0 = api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer._notNullClass(o0);
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init(o0);
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) arg1)._accessor;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor = o0;
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) arg1)._valueType;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueType = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueTypeSerializer = arg3;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueSerializer = arg4;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._property = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._forceTypeInformation = arg5;
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._dynamicSerializers = arg1;
        return;
    }

    /** _notNullClass(Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object _notNullClass(Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Object.class;
                case 2:
                    return arg1;
            }
        }
    }

    /** _acceptJsonFormatVisitorForEnum(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Z */
    public static int _acceptJsonFormatVisitorForEnum(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectStringFormat(arg2);
                    if (arg1 == null) { block = 12; continue; }
                case 1:
                    arg2 = api.java.util.LinkedHashSet.$allocate();
                    ((api.java.util.LinkedHashSet) arg2).$init();
                    arg3 = ((api.java.lang.Class) arg3).getEnumConstants();
                    i0 = java.lang.reflect.Array.getLength(arg3);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 11; continue; }
                case 3:
                    o2 = ((Object[]) arg3)[i1];
                case 4:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor;
                        o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o3).getValue(o2);
                        o3 = api.java.lang.String.valueOf(o3);
                        ((api.java.util.Set) arg2).add(o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 5:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 6:
                    arg1 = caughtError;
                case 7:
                    iA2 = (arg1 instanceof api.java.lang.reflect.InvocationTargetException ? 1 : 0);
                    if (iA2 == 0) { block = 10; continue; }
                case 8:
                    arg2 = ((api.java.lang.Throwable) arg1).getCause();
                    if (arg2 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 7; continue;
                case 10:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(arg1);
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor;
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg3).getName();
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = "()";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.wrapWithPath(arg1, o2, arg2);
                    throw (Throwable) arg1;
                case 11:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonValueFormatVisitor) arg1).enumTypes(arg2);
                case 12:
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** _findDynamicSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findDynamicSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._dynamicSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o0).serializerFor(arg2);
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueType;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasGenericTypes();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueType;
                    arg2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).constructSpecializedType(o0, arg2);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._property;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findPrimaryPropertySerializer(arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._dynamicSerializers;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).addSerializer(arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg1).map;
                    ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._dynamicSerializers = arg1;
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._property;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findPrimaryPropertySerializer$2(arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._dynamicSerializers;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).addSerializer$2(arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg1).map;
                    ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._dynamicSerializers = arg1;
                case 4:
                    return o0;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getDeclaringClass();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isEnumType(o0);
                    if (i1 == 0) { block = 4; continue; }
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._acceptJsonFormatVisitorForEnum(arg1, arg2, o0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueSerializer;
                    if (o0 != null) { block = 7; continue; }
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueType;
                    i2 = 0;
                    o2 = null;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._property;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o0).findTypedValueSerializer(o1, i2, o3);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWrapper) arg1).expectAnyFormat(arg2);
                    return;
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueType;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).acceptJsonFormatVisitor(arg1, arg2);
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueTypeSerializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) o0).forProperty(arg2);
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueSerializer;
                    if (o1 != null) { block = 10; continue; }
                case 3:
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.USE_STATIC_TYPING;
                    i2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled$2(o2);
                    if (i2 != 0) { block = 9; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueType;
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).isFinal();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    block = 9; continue;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._property;
                    if (arg2 == arg1) { block = 8; continue; }
                case 7:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._forceTypeInformation;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self).withResolved(arg2, o0, o1, iA1);
                    return arg1;
                case 8:
                    return self;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueType;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findPrimaryPropertySerializer(o1, arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueType;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getRawClass();
                    i1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self).isNaturalTypeWithStdHandling(o1, arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self).withResolved(arg2, o0, arg1, i1);
                    return arg1;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).handlePrimaryContextualization(o1, arg2);
                    i1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._forceTypeInformation;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self).withResolved(arg2, o0, arg1, i1);
                    return arg1;
            }
        }
    }

    /** getSchema(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/reflect/Type;)Lcom/fasterxml/jackson/databind/JsonNode; */
    public static Object getSchema(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueSerializer;
                    i0 = (arg2 instanceof api.com.fasterxml.jackson.databind.jsonschema.SchemaAware ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.jsonschema.SchemaAware.class);
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.jsonschema.SchemaAware) arg2).getSchema(arg1, o0);
                    return arg1;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.jsonschema.JsonSchema.getDefaultSchemaNode();
                    return arg1;
            }
        }
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor;
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getValue(arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueSerializer;
                    if (o0 != null) { block = 6; continue; }
                case 3:
                    try {
                        o0 = ((api.java.lang.Object) arg2).$getClass();
                        o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._findDynamicSerializer(arg1, o0);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    arg2 = api.com.fasterxml.jackson.databind.RuntimeJsonMappingException.$allocate();
                    ((api.com.fasterxml.jackson.databind.RuntimeJsonMappingException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).isEmpty(arg1, arg2);
                    return iA1;
            }
        }
    }

    /** isNaturalTypeWithStdHandling(Ljava/lang/Class;Lcom/fasterxml/jackson/databind/JsonSerializer;)Z */
    public static int isNaturalTypeWithStdHandling(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.java.lang.Integer.TYPE;
                    if (arg1 == o0) { block = 10; continue; }
                case 2:
                    o0 = api.java.lang.Boolean.TYPE;
                    if (arg1 == o0) { block = 10; continue; }
                case 3:
                    o0 = api.java.lang.Double.TYPE;
                    if (arg1 == o0) { block = 10; continue; }
                case 4:
                    return i1;
                case 5:
                    o0 = api.java.lang.String.class;
                    if (arg1 == o0) { block = 10; continue; }
                case 6:
                    o0 = api.java.lang.Integer.class;
                    if (arg1 == o0) { block = 10; continue; }
                case 7:
                    o0 = api.java.lang.Boolean.class;
                    if (arg1 == o0) { block = 10; continue; }
                case 8:
                    o0 = api.java.lang.Double.class;
                    if (arg1 == o0) { block = 10; continue; }
                case 9:
                    return i1;
                case 10:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).isDefaultSerializer(arg2);
                    return iA1;
            }
        }
    }

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor;
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getValue(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, o0, arg1, o1);
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                    block = 10; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueSerializer;
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._findDynamicSerializer(arg3, o0);
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueTypeSerializer;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serializeWithType(arg1, arg2, arg3, o1);
                    block = 10; continue;
                case 9:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(arg1, arg2, arg3);
                case 10:
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor;
                        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getValue(arg1);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = "()";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).wrapAndThrow(arg3, o0, arg1, o1);
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                    return;
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueSerializer;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._findDynamicSerializer(arg3, o1);
                    block = 9; continue;
                case 7:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._forceTypeInformation;
                    if (i2 == 0) { block = 9; continue; }
                case 8:
                    o2 = api.com.fasterxml.jackson.core.JsonToken.VALUE_STRING;
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).typeId(arg1, o2);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypePrefix(arg2, arg1);
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serialize(o0, arg2, arg3);
                    ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) arg4).writeTypeSuffix(arg2, arg1);
                    return;
                case 9:
                    o2 = api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer$TypeSerializerRerouter.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer$TypeSerializerRerouter) o2).$init(arg4, arg1);
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serializeWithType(o0, arg2, arg3, o2);
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "(@JsonValue serializer for method ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o1).getDeclaringClass();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "#";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._accessor;
        o1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ")";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Z)Lcom/fasterxml/jackson/databind/ser/std/JsonValueSerializer; */
    public static Object withResolved(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._property;
                    if (o0 != arg1) { block = 5; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueTypeSerializer;
                    if (o0 != arg2) { block = 5; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._valueSerializer;
                    if (o0 != arg3) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) self)._forceTypeInformation;
                    if (arg4 != i0) { block = 5; continue; }
                case 4:
                    return self;
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer.$allocate();
                    o1 = o0;
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    i6 = arg4;
                    ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) o1).$init(o2, o3, o4, o5, i6);
                    return o0;
            }
        }
    }
}
