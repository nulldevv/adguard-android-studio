package lowered.com.fasterxml.jackson.databind.introspect;

/** AnnotatedCreatorCollector.java (com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) */
public final class AnnotatedCreatorCollector {
    public boolean _collectAnnotations;
    /** Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor; */
    public Object _defaultConstructor;
    /** Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext; */
    public Object _typeContext;

    /** <init>(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Z)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).$init(arg1);
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._typeContext = arg2;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._collectAnnotations = arg3;
        return;
    }

    /** _findPotentialConstructors(Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Ljava/util/List; */
    public static Object _findPotentialConstructors(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, i11 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).isEnumType();
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (i0 != 0) { block = 11; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.JavaType) arg1).getRawClass();
                    arg1 = api.com.fasterxml.jackson.databind.util.ClassUtil.getConstructors(arg1);
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i1;
                    o4 = o2;
                    o5 = o4;
                case 2:
                    if (i3 >= i0) { block = 12; continue; }
                case 3:
                    o6 = ((Object[]) arg1)[i3];
                    o7 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) o6).getConstructor();
                    i7 = api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector.isIncludableConstructor(o7);
                    if (i7 != 0) { block = 5; continue; }
                case 4:
                    block = 10; continue;
                case 5:
                    i7 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) o6).getParamCount();
                    if (i7 != 0) { block = 7; continue; }
                case 6:
                    o4 = o6;
                    block = 10; continue;
                case 7:
                    if (o5 != null) { block = 9; continue; }
                case 8:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                case 9:
                    ((api.java.util.List) o5).add(o6);
                case 10:
                    i3 = i3 + 1;
                    block = 2; continue;
                case 11:
                    o4 = o2;
                    o5 = o4;
                case 12:
                    if (o5 != null) { block = 16; continue; }
                case 13:
                    arg1 = api.java.util.Collections.emptyList();
                    if (o4 != null) { block = 15; continue; }
                case 14:
                    return arg1;
                case 15:
                    i0 = i1;
                    block = 20; continue;
                case 16:
                    iA1 = ((api.java.util.List) o5).size();
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(iA1);
                    i3 = i1;
                case 17:
                    if (i3 >= iA1) { block = 19; continue; }
                case 18:
                    ((api.java.util.List) o0).add(o2);
                    i3 = i3 + 1;
                    block = 17; continue;
                case 19:
                    o12 = o0;
                    i0 = iA1;
                    arg1 = o12;
                case 20:
                    if (arg2 == null) { block = 37; continue; }
                case 21:
                    arg2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getConstructors(arg2);
                    i3 = java.lang.reflect.Array.getLength(arg2);
                    i6 = i1;
                    o7 = o2;
                case 22:
                    if (i6 >= i3) { block = 37; continue; }
                case 23:
                    o8 = ((Object[]) arg2)[i6];
                    i9 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) o8).getParamCount();
                    if (i9 != 0) { block = 26; continue; }
                case 24:
                    if (o4 == null) { block = 36; continue; }
                case 25:
                    o4 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).constructDefaultConstructor(o4, o8);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._defaultConstructor = o4;
                    o4 = o2;
                    block = 36; continue;
                case 26:
                    if (o5 == null) { block = 36; continue; }
                case 27:
                    if (o7 != null) { block = 31; continue; }
                case 28:
                    o7 = new api.com.fasterxml.jackson.databind.introspect.MemberKey[i0];
                    i9 = i1;
                case 29:
                    if (i9 >= i0) { block = 31; continue; }
                case 30:
                    o10 = api.com.fasterxml.jackson.databind.introspect.MemberKey.$allocate();
                    o11 = ((api.java.util.List) o5).get(i9);
                    o11 = bridge.Runtime.cast(o11, api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor.class);
                    o11 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) o11).getConstructor();
                    ((api.com.fasterxml.jackson.databind.introspect.MemberKey) o10).$init(o11);
                    ((Object[]) o7)[i9] = o10;
                    i9 = i9 + 1;
                    block = 29; continue;
                case 31:
                    o9 = api.com.fasterxml.jackson.databind.introspect.MemberKey.$allocate();
                    o10 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) o8).getConstructor();
                    ((api.com.fasterxml.jackson.databind.introspect.MemberKey) o9).$init(o10);
                    i10 = i1;
                case 32:
                    if (i10 >= i0) { block = 36; continue; }
                case 33:
                    o11 = ((Object[]) o7)[i10];
                    i11 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) o9).$equals(o11);
                    if (i11 == 0) { block = 35; continue; }
                case 34:
                    o9 = ((api.java.util.List) o5).get(i10);
                    o9 = bridge.Runtime.cast(o9, api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor.class);
                    o8 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).constructNonDefaultConstructor(o9, o8);
                    ((api.java.util.List) arg1).set(i10, o8);
                    block = 36; continue;
                case 35:
                    i10 = i10 + 1;
                    block = 32; continue;
                case 36:
                    i6 = i6 + 1;
                    block = 22; continue;
                case 37:
                    if (o4 == null) { block = 39; continue; }
                case 38:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).constructDefaultConstructor(o4, o2);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._defaultConstructor = arg2;
                case 39:
                    if (i1 >= i0) { block = 43; continue; }
                case 40:
                    arg2 = ((api.java.util.List) arg1).get(i1);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.class);
                    if (arg2 != null) { block = 42; continue; }
                case 41:
                    arg2 = ((api.java.util.List) o5).get(i1);
                    arg2 = bridge.Runtime.cast(arg2, api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor.class);
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).constructNonDefaultConstructor(arg2, o2);
                    ((api.java.util.List) arg1).set(i1, arg2);
                case 42:
                    i1 = i1 + 1;
                    block = 39; continue;
                case 43:
                    return arg1;
            }
        }
    }

    /** _findPotentialFactories(Lcom/fasterxml/jackson/databind/type/TypeFactory;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Ljava/util/List; */
    public static Object _findPotentialFactories(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0, i10 = 0, i13 = 0, i14 = 0, i15 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    o1 = arg1;
                    o2 = ((api.com.fasterxml.jackson.databind.JavaType) arg2).getRawClass();
                    o2 = api.com.fasterxml.jackson.databind.util.ClassUtil.getClassMethods(o2);
                    i3 = java.lang.reflect.Array.getLength(o2);
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    o7 = o4;
                    i6 = i5;
                case 1:
                    if (i6 >= i3) { block = 8; continue; }
                case 2:
                    o8 = ((Object[]) o2)[i6];
                    i9 = api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector._isIncludableFactoryMethod(o8);
                    if (i9 != 0) { block = 4; continue; }
                case 3:
                    block = 7; continue;
                case 4:
                    if (o7 != null) { block = 6; continue; }
                case 5:
                    o7 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o7).$init();
                case 6:
                    ((api.java.util.List) o7).add(o8);
                case 7:
                    i6 = i6 + 1;
                    block = 1; continue;
                case 8:
                    if (o7 != null) { block = 10; continue; }
                case 9:
                    o1 = api.java.util.Collections.emptyList();
                    return o1;
                case 10:
                    o2 = api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext$Empty.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.TypeResolutionContext$Empty) o2).$init(o1);
                    i3 = ((api.java.util.List) o7).size();
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init(i3);
                    i8 = i5;
                case 11:
                    if (i8 >= i3) { block = 13; continue; }
                case 12:
                    ((api.java.util.List) o6).add(o4);
                    i8 = i8 + 1;
                    block = 11; continue;
                case 13:
                    if (arg3 == null) { block = 28; continue; }
                case 14:
                    o8 = ((api.java.lang.Class) arg3).getDeclaredMethods();
                    i9 = java.lang.reflect.Array.getLength(o8);
                    o11 = o4;
                    i10 = i5;
                case 15:
                    if (i10 >= i9) { block = 28; continue; }
                case 16:
                    o12 = ((Object[]) o8)[i10];
                    i13 = api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector._isIncludableFactoryMethod(o12);
                    if (i13 != 0) { block = 18; continue; }
                case 17:
                    block = 27; continue;
                case 18:
                    if (o11 != null) { block = 22; continue; }
                case 19:
                    o11 = new api.com.fasterxml.jackson.databind.introspect.MemberKey[i3];
                    i13 = i5;
                case 20:
                    if (i13 >= i3) { block = 22; continue; }
                case 21:
                    o14 = api.com.fasterxml.jackson.databind.introspect.MemberKey.$allocate();
                    o15 = ((api.java.util.List) o7).get(i13);
                    o15 = bridge.Runtime.cast(o15, api.java.lang.reflect.Method.class);
                    ((api.com.fasterxml.jackson.databind.introspect.MemberKey) o14).$init$2(o15);
                    ((Object[]) o11)[i13] = o14;
                    i13 = i13 + 1;
                    block = 20; continue;
                case 22:
                    o13 = api.com.fasterxml.jackson.databind.introspect.MemberKey.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.MemberKey) o13).$init$2(o12);
                    i14 = i5;
                case 23:
                    if (i14 >= i3) { block = 27; continue; }
                case 24:
                    o15 = ((Object[]) o11)[i14];
                    i15 = ((api.com.fasterxml.jackson.databind.introspect.MemberKey) o13).$equals(o15);
                    if (i15 == 0) { block = 26; continue; }
                case 25:
                    o13 = ((api.java.util.List) o7).get(i14);
                    o13 = bridge.Runtime.cast(o13, api.java.lang.reflect.Method.class);
                    o12 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) o0).constructFactoryCreator(o13, o2, o12);
                    ((api.java.util.List) o6).set(i14, o12);
                    block = 27; continue;
                case 26:
                    i14 = i14 + 1;
                    block = 23; continue;
                case 27:
                    i10 = i10 + 1;
                    block = 15; continue;
                case 28:
                    if (i5 >= i3) { block = 33; continue; }
                case 29:
                    o8 = ((api.java.util.List) o6).get(i5);
                    o8 = bridge.Runtime.cast(o8, api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.class);
                    if (o8 != null) { block = 31; continue; }
                case 30:
                    o8 = ((api.java.util.List) o7).get(i5);
                    o8 = bridge.Runtime.cast(o8, api.java.lang.reflect.Method.class);
                    o9 = arg2;
                    o10 = api.com.fasterxml.jackson.databind.introspect.MethodGenericTypeResolver.narrowMethodTypeParameters(o8, o9, o1, o2);
                    o8 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) o0).constructFactoryCreator(o8, o10, o4);
                    ((api.java.util.List) o6).set(i5, o8);
                    block = 32; continue;
                case 31:
                    o9 = arg2;
                case 32:
                    i5 = i5 + 1;
                    block = 28; continue;
                case 33:
                    return o6;
            }
        }
    }

    /** _isIncludableFactoryMethod(Ljava/lang/reflect/Method;)Z */
    public static int _isIncludableFactoryMethod(Object arg1) throws Throwable {
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.reflect.Method) arg1).getModifiers();
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    iA0 = ((api.java.lang.reflect.Method) arg1).isSynthetic();
                    if (iA0 != 0) { block = 3; continue; }
                case 2:
                    iA0 = 1;
                    block = 4; continue;
                case 3:
                    iA0 = 0;
                    arg1 = null;
                case 4:
                    return iA0;
            }
        }
    }

    /** collectAnnotations(Lcom/fasterxml/jackson/databind/util/ClassUtil$Ctor;Lcom/fasterxml/jackson/databind/util/ClassUtil$Ctor;)Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object collectAnnotations(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._collectAnnotations;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg1).getDeclaredAnnotations();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectAnnotations(arg1);
                    if (arg2 == null) { block = 3; continue; }
                case 2:
                    arg2 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg2).getDeclaredAnnotations();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectAnnotations(arg1, arg2);
                case 3:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).asAnnotationMap();
                    return arg1;
                case 4:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.CollectorBase._emptyAnnotationMap();
                    return arg1;
            }
        }
    }

    /** collectAnnotations(Ljava/lang/reflect/AnnotatedElement;Ljava/lang/reflect/AnnotatedElement;)Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object collectAnnotations$2(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.reflect.AnnotatedElement) arg1).getDeclaredAnnotations();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectAnnotations(arg1);
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.java.lang.reflect.AnnotatedElement) arg2).getDeclaredAnnotations();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectAnnotations(arg1, arg2);
                case 2:
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) arg1).asAnnotationMap();
                    return arg1;
            }
        }
    }

    /** collectAnnotations([[Ljava/lang/annotation/Annotation;[[Ljava/lang/annotation/Annotation;)[Lcom/fasterxml/jackson/databind/introspect/AnnotationMap; */
    public static Object collectAnnotations$3(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._collectAnnotations;
                    if (i0 == 0) { block = 7; continue; }
                case 1:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    o1 = new api.com.fasterxml.jackson.databind.introspect.AnnotationMap[i0];
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i0) { block = 6; continue; }
                case 3:
                    o3 = api.com.fasterxml.jackson.databind.introspect.AnnotationCollector.emptyCollector();
                    o4 = ((Object[]) arg1)[i2];
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectAnnotations(o3, o4);
                    if (arg2 == null) { block = 5; continue; }
                case 4:
                    o4 = ((Object[]) arg2)[i2];
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self).collectAnnotations(o3, o4);
                case 5:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotationCollector) o3).asAnnotationMap();
                    ((Object[]) o1)[i2] = o3;
                    i2 = i2 + 1;
                    block = 2; continue;
                case 6:
                    return o1;
                case 7:
                    arg1 = api.com.fasterxml.jackson.databind.introspect.CollectorBase.NO_ANNOTATION_MAPS;
                    return arg1;
            }
        }
    }

    /** collectCreators(Lcom/fasterxml/jackson/databind/AnnotationIntrospector;Lcom/fasterxml/jackson/databind/type/TypeFactory;Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;Z)Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass$Creators; */
    public static Object collectCreators(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg5 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    arg6 = arg6 | i0;
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector.$allocate();
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) o0).$init(arg1, arg3, arg6);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) o0).collect(arg2, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** isIncludableConstructor(Ljava/lang/reflect/Constructor;)Z */
    public static int isIncludableConstructor(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.lang.reflect.Constructor) arg1).isSynthetic();
        iA0 = iA0 ^ 1;
        return iA0;
    }

    /** collect(Lcom/fasterxml/jackson/databind/type/TypeFactory;Lcom/fasterxml/jackson/databind/JavaType;Ljava/lang/Class;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedClass$Creators; */
    public static Object collect(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._findPotentialConstructors(arg2, arg3);
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._findPotentialFactories(arg1, arg2, arg3);
                    iA2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._collectAnnotations;
                    if (iA2 == 0) { block = 12; continue; }
                case 1:
                    arg2 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._defaultConstructor;
                    if (arg2 == null) { block = 4; continue; }
                case 2:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    iA2 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).hasIgnoreMarker(arg2);
                    if (iA2 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._defaultConstructor = arg2;
                case 4:
                    iA2 = ((api.java.util.List) o0).size();
                case 5:
                    iA2 = iA2 + -1;
                    if (iA2 < 0) { block = 8; continue; }
                case 6:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    o1 = ((api.java.util.List) o0).get(iA2);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    iA3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).hasIgnoreMarker(o1);
                    if (iA3 == 0) { block = 5; continue; }
                case 7:
                    ((api.java.util.List) o0).remove(iA2);
                    block = 5; continue;
                case 8:
                    iA2 = ((api.java.util.List) arg1).size();
                case 9:
                    iA2 = iA2 + -1;
                    if (iA2 < 0) { block = 12; continue; }
                case 10:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    o1 = ((api.java.util.List) arg1).get(iA2);
                    o1 = bridge.Runtime.cast(o1, api.com.fasterxml.jackson.databind.introspect.AnnotatedMember.class);
                    iA3 = ((api.com.fasterxml.jackson.databind.AnnotationIntrospector) arg3).hasIgnoreMarker(o1);
                    if (iA3 == 0) { block = 9; continue; }
                case 11:
                    ((api.java.util.List) arg1).remove(iA2);
                    block = 9; continue;
                case 12:
                    arg2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators.$allocate();
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._defaultConstructor;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedClass$Creators) arg2).$init(arg3, o0, arg1);
                    return arg2;
            }
        }
    }

    /** constructDefaultConstructor(Lcom/fasterxml/jackson/databind/util/ClassUtil$Ctor;Lcom/fasterxml/jackson/databind/util/ClassUtil$Ctor;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor; */
    public static Object constructDefaultConstructor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.$allocate();
        o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._typeContext;
        o2 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg1).getConstructor();
        arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).collectAnnotations(arg1, arg2);
        arg2 = api.com.fasterxml.jackson.databind.introspect.CollectorBase.NO_ANNOTATION_MAPS;
        ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).$init(o1, o2, arg1, arg2);
        return o0;
    }

    /** constructFactoryCreator(Ljava/lang/reflect/Method;Lcom/fasterxml/jackson/databind/introspect/TypeResolutionContext;Ljava/lang/reflect/Method;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedMethod; */
    public static Object constructFactoryCreator(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                    i0 = java.lang.reflect.Array.getLength(o0);
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    arg3 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.$allocate();
                    o1 = api.com.fasterxml.jackson.databind.introspect.CollectorBase._emptyAnnotationMap();
                    o0 = api.com.fasterxml.jackson.databind.introspect.CollectorBase._emptyAnnotationMaps(i0);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) arg3).$init(arg2, arg1, o1, o0);
                    return arg3;
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.$allocate();
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).collectAnnotations$2(arg1, arg3);
                    o1 = api.com.fasterxml.jackson.databind.introspect.CollectorBase.NO_ANNOTATION_MAPS;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).$init(arg2, arg1, arg3, o1);
                    return o0;
                case 4:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).collectAnnotations$2(arg1, arg3);
                    o2 = ((api.java.lang.reflect.Method) arg1).getParameterAnnotations();
                    if (arg3 != null) { block = 6; continue; }
                case 5:
                    iA3 = 0;
                    arg3 = null;
                    block = 7; continue;
                case 6:
                    arg3 = ((api.java.lang.reflect.Method) arg3).getParameterAnnotations();
                case 7:
                    arg3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).collectAnnotations$3(o2, arg3);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedMethod) o0).$init(arg2, arg1, o1, arg3);
                    return o0;
            }
        }
    }

    /** constructNonDefaultConstructor(Lcom/fasterxml/jackson/databind/util/ClassUtil$Ctor;Lcom/fasterxml/jackson/databind/util/ClassUtil$Ctor;)Lcom/fasterxml/jackson/databind/introspect/AnnotatedConstructor; */
    public static Object constructNonDefaultConstructor(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg1).getParamCount();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.CollectorBase) self)._intr;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    arg2 = api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._typeContext;
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg1).getConstructor();
                    o2 = api.com.fasterxml.jackson.databind.introspect.CollectorBase._emptyAnnotationMap();
                    o0 = api.com.fasterxml.jackson.databind.introspect.CollectorBase._emptyAnnotationMaps(i0);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) arg2).$init(o1, arg1, o2, o0);
                    return arg2;
                case 2:
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._typeContext;
                    o2 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg1).getConstructor();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).collectAnnotations(arg1, arg2);
                    arg2 = api.com.fasterxml.jackson.databind.introspect.CollectorBase.NO_ANNOTATION_MAPS;
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).$init(o1, o2, arg1, arg2);
                    return o0;
                case 4:
                    o1 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg1).getParameterAnnotations();
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = 0;
                    o3 = null;
                    if (i0 == i2) { block = 15; continue; }
                case 5:
                    o2 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg1).getDeclaringClass();
                    i4 = api.com.fasterxml.jackson.databind.util.ClassUtil.isEnumType(o2);
                    i5 = 0;
                    o5 = null;
                    if (i4 == 0) { block = 9; continue; }
                case 6:
                    i4 = java.lang.reflect.Array.getLength(o1);
                    i6 = 2;
                    i4 = i4 + i6;
                    if (i0 != i4) { block = 9; continue; }
                case 7:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i2 = i2 + i6;
                    o2 = new api.java.lang.annotation.Annotation[i2][];
                    i4 = java.lang.reflect.Array.getLength(o1);
                    api.java.lang.System.arraycopy(o1, i5, o2, i6, i4);
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).collectAnnotations$3(o2, o3);
                case 8:
                    o1 = o2;
                    block = 12; continue;
                case 9:
                    i2 = ((api.java.lang.Class) o2).isMemberClass();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i4 = 1;
                    i2 = i2 + i4;
                    if (i0 != i2) { block = 12; continue; }
                case 11:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i2 = i2 + i4;
                    o2 = new api.java.lang.annotation.Annotation[i2][];
                    i6 = java.lang.reflect.Array.getLength(o1);
                    api.java.lang.System.arraycopy(o1, i5, o2, i4, i6);
                    o1 = api.com.fasterxml.jackson.databind.introspect.CollectorBase.NO_ANNOTATIONS;
                    ((Object[]) o2)[i5] = o1;
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).collectAnnotations$3(o2, o3);
                    block = 8; continue;
                case 12:
                    if (o3 == null) { block = 14; continue; }
                case 13:
                    block = 19; continue;
                case 14:
                    arg2 = api.java.lang.IllegalStateException.$allocate();
                    arg1 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg1).getDeclaringClass();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    o0 = api.java.lang.Integer.valueOf(i0);
                    i1 = java.lang.reflect.Array.getLength(o1);
                    o1 = api.java.lang.Integer.valueOf(i1);
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) arg1, (api.java.lang.Object) o0, (api.java.lang.Object) o1};
                    o0 = "Internal error: constructor for %s has mismatch: %d parameters; %d sets of annotations";
                    arg1 = api.java.lang.String.format(o0, arg1);
                    ((api.java.lang.IllegalStateException) arg2).$init(arg1);
                    throw (Throwable) arg2;
                case 15:
                    if (arg2 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o3 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg2).getParameterAnnotations();
                case 18:
                    o3 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).collectAnnotations$3(o1, o3);
                case 19:
                    o0 = api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor.$allocate();
                    o1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self)._typeContext;
                    o2 = ((api.com.fasterxml.jackson.databind.util.ClassUtil$Ctor) arg1).getConstructor();
                    arg1 = ((api.com.fasterxml.jackson.databind.introspect.AnnotatedCreatorCollector) self).collectAnnotations(arg1, arg2);
                    ((api.com.fasterxml.jackson.databind.introspect.AnnotatedConstructor) o0).$init(o1, o2, arg1, o3);
                    return o0;
            }
        }
    }
}
