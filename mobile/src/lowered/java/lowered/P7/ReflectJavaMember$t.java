package lowered.P7;

/** ReflectJavaMember.kt (P7.t) */
public abstract class ReflectJavaMember$t {

    /** R()Ljava/lang/reflect/Member; */
    public abstract Object R();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.P7.ReflectJavaElement) self).$init();
        return;
    }

    /** E()I */
    public static int E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.P7.ReflectJavaMember$t) self).R();
        i0 = ((api.java.lang.reflect.Member) o0).getModifiers();
        return i0;
    }

    /** P()LZ7/g; */
    public static Object P(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaMember$t) self).Q();
        return o0;
    }

    /** Q()LP7/l; */
    public static Object Q(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = api.P7.ReflectJavaClass$l.$allocate();
        o1 = ((api.P7.ReflectJavaMember$t) self).R();
        o1 = ((api.java.lang.reflect.Member) o1).getDeclaringClass();
        o2 = "getDeclaringClass(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o1, o2);
        ((api.P7.ReflectJavaClass$l) o0).$init(o1);
        return o0;
    }

    /** S([Ljava/lang/reflect/Type;[[Ljava/lang/annotation/Annotation;Z)Ljava/util/List; */
    public static Object S(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o9 = null, o10 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "parameterTypes";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "parameterAnnotations";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    o1 = api.P7.ReflectJavaMember$c.a;
                    o2 = ((api.P7.ReflectJavaMember$t) self).R();
                    o1 = ((api.P7.ReflectJavaMember$c) o1).b(o2);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i3 = ((api.java.util.List) o1).size();
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i3 = i3 - i4;
                    block = 3; continue;
                case 2:
                    i3 = i2;
                case 3:
                    i4 = java.lang.reflect.Array.getLength(arg1);
                    i5 = i2;
                case 4:
                    if (i5 >= i4) { block = 15; continue; }
                case 5:
                    o6 = api.P7.ReflectJavaType.a;
                    o7 = ((Object[]) arg1)[i5];
                    o6 = ((api.P7.ReflectJavaType$a) o6).a(o7);
                    if (o1 == null) { block = 9; continue; }
                case 6:
                    i7 = i5 + i3;
                    o7 = api.f7.q.o0(o1, i7);
                    o7 = bridge.Runtime.cast(o7, api.java.lang.String.class);
                    if (o7 == null) { block = 8; continue; }
                case 7:
                    block = 10; continue;
                case 8:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    oA3 = "No parameter with index ";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    ((api.java.lang.StringBuilder) arg2).append(i5);
                    arg3 = 43;
                    ((api.java.lang.StringBuilder) arg2).append$3(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(i3);
                    oA3 = " (name=";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    oA3 = ((api.P7.ReflectJavaMember$t) self).getName();
                    ((api.java.lang.StringBuilder) arg2).append$2(oA3);
                    oA3 = " type=";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    ((api.java.lang.StringBuilder) arg2).append$2(o6);
                    oA3 = ") in ";
                    ((api.java.lang.StringBuilder) arg2).append(oA3);
                    ((api.java.lang.StringBuilder) arg2).append$2(self);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    i7 = 0;
                    o7 = null;
                case 10:
                    if (arg3 == 0) { block = 13; continue; }
                case 11:
                    i8 = api.f7.i.M(arg1);
                    if (i5 != i8) { block = 13; continue; }
                case 12:
                    i8 = 1;
                    block = 14; continue;
                case 13:
                    i8 = i2;
                case 14:
                    o9 = api.P7.ReflectJavaValueParameter.$allocate();
                    o10 = ((Object[]) arg2)[i5];
                    ((api.P7.ReflectJavaValueParameter) o9).$init(o6, o10, o7, i8);
                    ((api.java.util.ArrayList) o0).add(o9);
                    i5 = i5 + 1;
                    block = 4; continue;
                case 15:
                    return o0;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.P7.ReflectJavaMember$t ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.P7.ReflectJavaMember$t) self).R();
                    arg1 = bridge.Runtime.cast(arg1, api.P7.ReflectJavaMember$t.class);
                    arg1 = ((api.P7.ReflectJavaMember$t) arg1).R();
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o0, arg1);
                    if (iA1 == 0) { block = 3; continue; }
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

    /** f(Li8/c;)LP7/e; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.P7.ReflectJavaAnnotationOwner$h) self).y();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.reflect.AnnotatedElement) o0).getDeclaredAnnotations();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.P7.ReflectJavaAnnotationOwner$i.a(o0, arg1);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** f(Li8/c;)LZ7/a; */
    public static Object f$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.P7.ReflectJavaAnnotationOwner$h) self).f(arg1);
        return arg1;
    }

    /** getAnnotations()Ljava/util/Collection; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.P7.ReflectJavaAnnotationOwner$h) self).getAnnotations();
        return o0;
    }

    /** getAnnotations()Ljava/util/List; */
    public static Object getAnnotations$2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P7.ReflectJavaAnnotationOwner$h) self).y();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.reflect.AnnotatedElement) o0).getDeclaredAnnotations();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.P7.ReflectJavaAnnotationOwner$i.b(o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.f7.q.m();
                case 4:
                    return o0;
            }
        }
    }

    /** getName()Li8/f; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P7.ReflectJavaMember$t) self).R();
                    o0 = ((api.java.lang.reflect.Member) o0).getName();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = api.i8.Name.j(o0);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 != null) { block = 5; continue; }
                case 4:
                    o0 = api.i8.SpecialNames.b;
                case 5:
                    return o0;
            }
        }
    }

    /** getVisibility()LJ7/o0; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.P7.ReflectJavaModifierListOwner) self).E();
                    i1 = api.java.lang.reflect.Modifier.isPublic(i0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.J7.Visibilities$h.c;
                    block = 9; continue;
                case 2:
                    i1 = api.java.lang.reflect.Modifier.isPrivate(i0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.J7.Visibilities$e.c;
                    block = 9; continue;
                case 4:
                    i1 = api.java.lang.reflect.Modifier.isProtected(i0);
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.N7.JavaVisibilities$c.c;
                    block = 9; continue;
                case 7:
                    o0 = api.N7.JavaVisibilities$b.c;
                    block = 9; continue;
                case 8:
                    o0 = api.N7.JavaVisibilities$a.c;
                case 9:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.P7.ReflectJavaMember$t) self).R();
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** isAbstract()Z */
    public static int isAbstract(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.P7.ReflectJavaModifierListOwner) self).E();
        i0 = api.java.lang.reflect.Modifier.isAbstract(i0);
        return i0;
    }

    /** isFinal()Z */
    public static int isFinal(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.P7.ReflectJavaModifierListOwner) self).E();
        i0 = api.java.lang.reflect.Modifier.isFinal(i0);
        return i0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.P7.ReflectJavaModifierListOwner) self).E();
        i0 = api.java.lang.reflect.Modifier.isStatic(i0);
        return i0;
    }

    /** o()Z */
    public static int o(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.java.lang.Object) self).$getClass();
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.P7.ReflectJavaMember$t) self).R();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** y()Ljava/lang/reflect/AnnotatedElement; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.P7.ReflectJavaMember$t) self).R();
        o1 = "null cannot be cast to non-null type java.lang.reflect.AnnotatedElement";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.lang.reflect.AnnotatedElement.class);
        return o0;
    }
}
