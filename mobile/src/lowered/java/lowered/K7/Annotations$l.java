package lowered.K7;

/** Annotations.kt (K7.l) */
public final class Annotations$l {
    /** LK7/g; */
    public Object e;
    public boolean i;
    /** Lkotlin/jvm/functions/Function1; */
    public Object j;

    /** <init>(LK7/g;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "fqNameFilter";
        api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
        i0 = 0;
        o0 = null;
        ((api.K7.Annotations$l) self).$init(arg1, i0, arg2);
        return;
    }

    /** <init>(LK7/g;ZLkotlin/jvm/functions/Function1;)V */
    public static void initialize$2(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = "delegate";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        o0 = "fqNameFilter";
        api.kotlin.jvm.internal.Intrinsics.g(arg3, o0);
        ((api.java.lang.Object) self).$init();
        ((api.K7.Annotations$l) self).e = arg1;
        ((api.K7.Annotations$l) self).i = arg2;
        ((api.K7.Annotations$l) self).j = arg3;
        return;
    }

    /** E0(Li8/c;)Z */
    public static int E0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.K7.Annotations$l) self).j;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.K7.Annotations$l) self).e;
                    iA1 = ((api.K7.Annotations$g) o0).E0(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** a(LK7/c;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.K7.AnnotationDescriptor) arg1).d();
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.K7.Annotations$l) self).j;
                    arg1 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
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

    /** f(Li8/c;)LK7/c; */
    public static Object f(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "fqName";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = ((api.K7.Annotations$l) self).j;
                    o0 = ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.K7.Annotations$l) self).e;
                    arg1 = ((api.K7.Annotations$g) o0).f(arg1);
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return arg1;
            }
        }
    }

    /** isEmpty()Z */
    public static int isEmpty(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K7.Annotations$l) self).e;
                    i1 = (o0 instanceof api.java.util.Collection ? 1 : 0);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == 0) { block = 3; continue; }
                case 1:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.java.util.Collection.class);
                    i1 = ((api.java.util.Collection) o1).isEmpty();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    i0 = i3;
                    block = 7; continue;
                case 3:
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 4:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 2; continue; }
                case 5:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.K7.AnnotationDescriptor.class);
                    i1 = ((api.K7.Annotations$l) self).a(o1);
                    if (i1 == 0) { block = 4; continue; }
                case 6:
                    i0 = i2;
                case 7:
                    i1 = ((api.K7.Annotations$l) self).i;
                    if (i1 == 0) { block = 11; continue; }
                case 8:
                    if (i0 != 0) { block = 10; continue; }
                case 9:
                    block = 12; continue;
                case 10:
                    i2 = i3;
                    block = 12; continue;
                case 11:
                    i2 = i0;
                case 12:
                    return i2;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.K7.Annotations$l) self).e;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o3 = o2;
                    o3 = bridge.Runtime.cast(o3, api.K7.AnnotationDescriptor.class);
                    i3 = ((api.K7.Annotations$l) self).a(o3);
                    if (i3 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o2);
                    block = 1; continue;
                case 4:
                    o0 = ((api.java.util.List) o1).iterator();
                    return o0;
            }
        }
    }
}
