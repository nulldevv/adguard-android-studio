package lowered.com.fasterxml.jackson.databind.ser;

/** PropertyBuilder.java (com.fasterxml.jackson.databind.ser.PropertyBuilder) */
public final class PropertyBuilder {
    /** Ljava/lang/Object; */
    public static Object NO_DEFAULT_MARKER;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public Object _annotationIntrospector;
    /** Lcom/fasterxml/jackson/databind/BeanDescription; */
    public Object _beanDesc;
    /** Lcom/fasterxml/jackson/databind/SerializationConfig; */
    public Object _config;
    /** Ljava/lang/Object; */
    public Object _defaultBean;
    /** Lcom/fasterxml/jackson/annotation/JsonInclude$Value; */
    public Object _defaultInclusion;
    public boolean _useRealPropertyDefaults;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Boolean.FALSE;
        api.com.fasterxml.jackson.databind.ser.PropertyBuilder.NO_DEFAULT_MARKER = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._config = arg1;
                    ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._beanDesc = arg2;
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.empty();
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findPropertyInclusion(o0);
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getBeanClass();
                    o1 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.empty();
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getDefaultPropertyInclusion(arg2, o1);
                    arg2 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.merge(o0, arg2);
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getDefaultPropertyInclusion();
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Value.merge(o0, arg2);
                    ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._defaultInclusion = o0;
                    arg2 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) arg2).getValueInclusion();
                    o0 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.NON_DEFAULT;
                    if (arg2 != o0) { block = 2; continue; }
                case 1:
                    iA2 = 1;
                    block = 3; continue;
                case 2:
                    iA2 = 0;
                    arg2 = null;
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._useRealPropertyDefaults = iA2;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._annotationIntrospector = arg1;
                    return;
            }
        }
    }

    /** _constructPropertyWriter(Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/util/Annotations;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/JavaType;ZLjava/lang/Object;[Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object _constructPropertyWriter(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, Object arg9, Object arg10) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null;
        int i8 = 0;
        o11 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.$allocate();
        o0 = o11;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        o5 = arg5;
        o6 = arg6;
        o7 = arg7;
        i8 = arg8;
        o9 = arg9;
        o10 = arg10;
        ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).$init(o1, o2, o3, o4, o5, o6, o7, i8, o9, o10);
        return o11;
    }

    /** _throwWrapped(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object _throwWrapped(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Throwable) arg1).getCause();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.java.lang.Throwable) arg1).getCause();
                    block = 0; continue;
                case 2:
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfError(arg1);
                    api.com.fasterxml.jackson.databind.util.ClassUtil.throwIfRTE(arg1);
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Failed to get property \'";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "\' of default ";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.Object) arg3).$getClass();
                    arg2 = ((api.java.lang.Class) arg2).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = " instance";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** buildWriter(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/JsonSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Z)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object buildWriter(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i6 = 0, i7 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o12 = self;
                    o13 = arg1;
                    o2 = arg2;
                    o5 = arg3;
                    o0 = arg6;
                    o14 = arg7;
                    i1 = 0;
                    o1 = null;
                    i3 = arg8;
                case 1:
                    try {
                        o3 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self).findSerializationType(o14, i3, o5);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 55; continue;
                    }
                case 2:
                    if (o0 == null) { block = 8; continue; }
                case 3:
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    o3 = o5;
                case 5:
                    o4 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getContentType();
                    if (o4 != null) { block = 7; continue; }
                case 6:
                    o4 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._beanDesc;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "serialization type ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append$2(o3);
                    o7 = " has no content";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    o7 = new api.java.lang.Object[i1];
                    ((api.com.fasterxml.jackson.databind.SerializerProvider) o13).reportBadPropertyDefinition(o4, o2, o6, o7);
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o3).withContentTypeHandler(o0);
                    ((api.com.fasterxml.jackson.databind.JavaType) o0).getContentType();
                    o8 = o0;
                    block = 9; continue;
                case 8:
                    o8 = o3;
                case 9:
                    if (o8 != null) { block = 11; continue; }
                case 10:
                    o0 = o5;
                    block = 12; continue;
                case 11:
                    o0 = o8;
                case 12:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg2).getAccessor();
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._beanDesc;
                    o3 = "could not determine property type";
                    o1 = new api.java.lang.Object[i1];
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o13).reportBadPropertyDefinition(o0, o2, o3, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.class);
                    return o0;
                case 14:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o3).getRawType();
                    o4 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._config;
                    o6 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    o7 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._defaultInclusion;
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o4).getDefaultInclusion(o6, o3, o7);
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg2).findInclusion();
                    o3 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o3).withOverrides(o4);
                    o4 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o3).getValueInclusion();
                    o6 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.USE_DEFAULTS;
                    if (o4 != o6) { block = 16; continue; }
                case 15:
                    o4 = api.com.fasterxml.jackson.annotation.JsonInclude$Include.ALWAYS;
                case 16:
                    o6 = api.com.fasterxml.jackson.databind.ser.PropertyBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonInclude$Include;
                    i4 = ((api.java.lang.Enum) o4).ordinal();
                    i4 = ((int[]) o6)[i4];
                    i6 = 1;
                    i7 = 0;
                    o7 = null;
                    if (i4 == i6) { block = 36; continue; }
                case 17:
                    i9 = 2;
                    if (i4 == i9) { block = 33; continue; }
                case 18:
                    i9 = 3;
                    if (i4 == i9) { block = 32; continue; }
                case 19:
                    i9 = 4;
                    if (i4 == i9) { block = 29; continue; }
                case 20:
                    i3 = 5;
                    if (i4 == i3) { block = 22; continue; }
                case 21:
                    block = 23; continue;
                case 22:
                    i1 = i6;
                case 23:
                    o3 = api.com.fasterxml.jackson.databind.SerializationFeature.WRITE_EMPTY_JSON_ARRAYS;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isContainerType();
                    if (i0 == 0) { block = 27; continue; }
                case 24:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._config;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).isEnabled(o3);
                    if (i0 != 0) { block = 27; continue; }
                case 25:
                    o0 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.MARKER_FOR_EMPTY;
                case 26:
                    o10 = o0;
                    i9 = i1;
                    block = 48; continue;
                case 27:
                    i9 = i1;
                case 28:
                    o10 = o7;
                    block = 48; continue;
                case 29:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonInclude$Value) o3).getValueFilter();
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o13).includeFilterInstance(o2, o0);
                    if (o0 != null) { block = 31; continue; }
                case 30:
                    o10 = o0;
                    i9 = i6;
                    block = 48; continue;
                case 31:
                    i1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o13).includeFilterSuppressNulls(o0);
                    block = 26; continue;
                case 32:
                    o0 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.MARKER_FOR_EMPTY;
                    block = 30; continue;
                case 33:
                    i0 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o0).isReferenceType();
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    o0 = api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.MARKER_FOR_EMPTY;
                    block = 30; continue;
                case 35:
                    i9 = i6;
                    block = 28; continue;
                case 36:
                    i3 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._useRealPropertyDefaults;
                    if (i3 == 0) { block = 43; continue; }
                case 37:
                    o3 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self).getDefaultBean();
                    if (o3 == null) { block = 43; continue; }
                case 38:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.CAN_OVERRIDE_ACCESS_MODIFIERS;
                    i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o13).isEnabled$2(o0);
                    if (i0 == 0) { block = 40; continue; }
                case 39:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._config;
                    o4 = api.com.fasterxml.jackson.databind.MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS;
                    i0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o4);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o14).fixAccess(i0);
                case 40:
                    try {
                        o7 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) o14).getValue(o3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 42; continue;
                    }
                case 41:
                    block = 44; continue;
                case 42:
                    o0 = caughtError;
                    o4 = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg2).getName();
                    ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._throwWrapped(o4, o0, o3);
                    block = 44; continue;
                case 43:
                    o7 = api.com.fasterxml.jackson.databind.util.BeanUtil.getDefaultValue(o0);
                    i1 = i6;
                case 44:
                    if (o7 != null) { block = 46; continue; }
                case 45:
                    block = 35; continue;
                case 46:
                    o0 = ((api.java.lang.Object) o7).$getClass();
                    i0 = ((api.java.lang.Class) o0).isArray();
                    if (i0 == 0) { block = 27; continue; }
                case 47:
                    o0 = api.com.fasterxml.jackson.databind.util.ArrayBuilders.getArrayComparator(o7);
                    block = 26; continue;
                case 48:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg2).findViews();
                    if (o0 != null) { block = 50; continue; }
                case 49:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._beanDesc;
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).findDefaultViews();
                case 50:
                    o11 = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._beanDesc;
                    o4 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).getClassAnnotations();
                    o1 = self;
                    o2 = arg2;
                    o3 = arg7;
                    o5 = arg3;
                    o6 = arg4;
                    o7 = arg5;
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o1)._constructPropertyWriter(o2, o3, o4, o5, o6, o7, o8, i9, o10, o11);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._annotationIntrospector;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findNullSerializer(o14);
                    if (o1 == null) { block = 52; continue; }
                case 51:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o13).serializerInstance(o14, o1);
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).assignNullSerializer(o1);
                case 52:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._annotationIntrospector;
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findUnwrappingNameTransformer(o14);
                    if (o1 == null) { block = 54; continue; }
                case 53:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o0).unwrappingWriter(o1);
                case 54:
                    return o0;
                case 55:
                    o0 = caughtError;
                    o3 = o0;
                    if (o2 != null) { block = 57; continue; }
                case 56:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(o3);
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o13).reportBadDefinition(o5, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.class);
                    return o0;
                case 57:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o12)._beanDesc;
                    o3 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(o3);
                    o1 = new api.java.lang.Object[i1];
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o13).reportBadPropertyDefinition(o0, o2, o3, o1);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.class);
                    return o0;
            }
        }
    }

    /** findSerializationType(Lcom/fasterxml/jackson/databind/introspect/Annotated;ZLcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object findSerializationType(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._annotationIntrospector;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._config;
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).refineSerializationType(o1, arg1, arg3);
                    if (o0 == arg3) { block = 6; continue; }
                case 1:
                    oA2 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getRawClass();
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    i1 = ((api.java.lang.Class) oA2).isAssignableFrom(arg3);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i1 = ((api.java.lang.Class) arg3).isAssignableFrom(oA2);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg2 = 1;
                    arg3 = o0;
                    block = 6; continue;
                case 5:
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Illegal concrete-type annotation for method \'";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg1).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\': class ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.Class) oA2).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = " not a super-type of (declared) class ";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.Class) arg3).getName();
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalArgumentException) o0).$init(arg1);
                    throw (Throwable) o0;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._annotationIntrospector;
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findSerializationTyping(arg1);
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    o0 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.DEFAULT_TYPING;
                    if (arg1 == o0) { block = 10; continue; }
                case 8:
                    oA2 = api.com.fasterxml.jackson.databind.annotation.JsonSerialize$Typing.STATIC;
                    if (arg1 != oA2) { block = 12; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    if (arg2 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).withStaticTyping();
                    return arg1;
                case 12:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** getClassAnnotations()Lcom/fasterxml/jackson/databind/util/Annotations; */
    public static Object getClassAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._beanDesc;
        o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).getClassAnnotations();
        return o0;
    }

    /** getDefaultBean()Ljava/lang/Object; */
    public static Object getDefaultBean(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._defaultBean;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._beanDesc;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._config;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).canOverrideAccessModifiers();
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o0).instantiateBean(i1);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.ser.PropertyBuilder.NO_DEFAULT_MARKER;
                case 3:
                    ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._defaultBean = o0;
                case 4:
                    o1 = api.com.fasterxml.jackson.databind.ser.PropertyBuilder.NO_DEFAULT_MARKER;
                    if (o0 != o1) { block = 6; continue; }
                case 5:
                    i0 = 0;
                    o0 = null;
                    block = 7; continue;
                case 6:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._defaultBean;
                case 7:
                    return o0;
            }
        }
    }

    /** getDefaultValue(Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object getDefaultValue(Object self, Object arg1) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.util.BeanUtil.getDefaultValue(arg1);
        return arg1;
    }

    /** getPropertyDefaultValue(Ljava/lang/String;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;Lcom/fasterxml/jackson/databind/JavaType;)Ljava/lang/Object; */
    public static Object getPropertyDefaultValue(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self).getDefaultBean();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self).getDefaultValue(arg3);
                    return arg1;
                case 2:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMember) arg2).getValue(o0);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    return arg1;
                case 4:
                    arg2 = caughtError;
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) self)._throwWrapped(arg2, arg1, o0);
                    return arg1;
            }
        }
    }
}
