package lowered.com.fasterxml.jackson.databind.deser;

/** DeserializerCache.java (com.fasterxml.jackson.databind.deser.DeserializerCache) */
public final class DeserializerCache {
    public static final long serialVersionUID = 1L;
    /** Lcom/fasterxml/jackson/databind/util/LRUMap; */
    public Object _cachedDeserializers;
    /** Ljava/util/HashMap; */
    public Object _incompleteDeserializers;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 2000;
        ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        i1 = 8;
        ((api.java.util.HashMap) o0).$init(i1);
        ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers = o0;
        i0 = arg1 >> 2;
        i1 = 64;
        i0 = api.java.lang.Math.min(i1, i0);
        o1 = api.com.fasterxml.jackson.databind.util.LRUMap.$allocate();
        ((api.com.fasterxml.jackson.databind.util.LRUMap) o1).$init(i0, arg1);
        ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._cachedDeserializers = o1;
        return;
    }

    /** _hasCustomHandlers(Lcom/fasterxml/jackson/databind/JavaType;)Z */
    public static int _hasCustomHandlers(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isContainerType();
                    if (i0 == 0) { block = 8; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getContentType();
                    i1 = 1;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getValueHandler();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).getTypeHandler();
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    return i1;
                case 5:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isMapLikeType();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getKeyType();
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getValueHandler();
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    return i1;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** _verifyAsClass(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Class; */
    public static Object _verifyAsClass(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = (arg1 instanceof api.java.lang.Class ? 1 : 0);
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Class.class);
                    if (arg1 == arg3) { block = 7; continue; }
                case 4:
                    iA2 = api.com.fasterxml.jackson.databind.util.ClassUtil.isBogusClass(arg1);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    return arg1;
                case 7:
                    return o0;
                case 8:
                    arg3 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "AnnotationIntrospector.";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg2 = "() returned value of type ";
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ": expected type JsonSerializer or Class<JsonSerializer> instead";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) arg3).$init(arg1);
                    throw (Throwable) arg3;
            }
        }
    }

    /** modifyTypeByAnnotation(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JavaType; */
    public static Object modifyTypeByAnnotation(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isMapLikeType();
                    if (i1 == 0) { block = 8; continue; }
                case 3:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getKeyType();
                    if (o1 == null) { block = 8; continue; }
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getValueHandler();
                    if (o1 != null) { block = 8; continue; }
                case 5:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findKeyDeserializer(arg2);
                    if (o1 == null) { block = 8; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).keyDeserializerInstance(arg2, o1);
                    if (o1 == null) { block = 8; continue; }
                case 7:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.type.MapLikeType.class);
                    arg3 = ((api.com.fasterxml.jackson.databind.type.MapLikeType) arg3).withKeyValueHandler(o1);
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getContentType();
                    if (o1 == null) { block = 18; continue; }
                case 9:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) o1).getValueHandler();
                    if (o1 != null) { block = 18; continue; }
                case 10:
                    o1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findContentDeserializer(arg2);
                    if (o1 == null) { block = 18; continue; }
                case 11:
                    i2 = (o1 instanceof api.com.fasterxml.jackson.databind.JsonDeserializer ? 1 : 0);
                    if (i2 == 0) { block = 13; continue; }
                case 12:
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    block = 16; continue;
                case 13:
                    o2 = "findContentDeserializer";
                    o3 = api.com.fasterxml.jackson.databind.JsonDeserializer$None.class;
                    o1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._verifyAsClass(o1, o2, o3);
                    if (o1 == null) { block = 15; continue; }
                case 14:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).deserializerInstance(arg2, o1);
                    block = 16; continue;
                case 15:
                    i1 = 0;
                    o1 = null;
                case 16:
                    if (o1 == null) { block = 18; continue; }
                case 17:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).withContentValueHandler(o1);
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    arg1 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).refineDeserializationType(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** _createAndCache2(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _createAndCache2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg2 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._createDeserializer(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.IllegalArgumentException error) {
                        caughtError = error;
                        block = 12; continue;
                    }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 3:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._hasCustomHandlers(arg3);
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    i0 = ((api.com.fasterxml.jackson.databind.JsonDeserializer) arg2).isCachable();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    i1 = (arg2 instanceof api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 8:
                    o1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers;
                    ((api.java.util.HashMap) o1).put(arg3, arg2);
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer.class);
                    ((api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer) o1).resolve(arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers;
                    ((api.java.util.HashMap) arg1).remove(arg3);
                case 9:
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._cachedDeserializers;
                    ((api.com.fasterxml.jackson.databind.util.LRUMap) arg1).put(arg3, arg2);
                case 11:
                    return arg2;
                case 12:
                    arg2 = caughtError;
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.exceptionMessage(arg2);
                    arg1 = api.com.fasterxml.jackson.databind.JsonMappingException.from$2(arg1, arg3, arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _createAndCacheValueDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _createAndCacheValueDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._findCachedDeserializer(arg3);
                        if (o1 == null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return o1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 17; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers;
                        i1 = ((api.java.util.HashMap) o1).size();
                        if (i1 <= 0) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    try {
                        o2 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers;
                        o2 = ((api.java.util.HashMap) o2).get(arg3);
                        o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                        if (o2 == null) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 7:
                    return o2;
                case 8:
                    try {
                        arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._createAndCache2(arg1, arg2, arg3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 13; continue;
                    }
                case 9:
                    if (i1 != 0) { block = 12; continue; }
                case 10:
                    try {
                        arg2 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers;
                        iA2 = ((api.java.util.HashMap) arg2).size();
                        if (iA2 <= 0) { block = 12; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 11:
                    try {
                        arg2 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers;
                        ((api.java.util.HashMap) arg2).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 12:
                    try {
                        bridge.Runtime.unlock(o0);
                        return arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 13:
                    try {
                        arg1 = caughtError;
                        if (i1 != 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 14:
                    try {
                        arg2 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers;
                        iA2 = ((api.java.util.HashMap) arg2).size();
                        if (iA2 <= 0) { block = 16; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 15:
                    try {
                        arg2 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers;
                        ((api.java.util.HashMap) arg2).clear();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 16:
                    try {
                        throw (Throwable) arg1;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 17:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 18:
                    throw (Throwable) arg1;
            }
        }
    }

    /** _createDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _createDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isAbstract();
                    if (i1 != 0) { block = 3; continue; }
                case 1:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isMapLikeType();
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isCollectionLikeType();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).mapAbstractType(o0, arg3);
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).introspect(arg3);
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getClassInfo();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self).findDeserializerFromAnnotation(arg1, o2);
                    if (o2 == null) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).getClassInfo();
                    o2 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self).modifyTypeByAnnotation(arg1, o2, arg3);
                    if (o2 == arg3) { block = 8; continue; }
                case 7:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).introspect(o2);
                    arg3 = o2;
                case 8:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).findPOJOBuilder();
                    if (o2 == null) { block = 10; continue; }
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createBuilderBasedDeserializer(arg1, arg3, o1, o2);
                    return arg1;
                case 10:
                    o2 = ((api.com.fasterxml.jackson.databind.BeanDescription) o1).findDeserializationConverter();
                    if (o2 != null) { block = 12; continue; }
                case 11:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._createDeserializer2(arg1, arg2, arg3, o1);
                    return arg1;
                case 12:
                    o3 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTypeFactory();
                    o3 = ((api.com.fasterxml.jackson.databind.util.Converter) o2).getInputType(o3);
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    iA3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).hasRawClass(arg3);
                    if (iA3 != 0) { block = 14; continue; }
                case 13:
                    o1 = ((api.com.fasterxml.jackson.databind.DeserializationConfig) o0).introspect(o3);
                case 14:
                    arg3 = api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer.$allocate();
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._createDeserializer2(arg1, arg2, o3, o1);
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer) arg3).$init(o2, o3, arg1);
                    return arg3;
            }
        }
    }

    /** _createDeserializer2(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/BeanDescription;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _createDeserializer2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getConfig();
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isEnumType();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createEnumDeserializer(arg1, arg3, arg4);
                    return arg1;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isContainerType();
                    if (i1 == 0) { block = 15; continue; }
                case 3:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isArrayType();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.type.ArrayType.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createArrayDeserializer(arg1, arg3, arg4);
                    return arg1;
                case 5:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isMapLikeType();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 10; continue; }
                case 6:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg4).findExpectedFormat(o2);
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o1).getShape();
                    o3 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.OBJECT;
                    if (o1 == o3) { block = 10; continue; }
                case 7:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.type.MapLikeType.class);
                    i0 = (arg3 instanceof api.com.fasterxml.jackson.databind.type.MapType ? 1 : 0);
                    if (i0 == 0) { block = 9; continue; }
                case 8:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.type.MapType.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createMapDeserializer(arg1, arg3, arg4);
                    return arg1;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createMapLikeDeserializer(arg1, arg3, arg4);
                    return arg1;
                case 10:
                    i1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).isCollectionLikeType();
                    if (i1 == 0) { block = 15; continue; }
                case 11:
                    o1 = ((api.com.fasterxml.jackson.databind.BeanDescription) arg4).findExpectedFormat(o2);
                    o1 = ((api.com.fasterxml.jackson.annotation.JsonFormat$Value) o1).getShape();
                    o2 = api.com.fasterxml.jackson.annotation.JsonFormat$Shape.OBJECT;
                    if (o1 == o2) { block = 15; continue; }
                case 12:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.type.CollectionLikeType.class);
                    i0 = (arg3 instanceof api.com.fasterxml.jackson.databind.type.CollectionType ? 1 : 0);
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.type.CollectionType.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createCollectionDeserializer(arg1, arg3, arg4);
                    return arg1;
                case 14:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createCollectionLikeDeserializer(arg1, arg3, arg4);
                    return arg1;
                case 15:
                    i1 = ((api.com.fasterxml.jackson.core.type.ResolvedType) arg3).isReferenceType();
                    if (i1 == 0) { block = 17; continue; }
                case 16:
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.type.ReferenceType.class);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createReferenceDeserializer(arg1, arg3, arg4);
                    return arg1;
                case 17:
                    o1 = api.com.fasterxml.jackson.databind.JsonNode.class;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o2);
                    if (i1 == 0) { block = 19; continue; }
                case 18:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createTreeDeserializer(o0, arg3, arg4);
                    return arg1;
                case 19:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createBeanDeserializer(arg1, arg3, arg4);
                    return arg1;
            }
        }
    }

    /** _findCachedDeserializer(Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _findCachedDeserializer(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    i0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._hasCustomHandlers(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._cachedDeserializers;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.LRUMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    return arg1;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Null JavaType passed";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** _handleUnknownKeyDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public static Object _handleUnknownKeyDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Cannot find a (Map) Key deserializer for type ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg2);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(arg2, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.KeyDeserializer.class);
        return arg1;
    }

    /** _handleUnknownValueDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object _handleUnknownValueDeserializer(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i0 = api.com.fasterxml.jackson.databind.util.ClassUtil.isConcrete(o0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot find a Value deserializer for abstract type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(arg2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    return arg1;
                case 2:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Cannot find a Value deserializer for type ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.lang.StringBuilder) o0).append$2(arg2);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).reportBadDefinition(arg2, o0);
                    arg1 = bridge.Runtime.cast(arg1, api.com.fasterxml.jackson.databind.JsonDeserializer.class);
                    return arg1;
            }
        }
    }

    /** cachedDeserializersCount()I */
    public static int cachedDeserializersCount(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._cachedDeserializers;
        i0 = ((api.com.fasterxml.jackson.databind.util.LRUMap) o0).size();
        return i0;
    }

    /** findConverter(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/util/Converter; */
    public static Object findConverter(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findDeserializationConverter(arg2);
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

    /** findConvertingDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/Annotated;Lcom/fasterxml/jackson/databind/JsonDeserializer;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findConvertingDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self).findConverter(arg1, arg2);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    return arg3;
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getTypeFactory();
                    arg1 = ((api.com.fasterxml.jackson.databind.util.Converter) arg2).getInputType(arg1);
                    o0 = api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer.$allocate();
                    ((api.com.fasterxml.jackson.databind.deser.std.StdDelegatingDeserializer) o0).$init(arg2, arg1, arg3);
                    return o0;
            }
        }
    }

    /** findDeserializerFromAnnotation(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/introspect/Annotated;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findDeserializerFromAnnotation(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).getAnnotationIntrospector();
                    o0 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o0).findDeserializer(arg2);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.DeserializationContext) arg1).deserializerInstance(arg2, o0);
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self).findConvertingDeserializer(arg1, arg2, o0);
                    return arg1;
            }
        }
    }

    /** findKeyDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/KeyDeserializer; */
    public static Object findKeyDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.com.fasterxml.jackson.databind.deser.DeserializerFactory) arg2).createKeyDeserializer(arg1, arg3);
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._handleUnknownKeyDeserializer(arg1, arg3);
                    return arg1;
                case 2:
                    iA3 = (arg2 instanceof api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer ? 1 : 0);
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    arg3 = arg2;
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer.class);
                    ((api.com.fasterxml.jackson.databind.deser.ResolvableDeserializer) arg3).resolve(arg1);
                case 4:
                    return arg2;
            }
        }
    }

    /** findValueDeserializer(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;Lcom/fasterxml/jackson/databind/JavaType;)Lcom/fasterxml/jackson/databind/JsonDeserializer; */
    public static Object findValueDeserializer(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._findCachedDeserializer(arg3);
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._createAndCacheValueDeserializer(arg1, arg2, arg3);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._handleUnknownValueDeserializer(arg1, arg3);
                case 3:
                    return o0;
            }
        }
    }

    /** flushCachedDeserializers()V */
    public static void flushCachedDeserializers(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._cachedDeserializers;
        ((api.com.fasterxml.jackson.databind.util.LRUMap) o0).clear();
        return;
    }

    /** hasValueDeserializerFor(Lcom/fasterxml/jackson/databind/DeserializationContext;Lcom/fasterxml/jackson/databind/deser/DeserializerFactory;Lcom/fasterxml/jackson/databind/JavaType;)Z */
    public static int hasValueDeserializerFor(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._findCachedDeserializer(arg3);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._createAndCacheValueDeserializer(arg1, arg2, arg3);
                case 2:
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** writeReplace()Ljava/lang/Object; */
    public static Object writeReplace(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.fasterxml.jackson.databind.deser.DeserializerCache) self)._incompleteDeserializers;
        ((api.java.util.HashMap) o0).clear();
        return self;
    }
}
