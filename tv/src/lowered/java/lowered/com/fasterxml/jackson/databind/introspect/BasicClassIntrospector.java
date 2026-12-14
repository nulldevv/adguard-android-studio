package lowered.com.fasterxml.jackson.databind.introspect;

/** com.fasterxml.jackson.databind.introspect.BasicClassIntrospector */
public final class BasicClassIntrospector {
    /** Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object BOOLEAN_DESC;
    /** Ljava/lang/Class; */
    public static Object CLS_JSON_NODE;
    /** Ljava/lang/Class; */
    public static Object CLS_OBJECT;
    /** Ljava/lang/Class; */
    public static Object CLS_STRING;
    /** Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object INT_DESC;
    /** Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object LONG_DESC;
    /** Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object OBJECT_DESC;
    /** Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object STRING_DESC;
    public static final long serialVersionUID = 2L;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = api.java.lang.Object.class;
        api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.CLS_OBJECT = o0;
        o1 = api.java.lang.String.class;
        api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.CLS_STRING = o1;
        o2 = api.com.fasterxml.jackson.databind.JsonNode.class;
        api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.CLS_JSON_NODE = o2;
        o2 = api.com.fasterxml.jackson.databind.type.SimpleType.constructUnsafe(o1);
        o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.createPrimordial(o1);
        i3 = 0;
        o3 = null;
        o1 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forOtherUse(o3, o2, o1);
        api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.STRING_DESC = o1;
        o1 = api.java.lang.Boolean.TYPE;
        o2 = api.com.fasterxml.jackson.databind.type.SimpleType.constructUnsafe(o1);
        o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.createPrimordial(o1);
        o1 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forOtherUse(o3, o2, o1);
        api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.BOOLEAN_DESC = o1;
        o1 = api.java.lang.Integer.TYPE;
        o2 = api.com.fasterxml.jackson.databind.type.SimpleType.constructUnsafe(o1);
        o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.createPrimordial(o1);
        o1 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forOtherUse(o3, o2, o1);
        api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.INT_DESC = o1;
        o1 = api.java.lang.Long.TYPE;
        o2 = api.com.fasterxml.jackson.databind.type.SimpleType.constructUnsafe(o1);
        o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.createPrimordial(o1);
        o1 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forOtherUse(o3, o2, o1);
        api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.LONG_DESC = o1;
        o1 = api.com.fasterxml.jackson.databind.type.SimpleType.constructUnsafe(o0);
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.createPrimordial(o0);
        o0 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forOtherUse(o3, o1, o0);
        api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.OBJECT_DESC = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector) self).$init();
        return;
    }

    /** _findStdJdkCollectionDesc(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object _findStdJdkCollectionDesc(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._isStdJDKCollection(arg2);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._resolveAnnotatedClass(arg1, arg2, arg1);
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forOtherUse(arg1, arg2, o0);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _findStdTypeDesc(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object _findStdTypeDesc(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i1 = ((api.java.lang.Class) o0).isPrimitive();
                    if (i1 == 0) { block = 7; continue; }
                case 1:
                    arg1 = api.java.lang.Integer.TYPE;
                    if (o0 != arg1) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.INT_DESC;
                    return arg1;
                case 3:
                    arg1 = api.java.lang.Long.TYPE;
                    if (o0 != arg1) { block = 5; continue; }
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.LONG_DESC;
                    return arg1;
                case 5:
                    arg1 = api.java.lang.Boolean.TYPE;
                    if (o0 != arg1) { block = 20; continue; }
                case 6:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.BOOLEAN_DESC;
                    return arg1;
                case 7:
                    i1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJDKClass(o0);
                    if (i1 == 0) { block = 18; continue; }
                case 8:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.CLS_OBJECT;
                    if (o0 != arg1) { block = 10; continue; }
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.OBJECT_DESC;
                    return arg1;
                case 10:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.CLS_STRING;
                    if (o0 != arg1) { block = 12; continue; }
                case 11:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.STRING_DESC;
                    return arg1;
                case 12:
                    arg1 = api.java.lang.Integer.class;
                    if (o0 != arg1) { block = 14; continue; }
                case 13:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.INT_DESC;
                    return arg1;
                case 14:
                    arg1 = api.java.lang.Long.class;
                    if (o0 != arg1) { block = 16; continue; }
                case 15:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.LONG_DESC;
                    return arg1;
                case 16:
                    arg1 = api.java.lang.Boolean.class;
                    if (o0 != arg1) { block = 20; continue; }
                case 17:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.BOOLEAN_DESC;
                    return arg1;
                case 18:
                    o1 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.CLS_JSON_NODE;
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o0);
                    if (i1 == 0) { block = 20; continue; }
                case 19:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.createPrimordial(o0);
                    arg1 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forOtherUse(arg1, arg2, o0);
                    return arg1;
                case 20:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** _isStdJDKCollection(Lcom/fasterxml/jackson/databind/JavaType;)Z */
    public static int _isStdJDKCollection(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isContainerType();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isArrayType();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJDKClass(arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 4:
                    o0 = api.java.util.Collection.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 != 0) { block = 6; continue; }
                case 5:
                    o0 = api.java.util.Map.class;
                    iA1 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    iA1 = 1;
                    return iA1;
                case 7:
                    return i1;
            }
        }
    }

    /** _resolveAnnotatedClass(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object _resolveAnnotatedClass(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolve(arg1, arg2, arg3);
        return arg1;
    }

    /** _resolveAnnotatedWithoutSuperTypes(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object _resolveAnnotatedWithoutSuperTypes(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes$2(arg1, arg2, arg3);
        return arg1;
    }

    /** collectProperties(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;Z)Lcom/fasterxml/jackson/databind/introspect/POJOPropertiesCollector; */
    public static Object collectProperties(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._resolveAnnotatedClass(arg1, arg2, arg3);
                    iA3 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isRecordType();
                    if (iA3 == 0) { block = 3; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAccessorNaming();
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider) arg3).forRecord(arg1, o2);
                case 2:
                    o5 = arg3;
                    block = 4; continue;
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAccessorNaming();
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider) arg3).forPOJO(arg1, o2);
                    block = 2; continue;
                case 4:
                    o0 = self;
                    o1 = arg1;
                    o3 = arg2;
                    i4 = arg4;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) o0).constructPropertyCollector(o1, o2, o3, i4, o5);
                    return arg1;
            }
        }
    }

    /** collectPropertiesWithBuilder(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;Lcom/fasterxml/jackson/databind/BeanDescription;Z)Lcom/fasterxml/jackson/databind/introspect/POJOPropertiesCollector; */
    public static Object collectPropertiesWithBuilder(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i4 = 0;
        o2 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._resolveAnnotatedClass(arg1, arg2, arg3);
        arg3 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAccessorNaming();
        o5 = ((api.com.fasterxml.jackson.databind.introspect.AccessorNamingStrategy$Provider) arg3).forBuilder(arg1, o2, arg4);
        o0 = self;
        o1 = arg1;
        o3 = arg2;
        i4 = arg5;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) o0).constructPropertyCollector(o1, o2, o3, i4, o5);
        return arg1;
    }

    /** constructPropertyCollector(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass;Lcom/fasterxml/jackson/databind/JavaType;ZLcom/fasterxml/jackson/databind/introspect/AccessorNamingStrategy;)Lcom/fasterxml/jackson/databind/introspect/POJOPropertiesCollector; */
    public static Object constructPropertyCollector(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i2 = 0;
        o6 = api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector.$allocate();
        o0 = o6;
        o1 = arg1;
        i2 = arg4;
        o3 = arg3;
        o4 = arg2;
        o5 = arg5;
        ((api.com.fasterxml.jackson.databind.introspect.POJOPropertiesCollector) o0).$init(o1, i2, o3, o4, o5);
        return o6;
    }

    /** copy()Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector; */
    public static Object copy(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) o0).$init();
        return o0;
    }

    /** forClassAnnotations(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object forClassAnnotations(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self).forClassAnnotations(arg1, arg2, arg3);
        return arg1;
    }

    /** forClassAnnotations(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object forClassAnnotations$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._findStdTypeDesc(arg1, arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._resolveAnnotatedClass(arg1, arg2, arg3);
                    o0 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forOtherUse(arg1, arg2, arg3);
                case 2:
                    return o0;
            }
        }
    }

    /** forCreation(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object forCreation(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self).forCreation(arg1, arg2, arg3);
        return arg1;
    }

    /** forCreation(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object forCreation$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._findStdTypeDesc(arg1, arg2);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._findStdJdkCollectionDesc(arg1, arg2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self).collectProperties(arg1, arg2, arg3, i0);
                    o0 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forDeserialization(arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** forDeserialization(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object forDeserialization(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self).forDeserialization(arg1, arg2, arg3);
        return arg1;
    }

    /** forDeserialization(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object forDeserialization$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._findStdTypeDesc(arg1, arg2);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._findStdJdkCollectionDesc(arg1, arg2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 0;
                    o0 = null;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self).collectProperties(arg1, arg2, arg3, i0);
                    o0 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forDeserialization(arg1);
                case 3:
                    return o0;
            }
        }
    }

    /** forDeserializationWithBuilder(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object forDeserializationWithBuilder(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self).forDeserializationWithBuilder(arg1, arg2, arg3);
        return arg1;
    }

    /** forDeserializationWithBuilder(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object forDeserializationWithBuilder$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self).forDeserializationWithBuilder(arg1, arg2, arg3, arg4);
        return arg1;
    }

    /** forDeserializationWithBuilder(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object forDeserializationWithBuilder$3(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i4 = 0, i5 = 0;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) o0).collectPropertiesWithBuilder(o1, o2, o3, o4, i5);
        arg1 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forDeserialization(arg1);
        return arg1;
    }

    /** forDeserializationWithBuilder(Lcom/fasterxml/jackson/databind/DeserializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object forDeserializationWithBuilder$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i5 = 0;
        i5 = 0;
        o5 = null;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = arg4;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) o0).collectPropertiesWithBuilder(o1, o2, o3, o4, i5);
        arg1 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forDeserialization(arg1);
        return arg1;
    }

    /** forDirectClassAnnotations(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object forDirectClassAnnotations(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self).forDirectClassAnnotations(arg1, arg2, arg3);
        return arg1;
    }

    /** forDirectClassAnnotations(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object forDirectClassAnnotations$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._findStdTypeDesc(arg1, arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._resolveAnnotatedWithoutSuperTypes(arg1, arg2, arg3);
                    o0 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forOtherUse(arg1, arg2, arg3);
                case 2:
                    return o0;
            }
        }
    }

    /** forSerialization(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/BeanDescription; */
    public static Object forSerialization(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self).forSerialization(arg1, arg2, arg3);
        return arg1;
    }

    /** forSerialization(Lcom/fasterxml/jackson/databind/SerializationConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/BasicBeanDescription; */
    public static Object forSerialization$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._findStdTypeDesc(arg1, arg2);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self)._findStdJdkCollectionDesc(arg1, arg2);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    i0 = 1;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.BasicClassIntrospector) self).collectProperties(arg1, arg2, arg3, i0);
                    o0 = api.com.fasterxml.jackson.databind.introspect.BasicBeanDescription.forSerialization(arg1);
                case 3:
                    return o0;
            }
        }
    }
}
