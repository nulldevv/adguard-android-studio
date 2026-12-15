package lowered.X6;

/** ReflectJavaClass.kt (X6.l) */
public final class ReflectJavaClass$l {
    /** Ljava/lang/Class; */
    public Object a;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "klass";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        ((api.X6.ReflectJavaElement) self).$init();
        ((api.X6.ReflectJavaClass$l) self).a = arg1;
        return;
    }

    /** Q(LX6/l;Ljava/lang/reflect/Method;)Z */
    public static int Q(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.X6.ReflectJavaClass$l) arg1).X(arg2);
        return iA0;
    }

    /** C()Z */
    public static int C(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        i0 = ((api.java.lang.Class) o0).isEnum();
        return i0;
    }

    /** E()I */
    public static int E(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        i0 = ((api.java.lang.Class) o0).getModifiers();
        return i0;
    }

    /** H()Z */
    public static int H(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        i0 = ((api.java.lang.Class) o0).isInterface();
        return i0;
    }

    /** I()Lh7/D; */
    public static Object I(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return o0;
    }

    /** K()Ljava/util/Collection; */
    public static Object K(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).U();
        return o0;
    }

    /** M()Ljava/util/Collection; */
    public static Object M(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).V();
        return o0;
    }

    /** N()Ljava/util/Collection; */
    public static Object N(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X6.b.a;
                    o1 = ((api.X6.ReflectJavaClass$l) self).a;
                    o0 = ((api.X6.b) o0).c(o1);
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 2:
                    if (i3 >= i2) { block = 5; continue; }
                case 3:
                    o4 = ((Object[]) o0)[i3];
                    o5 = api.X6.ReflectJavaClassifierType.$allocate();
                    ((api.X6.ReflectJavaClassifierType) o5).$init(o4);
                    ((api.java.util.Collection) o1).add(o5);
                    i3 = i3 + 1;
                    block = 2; continue;
                case 4:
                    o1 = api.n6.q.m();
                case 5:
                    return o1;
            }
        }
    }

    /** R()Ljava/util/List; */
    public static Object R(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        o0 = ((api.java.lang.Class) o0).getDeclaredConstructors();
        o1 = "getDeclaredConstructors(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = api.n6.i.y(o0);
        o1 = api.X6.ReflectJavaClass$a$l$a.e;
        o0 = api.U7.k.p(o0, o1);
        o1 = api.X6.ReflectJavaClass$b.e;
        o0 = api.U7.k.y(o0, o1);
        o0 = api.U7.k.E(o0);
        return o0;
    }

    /** S()Ljava/lang/Class; */
    public static Object S(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        return o0;
    }

    /** T()Ljava/util/List; */
    public static Object T(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        o0 = ((api.java.lang.Class) o0).getDeclaredFields();
        o1 = "getDeclaredFields(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = api.n6.i.y(o0);
        o1 = api.X6.ReflectJavaClass$c.e;
        o0 = api.U7.k.p(o0, o1);
        o1 = api.X6.ReflectJavaClass$d.e;
        o0 = api.U7.k.y(o0, o1);
        o0 = api.U7.k.E(o0);
        return o0;
    }

    /** U()Ljava/util/List; */
    public static Object U(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        o0 = ((api.java.lang.Class) o0).getDeclaredClasses();
        o1 = "getDeclaredClasses(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = api.n6.i.y(o0);
        o1 = api.X6.ReflectJavaClass$e.e;
        o0 = api.U7.k.p(o0, o1);
        o1 = api.X6.ReflectJavaClass$f.e;
        o0 = api.U7.k.z(o0, o1);
        o0 = api.U7.k.E(o0);
        return o0;
    }

    /** V()Ljava/util/List; */
    public static Object V(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        o0 = ((api.java.lang.Class) o0).getDeclaredMethods();
        o1 = "getDeclaredMethods(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        o0 = api.n6.i.y(o0);
        o1 = api.X6.ReflectJavaClass$g.$allocate();
        ((api.X6.ReflectJavaClass$g) o1).$init(self);
        o0 = api.U7.k.o(o0, o1);
        o1 = api.X6.ReflectJavaClass$h.e;
        o0 = api.U7.k.y(o0, o1);
        o0 = api.U7.k.E(o0);
        return o0;
    }

    /** W()LX6/l; */
    public static Object W(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaClass$l) self).a;
                    o0 = ((api.java.lang.Class) o0).getDeclaringClass();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = api.X6.ReflectJavaClass$l.$allocate();
                    ((api.X6.ReflectJavaClass$l) o1).$init(o0);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    return o1;
            }
        }
    }

    /** X(Ljava/lang/reflect/Method;)Z */
    public static int X(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.reflect.Method) arg1).getName();
                    o1 = "values";
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                    o0 = "getParameterTypes(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, o0);
                    iA1 = java.lang.reflect.Array.getLength(arg1);
                    if (iA1 != 0) { block = 5; continue; }
                case 2:
                    i2 = 1;
                    block = 5; continue;
                case 3:
                    o1 = "valueOf";
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = ((api.java.lang.reflect.Method) arg1).getParameterTypes();
                    o0 = api.java.lang.String.class;
                    o0 = new api.java.lang.Class[] {(api.java.lang.Class) o0};
                    i2 = api.java.util.Arrays.$equals$2(arg1, o0);
                case 5:
                    return i2;
            }
        }
    }

    /** b()Ljava/util/Collection; */
    public static Object b(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).T();
        return o0;
    }

    /** c()Z */
    public static int c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X6.b.a;
                    o1 = ((api.X6.ReflectJavaClass$l) self).a;
                    o0 = ((api.X6.b) o0).f(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** d()Lq7/c; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        o0 = api.X6.d.a(o0);
        o0 = ((api.q7.ClassId) o0).b();
        o1 = "asSingleFqName(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.X6.ReflectJavaClass$l ? 1 : 0);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.X6.ReflectJavaClass$l) self).a;
                    arg1 = bridge.Runtime.cast(arg1, api.X6.ReflectJavaClass$l.class);
                    arg1 = ((api.X6.ReflectJavaClass$l) arg1).a;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, arg1);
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

    /** f(Lq7/c;)LX6/e; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = ((api.X6.ReflectJavaAnnotationOwner$h) self).y();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.reflect.AnnotatedElement) o0).getDeclaredAnnotations();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = api.X6.ReflectJavaAnnotationOwner$i.a(o0, arg1);
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return arg1;
            }
        }
    }

    /** f(Lq7/c;)Lh7/a; */
    public static Object f$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.X6.ReflectJavaAnnotationOwner$h) self).f(arg1);
        return arg1;
    }

    /** g()Ljava/util/Collection; */
    public static Object g(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).R();
        return o0;
    }

    /** getAnnotations()Ljava/util/Collection; */
    public static Object getAnnotations(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaAnnotationOwner$h) self).getAnnotations();
        return o0;
    }

    /** getAnnotations()Ljava/util/List; */
    public static Object getAnnotations$2(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaAnnotationOwner$h) self).y();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.java.lang.reflect.AnnotatedElement) o0).getDeclaredAnnotations();
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    o0 = api.X6.ReflectJavaAnnotationOwner$i.b(o0);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = api.n6.q.m();
                case 4:
                    return o0;
            }
        }
    }

    /** getName()Lq7/f; */
    public static Object getName(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaClass$l) self).a;
                    i0 = ((api.java.lang.Class) o0).isAnonymousClass();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.X6.ReflectJavaClass$l) self).a;
                    o0 = ((api.java.lang.Class) o0).getName();
                    o1 = "getName(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = ".";
                    i2 = 2;
                    i3 = 0;
                    o3 = null;
                    o0 = api.V7.o.U0(o0, o1, o3, i2, o3);
                    o0 = api.q7.Name.j(o0);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    block = 3; continue;
                case 2:
                    o0 = ((api.X6.ReflectJavaClass$l) self).a;
                    o0 = ((api.java.lang.Class) o0).getSimpleName();
                    o0 = api.q7.Name.j(o0);
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                case 3:
                    return o0;
            }
        }
    }

    /** getTypeParameters()Ljava/util/List; */
    public static Object getTypeParameters(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaClass$l) self).a;
                    o0 = ((api.java.lang.Class) o0).getTypeParameters();
                    o1 = "getTypeParameters(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                case 1:
                    if (i3 >= i2) { block = 3; continue; }
                case 2:
                    o4 = ((Object[]) o0)[i3];
                    o5 = api.X6.ReflectJavaTypeParameter.$allocate();
                    ((api.X6.ReflectJavaTypeParameter) o5).$init(o4);
                    ((api.java.util.Collection) o1).add(o5);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    return o1;
            }
        }
    }

    /** getVisibility()LR6/o0; */
    public static Object getVisibility(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.X6.ReflectJavaModifierListOwner) self).E();
                    i1 = api.java.lang.reflect.Modifier.isPublic(i0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.R6.Visibilities$h.c;
                    block = 9; continue;
                case 2:
                    i1 = api.java.lang.reflect.Modifier.isPrivate(i0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o0 = api.R6.Visibilities$e.c;
                    block = 9; continue;
                case 4:
                    i1 = api.java.lang.reflect.Modifier.isProtected(i0);
                    if (i1 == 0) { block = 8; continue; }
                case 5:
                    i0 = api.java.lang.reflect.Modifier.isStatic(i0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o0 = api.V6.JavaVisibilities$c.c;
                    block = 9; continue;
                case 7:
                    o0 = api.V6.JavaVisibilities$b.c;
                    block = 9; continue;
                case 8:
                    o0 = api.V6.JavaVisibilities$a.c;
                case 9:
                    return o0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** isAbstract()Z */
    public static int isAbstract(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X6.ReflectJavaModifierListOwner) self).E();
        i0 = api.java.lang.reflect.Modifier.isAbstract(i0);
        return i0;
    }

    /** isFinal()Z */
    public static int isFinal(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X6.ReflectJavaModifierListOwner) self).E();
        i0 = api.java.lang.reflect.Modifier.isFinal(i0);
        return i0;
    }

    /** l()Z */
    public static int l(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.X6.ReflectJavaModifierListOwner) self).E();
        i0 = api.java.lang.reflect.Modifier.isStatic(i0);
        return i0;
    }

    /** m()Lh7/g; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).W();
        return o0;
    }

    /** n()Ljava/util/Collection; */
    public static Object n(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X6.b.a;
                    o1 = ((api.X6.ReflectJavaClass$l) self).a;
                    o0 = ((api.X6.b) o0).d(o1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = new api.java.lang.Object[i1];
                case 2:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = java.lang.reflect.Array.getLength(o0);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    i3 = java.lang.reflect.Array.getLength(o0);
                case 3:
                    if (i1 >= i3) { block = 5; continue; }
                case 4:
                    o4 = ((Object[]) o0)[i1];
                    o5 = api.X6.ReflectJavaRecordComponent$y.$allocate();
                    ((api.X6.ReflectJavaRecordComponent$y) o5).$init(o4);
                    ((api.java.util.Collection) o2).add(o5);
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return o2;
            }
        }
    }

    /** o()Ljava/util/Collection; */
    public static Object o(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.X6.ReflectJavaClass$l) self).a;
                    o1 = api.java.lang.Object.class;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, o1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.n6.q.m();
                    return o0;
                case 2:
                    o0 = api.kotlin.jvm.internal.SpreadBuilder.$allocate();
                    i2 = 2;
                    ((api.kotlin.jvm.internal.SpreadBuilder) o0).$init(i2);
                    o2 = ((api.X6.ReflectJavaClass$l) self).a;
                    o2 = ((api.java.lang.Class) o2).getGenericSuperclass();
                    if (o2 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    o1 = o2;
                case 5:
                    ((api.kotlin.jvm.internal.SpreadBuilder) o0).a(o1);
                    o1 = ((api.X6.ReflectJavaClass$l) self).a;
                    o1 = ((api.java.lang.Class) o1).getGenericInterfaces();
                    o2 = "getGenericInterfaces(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    ((api.kotlin.jvm.internal.SpreadBuilder) o0).b(o1);
                    i1 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).c();
                    o1 = new api.java.lang.reflect.Type[i1];
                    o0 = ((api.kotlin.jvm.internal.SpreadBuilder) o0).d(o1);
                    o0 = api.n6.q.p(o0);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.n6.q.x(o0, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.reflect.Type.class);
                    o3 = api.X6.ReflectJavaClassifierType.$allocate();
                    ((api.X6.ReflectJavaClassifierType) o3).$init(o2);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 6; continue;
                case 8:
                    return o1;
            }
        }
    }

    /** p()Z */
    public static int p(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** t()Z */
    public static int t(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.X6.ReflectJavaClass$l) self).a;
        i0 = ((api.java.lang.Class) o0).isAnnotation();
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = api.X6.ReflectJavaClass$l.class;
        o1 = ((api.java.lang.Class) o1).getName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.X6.ReflectJavaClass$l) self).a;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** v()Z */
    public static int v(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.X6.b.a;
                    o1 = ((api.X6.ReflectJavaClass$l) self).a;
                    o0 = ((api.X6.b) o0).e(o1);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** w()Z */
    public static int w(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** y()Ljava/lang/reflect/AnnotatedElement; */
    public static Object y(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.X6.ReflectJavaClass$l) self).S();
        return o0;
    }
}
