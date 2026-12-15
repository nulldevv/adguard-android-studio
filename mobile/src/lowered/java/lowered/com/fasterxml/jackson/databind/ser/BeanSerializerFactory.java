package lowered.com.fasterxml.jackson.databind.ser;

/** BeanSerializerFactory.java (com.fasterxml.jackson.databind.ser.BeanSerializerFactory) */
public final class BeanSerializerFactory {
    /** Lcom/fasterxml/jackson/databind/ser/BeanSerializerFactory; */
    public static Object instance;
    public static final long serialVersionUID = 1L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) o0).$init(o1);
        api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory.instance = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/SerializerFactoryConfig;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).$init(arg1);
        return;
    }

    /** _constructWriter(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/introspect/BeanPropertyDefinition;Lcom/fasterxml/jackson/databind/ser/PropertyBuilder;ZLcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object _constructWriter(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i1 = 0, i4 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o2 = arg1;
                    o9 = arg5;
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg2).getFullName();
                    o10 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) arg5).getType();
                    o1 = api.com.fasterxml.jackson.databind.BeanProperty$Std.$allocate();
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg2).getWrapperName();
                    o8 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg2).getMetadata();
                    o3 = o1;
                    o5 = o10;
                    o7 = arg5;
                    ((api.com.fasterxml.jackson.databind.BeanProperty$Std) o3).$init(o4, o5, o6, o7, o8);
                    o3 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerFromAnnotation(arg1, o9);
                    i4 = (o3 instanceof api.com.fasterxml.jackson.databind.ser.ResolvableSerializer ? 1 : 0);
                    if (i4 == 0) { block = 2; continue; }
                case 1:
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.ser.ResolvableSerializer.class);
                    ((api.com.fasterxml.jackson.databind.ser.ResolvableSerializer) o4).resolve(arg1);
                case 2:
                    o5 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).handlePrimaryContextualization(o3, o1);
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) o10).isContainerType();
                    if (i1 != 0) { block = 7; continue; }
                case 3:
                    i1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) o10).isReferenceType();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 7; continue;
                case 5:
                    i1 = 0;
                    o1 = null;
                case 6:
                    o7 = o1;
                    block = 8; continue;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).findPropertyContentTypeSerializer(o10, o1, o9);
                    block = 6; continue;
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o6 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).findPropertyTypeSerializer(o10, o1, o9);
                    o1 = arg3;
                    o2 = arg1;
                    o3 = arg2;
                    o4 = o10;
                    o8 = arg5;
                    i9 = arg4;
                    o1 = ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o1).buildWriter(o2, o3, o4, o5, o6, o7, o8, i9);
                    return o1;
            }
        }
    }

    /** _createSerializer2(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;Z)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _createSerializer2(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isContainerType();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    if (arg4 != 0) { block = 3; continue; }
                case 2:
                    arg4 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).usesStaticTyping(o0, arg3, o2);
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).buildContainerSerializer(arg1, arg2, arg3, arg4);
                    if (o1 == null) { block = 13; continue; }
                case 4:
                    return o1;
                case 5:
                    i1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg2).isReferenceType();
                    if (i1 == 0) { block = 7; continue; }
                case 6:
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.type.ReferenceType.class);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findReferenceSerializer(arg1, o1, arg3, arg4);
                    block = 11; continue;
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).customSerializers();
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 8:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.Serializers.class);
                    o2 = ((api.com.fasterxml.jackson.databind.ser.Serializers) o2).findSerializer(o0, arg2, arg3);
                    if (o2 == null) { block = 8; continue; }
                case 10:
                    o1 = o2;
                case 11:
                    if (o1 != null) { block = 13; continue; }
                case 12:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerByAnnotations(arg1, arg2, arg3);
                case 13:
                    if (o1 != null) { block = 18; continue; }
                case 14:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerByLookup(arg2, o0, arg3, arg4);
                    if (o1 != null) { block = 18; continue; }
                case 15:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerByPrimaryType(arg1, arg2, arg3, arg4);
                    if (o1 != null) { block = 18; continue; }
                case 16:
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).findBeanOrAddOnSerializer(arg1, arg2, arg3, arg4);
                    if (o1 != null) { block = 18; continue; }
                case 17:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).getBeanClass();
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getUnknownTypeSerializer(arg2);
                case 18:
                    if (o1 == null) { block = 23; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) arg1).hasSerializerModifiers();
                    if (iA1 == 0) { block = 23; continue; }
                case 20:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) arg1).serializerModifiers();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 21:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 23; continue; }
                case 22:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    o1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) arg2).modifySerializer(o0, arg3, o1);
                    block = 21; continue;
                case 23:
                    return o1;
            }
        }
    }

    /** _findUnsupportedTypeSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object _findUnsupportedTypeSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = api.com.fasterxml.jackson.databind.util.BeanUtil.checkUnsupportedType(arg2);
                    if (arg3 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).findMixInClassFor(o0);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.ser.impl.UnsupportedTypeSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.impl.UnsupportedTypeSerializer) arg1).$init(arg2, arg3);
                    return arg1;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** constructBeanOrAddOnSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;Z)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object constructBeanOrAddOnSerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o1 = self;
                    o2 = arg1;
                    o3 = arg3;
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).getBeanClass();
                    o4 = api.java.lang.Object.class;
                    if (o0 != o4) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o2).getUnknownTypeSerializer(o4);
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self)._findUnsupportedTypeSerializer(arg1, arg2, arg3);
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    return o0;
                case 4:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o4 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).constructBeanSerializerBuilder(o3);
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) o4).setConfig(o0);
                    o5 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).findBeanProperties(o2, o3, o4);
                    if (o5 != null) { block = 6; continue; }
                case 5:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    block = 7; continue;
                case 6:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).removeOverlappingTypeIds(o2, o3, o4, o5);
                case 7:
                    o6 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getAnnotationIntrospector();
                    o7 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).getClassInfo();
                    ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o6).findAndAddVirtualProperties(o0, o7, o5);
                    o6 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o1)._factoryConfig;
                    i6 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o6).hasSerializerModifiers();
                    if (i6 == 0) { block = 11; continue; }
                case 8:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o1)._factoryConfig;
                    o6 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o6).serializerModifiers();
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 9:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 11; continue; }
                case 10:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    o5 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) o7).changeProperties(o0, o3, o5);
                    block = 9; continue;
                case 11:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).filterBeanProperties(o0, o3, o5);
                    o6 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o1)._factoryConfig;
                    i6 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o6).hasSerializerModifiers();
                    if (i6 == 0) { block = 15; continue; }
                case 12:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o1)._factoryConfig;
                    o6 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o6).serializerModifiers();
                    o6 = ((api.java.lang.Iterable) o6).iterator();
                case 13:
                    i7 = ((api.java.util.Iterator) o6).hasNext();
                    if (i7 == 0) { block = 15; continue; }
                case 14:
                    o7 = ((api.java.util.Iterator) o6).next();
                    o7 = bridge.Runtime.cast(o7, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    o5 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) o7).orderProperties(o0, o3, o5);
                    block = 13; continue;
                case 15:
                    o6 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).constructObjectIdHandler(o2, o3, o5);
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) o4).setObjectIdWriter(o6);
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) o4).setProperties(o5);
                    o5 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findFilterId(o0, o3);
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) o4).setFilterId(o5);
                    o5 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).findAnyGetter();
                    if (o5 == null) { block = 19; continue; }
                case 16:
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o5).getType();
                    o13 = ((api.com.fasterxml.jackson.databind.JavaType) o7).getContentType();
                    o9 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).createTypeSerializer(o0, o13);
                    o6 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerFromAnnotation(o2, o5);
                    if (o6 != null) { block = 18; continue; }
                case 17:
                    o6 = api.com.fasterxml.jackson.databind.MapperFeature.USE_STATIC_TYPING;
                    i8 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).isEnabled(o6);
                    i11 = 0;
                    o11 = null;
                    i12 = 0;
                    o12 = null;
                    i6 = 0;
                    o6 = null;
                    i10 = 0;
                    o10 = null;
                    o6 = api.com.fasterxml.jackson.databind.ser.std.MapSerializer.construct(o6, o7, i8, o9, o10, o11, o12);
                case 18:
                    o12 = o6;
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.Annotated) o5).getName();
                    o7 = api.com.fasterxml.jackson.databind.PropertyName.construct(o6);
                    o14 = api.com.fasterxml.jackson.databind.BeanProperty$Std.$allocate();
                    i9 = 0;
                    o9 = null;
                    o11 = api.com.fasterxml.jackson.databind.PropertyMetadata.STD_OPTIONAL;
                    o6 = o14;
                    o8 = o13;
                    o10 = o5;
                    ((api.com.fasterxml.jackson.databind.BeanProperty$Std) o6).$init(o7, o8, o9, o10, o11);
                    o6 = api.com.fasterxml.jackson.databind.ser.AnyGetterWriter.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.AnyGetterWriter) o6).$init(o14, o5, o12);
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) o4).setAnyGetter(o6);
                case 19:
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).processViews(o0, o4);
                    o5 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o1)._factoryConfig;
                    i5 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o5).hasSerializerModifiers();
                    if (i5 == 0) { block = 23; continue; }
                case 20:
                    o5 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) o1)._factoryConfig;
                    o5 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o5).serializerModifiers();
                    o5 = ((api.java.lang.Iterable) o5).iterator();
                case 21:
                    i6 = ((api.java.util.Iterator) o5).hasNext();
                    if (i6 == 0) { block = 23; continue; }
                case 22:
                    o6 = ((api.java.util.Iterator) o5).next();
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier.class);
                    o4 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerModifier) o6).updateBuilder(o0, o3, o4);
                    block = 21; continue;
                case 23:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) o4).build();
                    } catch (caught.api.java.lang.RuntimeException error) {
                        caughtError = error;
                        block = 31; continue;
                    }
                case 24:
                    if (o2 != null) { block = 30; continue; }
                case 25:
                    i2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isRecordType();
                    if (i2 == 0) { block = 27; continue; }
                case 26:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) o4).createDummy();
                    return o0;
                case 27:
                    o2 = arg2;
                    i5 = arg4;
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerByAddonType(o0, o2, o3, i5);
                    if (o2 != null) { block = 30; continue; }
                case 28:
                    i0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).hasKnownClassAnnotations();
                    if (i0 == 0) { block = 30; continue; }
                case 29:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) o4).createDummy();
                    return o0;
                case 30:
                    return o2;
                case 31:
                    o0 = caughtError;
                    o4 = o0;
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg3).getType();
                    o5 = ((api.java.lang.Object) o4).$getClass();
                    o5 = ((api.java.lang.Class) o5).getName();
                    o4 = ((api.java.lang.Throwable) o4).getMessage();
                    o0 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) o5, (api.java.lang.Object) o4};
                    o4 = "Failed to construct BeanSerializer for %s: (%s) %s";
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) o2).reportBadTypeDefinition(o3, o4, o0);
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    return o0;
            }
        }
    }

    /** constructBeanSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object constructBeanSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
        o1 = api.com.fasterxml.jackson.databind.MapperFeature.USE_STATIC_TYPING;
        i1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled$2(o1);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).constructBeanOrAddOnSerializer(arg1, o0, arg2, i1);
        return arg1;
    }

    /** constructBeanSerializerBuilder(Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/ser/BeanSerializerBuilder; */
    public static Object constructBeanSerializerBuilder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) o0).$init(arg1);
        return o0;
    }

    /** constructFilteredBeanWriter(Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter;[Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/ser/BeanPropertyWriter; */
    public static Object constructFilteredBeanWriter(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.ser.impl.FilteredBeanPropertyWriter.constructViewBased(arg1, arg2);
        return arg1;
    }

    /** constructObjectIdHandler(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanDescription;Ljava/util/List;)Lcom/fasterxml/jackson/databind/ser/impl/ObjectIdWriter; */
    public static Object constructObjectIdHandler(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i6 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getObjectIdInfo();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return o1;
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getGeneratorType();
                    o3 = api.com.fasterxml.jackson.annotation.ObjectIdGenerators$PropertyGenerator.class;
                    i4 = 0;
                    o4 = null;
                    if (o2 != o3) { block = 11; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getPropertyName();
                    arg1 = ((api.com.fasterxml.jackson.databind.PropertyName) arg1).getSimpleName();
                    i2 = ((api.java.util.List) arg3).size();
                    i3 = i4;
                case 4:
                    if (i3 == i2) { block = 10; continue; }
                case 5:
                    o5 = ((api.java.util.List) arg3).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.class);
                    o6 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o5).getName();
                    i6 = ((api.java.lang.String) arg1).$equals(o6);
                    if (i6 == 0) { block = 9; continue; }
                case 6:
                    if (i3 <= 0) { block = 8; continue; }
                case 7:
                    ((api.java.util.List) arg3).remove(i3);
                    ((api.java.util.List) arg3).add(i4, o5);
                case 8:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o5).getType();
                    arg2 = api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.impl.PropertyBasedObjectIdGenerator) arg2).$init(o0, o5);
                    iA3 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getAlwaysAsId();
                    arg1 = api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter.construct(arg1, o1, arg2, iA3);
                    return arg1;
                case 9:
                    i3 = i3 + 1;
                    block = 4; continue;
                case 10:
                    arg3 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getType();
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getTypeDescription(arg2);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.name$2(arg1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg2, (api.java.lang.Object) arg1};
                    arg2 = "Invalid Object Id definition for %s: cannot find property with name %s";
                    arg1 = api.java.lang.String.format(arg2, arg1);
                    ((api.java.lang.IllegalArgumentException) arg3).$init(arg1);
                    throw (Throwable) arg3;
                case 11:
                    arg3 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).constructType(o2);
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getTypeFactory();
                    o2 = api.com.fasterxml.jackson.annotation.ObjectIdGenerator.class;
                    arg3 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) o1).findTypeParameters(arg3, o2);
                    arg3 = ((Object[]) arg3)[i4];
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    arg1 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg1).objectIdGeneratorInstance(arg2, o0);
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getPropertyName();
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.ObjectIdInfo) o0).getAlwaysAsId();
                    arg1 = api.com.fasterxml.jackson.databind.ser.impl.ObjectIdWriter.construct(arg3, arg2, arg1, i0);
                    return arg1;
            }
        }
    }

    /** constructPropertyBuilder(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/ser/PropertyBuilder; */
    public static Object constructPropertyBuilder(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ser.PropertyBuilder.$allocate();
        ((api.com.fasterxml.jackson.databind.ser.PropertyBuilder) o0).$init(arg1, arg2);
        return o0;
    }

    /** createSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object createSerializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    o1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).introspect(arg2);
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getClassInfo();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerFromAnnotation(arg1, o2);
                    if (o2 == null) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    o3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getAnnotationIntrospector();
                    i4 = 0;
                    o4 = null;
                    if (o3 != null) { block = 4; continue; }
                case 3:
                    o3 = arg2;
                    block = 5; continue;
                case 4:
                    try {
                        o5 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getClassInfo();
                        o3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).refineSerializationType(o0, o5, arg2);
                    } catch (caught.api.com.fasterxml.jackson.databind.JsonMappingException error) {
                        caughtError = error;
                        block = 18; continue;
                    }
                case 5:
                    i5 = 1;
                    if (o3 != arg2) { block = 7; continue; }
                case 6:
                    block = 10; continue;
                case 7:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    iA2 = ((api.com.fasterxml.jackson.databind.JavaType) o3).hasRawClass(arg2);
                    if (iA2 != 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).introspect(o3);
                case 9:
                    i4 = i5;
                case 10:
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).findSerializationConverter();
                    if (arg2 != null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self)._createSerializer2(arg1, o3, o1, i4);
                    return arg1;
                case 12:
                    o4 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getTypeFactory();
                    o4 = ((api.com.fasterxml.jackson.databind.util.Converter) arg2).getOutputType(o4);
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getRawClass();
                    i3 = ((api.com.fasterxml.jackson.databind.JavaType) o4).hasRawClass(o3);
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.com.fasterxml.jackson.databind.SerializationConfig) o0).introspect(o4);
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getClassInfo();
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).findSerializerFromAnnotation(arg1, o0);
                case 14:
                    if (o2 != null) { block = 17; continue; }
                case 15:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o4).isJavaLangObject();
                    if (i0 != 0) { block = 17; continue; }
                case 16:
                    o2 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self)._createSerializer2(arg1, o4, o1, i5);
                case 17:
                    arg1 = api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.std.StdDelegatingSerializer) arg1).$init(arg2, o4, o2);
                    return arg1;
                case 18:
                    arg2 = caughtError;
                    arg2 = ((api.com.fasterxml.jackson.databind.JsonMappingException) arg2).getMessage();
                    o0 = new api.java.lang.Object[i4];
                    arg1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).reportBadTypeDefinition(o1, arg2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonSerializer.class);
                    return arg1;
            }
        }
    }

    /** customSerializers()Ljava/lang/Iterable; */
    public static Object customSerializers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
        o0 = ((api.com.fasterxml.jackson.databind.cfg.SerializerFactoryConfig) o0).serializers();
        return o0;
    }

    /** filterBeanProperties(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Ljava/util/List;)Ljava/util/List; */
    public static Object filterBeanProperties(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getBeanClass();
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getDefaultPropertyIgnorals(o0, o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.annotation.JsonIgnoreProperties$Value) o0).findIgnoredForSerialization();
                    block = 3; continue;
                case 2:
                    o0 = o1;
                case 3:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getBeanClass();
                    arg2 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).getClassInfo();
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getDefaultPropertyInclusions(o2, arg2);
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonIncludeProperties$Value) arg1).getIncluded();
                case 5:
                    if (o1 != null) { block = 8; continue; }
                case 6:
                    if (o0 == null) { block = 12; continue; }
                case 7:
                    iA1 = ((api.java.util.Set) o0).isEmpty();
                    if (iA1 != 0) { block = 12; continue; }
                case 8:
                    arg1 = ((api.java.util.List) arg3).iterator();
                case 9:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 12; continue; }
                case 10:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg2).getName();
                    iA2 = api.com.fasterxml.jackson.databind.util.IgnorePropertiesUtil.shouldIgnore(arg2, o0, o1);
                    if (iA2 == 0) { block = 9; continue; }
                case 11:
                    ((api.java.util.Iterator) arg1).remove();
                    block = 9; continue;
                case 12:
                    return arg3;
            }
        }
    }

    /** findBeanOrAddOnSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;Z)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findBeanOrAddOnSerializer(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).isPotentialBeanType(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isEnumType(o0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).constructBeanOrAddOnSerializer(arg1, arg2, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** findBeanProperties(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/ser/BeanSerializerBuilder;)Ljava/util/List; */
    public static Object findBeanProperties(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i2 = 0, i3 = 0, i4 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg2).findProperties();
                    o1 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).getConfig();
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).removeIgnorableTypes(o1, arg2, o0);
                    o2 = api.com.fasterxml.jackson.databind.MapperFeature.REQUIRE_SETTERS_FOR_GETTERS;
                    i2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o1).isEnabled(o2);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).removeSetterlessGetters(o1, arg2, o0);
                case 2:
                    i2 = ((api.java.util.List) o0).isEmpty();
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return o3;
                case 4:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).usesStaticTyping(o1, arg2, o3);
                    arg2 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).constructPropertyBuilder(o1, arg2);
                    o1 = api.java.util.ArrayList.$allocate();
                    i3 = ((api.java.util.List) o0).size();
                    ((api.java.util.ArrayList) o1).$init(i3);
                    o0 = ((api.java.util.List) o0).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o0).hasNext();
                    if (i3 == 0) { block = 15; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o0).next();
                    o6 = o3;
                    o6 = bridge.Runtime.cast(o6, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o6).getAccessor();
                    i4 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o6).isTypeId();
                    if (i4 == 0) { block = 9; continue; }
                case 7:
                    if (o3 == null) { block = 5; continue; }
                case 8:
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg3).setTypeId(o3);
                    block = 5; continue;
                case 9:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o6).findReferenceType();
                    if (o4 == null) { block = 12; continue; }
                case 10:
                    i4 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector$ReferenceProperty) o4).isBackReference();
                    if (i4 == 0) { block = 12; continue; }
                case 11:
                    block = 5; continue;
                case 12:
                    i4 = (o3 instanceof api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod ? 1 : 0);
                    if (i4 == 0) { block = 14; continue; }
                case 13:
                    o9 = o3;
                    o9 = bridge.Runtime.cast(o9, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    o4 = self;
                    o5 = arg1;
                    o7 = arg2;
                    i8 = i2;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) o4)._constructWriter(o5, o6, o7, i8, o9);
                    ((api.java.util.ArrayList) o1).add(o3);
                    block = 5; continue;
                case 14:
                    o9 = o3;
                    o9 = bridge.Runtime.cast(o9, api.com.fasterxml.jackson.databind.introspect.AnnotatedField.class);
                    o4 = self;
                    o5 = arg1;
                    o7 = arg2;
                    i8 = i2;
                    o3 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) o4)._constructWriter(o5, o6, o7, i8, o9);
                    ((api.java.util.ArrayList) o1).add(o3);
                    block = 5; continue;
                case 15:
                    return o1;
            }
        }
    }

    /** findBeanSerializer(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonSerializer; */
    public static Object findBeanSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.fasterxml.jackson.databind.MapperFeature.USE_STATIC_TYPING;
        i0 = ((api.com.fasterxml.jackson.databind.SerializerProvider) arg1).isEnabled$2(o0);
        arg1 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).findBeanOrAddOnSerializer(arg1, arg2, arg3, i0);
        return arg1;
    }

    /** findPropertyContentTypeSerializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public static Object findPropertyContentTypeSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).getAnnotationIntrospector();
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o1).findPropertyContentTypeResolver(arg2, arg3, arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).createTypeSerializer(arg2, o0);
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg2).getSubtypeResolver();
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o1).collectAndResolveSubtypesByClass(arg2, arg3, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) arg1).buildTypeSerializer(arg2, o0, arg3);
                case 3:
                    return arg1;
            }
        }
    }

    /** findPropertyTypeSerializer(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedMember;)Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public static Object findPropertyTypeSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).getAnnotationIntrospector();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findPropertyTypeResolver(arg2, arg3, arg1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self).createTypeSerializer(arg2, arg1);
                    block = 3; continue;
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg2).getSubtypeResolver();
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.SubtypeResolver) o1).collectAndResolveSubtypesByClass(arg2, arg3, arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeResolverBuilder) o0).buildTypeSerializer(arg2, arg1, arg3);
                case 3:
                    return arg1;
            }
        }
    }

    /** isPotentialBeanType(Ljava/lang/Class;)Z */
    public static int isPotentialBeanType(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.canBeABeanType(arg1);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    iA1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isProxyType(arg1);
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** processViews(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/ser/BeanSerializerBuilder;)V */
    public static void processViews(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null;
        int i1 = 0, i3 = 0, i4 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg2).getProperties();
                    o1 = api.com.fasterxml.jackson.databind.MapperFeature.DEFAULT_VIEW_INCLUSION;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o1);
                    i1 = ((api.java.util.List) o0).size();
                    o2 = new api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter[i1];
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 1:
                    if (i3 >= i1) { block = 9; continue; }
                case 2:
                    o5 = ((api.java.util.List) o0).get(i3);
                    o5 = bridge.Runtime.cast(o5, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.class);
                    o6 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o5).getViews();
                    if (o6 == null) { block = 6; continue; }
                case 3:
                    i7 = java.lang.reflect.Array.getLength(o6);
                    if (i7 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i4 = i4 + 1;
                    o5 = ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) self).constructFilteredBeanWriter(o5, o6);
                    ((Object[]) o2)[i3] = o5;
                    block = 8; continue;
                case 6:
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((Object[]) o2)[i3] = o5;
                case 8:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 9:
                    if (iA1 == 0) { block = 12; continue; }
                case 10:
                    if (i4 != 0) { block = 12; continue; }
                case 11:
                    return;
                case 12:
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerBuilder) arg2).setFilteredProperties(o2);
                    return;
            }
        }
    }

    /** removeIgnorableTypes(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Ljava/util/List;)V */
    public static void removeIgnorableTypes(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    arg3 = ((api.java.util.List) arg3).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i1 == 0) { block = 11; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) arg3).next();
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getAccessor();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    ((api.java.util.Iterator) arg3).remove();
                    block = 1; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) o1).getRawPrimaryType();
                    o2 = ((api.java.util.HashMap) o0).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Boolean.class);
                    if (o2 != null) { block = 9; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfigBase) arg1).getConfigOverride(o1);
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.ConfigOverride) o2).getIsIgnoredType();
                    if (o2 != null) { block = 8; continue; }
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).introspectClassAnnotations(o1);
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o2).getClassInfo();
                    o2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg2).isIgnorableType(o2);
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    o2 = api.java.lang.Boolean.FALSE;
                case 8:
                    ((api.java.util.HashMap) o0).put(o1, o2);
                case 9:
                    i1 = ((api.java.lang.Boolean) o2).booleanValue();
                    if (i1 == 0) { block = 1; continue; }
                case 10:
                    ((api.java.util.Iterator) arg3).remove();
                    block = 1; continue;
                case 11:
                    return;
            }
        }
    }

    /** removeOverlappingTypeIds(Lcom/fasterxml/jackson/databind/SerializerProvider;Lcom/fasterxml/jackson/databind/BeanDescription;Lcom/fasterxml/jackson/databind/ser/BeanSerializerBuilder;Ljava/util/List;)Ljava/util/List; */
    public static Object removeOverlappingTypeIds(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.List) arg4).size();
                    iA2 = 0;
                    arg2 = null;
                case 1:
                    if (iA2 >= iA1) { block = 11; continue; }
                case 2:
                    arg3 = ((api.java.util.List) arg4).get(iA2);
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.class);
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg3).getTypeSerializer();
                    if (o0 == null) { block = 10; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) o0).getTypeInclusion();
                    o2 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$As.EXTERNAL_PROPERTY;
                    if (o1 == o2) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.TypeSerializer) o0).getPropertyName();
                    o0 = api.com.fasterxml.jackson.databind.PropertyName.construct(o0);
                    o1 = ((api.java.util.List) arg4).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 10; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter.class);
                    if (o2 == arg3) { block = 6; continue; }
                case 8:
                    i2 = ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) o2).wouldConflictWithName(o0);
                    if (i2 == 0) { block = 6; continue; }
                case 9:
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.ser.BeanPropertyWriter) arg3).assignTypeSerializer(o0);
                case 10:
                    iA2 = iA2 + 1;
                    block = 1; continue;
                case 11:
                    return arg4;
            }
        }
    }

    /** removeSetterlessGetters(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/BeanDescription;Ljava/util/List;)V */
    public static void removeSetterlessGetters(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.List) arg3).iterator();
                case 1:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 5; continue; }
                case 2:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition.class);
                    iA3 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg2).couldDeserialize();
                    if (iA3 != 0) { block = 1; continue; }
                case 3:
                    iA2 = ((api.com.fasterxml.jackson.databind.introspect.BeanPropertyDefinition) arg2).isExplicitlyIncluded();
                    if (iA2 != 0) { block = 1; continue; }
                case 4:
                    ((api.java.util.Iterator) arg1).remove();
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** withConfig(Lcom/fasterxml/jackson/databind/cfg/SerializerFactoryConfig;)Lcom/fasterxml/jackson/databind/ser/SerializerFactory; */
    public static Object withConfig(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.ser.BasicSerializerFactory) self)._factoryConfig;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    return self;
                case 2:
                    o0 = ((api.java.lang.Object) self).$getClass();
                    o1 = api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory.class;
                    if (o0 != o1) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory.$allocate();
                    ((api.com.fasterxml.jackson.databind.ser.BeanSerializerFactory) o0).$init(arg1);
                    return o0;
                case 4:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Subtype of BeanSerializerFactory (";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.java.lang.Object) self).$getClass();
                    o1 = ((api.java.lang.Class) o1).getName();
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ") has not properly overridden method \'withAdditionalSerializers\': cannot instantiate subtype with additional serializer definitions";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }
}
