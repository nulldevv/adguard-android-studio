package lowered.C7;

/** ImplicitClassReceiver.kt (C7.e) */
public final class ImplicitClassReceiver$e {
    /** LR6/e; */
    public Object a;
    /** LC7/e; */
    public Object b;
    /** LR6/e; */
    public Object c;

    /** <init>(LR6/e;LC7/e;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "classDescriptor";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    ((api.java.lang.Object) self).$init();
                    ((api.C7.ImplicitClassReceiver$e) self).a = arg1;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    arg2 = self;
                case 2:
                    ((api.C7.ImplicitClassReceiver$e) self).b = arg2;
                    ((api.C7.ImplicitClassReceiver$e) self).c = arg1;
                    return;
            }
        }
    }

    /** c()LI7/O; */
    public static Object c(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.C7.ImplicitClassReceiver$e) self).a;
        o0 = ((api.R6.ClassDescriptor) o0).r();
        o1 = "getDefaultType(...)";
        api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.C7.ImplicitClassReceiver$e) self).a;
                    i1 = (arg1 instanceof api.C7.ImplicitClassReceiver$e ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.C7.ImplicitClassReceiver$e.class);
                    block = 3; continue;
                case 2:
                    arg1 = o2;
                case 3:
                    if (arg1 == null) { block = 5; continue; }
                case 4:
                    o2 = ((api.C7.ImplicitClassReceiver$e) arg1).a;
                case 5:
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, o2);
                    return iA1;
            }
        }
    }

    /** getType()LI7/G; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C7.ImplicitClassReceiver$e) self).c();
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.C7.ImplicitClassReceiver$e) self).a;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        return i0;
    }

    /** p()LR6/e; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.C7.ImplicitClassReceiver$e) self).a;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Class{";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.C7.ImplicitClassReceiver$e) self).c();
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 125;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
