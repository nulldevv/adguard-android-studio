package lowered.com.fasterxml.jackson.databind.jsontype.impl;

/** com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver */
public final class ClassNameIdResolver {
    public static final String JAVA_UTIL_PKG = "java.util.";
    /** Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator; */
    public Object _subTypeValidator;

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/type/TypeFactory;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator.instance;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/type/TypeFactory;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self).$init(arg1, arg2);
        ((api.com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver) self)._subTypeValidator = arg3;
        return;
    }

    /** construct(Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Lcom/fasterxml/jackson/databind/jsontype/impl/ClassNameIdResolver; */
    public static Object construct(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver.$allocate();
        arg2 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg2).getTypeFactory();
        ((api.com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver) o0).$init(arg1, arg2, arg3);
        return o0;
    }

    /** _idFrom(Ljava/lang/Object;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/type/TypeFactory;)Ljava/lang/String; */
    public static Object _idFrom(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isEnumType(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.lang.Class) arg2).isEnum();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.java.lang.Class) arg2).getSuperclass();
                case 3:
                    o0 = ((api.java.lang.Class) arg2).getName();
                    o1 = "java.util.";
                    i1 = ((api.java.lang.String) o0).startsWith(o1);
                    if (i1 == 0) { block = 8; continue; }
                case 4:
                    iA2 = (arg1 instanceof api.java.util.EnumSet ? 1 : 0);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumSet.class);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.findEnumType(arg1);
                    arg2 = api.java.util.EnumSet.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg3).constructCollectionType(arg2, arg1);
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) arg1).toCanonical();
                    block = 12; continue;
                case 6:
                    iA2 = (arg1 instanceof api.java.util.EnumMap ? 1 : 0);
                    if (iA2 == 0) { block = 12; continue; }
                case 7:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.EnumMap.class);
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.findEnumType$2(arg1);
                    arg2 = api.java.lang.Object.class;
                    o0 = api.java.util.EnumMap.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.type.TypeFactory) arg3).constructMapType(o0, arg1, arg2);
                    o0 = ((api.com.fasterxml.jackson.databind.type.TypeBase) arg1).toCanonical();
                    block = 12; continue;
                case 8:
                    iA1 = 36;
                    iA1 = ((api.java.lang.String) o0).indexOf(iA1);
                    if (iA1 < 0) { block = 12; continue; }
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getOuterClass(arg2);
                    if (arg1 == null) { block = 12; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self)._baseType;
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getOuterClass(arg1);
                    if (arg1 != null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self)._baseType;
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o0 = ((api.java.lang.Class) arg1).getName();
                case 12:
                    return o0;
            }
        }
    }

    /** _typeFromId(Ljava/lang/String;Lcom/fasterxml/jackson/databind/DatabindContext;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object _typeFromId(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self)._baseType;
                    o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver) self)._subTypeValidator;
                    o0 = ((api.com.fasterxml.jackson.databind.DatabindContext) arg2).resolveAndValidateSubType(o0, arg1, o1);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    i1 = (arg2 instanceof api.com.fasterxml.jackson.databind.DeserializationContext ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.DeserializationContext.class);
                    o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self)._baseType;
                    o1 = "no such class found";
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg2).handleUnknownTypeId(o0, arg1, self, o1);
                    return arg1;
                case 3:
                    return o0;
            }
        }
    }

    /** getDescForKnownTypeIds()Ljava/lang/String; */
    public static Object getDescForKnownTypeIds(Object self) throws Throwable {
        Object o0 = null;
        o0 = "class name used as type id";
        return o0;
    }

    /** getMechanism()Lcom/fasterxml/jackson/annotation/JsonTypeInfo$Id; */
    public static Object getMechanism(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.annotation.JsonTypeInfo$Id.CLASS;
        return o0;
    }

    /** idFromValue(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object idFromValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.java.lang.Object) arg1).$getClass();
        o1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self)._typeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver) self)._idFrom(arg1, o0, o1);
        return arg1;
    }

    /** idFromValueAndType(Ljava/lang/Object;Ljava/lang/Class;)Ljava/lang/String; */
    public static Object idFromValueAndType(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.jsontype.impl.TypeIdResolverBase) self)._typeFactory;
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver) self)._idFrom(arg1, arg2, o0);
        return arg1;
    }

    /** registerSubtype(Ljava/lang/Class;Ljava/lang/String;)V */
    public static void registerSubtype(Object self, Object arg1, Object arg2) throws Throwable {
        return;
    }

    /** typeFromId(Lcom/fasterxml/jackson/databind/DatabindContext;Ljava/lang/String;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object typeFromId(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.ClassNameIdResolver) self)._typeFromId(arg2, arg1);
        return arg1;
    }
}
