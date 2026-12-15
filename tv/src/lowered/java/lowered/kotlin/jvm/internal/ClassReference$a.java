package lowered.kotlin.jvm.internal;

/** ClassReference.kt (kotlin.jvm.internal.f$a) */
public final class ClassReference$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlin.jvm.internal.ClassReference$a) self).$init();
        return;
    }

    /** a(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object a(Object self, Object jClass) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jClass";
                    api.kotlin.jvm.internal.Intrinsics.f(jClass, o0);
                    i0 = ((api.java.lang.Class) jClass).isAnonymousClass();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 12; continue;
                case 2:
                    i0 = ((api.java.lang.Class) jClass).isLocalClass();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    i0 = ((api.java.lang.Class) jClass).isArray();
                    if (i0 == 0) { block = 10; continue; }
                case 5:
                    jClass = ((api.java.lang.Class) jClass).getComponentType();
                    i0 = ((api.java.lang.Class) jClass).isPrimitive();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = api.kotlin.jvm.internal.ClassReference.n();
                    jClass = ((api.java.lang.Class) jClass).getName();
                    jClass = ((api.java.util.HashMap) o0).get(jClass);
                    jClass = bridge.Runtime.cast(jClass, api.java.lang.String.class);
                    if (jClass == null) { block = 8; continue; }
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(jClass);
                    jClass = "Array";
                    ((api.java.lang.StringBuilder) o0).append(jClass);
                    o1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 8:
                    if (o1 != null) { block = 12; continue; }
                case 9:
                    o1 = "kotlin.Array";
                    block = 12; continue;
                case 10:
                    o0 = api.kotlin.jvm.internal.ClassReference.n();
                    o1 = ((api.java.lang.Class) jClass).getName();
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.lang.Class) jClass).getCanonicalName();
                case 12:
                    return o1;
            }
        }
    }

    /** b(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object b(Object self, Object jClass) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jClass";
                    api.kotlin.jvm.internal.Intrinsics.f(jClass, o0);
                    i0 = ((api.java.lang.Class) jClass).isAnonymousClass();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 18; continue;
                case 2:
                    i0 = ((api.java.lang.Class) jClass).isLocalClass();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = ((api.java.lang.Class) jClass).getSimpleName();
                    o2 = ((api.java.lang.Class) jClass).getEnclosingMethod();
                    i3 = 2;
                    i4 = 36;
                    if (o2 == null) { block = 7; continue; }
                case 4:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o2 = ((api.java.lang.reflect.Method) o2).getName();
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append$2(i4);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    o2 = api.V7.o.Q0(o0, o2, o1, i3, o1);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = o2;
                    block = 18; continue;
                case 7:
                    jClass = ((api.java.lang.Class) jClass).getEnclosingConstructor();
                    if (jClass == null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    jClass = ((api.java.lang.reflect.Constructor) jClass).getName();
                    ((api.java.lang.StringBuilder) o2).append(jClass);
                    ((api.java.lang.StringBuilder) o2).append$2(i4);
                    jClass = ((api.java.lang.StringBuilder) o2).$toString();
                    o1 = api.V7.o.Q0(o0, jClass, o1, i3, o1);
                    block = 18; continue;
                case 9:
                    api.kotlin.jvm.internal.Intrinsics.c(o0);
                    o1 = api.V7.o.P0(o0, i4, o1, i3, o1);
                    block = 18; continue;
                case 10:
                    i0 = ((api.java.lang.Class) jClass).isArray();
                    if (i0 == 0) { block = 16; continue; }
                case 11:
                    jClass = ((api.java.lang.Class) jClass).getComponentType();
                    i0 = ((api.java.lang.Class) jClass).isPrimitive();
                    o2 = "Array";
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = api.kotlin.jvm.internal.ClassReference.t();
                    jClass = ((api.java.lang.Class) jClass).getName();
                    jClass = ((api.java.util.Map) o0).get(jClass);
                    jClass = bridge.Runtime.cast(jClass, api.java.lang.String.class);
                    if (jClass == null) { block = 14; continue; }
                case 13:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(jClass);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 14:
                    if (o1 != null) { block = 18; continue; }
                case 15:
                    block = 6; continue;
                case 16:
                    o0 = api.kotlin.jvm.internal.ClassReference.t();
                    o1 = ((api.java.lang.Class) jClass).getName();
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 != null) { block = 18; continue; }
                case 17:
                    o1 = ((api.java.lang.Class) jClass).getSimpleName();
                case 18:
                    return o1;
            }
        }
    }
}
