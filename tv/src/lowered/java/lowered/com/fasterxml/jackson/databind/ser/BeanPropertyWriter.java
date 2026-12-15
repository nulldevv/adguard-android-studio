package lowered.com.fasterxml.jackson.databind.ser;

/** BeanPropertyWriter.java (com.fasterxml.jackson.databind.ser.BeanPropertyWriter) */
public final class BeanPropertyWriter {
    /** Ljava/lang/Object; */
    public static Object MARKER_FOR_EMPTY;
    public static final long serialVersionUID = 1L;
    /** Ljava/lang/reflect/Method; */
    public transient Object _accessorMethod;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _cfgSerializationType;
    /** Lcom/fasterxml/jackson/databind/util/Annotations; */
    public transient Object _contextAnnotations;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _declaredType;
    /** Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap; */
    public transient Object _dynamicSerializers;
    /** Ljava/lang/reflect/Field; */
    public transient Object _field;
    /** [Ljava/lang/Class; */
    public Object[] _includeInViews;
    /** Ljava/util/HashMap; */
    public transient Object _internalSettings;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public Object _member;
    /** Lcom/fasterxml/jackson/core/io/SerializedString; */
    public Object _name;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _nonTrivialBaseType;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _nullSerializer;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _serializer;
    public boolean _suppressNulls;
    /** Ljava/lang/Object; */
    public Object _suppressableValue;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public Object _typeSerializer;
    /** Lcom/fasterxml/jackson/databind/PropertyName; */
    public Object _wrapperName;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_EMPTY;
        api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.MARKER_FOR_EMPTY = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_REQUIRED_OR_OPTIONAL;
        ((api.com.fasterxml.jackson.databind.ser.PropertyWriter) self).$init(o0);
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._member = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._contextAnnotations = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._wrapperName = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._includeInViews = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._declaredType = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._cfgSerializationType = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field = o0;
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressNulls = i1;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressableValue = o0;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JavaType;ZLjava/lang/Object;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i8 = 0, i10 = 0;
        i10 = 0;
        o10 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        o7 = arg7;
        i8 = arg8;
        o9 = arg9;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, o9, o10);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JavaType;ZLjava/lang/Object;[Ljava/lang/Class;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null;
        int iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.PropertyWriter) self).$init$2(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._member = arg2;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._contextAnnotations = arg3;
                    arg3 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg1).getName();
                    ((api.com.fasterxml.jackson.core.io.SerializedString) arg3).$init(o0);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name = arg3;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg1).getWrapperName();
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._wrapperName = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._declaredType = arg4;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer = arg5;
                    iA1 = 0;
                    arg1 = null;
                    if (arg5 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
                    block = 3; continue;
                case 2:
                    arg3 = arg1;
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers = arg3;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer = arg6;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._cfgSerializationType = arg7;
                    iA3 = (arg2 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedField ? 1 : 0);
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod = arg1;
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg2).getMember();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.reflect.Field.class);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field = arg2;
                    block = 8; continue;
                case 5:
                    iA3 = (arg2 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (iA3 == 0) { block = 7; continue; }
                case 6:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg2).getMember();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.reflect.Method.class);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod = arg2;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field = arg1;
                    block = 8; continue;
                case 7:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field = arg1;
                case 8:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressNulls = arg8;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressableValue = arg9;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._includeInViews = arg10;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;)V */
    public static void initialize$4(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._name;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;Lcom/fasterxml/jackson/core/io/SerializedString;)V */
    public static void initialize$5(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.PropertyWriter) self).$init$3(arg1);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._wrapperName;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._wrapperName = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._member;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._member = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._contextAnnotations;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._contextAnnotations = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._declaredType;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._declaredType = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._accessorMethod;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._field;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._serializer;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._nullSerializer;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._internalSettings;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.util.HashMap.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._internalSettings;
                    ((api.java.util.HashMap) arg2).$init(o0);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._internalSettings = arg2;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._cfgSerializationType;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._cfgSerializationType = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._dynamicSerializers;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers = arg2;
                    iA2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._suppressNulls;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressNulls = iA2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._suppressableValue;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressableValue = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._includeInViews;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._includeInViews = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._typeSerializer;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._nonTrivialBaseType;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nonTrivialBaseType = arg1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;Lcom/fasterxml/jackson/databind/PropertyName;)V */
    public static void initialize$6(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.PropertyWriter) self).$init$3(arg1);
                    o0 = api.com.fasterxml.jackson.core.io.SerializedString.$allocate();
                    arg2 = ((api.com.fasterxml.jackson.databind.PropertyName) arg2).getSimpleName();
                    ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$init(arg2);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name = o0;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._wrapperName;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._wrapperName = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._contextAnnotations;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._contextAnnotations = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._declaredType;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._declaredType = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._member;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._member = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._accessorMethod;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._field;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._serializer;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._nullSerializer;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._internalSettings;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = api.java.util.HashMap.$allocate();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._internalSettings;
                    ((api.java.util.HashMap) arg2).$init(o0);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._internalSettings = arg2;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._cfgSerializationType;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._cfgSerializationType = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._dynamicSerializers;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers = arg2;
                    iA2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._suppressNulls;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressNulls = iA2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._suppressableValue;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressableValue = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._includeInViews;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._includeInViews = arg2;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._typeSerializer;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer = arg2;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg1)._nonTrivialBaseType;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nonTrivialBaseType = arg1;
                    return;
            }
        }
    }

    /** _depositSchemaProperty(Lcom/fasterxml/jackson/databind/node/ObjectNode;Lcom/fasterxml/jackson/databind/JsonNode;)V */
    public static void _depositSchemaProperty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).getName();
        ((api.com.fasterxml.jackson.databind.node.ObjectNode) arg1).set(o0, arg2);
        return;
    }

    /** _findAndAddDynamic(Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/SerializerProvider;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findAndAddDynamic(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nonTrivialBaseType;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).constructSpecializedType(o0, arg2);
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).findAndAddPrimarySerializer(arg2, arg3, self);
                    block = 3; continue;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).findAndAddPrimarySerializer$2(arg2, arg3, self);
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).map;
                    if (arg1 == arg3) { block = 5; continue; }
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers = arg3;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap$SerializerAndMapResult) arg2).serializer;
                    return arg1;
            }
        }
    }

    /** _handleSelfReference(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JsonSerializer;)Z */
    public static int _handleSelfReference(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) arg4).usesObjectId();
                    if (iA1 != 0) { block = 10; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationFeature.FAIL_ON_SELF_REFERENCES;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    iA1 = (arg4 instanceof api.com.fasterxml.jackson.databind.ser.std.BeanSerializerBase ? 1 : 0);
                    if (iA1 == 0) { block = 10; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).getType();
                    arg2 = "Direct self-reference leading to cycle";
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).reportBadDefinition(arg1, arg2);
                    block = 10; continue;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_SELF_REFERENCES_AS_NULL;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).isEnabled(arg1);
                    if (iA1 == 0) { block = 10; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    if (arg1 == null) { block = 9; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).getOutputContext();
                    iA1 = ((api.com.fasterxml.jackson.core.JsonStreamContext) arg1).inArray();
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName$2(arg1);
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    iA4 = 0;
                    arg4 = null;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(arg4, arg2, arg3);
                case 9:
                    iA1 = 1;
                    return iA1;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** _new(Lcom/fasterxml/jackson/databind/PropertyName;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object _new(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).$init$2(self, arg1);
        return o0;
    }

    /** assignNullSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void assignNullSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(o1);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg1};
                    o1 = "Cannot override _nullSerializer: had a %s, trying to set to %s";
                    arg1 = api.java.lang.String.format(o1, arg1);
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer = arg1;
                    return;
            }
        }
    }

    /** assignSerializer(Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void assignSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    o1 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(o1);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) arg1};
                    o1 = "Cannot override _serializer: had a %s, trying to set to %s";
                    arg1 = api.java.lang.String.format(o1, arg1);
                    ((api.java.lang.IllegalStateException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 4:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer = arg1;
                    return;
            }
        }
    }

    /** assignTypeSerializer(Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void assignTypeSerializer(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer = arg1;
        return;
    }

    /** depositSchemaProperty(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonObjectFormatVisitor;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void depositSchemaProperty(Object self, Object arg1, Object arg2) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    iA2 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).isRequired();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor) arg1).property(self);
                    block = 4; continue;
                case 3:
                    ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonObjectFormatVisitor) arg1).optionalProperty(self);
                case 4:
                    return;
            }
        }
    }

    /** depositSchemaProperty(Lcom/fasterxml/jackson/databind/node/ObjectNode;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void depositSchemaProperty$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).getSerializationType();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).getType();
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).getSerializer();
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).getType();
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg2).findValueSerializer(o1, self);
                case 5:
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase) self).isRequired();
                    i2 = i2 ^ 1;
                    i3 = (o1 instanceof api.com.fasterxml.jackson.databind.jsonschema.SchemaAware ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.jsonschema.SchemaAware.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.jsonschema.SchemaAware) o1).getSchema(arg2, o0, i2);
                    block = 8; continue;
                case 7:
                    arg2 = api.com.fasterxml.jackson.databind.jsonschema.JsonSchema.getDefaultSchemaNode();
                case 8:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._depositSchemaProperty(arg1, arg2);
                    return;
            }
        }
    }

    /** fixAccess(Lcom/fasterxml/jackson/databind/SerializationConfig;)V */
    public static void fixAccess(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._member;
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
        iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).fixAccess(iA1);
        return;
    }

    /** get(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object get(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field;
                    arg1 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                    arg1 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                case 3:
                    return arg1;
            }
        }
    }

    /** getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object getAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._member;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getAnnotation(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** getContextAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation; */
    public static Object getContextAnnotation(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._contextAnnotations;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.Annotations) o0).get(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** getFullName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getFullName(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.com.fasterxml.jackson.databind.PropertyName.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
        o1 = ((api.com.fasterxml.jackson.core.io.SerializedString) o1).getValue();
        ((api.com.fasterxml.jackson.databind.PropertyName) o0).$init(o1);
        return o0;
    }

    /** getGenericPropertyType()Ljava/lang/reflect/Type; */
    public static Object getGenericPropertyType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.reflect.Method) o0).getGenericReturnType();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.reflect.Field) o0).getGenericType();
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getInternalSetting(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object getInternalSetting(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._internalSettings;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 3; continue;
                case 2:
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                case 3:
                    return arg1;
            }
        }
    }

    /** getMember()Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember; */
    public static Object getMember(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._member;
        return o0;
    }

    /** getName()Ljava/lang/String; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
        o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) o0).getValue();
        return o0;
    }

    /** getPropertyType()Ljava/lang/Class; */
    public static Object getPropertyType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.java.lang.reflect.Method) o0).getReturnType();
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.lang.reflect.Field) o0).getType();
                    return o0;
                case 4:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getRawSerializationType()Ljava/lang/Class; */
    public static Object getRawSerializationType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._cfgSerializationType;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    block = 3; continue;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                case 3:
                    return o0;
            }
        }
    }

    /** getSerializationType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getSerializationType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._cfgSerializationType;
        return o0;
    }

    /** getSerializedName()Lcom/fasterxml/jackson/core/SerializableString; */
    public static Object getSerializedName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
        return o0;
    }

    /** getSerializer()Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object getSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
        return o0;
    }

    /** getType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._declaredType;
        return o0;
    }

    /** getTypeSerializer()Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public static Object getTypeSerializer(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer;
        return o0;
    }

    /** getViews()[Ljava/lang/Class; */
    public static Object getViews(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._includeInViews;
        return o0;
    }

    /** getWrapperName()Lcom/fasterxml/jackson/databind/PropertyName; */
    public static Object getWrapperName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._wrapperName;
        return o0;
    }

    /** hasNullSerializer()Z */
    public static int hasNullSerializer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hasSerializer()Z */
    public static int hasSerializer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isUnwrapping()Z */
    public static int isUnwrapping(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** readResolve()Ljava/lang/Object; */
    public static Object readResolve(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._member;
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedField ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod = o2;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getMember();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Field.class);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field = o0;
                    block = 4; continue;
                case 2:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o0).getMember();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.Method.class);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod = o0;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field = o2;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers = o0;
                case 6:
                    return self;
            }
        }
    }

    /** removeInternalSetting(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object removeInternalSetting(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._internalSettings;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.util.HashMap) o0).remove(arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._internalSettings;
                    i0 = ((api.java.util.HashMap) o0).size();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._internalSettings = o1;
                case 3:
                    o1 = arg1;
                case 4:
                    return o1;
            }
        }
    }

    /** rename(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object rename(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) o0).getValue();
                    arg1 = ((api.com.fasterxml.jackson.databind.util.NameTransformer) arg1).transform(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) o0).$toString();
                    i0 = ((api.java.lang.String) arg1).$equals(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.PropertyName.construct(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._new(arg1);
                    return arg1;
            }
        }
    }

    /** serializeAsElement(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsElement(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field;
                    o0 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                case 3:
                    if (o0 != null) { block = 8; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o1, arg2, arg3);
                    block = 7; continue;
                case 6:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNull();
                case 7:
                    return;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    if (o1 != null) { block = 12; continue; }
                case 9:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o2).serializerFor(o1);
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._findAndAddDynamic(o2, o1, arg3);
                    block = 12; continue;
                case 11:
                    o1 = o3;
                case 12:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressableValue;
                    if (o2 == null) { block = 18; continue; }
                case 13:
                    o3 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.MARKER_FOR_EMPTY;
                    if (o3 != o2) { block = 16; continue; }
                case 14:
                    i2 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).isEmpty(arg3, o0);
                    if (i2 == 0) { block = 18; continue; }
                case 15:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).serializeAsPlaceholder(arg1, arg2, arg3);
                    return;
                case 16:
                    i2 = ((api.java.lang.Object) o2).$equals(o0);
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).serializeAsPlaceholder(arg1, arg2, arg3);
                    return;
                case 18:
                    if (o0 != arg1) { block = 21; continue; }
                case 19:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._handleSelfReference(arg1, arg2, arg3, o1);
                    if (iA1 == 0) { block = 21; continue; }
                case 20:
                    return;
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer;
                    if (arg1 != null) { block = 23; continue; }
                case 22:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serialize(o0, arg2, arg3);
                    block = 24; continue;
                case 23:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serializeWithType(o0, arg2, arg3, arg1);
                case 24:
                    return;
            }
        }
    }

    /** serializeAsField(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field;
                    o0 = ((api.java.lang.reflect.Field) o0).get(arg1);
                    block = 3; continue;
                case 2:
                    o0 = ((api.java.lang.reflect.Method) o0).invoke(arg1, o1);
                case 3:
                    if (o0 != null) { block = 7; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    if (arg1 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName$2(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o1, arg2, arg3);
                case 6:
                    return;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    if (o1 != null) { block = 11; continue; }
                case 8:
                    o1 = ((api.java.lang.Object) o0).$getClass();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._dynamicSerializers;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o2).serializerFor(o1);
                    if (o3 != null) { block = 10; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._findAndAddDynamic(o2, o1, arg3);
                    block = 11; continue;
                case 10:
                    o1 = o3;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressableValue;
                    if (o2 == null) { block = 17; continue; }
                case 12:
                    o3 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.MARKER_FOR_EMPTY;
                    if (o3 != o2) { block = 15; continue; }
                case 13:
                    i2 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).isEmpty(arg3, o0);
                    if (i2 == 0) { block = 17; continue; }
                case 14:
                    return;
                case 15:
                    i2 = ((api.java.lang.Object) o2).$equals(o0);
                    if (i2 == 0) { block = 17; continue; }
                case 16:
                    return;
                case 17:
                    if (o0 != arg1) { block = 20; continue; }
                case 18:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._handleSelfReference(arg1, arg2, arg3, o1);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    return;
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeFieldName$2(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._typeSerializer;
                    if (arg1 != null) { block = 22; continue; }
                case 21:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serialize(o0, arg2, arg3);
                    block = 23; continue;
                case 22:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o1).serializeWithType(o0, arg2, arg3, arg1);
                case 23:
                    return;
            }
        }
    }

    /** serializeAsOmittedField(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsOmittedField(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).canOmitFields();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
                    arg1 = ((api.com.fasterxml.jackson.core.io.SerializedString) arg1).getValue();
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeOmittedField(arg1);
                case 2:
                    return;
            }
        }
    }

    /** serializeAsPlaceholder(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serializeAsPlaceholder(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nullSerializer;
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).serialize(o0, arg2, arg3);
                    block = 3; continue;
                case 2:
                    ((api.com.fasterxml.jackson.core.JsonGenerator) arg2).writeNull();
                case 3:
                    return;
            }
        }
    }

    /** setInternalSetting(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object setInternalSetting(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._internalSettings;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._internalSettings = o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._internalSettings;
                    arg1 = ((api.java.util.HashMap) o0).put(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** setNonTrivialBaseType(Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void setNonTrivialBaseType(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._nonTrivialBaseType = arg1;
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    i1 = 40;
                    ((api.java.lang.StringBuilder) o0).$init(i1);
                    o1 = "property \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = "\' (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod;
                    o2 = "#";
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = "via method ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod;
                    o1 = ((api.java.lang.reflect.Method) o1).getDeclaringClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._accessorMethod;
                    o1 = ((api.java.lang.reflect.Method) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 5; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field;
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    o1 = "field \"";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field;
                    o1 = ((api.java.lang.reflect.Field) o1).getDeclaringClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._field;
                    o1 = ((api.java.lang.reflect.Field) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 5; continue;
                case 4:
                    o1 = "virtual";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    if (o1 != null) { block = 7; continue; }
                case 6:
                    o1 = ", no static serializer";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    block = 8; continue;
                case 7:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = ", static serializer of type ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._serializer;
                    o2 = ((api.java.lang.Object) o2).$getClass();
                    o2 = ((api.java.lang.Class) o2).getName();
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                case 8:
                    i1 = 41;
                    ((api.java.lang.StringBuilder) o0).append$2(i1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    return o0;
            }
        }
    }

    /** unwrappingWriter(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object unwrappingWriter(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.UnwrappingBeanPropertyWriter) o0).$init(self, arg1);
        return o0;
    }

    /** willSuppressNulls()Z */
    public static int willSuppressNulls(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._suppressNulls;
        return i0;
    }

    /** wouldConflictWithName(Lcom/fasterxml/jackson/databind/PropertyName;)Z */
    public static int wouldConflictWithName(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._wrapperName;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    iA1 = ((api.com.fasterxml.jackson.databind.PropertyName) o0).$equals(arg1);
                    return iA1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) self)._name;
                    o0 = ((api.com.fasterxml.jackson.core.io.SerializedString) o0).getValue();
                    i0 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).hasSimpleName(o0);
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).hasNamespace();
                    if (iA1 != 0) { block = 5; continue; }
                case 4:
                    iA1 = 1;
                    block = 6; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                case 6:
                    return iA1;
            }
        }
    }
}
