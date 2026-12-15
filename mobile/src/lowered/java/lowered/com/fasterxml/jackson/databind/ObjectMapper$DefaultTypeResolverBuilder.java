package lowered.com.fasterxml.jackson.databind;

/** ObjectMapper.java (com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder) */
public final class ObjectMapper$DefaultTypeResolverBuilder {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping; */
    public Object _appliesFor;
    /** Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator; */
    public Object _subtypeValidator;

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.jsontype.impl.LaissezFaireSubTypeValidator.instance;
        ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder) self).$init(arg1, o0);
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).$init();
        o0 = "Can not pass `null` DefaultTyping";
        arg1 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder._requireNonNull(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTyping.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder) self)._appliesFor = arg1;
        arg1 = "Can not pass `null` PolymorphicTypeValidator";
        arg1 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder._requireNonNull(arg2, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.jsontype.PolymorphicTypeValidator.class);
        ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder) self)._subtypeValidator = arg1;
        return;
    }

    /** _requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object; */
    public static Object _requireNonNull(Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    arg1 = api.java.lang.NullPointerException.$allocate();
                    ((api.java.lang.NullPointerException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** construct(Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTyping;Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator;)Lcom/fasterxml/jackson/databind/ObjectMapper$DefaultTypeResolverBuilder; */
    public static Object construct(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder.$allocate();
        ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder) o0).$init(arg1, arg2);
        return o0;
    }

    /** buildTypeDeserializer(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/jsontype/TypeDeserializer; */
    public static Object buildTypeDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder) self).useForType(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).$parent$buildTypeDeserializer(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** buildTypeSerializer(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/Collection;)Lcom/fasterxml/jackson/databind/jsontype/TypeSerializer; */
    public static Object buildTypeSerializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder) self).useForType(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.jsontype.impl.StdTypeResolverBuilder) self).$parent$buildTypeSerializer(arg1, arg2, arg3);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** subTypeValidator(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;)Lcom/fasterxml/jackson/databind/jsontype/PolymorphicTypeValidator; */
    public static Object subTypeValidator(Object self, Object arg1) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder) self)._subtypeValidator;
        return arg1;
    }

    /** useForType(Lcom/fasterxml/jackson/databind/JavaType;)Z */
    public static int useForType(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isPrimitive();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = api.com.fasterxml.jackson.databind.ObjectMapper$3.$SwitchMap$com$fasterxml$jackson$databind$ObjectMapper$DefaultTyping;
                    o2 = ((api.com.fasterxml.jackson.databind.ObjectMapper$DefaultTypeResolverBuilder) self)._appliesFor;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i0 = ((int[]) o0)[i2];
                    o2 = api.com.fasterxml.jackson.core.TreeNode.class;
                    i3 = 1;
                    if (i0 == i3) { block = 16; continue; }
                case 3:
                    i4 = 2;
                    if (i0 == i4) { block = 18; continue; }
                case 4:
                    i4 = 3;
                    if (i0 == i4) { block = 8; continue; }
                case 5:
                    i1 = 4;
                    if (i0 == i1) { block = 7; continue; }
                case 6:
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isJavaLangObject();
                    return iA1;
                case 7:
                    return i3;
                case 8:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isArrayType();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                    block = 8; continue;
                case 10:
                    i0 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg1).isReferenceType();
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getReferencedType();
                    block = 10; continue;
                case 12:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isFinal();
                    if (i0 != 0) { block = 15; continue; }
                case 13:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    iA1 = ((api.java.lang.Class) o2).isAssignableFrom(arg1);
                    if (iA1 != 0) { block = 15; continue; }
                case 14:
                    i1 = i3;
                case 15:
                    return i1;
                case 16:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isArrayType();
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                    block = 16; continue;
                case 18:
                    i0 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg1).isReferenceType();
                    if (i0 == 0) { block = 20; continue; }
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getReferencedType();
                    block = 18; continue;
                case 20:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isJavaLangObject();
                    if (i0 != 0) { block = 23; continue; }
                case 21:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isConcrete();
                    if (i0 != 0) { block = 24; continue; }
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    iA1 = ((api.java.lang.Class) o2).isAssignableFrom(arg1);
                    if (iA1 != 0) { block = 24; continue; }
                case 23:
                    i1 = i3;
                case 24:
                    return i1;
            }
        }
    }
}
