package lowered.com.fasterxml.jackson.databind.introspect;

/** AnnotatedClassResolver.java (com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) */
public final class AnnotatedClassResolver {
    /** Ljava/lang/Class; */
    public static Object CLS_ENUM;
    /** Ljava/lang/Class; */
    public static Object CLS_LIST;
    /** Ljava/lang/Class; */
    public static Object CLS_MAP;
    /** Ljava/lang/Class; */
    public static Object CLS_OBJECT;
    /** Lcom/fasterxml/jackson/databind/util/Annotations; */
    public static Object NO_ANNOTATIONS;
    /** Lcom/fasterxml/jackson/databind/type/TypeBindings; */
    public Object _bindings;
    /** Ljava/lang/Class; */
    public Object _class;
    public boolean _collectAnnotations;
    /** Lcom/fasterxml/jackson/databind/cfg/MapperConfig; */
    public Object _config;
    /** Lcom/fasterxml/jackson/databind/AnnotationIntrospector; */
    public Object _intr;
    /** Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver; */
    public Object _mixInResolver;
    /** Ljava/lang/Class; */
    public Object _primaryMixin;
    /** Lcom/fasterxml/jackson/databind/JavaType; */
    public Object _type;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotationCollector.emptyAnnotations();
        api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.NO_ANNOTATIONS = o0;
        o0 = api.java.lang.Object.class;
        api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.CLS_OBJECT = o0;
        o0 = api.java.lang.Enum.class;
        api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.CLS_ENUM = o0;
        o0 = api.java.util.List.class;
        api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.CLS_LIST = o0;
        o0 = api.java.util.Map.class;
        api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.CLS_MAP = o0;
        return;
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._config = arg1;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._type = arg2;
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._class = o0;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._mixInResolver = arg3;
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getBindings();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._bindings = o1;
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isAnnotationProcessingEnabled();
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    block = 3; continue;
                case 2:
                    arg1 = o2;
                case 3:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._intr = arg1;
                    if (arg3 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) arg3).findMixInClassFor(o0);
                case 6:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._primaryMixin = o2;
                    if (arg1 == null) { block = 10; continue; }
                case 7:
                    iA1 = api.com.fasterxml.jackson.databind.util.ClassUtil.isJDKClass(o0);
                    if (iA1 == 0) { block = 9; continue; }
                case 8:
                    iA1 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isContainerType();
                    if (iA1 != 0) { block = 10; continue; }
                case 9:
                    iA1 = 1;
                    block = 11; continue;
                case 10:
                    iA1 = 0;
                    arg1 = null;
                case 11:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._collectAnnotations = iA1;
                    return;
            }
        }
    }

    /** <init>(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._config = arg1;
                    i0 = 0;
                    o0 = null;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._type = o0;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._class = arg2;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._mixInResolver = arg3;
                    o1 = api.com.fasterxml.jackson.databind.type.TypeBindings.emptyBindings();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._bindings = o1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._intr = o0;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._primaryMixin = o0;
                    block = 9; continue;
                case 2:
                    i1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).isAnnotationProcessingEnabled();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) arg1).getAnnotationIntrospector();
                    block = 5; continue;
                case 4:
                    arg1 = o0;
                case 5:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._intr = arg1;
                    if (arg3 != null) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) arg3).findMixInClassFor(arg2);
                case 8:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._primaryMixin = o0;
                case 9:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._intr;
                    if (arg1 == null) { block = 11; continue; }
                case 10:
                    iA1 = 1;
                    block = 12; continue;
                case 11:
                    iA1 = 0;
                    arg1 = null;
                case 12:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._collectAnnotations = iA1;
                    return;
            }
        }
    }

    /** _addAnnotationsIfNotPresent(Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector;[Ljava/lang/annotation/Annotation;)Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector; */
    public static Object _addAnnotationsIfNotPresent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 2:
                    if (i1 >= i0) { block = 7; continue; }
                case 3:
                    o2 = ((Object[]) arg2)[i1];
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).isPresent(o2);
                    if (i3 != 0) { block = 6; continue; }
                case 4:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).addOrOverride(o2);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._intr;
                    i3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).isAnnotationBundle(o2);
                    if (i3 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._addFromBundleIfNotPresent(arg1, o2);
                case 6:
                    i1 = i1 + 1;
                    block = 2; continue;
                case 7:
                    return arg1;
            }
        }
    }

    /** _addClassMixIns(Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector;Ljava/lang/Class;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector; */
    public static Object _addClassMixIns(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 4; continue; }
                case 1:
                    o0 = api.com.fasterxml.jackson.databind.util.ClassUtil.findClassAnnotations(arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._addAnnotationsIfNotPresent(arg1, o0);
                    i0 = 0;
                    o0 = null;
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.findSuperClasses(arg3, arg2, i0);
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 2:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA3 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.java.lang.Class.class);
                    arg3 = api.com.fasterxml.jackson.databind.util.ClassUtil.findClassAnnotations(arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._addAnnotationsIfNotPresent(arg1, arg3);
                    block = 2; continue;
                case 4:
                    return arg1;
            }
        }
    }

    /** _addFromBundleIfNotPresent(Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector;Ljava/lang/annotation/Annotation;)Lcom/fasterxml/jackson/databind/introspect/AnnotationCollector; */
    public static Object _addFromBundleIfNotPresent(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = ((api.java.lang.annotation.Annotation) arg2).annotationType();
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.findClassAnnotations(arg2);
                    i0 = java.lang.reflect.Array.getLength(arg2);
                    i1 = 0;
                    o1 = null;
                case 1:
                    if (i1 >= i0) { block = 9; continue; }
                case 2:
                    o2 = ((Object[]) arg2)[i1];
                    i3 = (o2 instanceof api.java.lang.annotation.Target ? 1 : 0);
                    if (i3 != 0) { block = 8; continue; }
                case 3:
                    i3 = (o2 instanceof api.java.lang.annotation.Retention ? 1 : 0);
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 8; continue;
                case 5:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).isPresent(o2);
                    if (i3 != 0) { block = 8; continue; }
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).addOrOverride(o2);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._intr;
                    i3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) o3).isAnnotationBundle(o2);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._addFromBundleIfNotPresent(arg1, o2);
                case 8:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 9:
                    return arg1;
            }
        }
    }

    /** _addSuperInterfaces(Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/List;Z)V */
    public static void _addSuperInterfaces(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    if (arg3 == 0) { block = 6; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver._contains(arg2, o0);
                    if (arg3 == 0) { block = 3; continue; }
                case 2:
                    return;
                case 3:
                    ((api.java.util.List) arg2).add(arg1);
                    oA2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.CLS_LIST;
                    if (o0 == oA2) { block = 5; continue; }
                case 4:
                    oA2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.CLS_MAP;
                    if (o0 != oA2) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getInterfaces();
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 7:
                    arg3 = ((api.java.util.Iterator) arg1).hasNext();
                    if (arg3 == 0) { block = 9; continue; }
                case 8:
                    oA2 = ((api.java.util.Iterator) arg1).next();
                    oA2 = bridge.Runtime.cast(oA2, api.com.fasterxml.jackson.databind.JavaType.class);
                    i0 = 1;
                    api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver._addSuperInterfaces(oA2, arg2, i0);
                    block = 7; continue;
                case 9:
                    return;
            }
        }
    }

    /** _addSuperTypes(Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/List;Z)V */
    public static void _addSuperTypes(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, oA2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.CLS_OBJECT;
                    if (o0 == o1) { block = 12; continue; }
                case 1:
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.CLS_ENUM;
                    if (o0 != o1) { block = 3; continue; }
                case 2:
                    block = 12; continue;
                case 3:
                    if (arg3 == 0) { block = 7; continue; }
                case 4:
                    arg3 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver._contains(arg2, o0);
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    return;
                case 6:
                    ((api.java.util.List) arg2).add(arg1);
                case 7:
                    oA2 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getInterfaces();
                    oA2 = ((api.java.util.List) oA2).iterator();
                case 8:
                    i0 = ((api.java.util.Iterator) oA2).hasNext();
                    i1 = 1;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = ((api.java.util.Iterator) oA2).next();
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.JavaType.class);
                    api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver._addSuperInterfaces(o0, arg2, i1);
                    block = 8; continue;
                case 10:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getSuperClass();
                    if (arg1 == null) { block = 12; continue; }
                case 11:
                    api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver._addSuperTypes(arg1, arg2, i1);
                case 12:
                    return;
            }
        }
    }

    /** _contains(Ljava/util/List;Ljava/lang/Class;)Z */
    public static int _contains(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((api.java.util.List) arg1).get(i2);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.JavaType.class);
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o3).getRawClass();
                    if (o3 != arg2) { block = 4; continue; }
                case 3:
                    iA0 = 1;
                    return iA0;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** createArrayType(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object createArrayType(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClass.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) arg1).$init(arg2);
        return arg1;
    }

    /** createPrimordial(Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object createPrimordial(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClass.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).$init(arg1);
        return o0;
    }

    /** resolve(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object resolve(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isArrayType();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.skippableArray(arg1, o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.createArrayType(arg1, arg2);
                    return arg1;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) o0).$init(arg1, arg2, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) o0).resolveFully();
                    return arg1;
            }
        }
    }

    /** resolveClassAnnotations(Ljava/util/List;)Lcom/fasterxml/jackson/databind/util/Annotations; */
    public static Object resolveClassAnnotations(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._intr;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.NO_ANNOTATIONS;
                    return arg1;
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._mixInResolver;
                    if (o0 == null) { block = 6; continue; }
                case 3:
                    i1 = (o0 instanceof api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o0 = bridge.Runtime.cast(o0, api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver.class);
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.SimpleMixInResolver) o0).hasMixIns();
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    i0 = 1;
                    block = 7; continue;
                case 6:
                    i0 = 0;
                    o0 = null;
                case 7:
                    if (i0 != 0) { block = 10; continue; }
                case 8:
                    i1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._collectAnnotations;
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.NO_ANNOTATIONS;
                    return arg1;
                case 10:
                    o1 = api.com.fasterxml.jackson.databind.introspect.AnnotationCollector.emptyCollector();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._primaryMixin;
                    if (o2 == null) { block = 12; continue; }
                case 11:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._class;
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._addClassMixIns(o1, o3, o2);
                case 12:
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._collectAnnotations;
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._class;
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.findClassAnnotations(o2);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._addAnnotationsIfNotPresent(o1, o2);
                case 14:
                    arg1 = ((api.java.util.List) arg1).iterator();
                case 15:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 20; continue; }
                case 16:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.com.fasterxml.jackson.databind.JavaType.class);
                    if (i0 == 0) { block = 18; continue; }
                case 17:
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getRawClass();
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._mixInResolver;
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) o4).findMixInClassFor(o3);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._addClassMixIns(o1, o3, o4);
                case 18:
                    i3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._collectAnnotations;
                    if (i3 == 0) { block = 15; continue; }
                case 19:
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) o2).getRawClass();
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.findClassAnnotations(o2);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._addAnnotationsIfNotPresent(o1, o2);
                    block = 15; continue;
                case 20:
                    if (i0 == 0) { block = 22; continue; }
                case 21:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._mixInResolver;
                    o0 = api.java.lang.Object.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) arg1).findMixInClassFor(o0);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._addClassMixIns(o1, o0, arg1);
                case 22:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) o1).asAnnotations();
                    return arg1;
            }
        }
    }

    /** resolveWithoutSuperTypes(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Lcom/fasterxml/jackson/databind/JavaType;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object resolveWithoutSuperTypes(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).isArrayType();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    i0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.skippableArray(arg1, o0);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.createArrayType(arg1, arg2);
                    return arg1;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) o0).$init(arg1, arg2, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) o0).resolveWithoutSuperTypes();
                    return arg1;
            }
        }
    }

    /** resolveWithoutSuperTypes(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object resolveWithoutSuperTypes$2(Object arg1, Object arg2) throws Throwable {
        arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.resolveWithoutSuperTypes(arg1, arg2, arg1);
        return arg1;
    }

    /** resolveWithoutSuperTypes(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object resolveWithoutSuperTypes$3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.Class) arg2).isArray();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.skippableArray(arg1, arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.createArrayType(arg1, arg2);
                    return arg1;
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) o0).$init$2(arg1, arg2, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) o0).resolveWithoutSuperTypes();
                    return arg1;
            }
        }
    }

    /** skippableArray(Lcom/fasterxml/jackson/databind/cfg/MapperConfig;Ljava/lang/Class;)Z */
    public static int skippableArray(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) arg1).findMixInClassFor(arg2);
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA0 = 1;
                case 5:
                    return iA0;
            }
        }
    }

    /** resolveFully()Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object resolveFully(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i0 = 0, i1 = 0, i10 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o3 = api.java.util.ArrayList.$allocate();
                    i0 = 8;
                    ((api.java.util.ArrayList) o3).$init(i0);
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._type;
                    o1 = api.java.lang.Object.class;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).hasRawClass(o1);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._type;
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) o0).isInterface();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._type;
                    api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver._addSuperInterfaces(o0, o3, i1);
                    block = 4; continue;
                case 3:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._type;
                    api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver._addSuperTypes(o0, o3, i1);
                case 4:
                    o11 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClass.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._type;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._class;
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._primaryMixin;
                    o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self).resolveClassAnnotations(o3);
                    o6 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._bindings;
                    o7 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._intr;
                    o8 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._mixInResolver;
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._config;
                    o9 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
                    i10 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._collectAnnotations;
                    o0 = o11;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, i10);
                    return o11;
            }
        }
    }

    /** resolveWithoutSuperTypes()Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass; */
    public static Object resolveWithoutSuperTypes$4(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i10 = 0;
        o3 = api.java.util.Collections.emptyList();
        o11 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClass.$allocate();
        o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._class;
        o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._primaryMixin;
        o5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self).resolveClassAnnotations(o3);
        o6 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._bindings;
        o7 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._intr;
        o8 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._mixInResolver;
        o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._config;
        o9 = ((api.com.fasterxml.jackson.databind.cfg.MapperConfig) o0).getTypeFactory();
        i10 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClassResolver) self)._collectAnnotations;
        i1 = 0;
        o1 = null;
        o0 = o11;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass) o0).$init(o1, o2, o3, o4, o5, o6, o7, o8, o9, i10);
        return o11;
    }
}
