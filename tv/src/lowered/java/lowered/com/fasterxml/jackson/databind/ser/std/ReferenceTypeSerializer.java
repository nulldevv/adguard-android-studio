package lowered.com.fasterxml.jackson.databind.ser.std;

/** ReferenceTypeSerializer.java (com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) */
public abstract class ReferenceTypeSerializer {
    /** Ljava/lang/Object; */
    public static Object MARKER_FOR_EMPTY;
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/ser/impl/PropertySerializerMap; */
    public transient Object _dynamicSerializers;
    /** Lcom/fasterxml/jackson/databind/BeanProperty; */
    public Object _property;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _referredType;
    public boolean _suppressNulls;
    /** Ljava/lang/Object; */
    public Object _suppressableValue;
    /** Lcom/fasterxml/jackson/databind/util/NameTransformer; */
    public Object _unwrapper;
    /** Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public Object _valueSerializer;
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public Object _valueTypeSerializer;

    /** _getReferenced(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object _getReferenced(Object arg1);

    /** _getReferencedIfPresent(Ljava/lang/Object;)Ljava/lang/Object; */
    public abstract Object _getReferencedIfPresent(Object arg1);

    /** _isValuePresent(Ljava/lang/Object;)Z */
    public abstract boolean _isValuePresent(Object arg1);

    /** withContentInclusion(Ljava/lang/Object;Z)Lcom/fasterxml/jackson/databind/ser/std/ReferenceTypeSerializer; */
    public abstract Object withContentInclusion(Object arg1, boolean arg2);

