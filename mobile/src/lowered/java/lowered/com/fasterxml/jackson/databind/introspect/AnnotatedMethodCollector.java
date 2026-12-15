package lowered.com.fasterxml.jackson.databind.introspect;

/** AnnotatedMethodCollector.java (com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) */
public final class AnnotatedMethodCollector {
    public boolean _collectAnnotations;
    /** Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver; */
    public Object _mixInResolver;

    /** <init>(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        int iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).$init(arg1);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA2 = 0;
                    arg2 = null;
                case 2:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) self)._mixInResolver = arg2;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) self)._collectAnnotations = arg3;
                    return;
            }
        }
    }

    /** _addMemberMethods(Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Ljava/lang/Class;Ljava/util/Map;Ljava/lang/Class;)V */
    public static void _addMemberMethods(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 == null) { block = 2; continue; }
                case 1:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) self)._addMethodMixIns(arg1, arg2, arg3, arg4);
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassMethods(arg2);
                    iA4 = java.lang.reflect.Array.getLength(arg2);
                    i0 = 0;
                    o0 = null;
                case 5:
                    if (i0 >= iA4) { block = 21; continue; }
                case 6:
                    o1 = ((Object[]) arg2)[i0];
                    i2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector._isIncludableMemberMethod(o1);
                    if (i2 != 0) { block = 8; continue; }
                case 7:
                    block = 20; continue;
                case 8:
                    o2 = api.com.fasterxml.jackson.databind.introspect.MemberKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.MemberKey) o2).$init$2(o1);
                    o3 = ((api.java.util.Map) arg3).get(o2);
                    o3 = bridge.Runtime.cast(o3, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder.class);
                    if (o3 != null) { block = 13; continue; }
                case 9:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    if (o3 != null) { block = 11; continue; }
                case 10:
                    o3 = api.com.fasterxml.jackson.databind.introspect.AnnotationCollector.emptyCollector();
                    block = 12; continue;
                case 11:
                    o3 = ((api.java.lang.reflect.Method) o1).getDeclaredAnnotations();
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectAnnotations(o3);
                case 12:
                    o4 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) o4).$init(arg1, o1, o3);
                    ((api.java.util.Map) arg3).put(o2, o4);
                    block = 20; continue;
                case 13:
                    i2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) self)._collectAnnotations;
                    if (i2 == 0) { block = 15; continue; }
                case 14:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) o3).annotations;
                    o4 = ((api.java.lang.reflect.Method) o1).getDeclaredAnnotations();
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectDefaultAnnotations(o2, o4);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) o3).annotations = o2;
                case 15:
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) o3).method;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) o3).method = o1;
                    block = 20; continue;
                case 17:
                    i2 = ((api.java.lang.reflect.Method) o2).getModifiers();
                    i2 = api.java.lang.reflect.Modifier.isAbstract(i2);
                    if (i2 == 0) { block = 20; continue; }
                case 18:
                    i2 = ((api.java.lang.reflect.Method) o1).getModifiers();
                    i2 = api.java.lang.reflect.Modifier.isAbstract(i2);
                    if (i2 != 0) { block = 20; continue; }
                case 19:
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) o3).method = o1;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) o3).typeContext = arg1;
                case 20:
                    i0 = i0 + 1;
                    block = 5; continue;
                case 21:
                    return;
            }
        }
    }

    /** _isIncludableMemberMethod(Ljava/lang/reflect/Method;)Z */
    public static int _isIncludableMemberMethod(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.reflect.Method) arg1).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 6; continue; }
                case 1:
                    i0 = ((api.java.lang.reflect.Method) arg1).isSynthetic();
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    i0 = ((api.java.lang.reflect.Method) arg1).isBridge();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    arg1 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 2;
                    if (iA0 > i0) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** collectMethods(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Lcom/fasterxml/jackson/databind/introspect/ClassIntrospector$MixInResolver;Lcom/fasterxml/jackson/databind/type/TypeFactory;Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/List;Ljava/lang/Class;Z)Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethodMap; */
    public static Object collectMethods(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector.$allocate();
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) o0).$init(arg1, arg3, arg8);
        o1 = arg4;
        o2 = arg2;
        o3 = arg5;
        o4 = arg6;
        o5 = arg7;
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) o0).collect(o1, o2, o3, o4, o5);
        return arg1;
    }

    /** _addMethodMixIns(Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Ljava/lang/Class;Ljava/util/Map;Ljava/lang/Class;)V */
    public static void _addMethodMixIns(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i5 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 1;
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.findRawSuperTypes(arg4, arg2, i0);
                    arg2 = ((api.java.util.List) arg2).iterator();
                case 3:
                    iA4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA4 == 0) { block = 12; continue; }
                case 4:
                    arg4 = ((api.java.util.Iterator) arg2).next();
                    arg4 = bridge.Runtime.cast(arg4, api.java.lang.Class.class);
                    arg4 = ((api.java.lang.Class) arg4).getDeclaredMethods();
                    i0 = java.lang.reflect.Array.getLength(arg4);
                    i1 = 0;
                    o1 = null;
                case 5:
                    if (i1 >= i0) { block = 3; continue; }
                case 6:
                    o2 = ((Object[]) arg4)[i1];
                    i3 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector._isIncludableMemberMethod(o2);
                    if (i3 != 0) { block = 8; continue; }
                case 7:
                    block = 11; continue;
                case 8:
                    o3 = api.com.fasterxml.jackson.databind.introspect.MemberKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.MemberKey) o3).$init$2(o2);
                    o4 = ((api.java.util.Map) arg3).get(o3);
                    o4 = bridge.Runtime.cast(o4, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder.class);
                    o2 = ((api.java.lang.reflect.Method) o2).getDeclaredAnnotations();
                    if (o4 != null) { block = 10; continue; }
                case 9:
                    o4 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder.$allocate();
                    i5 = 0;
                    o5 = null;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectAnnotations(o2);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) o4).$init(arg1, o5, o2);
                    ((api.java.util.Map) arg3).put(o3, o4);
                    block = 11; continue;
                case 10:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) o4).annotations;
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectDefaultAnnotations(o3, o2);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) o4).annotations = o2;
                case 11:
                    i1 = i1 + 1;
                    block = 5; continue;
                case 12:
                    return;
            }
        }
    }

    /** collect(Lcom/fasterxml/jackson/databind/type/TypeFactory;Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Lcom/fasterxml/jackson/databind/JavaType;Ljava/util/List;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethodMap; */
    public static Object collect(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, iA1 = 0, iA2 = 0, iA3 = 0, iA5 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.LinkedHashMap.$allocate();
                    ((api.java.util.LinkedHashMap) o0).$init();
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) self)._addMemberMethods(arg2, o1, o0, arg5);
                    arg4 = ((api.java.util.List) arg4).iterator();
                case 1:
                    iA5 = ((api.java.util.Iterator) arg4).hasNext();
                    i1 = 0;
                    o1 = null;
                    if (iA5 == 0) { block = 6; continue; }
                case 2:
                    arg5 = ((api.java.util.Iterator) arg4).next();
                    arg5 = bridge.Runtime.cast(arg5, api.com.fasterxml.jackson.databind.JavaType.class);
                    o2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) self)._mixInResolver;
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.JavaType) arg5).getRawClass();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) o2).findMixInClassFor(o1);
                case 5:
                    o2 = api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext$Basic.$allocate();
                    o3 = ((api.com.fasterxml.jackson.databind.JavaType) arg5).getBindings();
                    ((api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext$Basic) o2).$init(arg1, o3);
                    arg5 = ((api.com.fasterxml.jackson.databind.JavaType) arg5).getRawClass();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) self)._addMemberMethods(o2, arg5, o0, o1);
                    block = 1; continue;
                case 6:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) self)._mixInResolver;
                    if (arg1 == null) { block = 18; continue; }
                case 7:
                    arg4 = api.java.lang.Object.class;
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.ClassIntrospector$MixInResolver) arg1).findMixInClassFor(arg4);
                    if (arg1 == null) { block = 18; continue; }
                case 8:
                    arg3 = ((api.com.fasterxml.jackson.databind.JavaType) arg3).getRawClass();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector) self)._addMethodMixIns(arg2, arg3, o0, arg1);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    if (arg1 == null) { block = 18; continue; }
                case 9:
                    iA1 = ((api.java.util.Map) o0).isEmpty();
                    if (iA1 != 0) { block = 18; continue; }
                case 10:
                    arg1 = ((api.java.util.Map) o0).entrySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 11:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 18; continue; }
                case 12:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.util.Map$Entry.class);
                    arg3 = ((api.java.util.Map$Entry) arg2).getKey();
                    arg3 = bridge.Runtime.cast(arg3, api.com.fasterxml.jackson.databind.introspect.MemberKey.class);
                    arg5 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) arg3).getName();
                    o2 = "hashCode";
                    iA5 = ((api.java.lang.String) o2).$equals(arg5);
                    if (iA5 == 0) { block = 11; continue; }
                case 13:
                    iA5 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) arg3).argCount();
                    if (iA5 == 0) { block = 15; continue; }
                case 14:
                    block = 11; continue;
                case 15:
                    try {
                        arg3 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) arg3).getName();
                        arg3 = ((api.java.lang.Class) arg4).getDeclaredMethod(arg3, o1);
                        if (arg3 == null) { block = 11; continue; }
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 16:
                    try {
                        arg2 = ((api.java.util.Map$Entry) arg2).getValue();
                        arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder.class);
                        arg5 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) arg2).annotations;
                        o2 = ((api.java.lang.reflect.Method) arg3).getDeclaredAnnotations();
                        arg5 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectDefaultAnnotations(arg5, o2);
                        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) arg2).annotations = arg5;
                        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) arg2).method = arg3;
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 11; continue;
                    }
                case 17:
                    block = 11; continue;
                case 18:
                    iA1 = ((api.java.util.Map) o0).isEmpty();
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap) arg1).$init();
                    return arg1;
                case 20:
                    arg1 = api.java.util.LinkedHashMap.$allocate();
                    iA2 = ((api.java.util.Map) o0).size();
                    ((api.java.util.LinkedHashMap) arg1).$init(iA2);
                    arg2 = ((api.java.util.Map) o0).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                case 21:
                    iA3 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA3 == 0) { block = 24; continue; }
                case 22:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.java.util.Map$Entry.class);
                    arg4 = ((api.java.util.Map$Entry) arg3).getValue();
                    arg4 = bridge.Runtime.cast(arg4, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder.class);
                    arg4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodCollector$MethodBuilder) arg4).build();
                    if (arg4 == null) { block = 21; continue; }
                case 23:
                    arg3 = ((api.java.util.Map$Entry) arg3).getKey();
                    ((api.java.util.Map) arg1).put(arg3, arg4);
                    block = 21; continue;
                case 24:
                    arg2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethodMap) arg2).$init(arg1);
                    return arg2;
            }
        }
    }
}
