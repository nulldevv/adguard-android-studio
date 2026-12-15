package lowered.com.fasterxml.jackson.databind.ser;

/** BasicSerializerFactory.java (com.fasterxml.jackson.databind.ser.BasicSerializerFactory) */
public abstract class BasicSerializerFactory {
    /** Ljava/util/HashMap; */
    public static Object _concrete;
    /** Ljava/util/HashMap; */
    public static Object _concreteLazy;
    /** Lcom/fasterxml/jackson/databind/cfg/SerializerFactoryConfig; */
    public Object _factoryConfig;

    /** createSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public abstract Object createSerializer(Object arg1, Object arg2);

    /** customSerializers()Ljava/lang/Iterable; */
    public abstract Object customSerializers();

    /** withConfig(Lcom/fasterxml/jackson/databind/cfg/SerializerFactoryConfig;)Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public abstract Object withConfig(Object arg1);

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    o2 = api.java.lang.String.class;
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = api.com.fasterxml.jackson.databind.ser.std.StringSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.StringSerializer) o3).$init();
                    ((api.java.util.HashMap) o1).put(o2, o3);
                    o2 = api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer.instance;
                    o3 = api.java.lang.StringBuffer.class;
                    o3 = ((api.java.lang.Class) o3).getName();
                    ((api.java.util.HashMap) o1).put(o3, o2);
                    o3 = api.java.lang.StringBuilder.class;
                    o3 = ((api.java.lang.Class) o3).getName();
                    ((api.java.util.HashMap) o1).put(o3, o2);
                    o3 = api.java.lang.Character.class;
                    o3 = ((api.java.lang.Class) o3).getName();
                    ((api.java.util.HashMap) o1).put(o3, o2);
                    o3 = api.java.lang.Character.TYPE;
                    o3 = ((api.java.lang.Class) o3).getName();
                    ((api.java.util.HashMap) o1).put(o3, o2);
                    api.com.fasterxml.jackson.databind.ser.std.NumberSerializers.addAll(o1);
                    o2 = api.java.lang.Boolean.TYPE;
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = api.com.fasterxml.jackson.databind.ser.std.BooleanSerializer.$allocate();
                    i4 = 1;
                    ((api.com.fasterxml.jackson.databind.ser.std.BooleanSerializer) o3).$init(i4);
                    ((api.java.util.HashMap) o1).put(o2, o3);
                    o2 = api.java.lang.Boolean.class;
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = api.com.fasterxml.jackson.databind.ser.std.BooleanSerializer.$allocate();
                    i4 = 0;
                    o4 = null;
                    ((api.com.fasterxml.jackson.databind.ser.std.BooleanSerializer) o3).$init(i4);
                    ((api.java.util.HashMap) o1).put(o2, o3);
                    o2 = api.java.math.BigInteger.class;
                    o3 = ((api.java.lang.Class) o2).getName();
                    o4 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializer) o4).$init(o2);
                    ((api.java.util.HashMap) o1).put(o3, o4);
                    o2 = api.java.math.BigDecimal.class;
                    o3 = ((api.java.lang.Class) o2).getName();
                    o4 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.NumberSerializer) o4).$init(o2);
                    ((api.java.util.HashMap) o1).put(o3, o4);
                    o2 = api.java.util.Calendar.class;
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = api.com.fasterxml.jackson.databind.ser.std.CalendarSerializer.instance;
                    ((api.java.util.HashMap) o1).put(o2, o3);
                    o2 = api.java.util.Date.class;
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = api.com.fasterxml.jackson.databind.ser.std.DateSerializer.instance;
                    ((api.java.util.HashMap) o1).put(o2, o3);
                    o2 = api.com.fasterxml.jackson.databind.ser.std.StdJdkSerializers.all();
                    o2 = ((api.java.util.Collection) o2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = ((api.java.util.Map$Entry) o3).getValue();
                    i5 = (o4 instanceof api.com.fasterxml.jackson.databind.JsonSerializer ? 1 : 0);
                    if (i5 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Class.class);
                    o3 = ((api.java.lang.Class) o3).getName();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    ((api.java.util.HashMap) o1).put(o3, o4);
                    block = 1; continue;
                case 4:
                    o4 = bridge.Runtime.cast(o4, api.java.lang.Class.class);
                    o3 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Class.class);
                    o3 = ((api.java.lang.Class) o3).getName();
                    ((api.java.util.HashMap) o0).put(o3, o4);
                    block = 1; continue;
                case 5:
                    o2 = api.com.fasterxml.jackson.databind.util.TokenBuffer.class;
                    o2 = ((api.java.lang.Class) o2).getName();
                    o3 = api.com.fasterxml.jackson.databind.ser.std.TokenBufferSerializer.class;
                    ((api.java.util.HashMap) o0).put(o2, o3);
                    api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory._concrete = o1;
                    api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory._concreteLazy = o0;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/SerializerFactoryConfig;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.ser.SerializerFactory) self).$init();
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig.$allocate();
                    ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) arg1).$init();
                case 2:
                    ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig = arg1;
                    return;
            }
        }
    }

    /** _checkMapContentInclusion(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/ser/std/MapSerializer;)Lcom/fasterxml/jackson/databind/ser/std/MapSerializer; */
    public static Object _checkMapContentInclusion(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg3).getContentType();
                    o1 = api.java.util.Map.class;
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._findInclusionWithContent(arg1, arg2, o0, o1);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).getContentInclusion();
                case 3:
                    o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (o1 == o2) { block = 21; continue; }
                case 4:
                    o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.ALWAYS;
                    if (o1 != o2) { block = 6; continue; }
                case 5:
                    block = 21; continue;
                case 6:
                    o2 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    if (i1 == i4) { block = 17; continue; }
                case 7:
                    i2 = 2;
                    if (i1 == i2) { block = 15; continue; }
                case 8:
                    i0 = 3;
                    if (i1 == i0) { block = 14; continue; }
                case 9:
                    i0 = 4;
                    if (i1 == i0) { block = 11; continue; }
                case 10:
                    block = 20; continue;
                case 11:
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).getContentFilter();
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterInstance(o3, arg2);
                    if (o3 != null) { block = 13; continue; }
                case 12:
                    block = 20; continue;
                case 13:
                    i4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterSuppressNulls(o3);
                    block = 20; continue;
                case 14:
                    o3 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    block = 20; continue;
                case 15:
                    iA1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o0).isReferenceType();
                    if (iA1 == 0) { block = 20; continue; }
                case 16:
                    o3 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    block = 20; continue;
                case 17:
                    o3 = api.com.fasterxml.jackson.databind.util.BeanUtil.getDefaultValue(o0);
                    if (o3 == null) { block = 20; continue; }
                case 18:
                    arg1 = ((api.java.lang.Object) o3).$getClass();
                    iA1 = ((api.java.lang.Class) arg1).isArray();
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    o3 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.getArrayComparator(o3);
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg3).withContentInclusion(o3, i4);
                    return arg1;
                case 21:
                    arg2 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_NULL_MAP_VALUES;
                    iA1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled(arg2);
                    if (iA1 != 0) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.MapSerializer) arg3).withContentInclusion(o3, i4);
                    return arg1;
                case 23:
                    return arg3;
            }
        }
    }

    /** _findContentSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findContentSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findContentSerializer(arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(arg2, o0);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findInclusionWithContent(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public static Object _findInclusionWithContent(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getDefaultPropertyInclusion();
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findPropertyInclusion(o0);
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getDefaultPropertyInclusion(arg4, arg2);
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    iA4 = 0;
                    arg4 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getDefaultPropertyInclusion(arg3, arg4);
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                    arg4 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1).getValueInclusion();
                    iA4 = ((api.java.lang.Enum) arg4).ordinal();
                    iA3 = ((int[]) arg3)[iA4];
                    iA4 = 4;
                    if (iA3 == iA4) { block = 4; continue; }
                case 2:
                    iA4 = 6;
                    if (iA3 == iA4) { block = 5; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1).getValueInclusion();
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).withContentInclusion(arg1);
                    block = 5; continue;
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg1).getContentFilter();
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).withContentFilter(arg1);
                case 5:
                    return arg2;
            }
        }
    }

    /** _findKeySerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findKeySerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findKeySerializer(arg2);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(arg2, o0);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** buildArraySerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/type/ArrayType;Lcom/fasterxml/jackson/databind/BeanDescription;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object buildArraySerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).customSerializers();
                    o6 = ((api.java.lang.Iterable) o0).iterator();
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.java.util.Iterator) o6).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o6).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.Serializers.class);
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg5;
                    o5 = arg6;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.Serializers) o0).findArraySerializer(o1, o2, o3, o4, o5);
                    if (o0 == null) { block = 1; continue; }
                case 3:
                    if (o0 != null) { block = 11; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    if (arg6 == null) { block = 6; continue; }
                case 5:
                    i2 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJacksonStdImpl(arg6);
                    if (i2 == 0) { block = 9; continue; }
                case 6:
                    o0 = api.java.lang.String[].class;
                    if (o0 != o1) { block = 8; continue; }
                case 7:
                    o0 = api.com.fasterxml.jackson.databind.ser.impl.StringArraySerializer.instance;
                    block = 9; continue;
                case 8:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.StdArraySerializers.findStandardImpl(o1);
                case 9:
                    if (o0 != null) { block = 11; continue; }
                case 10:
                    o0 = api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.type.ArrayType) arg2).getContentType();
                    ((api.com.fasterxml.jackson.databind.ser.std.ObjectArraySerializer) o0).$init(o1, arg4, arg5, arg6);
                case 11:
                    oA4 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    arg4 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) oA4).hasSerializerModifiers();
                    if (arg4 == 0) { block = 15; continue; }
                case 12:
                    oA4 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    oA4 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) oA4).serializerModifiers();
                    oA4 = ((api.java.lang.Iterable) oA4).iterator();
                case 13:
                    iA5 = ((api.java.util.Iterator) oA4).hasNext();
                    if (iA5 == 0) { block = 15; continue; }
                case 14:
                    arg5 = ((api.java.util.Iterator) oA4).next();
                    arg5 = bridge.Runtime.cast(arg5, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) arg5).modifyArraySerializer(arg1, arg2, arg3, o0);
                    block = 13; continue;
                case 15:
                    return o0;
            }
        }
    }

    /** buildAtomicReferenceSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/type/ReferenceType;Lcom/fasterxml/jackson/databind/BeanDescription;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object buildAtomicReferenceSerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) arg2).getReferencedType();
                    o1 = api.java.util.concurrent.atomic.AtomicReference.class;
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._findInclusionWithContent(arg1, arg3, o0, o1);
                    if (arg3 != null) { block = 2; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg3).getContentInclusion();
                case 3:
                    o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    i3 = 0;
                    o3 = null;
                    if (o1 == o2) { block = 20; continue; }
                case 4:
                    o2 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.ALWAYS;
                    if (o1 != o2) { block = 6; continue; }
                case 5:
                    block = 20; continue;
                case 6:
                    o2 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i1 = ((int[]) o2)[i1];
                    i2 = 1;
                    if (i1 == i2) { block = 17; continue; }
                case 7:
                    i4 = 2;
                    if (i1 == i4) { block = 15; continue; }
                case 8:
                    i0 = 3;
                    if (i1 == i0) { block = 14; continue; }
                case 9:
                    i0 = 4;
                    if (i1 == i0) { block = 11; continue; }
                case 10:
                    block = 21; continue;
                case 11:
                    arg3 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg3).getContentFilter();
                    o3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterInstance(o3, arg3);
                    if (o3 != null) { block = 13; continue; }
                case 12:
                    block = 21; continue;
                case 13:
                    i2 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterSuppressNulls(o3);
                    block = 21; continue;
                case 14:
                    o3 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    block = 21; continue;
                case 15:
                    iA1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o0).isReferenceType();
                    if (iA1 == 0) { block = 21; continue; }
                case 16:
                    o3 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    block = 21; continue;
                case 17:
                    o3 = api.com.fasterxml.jackson.databind.util.BeanUtil.getDefaultValue(o0);
                    if (o3 == null) { block = 21; continue; }
                case 18:
                    arg1 = ((api.java.lang.Object) o3).$getClass();
                    iA1 = ((api.java.lang.Class) arg1).isArray();
                    if (iA1 == 0) { block = 21; continue; }
                case 19:
                    o3 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.getArrayComparator(o3);
                    block = 21; continue;
                case 20:
                    i2 = 0;
                    o2 = null;
                case 21:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer) arg1).$init(arg2, arg4, arg5, arg6);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.std.AtomicReferenceSerializer) arg1).withContentInclusion(o3, i2);
                    return arg1;
            }
        }
    }

    /** buildCollectionSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/type/CollectionType;Lcom/fasterxml/jackson/databind/BeanDescription;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object buildCollectionSerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, oA4 = null;
        int i1 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).customSerializers();
                    o7 = ((api.java.lang.Iterable) o0).iterator();
                    i8 = 0;
                    o8 = null;
                    o0 = o8;
                case 1:
                    i1 = ((api.java.util.Iterator) o7).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.java.util.Iterator) o7).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.Serializers.class);
                    o1 = o6;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg5;
                    o5 = arg6;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.Serializers) o0).findCollectionSerializer(o1, o2, o3, o4, o5);
                    if (o0 == null) { block = 1; continue; }
                case 3:
                    if (o0 != null) { block = 23; continue; }
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerByAnnotations(arg1, arg2, arg3);
                    if (o0 != null) { block = 23; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).findExpectedFormat(o8);
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getShape();
                    o1 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.OBJECT;
                    if (arg1 != o1) { block = 7; continue; }
                case 6:
                    return o8;
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o1 = api.java.util.EnumSet.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(arg1);
                    if (i1 == 0) { block = 12; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) arg2).getContentType();
                    arg4 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isEnumImplType();
                    if (arg4 != 0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    o8 = arg1;
                case 11:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).buildEnumSetSerializer(o8);
                    block = 23; continue;
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) arg2).getContentType();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getRawClass();
                    iA1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).isIndexedList(arg1);
                    o2 = api.java.lang.String.class;
                    if (iA1 == 0) { block = 18; continue; }
                case 13:
                    if (o1 != o2) { block = 17; continue; }
                case 14:
                    iA1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJacksonStdImpl(arg6);
                    if (iA1 == 0) { block = 21; continue; }
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.ser.impl.IndexedStringListSerializer.instance;
                case 16:
                    o0 = arg1;
                    block = 21; continue;
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) arg2).getContentType();
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).buildIndexedListSerializer(arg1, arg4, arg5, arg6);
                    block = 16; continue;
                case 18:
                    if (o1 != o2) { block = 21; continue; }
                case 19:
                    iA1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJacksonStdImpl(arg6);
                    if (iA1 == 0) { block = 21; continue; }
                case 20:
                    arg1 = api.com.fasterxml.jackson.databind.ser.impl.StringCollectionSerializer.instance;
                    block = 16; continue;
                case 21:
                    if (o0 != null) { block = 23; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.type.CollectionLikeType) arg2).getContentType();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).buildCollectionSerializer(arg1, arg4, arg5, arg6);
                case 23:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) arg1).hasSerializerModifiers();
                    if (iA1 == 0) { block = 27; continue; }
                case 24:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) arg1).serializerModifiers();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 25:
                    arg4 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg4 == 0) { block = 27; continue; }
                case 26:
                    oA4 = ((api.java.util.Iterator) arg1).next();
                    oA4 = bridge.Runtime.cast(oA4, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) oA4).modifyCollectionSerializer(o6, arg2, arg3, o0);
                    block = 25; continue;
                case 27:
                    return o0;
            }
        }
    }

    /** buildCollectionSerializer(Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object buildCollectionSerializer$2(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.CollectionSerializer) o0).$init(arg1, arg2, arg3, arg4);
        return o0;
    }

    /** buildContainerSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;Z)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object buildContainerSerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null, o16 = null, o17 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o8 = self;
                    o1 = arg1;
                    o7 = arg3;
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    if (arg4 != 0) { block = 5; continue; }
                case 1:
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).useStaticType();
                    if (i2 == 0) { block = 5; continue; }
                case 2:
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isContainerType();
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getContentType();
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).isJavaLangObject();
                    if (i2 != 0) { block = 5; continue; }
                case 4:
                    i2 = 1;
                    block = 6; continue;
                case 5:
                    i2 = arg4;
                case 6:
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getContentType();
                    o16 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o8).createTypeSerializer(o0, o3);
                    if (o16 == null) { block = 8; continue; }
                case 7:
                    i2 = 0;
                    o2 = null;
                case 8:
                    i4 = i2;
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).getClassInfo();
                    o17 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o8)._findContentSerializer(o1, o2);
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isMapLikeType();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 22; continue; }
                case 9:
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.type.MapLikeType.class);
                    o5 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).getClassInfo();
                    o5 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o8)._findKeySerializer(o1, o5);
                    i6 = (o2 instanceof api.com.fasterxml.jackson.databind.type.MapType ? 1 : 0);
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.type.MapType.class);
                    o0 = self;
                    o1 = arg1;
                    o3 = arg3;
                    o6 = o16;
                    o7 = o17;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o0).buildMapSerializer(o1, o2, o3, i4, o5, o6, o7);
                    return o0;
                case 11:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).customSerializers();
                    o4 = ((api.java.lang.Iterable) o4).iterator();
                case 12:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 14; continue; }
                case 13:
                    o3 = ((api.java.util.Iterator) o4).next();
                    o9 = o3;
                    o9 = bridge.Runtime.cast(o9, api.com.fasterxml.jackson.databind.ser.Serializers.class);
                    o10 = o0;
                    o11 = o2;
                    o12 = arg3;
                    o13 = o5;
                    o14 = o16;
                    o15 = o17;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.Serializers) o9).findMapLikeSerializer(o10, o11, o12, o13, o14, o15);
                    if (o3 == null) { block = 12; continue; }
                case 14:
                    if (o3 != null) { block = 16; continue; }
                case 15:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerByAnnotations(arg1, arg2, arg3);
                case 16:
                    if (o3 == null) { block = 21; continue; }
                case 17:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o8)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o1).hasSerializerModifiers();
                    if (i1 == 0) { block = 21; continue; }
                case 18:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o8)._factoryConfig;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o1).serializerModifiers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 19:
                    i4 = ((api.java.util.Iterator) o1).hasNext();
                    if (i4 == 0) { block = 21; continue; }
                case 20:
                    o4 = ((api.java.util.Iterator) o1).next();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    o3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) o4).modifyMapLikeSerializer(o0, o2, o7, o3);
                    block = 19; continue;
                case 21:
                    return o3;
                case 22:
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isCollectionLikeType();
                    if (i2 == 0) { block = 39; continue; }
                case 23:
                    o9 = arg2;
                    o9 = bridge.Runtime.cast(o9, api.com.fasterxml.jackson.databind.type.CollectionLikeType.class);
                    i2 = (o9 instanceof api.com.fasterxml.jackson.databind.type.CollectionType ? 1 : 0);
                    if (i2 == 0) { block = 25; continue; }
                case 24:
                    o2 = o9;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.type.CollectionType.class);
                    o0 = self;
                    o1 = arg1;
                    o3 = arg3;
                    o5 = o16;
                    o6 = o17;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o0).buildCollectionSerializer(o1, o2, o3, i4, o5, o6);
                    return o0;
                case 25:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).customSerializers();
                    o10 = ((api.java.lang.Iterable) o2).iterator();
                case 26:
                    i2 = ((api.java.util.Iterator) o10).hasNext();
                    if (i2 == 0) { block = 30; continue; }
                case 27:
                    o2 = ((api.java.util.Iterator) o10).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.Serializers.class);
                    o3 = o0;
                    o4 = o9;
                    o5 = arg3;
                    o6 = o16;
                    o11 = o7;
                    o7 = o17;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.Serializers) o2).findCollectionLikeSerializer(o3, o4, o5, o6, o7);
                    if (o3 == null) { block = 29; continue; }
                case 28:
                    block = 31; continue;
                case 29:
                    o7 = o11;
                    block = 26; continue;
                case 30:
                    o11 = o7;
                case 31:
                    if (o3 != null) { block = 33; continue; }
                case 32:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerByAnnotations(arg1, arg2, arg3);
                case 33:
                    if (o3 == null) { block = 38; continue; }
                case 34:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o8)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o1).hasSerializerModifiers();
                    if (i1 == 0) { block = 38; continue; }
                case 35:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o8)._factoryConfig;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o1).serializerModifiers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 36:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 38; continue; }
                case 37:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    o3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) o2).modifyCollectionLikeSerializer(o0, o9, o11, o3);
                    block = 36; continue;
                case 38:
                    return o3;
                case 39:
                    o11 = o7;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isArrayType();
                    if (i0 == 0) { block = 41; continue; }
                case 40:
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.type.ArrayType.class);
                    o0 = self;
                    o1 = arg1;
                    o3 = arg3;
                    o5 = o16;
                    o6 = o17;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o0).buildArraySerializer(o1, o2, o3, i4, o5, o6);
                    return o0;
                case 41:
                    return o3;
            }
        }
    }

    /** buildEnumSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object buildEnumSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).findExpectedFormat(o0);
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o1).getShape();
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.OBJECT;
                    if (o2 != o3) { block = 2; continue; }
                case 1:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.class);
                    arg1 = "declaringClass";
                    ((api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription) arg3).removeProperty(arg1);
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o0 = api.com.fasterxml.jackson.databind.ser.std.EnumSerializer.construct(o0, arg1, arg3, o1);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o1).hasSerializerModifiers();
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o1).serializerModifiers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) o2).modifyEnumSerializer(arg1, arg2, arg3, o0);
                    block = 4; continue;
                case 6:
                    return o0;
            }
        }
    }

    /** buildEnumSetSerializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object buildEnumSetSerializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.std.EnumSetSerializer) o0).$init(arg1);
        return o0;
    }

    /** buildIndexedListSerializer(Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/ser/ContainerSerializer; */
    public static Object buildIndexedListSerializer(Object self, Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.impl.IndexedListSerializer.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.impl.IndexedListSerializer) o0).$init(arg1, arg2, arg3, arg4);
        return o0;
    }

    /** buildIterableSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;ZLcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object buildIterableSerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        arg2 = api.com.fasterxml.jackson.databind.ser.std.IterableSerializer.$allocate();
        arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).createTypeSerializer(arg1, arg5);
        ((api.com.fasterxml.jackson.databind.ser.std.IterableSerializer) arg2).$init(arg5, arg4, arg1);
        return arg2;
    }

    /** buildIteratorSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;ZLcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object buildIteratorSerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        arg2 = api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer.$allocate();
        arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).createTypeSerializer(arg1, arg5);
        ((api.com.fasterxml.jackson.databind.ser.impl.IteratorSerializer) arg2).$init(arg5, arg4, arg1);
        return arg2;
    }

    /** buildMapEntrySerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;ZLcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object buildMapEntrySerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o12 = null, o13 = null;
        int i1 = 0, i3 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i11 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = arg3;
                    o3 = api.java.util.Map$Entry.class;
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getDefaultPropertyFormat(o3);
                    i5 = 0;
                    o5 = null;
                    o6 = ((api.com.fasterxml.jackson.databind.BeanDescription) o2).findExpectedFormat(o5);
                    o4 = api.com.fasterxml.jackson.annotation.JsonFormat$Value.merge(o6, o4);
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o4).getShape();
                    o6 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.OBJECT;
                    if (o4 != o6) { block = 2; continue; }
                case 1:
                    return o5;
                case 2:
                    o4 = api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer.$allocate();
                    o6 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o10 = arg6;
                    o12 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).createTypeSerializer(o6, o10);
                    i13 = 0;
                    o13 = null;
                    o7 = o4;
                    o8 = arg6;
                    o9 = arg5;
                    i11 = arg4;
                    ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) o7).$init(o8, o9, o10, i11, o12, o13);
                    o6 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) o4).getContentType();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._findInclusionWithContent(arg1, o2, o6, o3);
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o3 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    block = 5; continue;
                case 4:
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o2).getContentInclusion();
                case 5:
                    o7 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o3 == o7) { block = 23; continue; }
                case 6:
                    o7 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.ALWAYS;
                    if (o3 != o7) { block = 8; continue; }
                case 7:
                    block = 23; continue;
                case 8:
                    o7 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i3 = ((int[]) o7)[i3];
                    i7 = 1;
                    if (i3 == i7) { block = 19; continue; }
                case 9:
                    i8 = 2;
                    if (i3 == i8) { block = 17; continue; }
                case 10:
                    i6 = 3;
                    if (i3 == i6) { block = 16; continue; }
                case 11:
                    i6 = 4;
                    if (i3 == i6) { block = 13; continue; }
                case 12:
                    block = 22; continue;
                case 13:
                    o2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o2).getContentFilter();
                    o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterInstance(o5, o2);
                    if (o5 != null) { block = 15; continue; }
                case 14:
                    block = 22; continue;
                case 15:
                    i7 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).includeFilterSuppressNulls(o5);
                    block = 22; continue;
                case 16:
                    o5 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    block = 22; continue;
                case 17:
                    i1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o6).isReferenceType();
                    if (i1 == 0) { block = 22; continue; }
                case 18:
                    o5 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.MARKER_FOR_EMPTY;
                    block = 22; continue;
                case 19:
                    o5 = api.com.fasterxml.jackson.databind.util.BeanUtil.getDefaultValue(o6);
                    if (o5 == null) { block = 22; continue; }
                case 20:
                    o1 = ((api.java.lang.Object) o5).$getClass();
                    i1 = ((api.java.lang.Class) o1).isArray();
                    if (i1 == 0) { block = 22; continue; }
                case 21:
                    o5 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.getArrayComparator(o5);
                case 22:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.impl.MapEntrySerializer) o4).withContentInclusion(o5, i7);
                    return o1;
                case 23:
                    return o4;
            }
        }
    }

    /** buildMapSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/type/MapType;Lcom/fasterxml/jackson/databind/BeanDescription;ZLcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object buildMapSerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o15 = null, o16 = null, o17 = null, o18 = null;
        int i2 = 0, i3 = 0, i9 = 0, i14 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o8 = arg3;
                    i9 = 0;
                    o9 = null;
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) o8).findExpectedFormat(o9);
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o1).getShape();
                    o2 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.OBJECT;
                    if (o1 != o2) { block = 2; continue; }
                case 1:
                    return o9;
                case 2:
                    o10 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).customSerializers();
                    o11 = ((api.java.lang.Iterable) o1).iterator();
                    o1 = o9;
                case 3:
                    i2 = ((api.java.util.Iterator) o11).hasNext();
                    if (i2 == 0) { block = 5; continue; }
                case 4:
                    o1 = ((api.java.util.Iterator) o11).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.ser.Serializers.class);
                    o2 = o10;
                    o3 = arg2;
                    o4 = arg3;
                    o5 = arg5;
                    o6 = arg6;
                    o7 = arg7;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.Serializers) o1).findMapSerializer(o2, o3, o4, o5, o6, o7);
                    if (o1 == null) { block = 3; continue; }
                case 5:
                    if (o1 != null) { block = 14; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerByAnnotations(arg1, arg2, arg3);
                    if (o1 != null) { block = 14; continue; }
                case 7:
                    o18 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o0).findFilterId(o10, o8);
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).getClassInfo();
                    o2 = api.java.util.Map.class;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o10).getDefaultPropertyIgnorals(o2, o1);
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    o11 = o9;
                    block = 10; continue;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o1).findIgnoredForSerialization();
                    o11 = o1;
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).getClassInfo();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) o10).getDefaultPropertyInclusions(o2, o1);
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o12 = o9;
                    block = 13; continue;
                case 12:
                    o9 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) o1).getIncluded();
                    block = 11; continue;
                case 13:
                    o13 = arg2;
                    i14 = arg4;
                    o15 = arg6;
                    o16 = arg5;
                    o17 = arg7;
                    o1 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.construct(o11, o12, o13, i14, o15, o16, o17, o18);
                    o2 = arg1;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o0)._checkMapContentInclusion(o2, o8, o1);
                case 14:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o0)._factoryConfig;
                    i2 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o2).hasSerializerModifiers();
                    if (i2 == 0) { block = 18; continue; }
                case 15:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o0)._factoryConfig;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o2).serializerModifiers();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                case 16:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 18; continue; }
                case 17:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    o4 = arg2;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) o3).modifyMapSerializer(o10, o4, o8, o1);
                    block = 16; continue;
                case 18:
                    return o1;
            }
        }
    }

    /** createKeySerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createKeySerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) arg1).introspect(arg2);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o1).hasKeySerializers();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o1).keySerializers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.Serializers.class);
                    o2 = ((api.com.fasterxml.jackson.databind.ser.Serializers) o2).findSerializer(arg1, arg2, o0);
                    if (o2 == null) { block = 2; continue; }
                case 4:
                    if (o2 != null) { block = 8; continue; }
                case 5:
                    if (arg3 != null) { block = 9; continue; }
                case 6:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i1 = 0;
                    o1 = null;
                    arg3 = api.com.fasterxml.jackson.databind.ser.std.StdKeySerializers.getStdKeySerializer(arg1, arg3, i1);
                    if (arg3 != null) { block = 9; continue; }
                case 7:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg3 = api.com.fasterxml.jackson.databind.ser.std.StdKeySerializers.getFallbackKeySerializer(arg1, arg3);
                    block = 9; continue;
                case 8:
                    arg3 = o2;
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o1).hasSerializerModifiers();
                    if (i1 == 0) { block = 13; continue; }
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o1).serializerModifiers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 11:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) o2).modifyKeySerializer(arg1, arg2, o0, arg3);
                    block = 11; continue;
                case 13:
                    return arg3;
            }
        }
    }

    /** createKeySerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createKeySerializer$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).introspect(arg2);
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    i2 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o2).hasKeySerializers();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 5; continue; }
                case 1:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o2).keySerializers();
                    o2 = ((api.java.lang.Iterable) o2).iterator();
                    o4 = o3;
                case 2:
                    i5 = ((api.java.util.Iterator) o2).hasNext();
                    if (i5 == 0) { block = 6; continue; }
                case 3:
                    o4 = ((api.java.util.Iterator) o2).next();
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.ser.Serializers.class);
                    o4 = ((api.com.fasterxml.jackson.databind.ser.Serializers) o4).findSerializer(o0, arg2, o1);
                    if (o4 == null) { block = 2; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o4 = o3;
                case 6:
                    if (o4 != null) { block = 18; continue; }
                case 7:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getClassInfo();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._findKeySerializer(arg1, o2);
                    if (o2 != null) { block = 17; continue; }
                case 8:
                    if (arg3 != null) { block = 19; continue; }
                case 9:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i4 = 0;
                    o4 = null;
                    o2 = api.com.fasterxml.jackson.databind.ser.std.StdKeySerializers.getStdKeySerializer(o0, o2, i4);
                    if (o2 != null) { block = 17; continue; }
                case 10:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).findJsonKeyAccessor();
                    if (o2 != null) { block = 12; continue; }
                case 11:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).findJsonValueAccessor();
                case 12:
                    if (o2 == null) { block = 16; continue; }
                case 13:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o2).getType();
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).createKeySerializer(arg1, o4, arg3);
                    iA3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).canOverrideAccessModifiers();
                    if (iA3 == 0) { block = 15; continue; }
                case 14:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o2).getMember();
                    o4 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    i4 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o4);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(arg3, i4);
                case 15:
                    arg3 = api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) arg3).$init(o2, o3, arg1);
                    block = 19; continue;
                case 16:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg3 = api.com.fasterxml.jackson.databind.ser.std.StdKeySerializers.getFallbackKeySerializer(o0, arg1);
                    block = 19; continue;
                case 17:
                    arg3 = o2;
                    block = 19; continue;
                case 18:
                    arg3 = o4;
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) arg1).hasSerializerModifiers();
                    if (iA1 == 0) { block = 23; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) arg1).serializerModifiers();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 21:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 23; continue; }
                case 22:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    arg3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) o2).modifyKeySerializer(o0, arg2, o1, arg3);
                    block = 21; continue;
                case 23:
                    return arg3;
            }
        }
    }

    /** createTypeSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public static Object createTypeSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).introspectClassAnnotations(o0);
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).getClassInfo();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findTypeResolver(arg1, o0, arg2);
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getDefaultTyper(arg2);
                    o0 = o2;
                    block = 3; continue;
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getSubtypeResolver();
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o3).collectAndResolveSubtypesByClass(arg1, o0);
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) o1).buildTypeSerializer(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** findConverter(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/util/Converter; */
    public static Object findConverter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSerializationConverter(arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).converterInstance(arg2, o0);
                    return arg1;
            }
        }
    }

    /** findConvertingSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JsonSerializer;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findConvertingSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findConverter(arg1, arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getTypeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.util.Converter) arg2).getOutputType(arg1);
                    o0 = api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) o0).$init(arg2, arg1, arg3);
                    return o0;
            }
        }
    }

    /** findFilterId(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)Ljava/lang/Object; */
    public static Object findFilterId(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
        arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
        arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg1).findFilterId(arg2);
        return arg1;
    }

    /** findOptionalStdSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;Z)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findOptionalStdSerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object oA4 = null;
        oA4 = api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory.instance;
        arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
        arg1 = ((api.com.fasterxml.jackson.databind.ext.OptionalHandlerFactory) oA4).findSerializer(arg1, arg2, arg3);
        return arg1;
    }

    /** findReferenceSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/type/ReferenceType;Lcom/fasterxml/jackson/databind/BeanDescription;Z)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findReferenceSerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i2 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.type.ReferenceType) arg2).getContentType();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.jsontype.TypeSerializer.class);
                    o8 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o15 = self;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o15).createTypeSerializer(o8, o0);
                case 2:
                    o14 = o1;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).customSerializers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.Serializers.class);
                    o3 = o8;
                    o4 = arg2;
                    o5 = arg3;
                    o6 = o14;
                    o7 = o0;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.Serializers) o2).findReferenceSerializer(o3, o4, o5, o6, o7);
                    if (o2 == null) { block = 3; continue; }
                case 5:
                    return o2;
                case 6:
                    o1 = api.java.util.concurrent.atomic.AtomicReference.class;
                    o2 = arg2;
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o2).isTypeOrSubTypeOf(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    o9 = self;
                    o10 = arg1;
                    o11 = arg2;
                    o12 = arg3;
                    i13 = arg4;
                    o15 = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o9).buildAtomicReferenceSerializer(o10, o11, o12, i13, o14, o15);
                    return o0;
                case 8:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** findSerializerByAddonType(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;Z)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findSerializerByAddonType(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o1 = api.java.util.Iterator.class;
                    i2 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    if (i2 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getTypeFactory();
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).findTypeParameters(arg2, o1);
                    if (o0 == null) { block = 6; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 == i4) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = ((Object[]) o0)[i3];
                case 5:
                    o6 = o0;
                    block = 7; continue;
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                    block = 5; continue;
                case 7:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    i5 = arg4;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o1).buildIteratorSerializer(o2, o3, o4, i5, o6);
                    return arg1;
                case 8:
                    o1 = api.java.lang.Iterable.class;
                    i2 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i2 == 0) { block = 16; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getTypeFactory();
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o0).findTypeParameters(arg2, o1);
                    if (o0 == null) { block = 14; continue; }
                case 10:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    if (i1 == i4) { block = 12; continue; }
                case 11:
                    block = 14; continue;
                case 12:
                    o0 = ((Object[]) o0)[i3];
                case 13:
                    o6 = o0;
                    block = 15; continue;
                case 14:
                    o0 = api.com.fasterxml.jackson.databind.type.TypeFactory.unknownType();
                    block = 13; continue;
                case 15:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = arg3;
                    i5 = arg4;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o1).buildIterableSerializer(o2, o3, o4, i5, o6);
                    return arg1;
                case 16:
                    arg1 = api.java.lang.CharSequence.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer.instance;
                    return arg1;
                case 18:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findSerializerByAnnotations(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findSerializerByAnnotations(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o0 = api.com.fasterxml.jackson.databind.JsonSerializable.class;
                    iA2 = ((api.java.lang.Class) o0).isAssignableFrom(arg2);
                    if (iA2 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.SerializableSerializer.instance;
                    return arg1;
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).findJsonValueAccessor();
                    if (arg2 == null) { block = 10; continue; }
                case 3:
                    iA3 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).canOverrideAccessModifiers();
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg2).getMember();
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled$2(o0);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.checkAndFixAccess(arg3, i0);
                case 5:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg2).getType();
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerFromAnnotation(arg1, arg2);
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getValueHandler();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getTypeHandler();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.jsontype.TypeSerializer.class);
                    if (o1 != null) { block = 9; continue; }
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).createTypeSerializer(arg1, arg3);
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.JsonValueSerializer) arg1).$init(arg2, o1, o0);
                    return arg1;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** findSerializerByLookup(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Z)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findSerializerByLookup(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    arg2 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory._concrete;
                    arg2 = ((api.java.util.HashMap) arg2).get(arg1);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    if (arg2 != null) { block = 3; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory._concreteLazy;
                    arg1 = ((api.java.util.HashMap) arg3).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    if (arg1 == null) { block = 3; continue; }
                case 2:
                    iA2 = 0;
                    arg2 = null;
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.createInstance(arg1, iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    return arg1;
                case 3:
                    return arg2;
            }
        }
    }

    /** findSerializerByPrimaryType(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;Z)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findSerializerByPrimaryType(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i8 = 0, iA1 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isEnumType();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).buildEnumSerializer(arg1, arg2, arg3);
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findOptionalStdSerializer(arg1, arg2, arg3, arg4);
                    if (o1 == null) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    o1 = api.java.util.Calendar.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.CalendarSerializer.instance;
                    return arg1;
                case 6:
                    o1 = api.java.util.Date.class;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.DateSerializer.instance;
                    return arg1;
                case 8:
                    o1 = api.java.util.Map$Entry.class;
                    i2 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    i3 = 1;
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).findSuperType(o1);
                    i1 = 0;
                    o1 = null;
                    o9 = ((api.com.fasterxml.jackson.databind.JavaType) o0).containedTypeOrUnknown(i1);
                    o10 = ((api.com.fasterxml.jackson.databind.JavaType) o0).containedTypeOrUnknown(i3);
                    o4 = self;
                    o5 = arg1;
                    o6 = arg2;
                    o7 = arg3;
                    i8 = arg4;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o4).buildMapEntrySerializer(o5, o6, o7, i8, o9, o10);
                    return arg1;
                case 10:
                    arg1 = api.java.nio.ByteBuffer.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.ByteBufferSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.ByteBufferSerializer) arg1).$init();
                    return arg1;
                case 12:
                    arg1 = api.java.net.InetAddress.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.InetAddressSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.InetAddressSerializer) arg1).$init();
                    return arg1;
                case 14:
                    arg1 = api.java.net.InetSocketAddress.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (iA1 == 0) { block = 16; continue; }
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.InetSocketAddressSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.InetSocketAddressSerializer) arg1).$init();
                    return arg1;
                case 16:
                    arg1 = api.java.util.TimeZone.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.TimeZoneSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.TimeZoneSerializer) arg1).$init();
                    return arg1;
                case 18:
                    arg1 = api.java.nio.charset.Charset.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer.instance;
                    return arg1;
                case 20:
                    arg1 = api.java.lang.Number.class;
                    iA1 = ((api.java.lang.Class) arg1).isAssignableFrom(o0);
                    iA2 = 0;
                    arg2 = null;
                    if (iA1 == 0) { block = 27; continue; }
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).findExpectedFormat(arg2);
                    arg3 = api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonFormat$Shape;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) arg1).getShape();
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) arg3)[iA1];
                    if (iA1 == i3) { block = 26; continue; }
                case 22:
                    iA3 = 2;
                    if (iA1 == iA3) { block = 25; continue; }
                case 23:
                    iA3 = 3;
                    if (iA1 == iA3) { block = 25; continue; }
                case 24:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.NumberSerializer.instance;
                    return arg1;
                case 25:
                    return arg2;
                case 26:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.ToStringSerializer.instance;
                    return arg1;
                case 27:
                    return arg2;
            }
        }
    }

    /** findSerializerFromAnnotation(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findSerializerFromAnnotation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSerializer(arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).serializerInstance(arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findConvertingSerializer(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** getFactoryConfig()Lcom/fasterxml/jackson/databind/cfg/SerializerFactoryConfig; */
    public static Object getFactoryConfig(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
        return o0;
    }

    /** isIndexedList(Ljava/lang/Class;)Z */
    public static int isIndexedList(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = api.java.util.RandomAccess.class;
        iA1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
        return iA1;
    }

    /** usesStaticTyping(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;)Z */
    public static int usesStaticTyping(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    arg2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).findSerializationTyping(arg2);
                    if (arg2 == null) { block = 7; continue; }
                case 3:
                    arg3 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.DEFAULT_TYPING;
                    if (arg2 == arg3) { block = 7; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.STATIC;
                    if (arg2 != arg1) { block = 6; continue; }
                case 5:
                    i0 = 1;
                case 6:
                    return i0;
                case 7:
                    arg2 = api.com.fasterxml.jackson.databind.MapperFeature.USE_STATIC_TYPING;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(arg2);
                    return iA1;
            }
        }
    }

    /** withAdditionalKeySerializers(Lcom/fasterxml/jackson/databind/ser/Serializers;)Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public static Object withAdditionalKeySerializers(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o0).withAdditionalKeySerializers(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).withConfig(arg1);
        return arg1;
    }

    /** withAdditionalSerializers(Lcom/fasterxml/jackson/databind/ser/Serializers;)Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public static Object withAdditionalSerializers(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o0).withAdditionalSerializers(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).withConfig(arg1);
        return arg1;
    }

    /** withSerializerModifier(Lcom/fasterxml/jackson/databind/ser/BeanSerializerModifier;)Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public static Object withSerializerModifier(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o0).withSerializerModifier(arg1);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).withConfig(arg1);
        return arg1;
    }
}