    /** withResolved(Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/ser/std/ReferenceTypeSerializer; */
    public abstract Object withResolved(Object arg1, Object arg2, Object arg3, Object arg4);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_EMPTY;
        api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer.MARKER_FOR_EMPTY = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ser/std/ReferenceTypeSerializer;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/util/NameTransformer;Ljava/lang/Object;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, int arg7) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init$3(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) arg1)._referredType;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType = arg1;
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._dynamicSerializers = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._property = arg2;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueTypeSerializer = arg3;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer = arg4;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._unwrapper = arg5;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._suppressableValue = arg6;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._suppressNulls = arg7;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/type/ReferenceType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        int iA1 = 0;
        ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).$init$2(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) arg1).getReferencedType();
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._property = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueTypeSerializer = arg3;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer = arg4;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._unwrapper = arg1;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._suppressableValue = arg1;
        iA1 = 0;
        arg1 = null;
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._suppressNulls = iA1;
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap.emptyForProperties();
        ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._dynamicSerializers = arg1;
        return;
    }

    /** _findCachedSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findCachedSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._dynamicSerializers;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) o0).serializerFor(arg2);
                    if (o0 != null) { block = 7; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasGenericTypes();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).constructSpecializedType(o0, arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._property;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findPrimaryPropertySerializer(o0, o1);
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._property;
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findPrimaryPropertySerializer$2(arg2, o0);
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._unwrapper;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) arg1).unwrappingSerializer(o0);
                case 6:
                    o0 = arg1;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._dynamicSerializers;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.impl.PropertySerializerMap) arg1).newWith(arg2, o0);
                    ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._dynamicSerializers = arg1;
                case 7:
                    return o0;
            }
        }
    }

    /** _findSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).findPrimaryPropertySerializer(arg2, arg3);
        return arg1;
    }

    /** _useStatic(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;Lcom/fasterxml/jackson/databind/JavaType;)Z */
    public static int _useStatic(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isJavaLangObject();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isFinal();
                    i2 = 1;
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    iA3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).useStaticType();
                    if (iA3 == 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    arg3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    if (arg3 == null) { block = 13; continue; }
                case 7:
                    if (arg2 == null) { block = 13; continue; }
                case 8:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    if (o0 == null) { block = 13; continue; }
                case 9:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).getMember();
                    arg2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).findSerializationTyping(arg2);
                    arg3 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.STATIC;
                    if (arg2 != arg3) { block = 11; continue; }
                case 10:
                    return i2;
                case 11:
                    arg3 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.DYNAMIC;
                    if (arg2 != arg3) { block = 13; continue; }
                case 12:
                    return i1;
                case 13:
                    arg2 = api.com.fasterxml.jackson.databind.MapperFeature.USE_STATIC_TYPING;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled$2(arg2);
                    return iA1;
            }
        }
    }

    /** acceptJsonFormatVisitor(Lcom/fasterxml/jackson/databind/jsonFormatVisitors/JsonFormatVisitorWrapper;Lcom/fasterxml/jackson/databind/JavaType;)V */
    public static void acceptJsonFormatVisitor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer;
                    if (arg2 != null) { block = 3; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.jsonFormatVisitors.JsonFormatVisitorWithSerializerProvider) arg1).getProvider();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._property;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._findSerializer(arg2, o0, o1);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._unwrapper;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonSerializer) arg2).unwrappingSerializer(o0);
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType;
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) arg2).acceptJsonFormatVisitor(arg1, o0);
                    return;
            }
        }
    }

    /** createContextual(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanProperty;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createContextual(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueTypeSerializer;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) o0).forProperty(arg2);
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).findAnnotatedContentSerializer(arg1, arg2);
                    if (o1 != null) { block = 7; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer;
                    if (o1 != null) { block = 6; continue; }
                case 4:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType;
                    i2 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._useStatic(arg1, arg2, o2);
                    if (i2 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._findSerializer(arg1, o1, arg2);
                    block = 7; continue;
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).handlePrimaryContextualization(o1, arg2);
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._property;
                    if (o2 != arg2) { block = 11; continue; }
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueTypeSerializer;
                    if (o2 != o0) { block = 11; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer;
                    if (o2 != o1) { block = 11; continue; }
                case 10:
                    o0 = self;
                    block = 12; continue;
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._unwrapper;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self).withResolved(arg2, o0, o1, o2);
                case 12:
                    if (arg2 == null) { block = 33; continue; }
                case 13:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.StdSerializer) self).handledType();
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanProperty) arg2).findPropertyInclusion(o1, o2);
                    if (arg2 == null) { block = 33; continue; }
                case 14:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).getContentInclusion();
                    o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o1 == o2) { block = 33; continue; }
                case 15:
                    o2 = api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 1;
                    if (i1 == i2) { block = 27; continue; }
                case 16:
                    i3 = 2;
                    i4 = 0;
                    o4 = null;
                    if (i1 == i3) { block = 25; continue; }
                case 17:
                    i3 = 3;
                    if (i1 == i3) { block = 24; continue; }
                case 18:
                    i3 = 4;
                    if (i1 == i3) { block = 21; continue; }
                case 19:
                    iA1 = 5;
                    if (i1 == iA1) { block = 30; continue; }
                case 20:
                    i2 = 0;
                    o2 = null;
                    block = 30; continue;
                case 21:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).getContentFilter();
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterInstance(o4, arg2);
                    if (o4 != null) { block = 23; continue; }
                case 22:
                    block = 30; continue;
                case 23:
                    i2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterSuppressNulls(o4);
                    block = 30; continue;
                case 24:
                    o4 = api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer.MARKER_FOR_EMPTY;
                    block = 30; continue;
                case 25:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType;
                    iA1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg1).isReferenceType();
                    if (iA1 == 0) { block = 30; continue; }
                case 26:
                    o4 = api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer.MARKER_FOR_EMPTY;
                    block = 30; continue;
                case 27:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType;
                    o4 = api.com.fasterxml.jackson.databind.util.BeanUtil.getDefaultValue(arg1);
                    if (o4 == null) { block = 30; continue; }
                case 28:
                    arg1 = ((api.java.lang.Object) o4).$getClass();
                    iA1 = ((api.java.lang.Class) arg1).isArray();
                    if (iA1 == 0) { block = 30; continue; }
                case 29:
                    o4 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.getArrayComparator(o4);
                case 30:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._suppressableValue;
                    if (arg1 != o4) { block = 32; continue; }
                case 31:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._suppressNulls;
                    if (iA1 == i2) { block = 33; continue; }
                case 32:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) o0).withContentInclusion(o4, i2);
                case 33:
                    return o0;
            }
        }
    }

    /** getReferredType()Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object getReferredType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._referredType;
        return o0;
    }

    /** isEmpty(Lcom/fasterxml/jackson/databind/SerializerProvider;Ljava/lang/Object;)Z */
    public static int isEmpty(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._isValuePresent(arg2);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._getReferenced(arg2);
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._suppressNulls;
                    return iA1;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._suppressableValue;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer;
                    if (o0 != null) { block = 10; continue; }
                case 7:
                    try {
                        o0 = ((api.java.lang.Object) arg2).$getClass();
                        o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._findCachedSerializer(arg1, o0);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 9; continue;
                    }
                case 8:
                    block = 10; continue;
                case 9:
                    arg1 = caughtError;
                    arg2 = api.com.fasterxml.jackson.databind.RuntimeJsonMappingException.$allocate();
                    ((api.com.fasterxml.jackson.databind.RuntimeJsonMappingException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._suppressableValue;
                    o2 = api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer.MARKER_FOR_EMPTY;
                    if (o1 != o2) { block = 12; continue; }
                case 11:
                    iA1 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).isEmpty(arg1, arg2);
                    return iA1;
                case 12:
                    iA1 = ((api.java.lang.Object) o1).$equals(arg2);
                    return iA1;
            }
        }
    }

    /** isUnwrappingSerializer()Z */
    public static int isUnwrappingSerializer(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._unwrapper;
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

    /** serialize(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;)V */
    public static void serialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._getReferencedIfPresent(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._unwrapper;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._findCachedSerializer(arg3, o0);
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueTypeSerializer;
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serializeWithType(arg1, arg2, arg3, o1);
                    block = 9; continue;
                case 8:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serialize(arg1, arg2, arg3);
                case 9:
                    return;
            }
        }
    }

    /** serializeWithType(Ljava/lang/Object;Lcom/fasterxml/jackson/core/JsonGenerator;Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)V */
    public static void serializeWithType(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._getReferencedIfPresent(arg1);
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._unwrapper;
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) arg3).defaultSerializeNull(arg2);
                case 3:
                    return;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._findCachedSerializer(arg3, o0);
                case 6:
                    ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).serializeWithType(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** unwrappingSerializer(Lcom/fasterxml/jackson/databind/util/NameTransformer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object unwrappingSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.JsonSerializer) o0).unwrappingSerializer(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    return self;
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._unwrapper;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.util.NameTransformer.chainedTransformer(arg1, o1);
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueSerializer;
                    if (o1 != o0) { block = 9; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._unwrapper;
                    if (o1 != arg1) { block = 9; continue; }
                case 8:
                    return self;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._property;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self)._valueTypeSerializer;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.ReferenceTypeSerializer) self).withResolved(o1, o2, o0, arg1);
                    return arg1;
            }
        }
    }
}
