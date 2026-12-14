package lowered.kotlin.jvm.internal;

/** kotlin.jvm.internal.f$a */
public final class f$a {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.kotlin.jvm.internal.f$a) self).$init();
        return;
    }

    /** a(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jClass";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.java.lang.Class) arg1).isAnonymousClass();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 12; continue;
                case 2:
                    i0 = ((api.java.lang.Class) arg1).isLocalClass();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    block = 12; continue;
                case 4:
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 == 0) { block = 10; continue; }
                case 5:
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    if (i0 == 0) { block = 8; continue; }
                case 6:
                    o0 = api.kotlin.jvm.internal.f.b();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    if (arg1 == null) { block = 8; continue; }
                case 7:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = "Array";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    o1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 8:
                    if (o1 != null) { block = 12; continue; }
                case 9:
                    o1 = "kotlin.Array";
                    block = 12; continue;
                case 10:
                    o0 = api.kotlin.jvm.internal.f.b();
                    o1 = ((api.java.lang.Class) arg1).getName();
                    o0 = ((api.java.util.HashMap) o0).get(o1);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 != null) { block = 12; continue; }
                case 11:
                    o1 = ((api.java.lang.Class) arg1).getCanonicalName();
                case 12:
                    return o1;
            }
        }
    }

    /** b(Ljava/lang/Class;)Ljava/lang/String; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "jClass";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    i0 = ((api.java.lang.Class) arg1).isAnonymousClass();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    block = 18; continue;
                case 2:
                    i0 = ((api.java.lang.Class) arg1).isLocalClass();
                    if (i0 == 0) { block = 10; continue; }
                case 3:
                    o0 = ((api.java.lang.Class) arg1).getSimpleName();
                    o2 = ((api.java.lang.Class) arg1).getEnclosingMethod();
                    i3 = 2;
                    i4 = 36;
                    if (o2 == null) { block = 7; continue; }
                case 4:
                    api.kotlin.jvm.internal.p.d(o0);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o2 = ((api.java.lang.reflect.Method) o2).getName();
                    ((api.java.lang.StringBuilder) o5).append(o2);
                    ((api.java.lang.StringBuilder) o5).append$3(i4);
                    o2 = ((api.java.lang.StringBuilder) o5).$toString();
                    o2 = api.N8.o.Q0(o0, o2, o1, i3, o1);
                    if (o2 != null) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o1 = o2;
                    block = 18; continue;
                case 7:
                    arg1 = ((api.java.lang.Class) arg1).getEnclosingConstructor();
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    api.kotlin.jvm.internal.p.d(o0);
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    arg1 = ((api.java.lang.reflect.Constructor) arg1).getName();
                    ((api.java.lang.StringBuilder) o2).append(arg1);
                    ((api.java.lang.StringBuilder) o2).append$3(i4);
                    arg1 = ((api.java.lang.StringBuilder) o2).$toString();
                    o1 = api.N8.o.Q0(o0, arg1, o1, i3, o1);
                    block = 18; continue;
                case 9:
                    api.kotlin.jvm.internal.p.d(o0);
                    o1 = api.N8.o.P0(o0, i4, o1, i3, o1);
                    block = 18; continue;
                case 10:
                    i0 = ((api.java.lang.Class) arg1).isArray();
                    if (i0 == 0) { block = 16; continue; }
                case 11:
                    arg1 = ((api.java.lang.Class) arg1).getComponentType();
                    i0 = ((api.java.lang.Class) arg1).isPrimitive();
                    o2 = "Array";
                    if (i0 == 0) { block = 14; continue; }
                case 12:
                    o0 = api.kotlin.jvm.internal.f.s();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    arg1 = ((api.java.util.Map) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o0).$toString();
                case 14:
                    if (o1 != null) { block = 18; continue; }
                case 15:
                    block = 6; continue;
                case 16:
                    o0 = api.kotlin.jvm.internal.f.s();
                    o1 = ((api.java.lang.Class) arg1).getName();
                    o0 = ((api.java.util.Map) o0).get(o1);
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.lang.String.class);
                    if (o1 != null) { block = 18; continue; }
                case 17:
                    o1 = ((api.java.lang.Class) arg1).getSimpleName();
                case 18:
                    return o1;
            }
        }
    }
}
