package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** StdTypeResolverBuilder.java (com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) */
public final class StdTypeResolverBuilder {
    /** Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver; */
    public Object _customIdResolver;
    /** Ljava/lang/Class; */
    public Object _defaultImpl;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public Object _idType;
    /** Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As; */
    public Object _includeAs;
    public boolean _typeIdVisible;
    public String _typeProperty;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeIdVisible = i0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id;Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeIdVisible = i0;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._idType = arg1;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._includeAs = arg2;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeProperty = arg3;
        return;
    }

    /** noTypeInfoBuilder()Lcom/fasterxml/jackson/databind/jsontype/impl/StdTypeResolverBuilder; */
    public static Object noTypeInfoBuilder() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder.$allocate();
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o0).$init();
        o1 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.NONE;
        i2 = 0;
        o2 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o0).init(o1, o2);
        return o0;
    }

    /** allowPrimitiveTypes(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;)Z */
    public static int allowPrimitiveTypes(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** buildTypeDeserializer(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public static Object buildTypeDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i12 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o7 = self;
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._idType;
                    o1 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.NONE;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isPrimitive();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).allowPrimitiveTypes(arg1, arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).verifyBaseTypeValidity(arg1, arg2);
                    i5 = 0;
                    o5 = null;
                    i6 = 1;
                    o0 = self;
                    o1 = arg1;
                    o2 = arg2;
                    o4 = arg3;
                    o10 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o0).idResolver(o1, o2, o3, o4, i5, i6);
                    o13 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).defineDefaultImpl(arg1, arg2);
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._idType;
                    o1 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.DEDUCTION;
                    if (o0 != o1) { block = 7; continue; }
                case 6:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer.$allocate();
                    o8 = o0;
                    o9 = arg2;
                    o11 = o13;
                    o12 = arg1;
                    o13 = arg3;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsDeductionTypeDeserializer) o8).$init(o9, o10, o11, o12, o13);
                    return o0;
                case 7:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As;
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._includeAs;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 17; continue; }
                case 8:
                    i1 = 2;
                    if (i0 == i1) { block = 16; continue; }
                case 9:
                    i1 = 3;
                    if (i0 == i1) { block = 15; continue; }
                case 10:
                    i1 = 4;
                    if (i0 == i1) { block = 14; continue; }
                case 11:
                    i1 = 5;
                    if (i0 != i1) { block = 13; continue; }
                case 12:
                    block = 16; continue;
                case 13:
                    o0 = api.java.lang.IllegalStateException.$allocate();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "Do not know how to construct standard type serializer for inclusion type: ";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._includeAs;
                    ((api.java.lang.StringBuilder) o1).append$2(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.IllegalStateException) o0).$init(o1);
                    throw (Throwable) o0;
                case 14:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.impl.AsExternalTypeDeserializer.$allocate();
                    o11 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._typeProperty;
                    i12 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._typeIdVisible;
                    o8 = o0;
                    o9 = arg2;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsExternalTypeDeserializer) o8).$init(o9, o10, o11, i12, o13);
                    return o0;
                case 15:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeDeserializer.$allocate();
                    o11 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._typeProperty;
                    i12 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._typeIdVisible;
                    o8 = o0;
                    o9 = arg2;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeDeserializer) o8).$init(o9, o10, o11, i12, o13);
                    return o0;
                case 16:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer.$allocate();
                    o11 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._typeProperty;
                    i12 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._typeIdVisible;
                    o14 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._includeAs;
                    o8 = o0;
                    o9 = arg2;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeDeserializer) o8).$init(o9, o10, o11, i12, o13, o14);
                    return o0;
                case 17:
                    o0 = api.com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer.$allocate();
                    o11 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._typeProperty;
                    i12 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o7)._typeIdVisible;
                    o8 = o0;
                    o9 = arg2;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeDeserializer) o8).$init(o9, o10, o11, i12, o13);
                    return o0;
            }
        }
    }

    /** buildTypeSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public static Object buildTypeSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i2 = 0, i8 = 0, i9 = 0, iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._idType;
                    o1 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.NONE;
                    i2 = 0;
                    o2 = null;
                    if (o0 != o1) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isPrimitive();
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).allowPrimitiveTypes(arg1, arg2);
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    return o2;
                case 5:
                    o6 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).subTypeValidator(arg1);
                    i8 = 1;
                    i9 = 0;
                    o9 = null;
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    o7 = arg3;
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) o3).idResolver(o4, o5, o6, o7, i8, i9);
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._idType;
                    arg3 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.DEDUCTION;
                    if (arg2 != arg3) { block = 7; continue; }
                case 6:
                    arg2 = api.com.fasterxml.jackson.databind.jsontype.impl.AsExistingPropertyTypeSerializer.$allocate();
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeProperty;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsExistingPropertyTypeSerializer) arg2).$init(arg1, o2, arg3);
                    return arg2;
                case 7:
                    arg2 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$As;
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._includeAs;
                    iA3 = ((api.java.lang.Enum) arg3).ordinal();
                    iA2 = ((int[]) arg2)[iA3];
                    iA3 = 1;
                    if (iA2 == iA3) { block = 17; continue; }
                case 8:
                    iA3 = 2;
                    if (iA2 == iA3) { block = 16; continue; }
                case 9:
                    iA3 = 3;
                    if (iA2 == iA3) { block = 15; continue; }
                case 10:
                    iA3 = 4;
                    if (iA2 == iA3) { block = 14; continue; }
                case 11:
                    iA3 = 5;
                    if (iA2 != iA3) { block = 13; continue; }
                case 12:
                    arg2 = api.com.fasterxml.jackson.databind.jsontype.impl.AsExistingPropertyTypeSerializer.$allocate();
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeProperty;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsExistingPropertyTypeSerializer) arg2).$init(arg1, o2, arg3);
                    return arg2;
                case 13:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Do not know how to construct standard type serializer for inclusion type: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._includeAs;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 14:
                    arg2 = api.com.fasterxml.jackson.databind.jsontype.impl.AsExternalTypeSerializer.$allocate();
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeProperty;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsExternalTypeSerializer) arg2).$init(arg1, o2, arg3);
                    return arg2;
                case 15:
                    arg2 = api.com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsWrapperTypeSerializer) arg2).$init(arg1, o2);
                    return arg2;
                case 16:
                    arg2 = api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeSerializer.$allocate();
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeProperty;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsPropertyTypeSerializer) arg2).$init(arg1, o2, arg3);
                    return arg2;
                case 17:
                    arg2 = api.com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeSerializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.AsArrayTypeSerializer) arg2).$init(arg1, o2);
                    return arg2;
            }
        }
    }

    /** defaultImpl(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object defaultImpl(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).defaultImpl(arg1);
        return arg1;
    }

    /** defaultImpl(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/jsontype/impl/StdTypeResolverBuilder; */
    public static Object defaultImpl$2(Object self, Object arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._defaultImpl = arg1;
        return self;
    }

    /** defineDefaultImpl(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object defineDefaultImpl(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._defaultImpl;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 5; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.MapperFeature.USE_BASE_TYPE_AS_DEFAULT_IMPL;
                    iA1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isEnabled(o0);
                    if (iA1 == 0) { block = 4; continue; }
                case 2:
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isAbstract();
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    block = 13; continue;
                case 4:
                    arg2 = o1;
                    block = 13; continue;
                case 5:
                    o2 = api.java.lang.Void.class;
                    if (o0 == o2) { block = 12; continue; }
                case 6:
                    o2 = api.com.fasterxml.jackson.databind.annotation.NoClass.class;
                    if (o0 != o2) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).hasRawClass(o0);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    block = 13; continue;
                case 10:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._defaultImpl;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isTypeOrSuperTypeOf(o0);
                    if (i0 == 0) { block = 4; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getTypeFactory();
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._defaultImpl;
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructSpecializedType(arg2, o0);
                    block = 13; continue;
                case 12:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getTypeFactory();
                    arg2 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._defaultImpl;
                    arg2 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg1).constructType(arg2);
                case 13:
                    return arg2;
            }
        }
    }

    /** getDefaultImpl()Ljava/lang/Class; */
    public static Object getDefaultImpl(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._defaultImpl;
        return o0;
    }

    /** getTypeProperty()Ljava/lang/String; */
    public static Object getTypeProperty(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeProperty;
        return o0;
    }

    /** idResolver(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;Ljava/util/Collection;ZZ)Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver; */
    public static Object idResolver(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, int arg6) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._customIdResolver;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._idType;
                    if (o0 == null) { block = 13; continue; }
                case 3:
                    o1 = api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder$1.$SwitchMap$com$fasterxml$jackson$annotation$JsonTypeInfo$Id;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o1)[i0];
                    i1 = 1;
                    if (i0 == i1) { block = 12; continue; }
                case 4:
                    i1 = 2;
                    if (i0 == i1) { block = 12; continue; }
                case 5:
                    i1 = 3;
                    if (i0 == i1) { block = 11; continue; }
                case 6:
                    iA3 = 4;
                    if (i0 == iA3) { block = 10; continue; }
                case 7:
                    iA1 = 5;
                    if (i0 != iA1) { block = 9; continue; }
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 9:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "Do not know how to construct standard type id resolver for idType: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    arg3 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._idType;
                    ((api.java.lang.StringBuilder) arg2).append$2(arg3);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 10:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.impl.TypeNameIdResolver.construct(arg1, arg2, arg4, arg5, arg6);
                    return arg1;
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.impl.MinimalClassNameIdResolver.construct(arg2, arg1, arg3);
                    return arg1;
                case 12:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver.construct(arg2, arg1, arg3);
                    return arg1;
                case 13:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = "Cannot build, \'init()\' not yet called";
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** inclusion(Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object inclusion(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).inclusion(arg1);
        return arg1;
    }

    /** inclusion(Lcom/fasterxml/jackson/annotation/JsonTypeInfo$As;)Lcom/fasterxml/jackson/databind/jsontype/impl/StdTypeResolverBuilder; */
    public static Object inclusion$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._includeAs = arg1;
                    return self;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "includeAs cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** init(Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id;Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object init(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).init(arg1, arg2);
        return arg1;
    }

    /** init(Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id;Lcom/fasterxml/jackson/databind/jsontype/TypeIdResolver;)Lcom/fasterxml/jackson/databind/jsontype/impl/StdTypeResolverBuilder; */
    public static Object init$2(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._idType = arg1;
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._customIdResolver = arg2;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) arg1).getDefaultPropertyName();
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeProperty = arg1;
                    return self;
                case 2:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "idType cannot be null";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** isTypeIdVisible()Z */
    public static int isTypeIdVisible(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeIdVisible;
        return i0;
    }

    /** reportInvalidBaseType(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator; */
    public static Object reportInvalidBaseType(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.java.lang.IllegalArgumentException.$allocate();
        arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg3);
        arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
        arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.classNameOf(arg2);
        arg2 = new api.java.lang.Object[] {(api.java.lang.Object) arg3, (api.java.lang.Object) arg2};
        arg3 = "Configured `PolymorphicTypeValidator` (of type %s) denied resolution of all subtypes of base type %s";
        arg2 = api.java.lang.String.format(arg3, arg2);
        ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
        throw (Throwable) arg1;
    }

    /** subTypeValidator(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;)Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator; */
    public static Object subTypeValidator(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getPolymorphicTypeValidator();
        return arg1;
    }

    /** typeIdVisibility(Z)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object typeIdVisibility(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).typeIdVisibility(arg1);
        return oA1;
    }

    /** typeIdVisibility(Z)Lcom/fasterxml/jackson/databind/jsontype/impl/StdTypeResolverBuilder; */
    public static Object typeIdVisibility$2(Object self, int arg1) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeIdVisible = arg1;
        return self;
    }

    /** typeProperty(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/jsontype/TypeResolverBuilder; */
    public static Object typeProperty(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).typeProperty(arg1);
        return arg1;
    }

    /** typeProperty(Ljava/lang/String;)Lcom/fasterxml/jackson/databind/jsontype/impl/StdTypeResolverBuilder; */
    public static Object typeProperty$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.String) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._idType;
                    arg1 = ((api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id) arg1).getDefaultPropertyName();
                case 3:
                    ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._typeProperty = arg1;
                    return self;
            }
        }
    }

    /** verifyBaseTypeValidity(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator; */
    public static Object verifyBaseTypeValidity(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).subTypeValidator(arg1);
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self)._idType;
                    o2 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.CLASS;
                    if (o1 == o2) { block = 2; continue; }
                case 1:
                    o2 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.MINIMAL_CLASS;
                    if (o1 != o2) { block = 6; continue; }
                case 2:
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator) o0).validateBaseType(arg1, arg2);
                    o2 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.DENIED;
                    if (o1 != o2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).reportInvalidBaseType(arg1, arg2, o0);
                    return arg1;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator$Validity.ALLOWED;
                    if (o1 != arg1) { block = 6; continue; }
                case 5:
                    arg1 = api.com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator.instance;
                    return arg1;
                case 6:
                    return o0;
            }
        }
    }
}
