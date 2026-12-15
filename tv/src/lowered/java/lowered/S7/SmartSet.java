package lowered.S7;

/** SmartSet.kt (S7.g) */
public final class SmartSet {
    /** LS7/g$b; */
    public static Object j;
    /** Ljava/lang/Object; */
    public Object e;
    public int i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.S7.SmartSet$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.S7.SmartSet$b) o0).$init(o1);
        api.S7.SmartSet.j = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.util.AbstractSet) self).$init();
        return;
    }

    /** <init>(Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.S7.SmartSet) self).$init();
        return;
    }

    /** a()LS7/g; */
    public static Object a() throws Throwable {
        Object o0 = null;
        o0 = api.S7.SmartSet.j;
        o0 = ((api.S7.SmartSet$b) o0).a();
        return o0;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S7.SmartSet) self).size();
                    i1 = 1;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.S7.SmartSet) self).e = arg1;
                    block = 15; continue;
                case 2:
                    i0 = ((api.S7.SmartSet) self).size();
                    i2 = 0;
                    o2 = null;
                    if (i0 != i1) { block = 6; continue; }
                case 3:
                    o0 = ((api.S7.SmartSet) self).e;
                    i0 = api.kotlin.jvm.internal.Intrinsics.a(o0, arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    return i2;
                case 5:
                    o0 = ((api.S7.SmartSet) self).e;
                    arg1 = new api.java.lang.Object[] {(api.java.lang.Object) o0, (api.java.lang.Object) arg1};
                    ((api.S7.SmartSet) self).e = arg1;
                    block = 15; continue;
                case 6:
                    i0 = ((api.S7.SmartSet) self).size();
                    i3 = 5;
                    if (i0 >= i3) { block = 13; continue; }
                case 7:
                    o0 = ((api.S7.SmartSet) self).e;
                    o3 = "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o3);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    i3 = api.n6.i.D(o0, arg1);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    return i2;
                case 9:
                    i2 = ((api.S7.SmartSet) self).size();
                    i3 = 4;
                    if (i2 != i3) { block = 11; continue; }
                case 10:
                    i2 = java.lang.reflect.Array.getLength(o0);
                    o0 = api.java.util.Arrays.copyOf$2(o0, i2);
                    o0 = api.n6.V.f(o0);
                    ((api.java.util.AbstractCollection) o0).add(arg1);
                    block = 12; continue;
                case 11:
                    i2 = ((api.S7.SmartSet) self).size();
                    i2 = i2 + i1;
                    o0 = api.java.util.Arrays.copyOf$2(o0, i2);
                    o2 = "copyOf(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                    i2 = java.lang.reflect.Array.getLength(o0);
                    i2 = i2 - i1;
                    ((Object[]) o0)[i2] = arg1;
                case 12:
                    ((api.S7.SmartSet) self).e = o0;
                    block = 15; continue;
                case 13:
                    o0 = ((api.S7.SmartSet) self).e;
                    o3 = "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o3);
                    o0 = api.kotlin.jvm.internal.TypeIntrinsics.e(o0);
                    iA1 = ((api.java.util.Set) o0).add(arg1);
                    if (iA1 != 0) { block = 15; continue; }
                case 14:
                    return i2;
                case 15:
                    iA1 = ((api.S7.SmartSet) self).size();
                    iA1 = iA1 + i1;
                    ((api.S7.SmartSet) self).c(iA1);
                    return i1;
            }
        }
    }

    /** b()I */
    public static int b(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S7.SmartSet) self).i;
        return i0;
    }

    /** c(I)V */
    public static void c(Object self, int arg1) throws Throwable {
        ((api.S7.SmartSet) self).i = arg1;
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.S7.SmartSet) self).e = o0;
        i0 = 0;
        o0 = null;
        ((api.S7.SmartSet) self).c(i0);
        return;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S7.SmartSet) self).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    block = 7; continue;
                case 2:
                    i0 = ((api.S7.SmartSet) self).size();
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = ((api.S7.SmartSet) self).e;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o0, arg1);
                    block = 7; continue;
                case 4:
                    i0 = ((api.S7.SmartSet) self).size();
                    i1 = 5;
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o0 = ((api.S7.SmartSet) self).e;
                    o1 = "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Object[].class);
                    iA1 = api.n6.i.D(o0, arg1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.S7.SmartSet) self).e;
                    o1 = "null cannot be cast to non-null type kotlin.collections.Set<T of org.jetbrains.kotlin.utils.SmartSet>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Set.class);
                    iA1 = ((api.java.util.Set) o0).contains(arg1);
                case 7:
                    return iA1;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.S7.SmartSet) self).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.Collections.emptySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                    block = 7; continue;
                case 2:
                    i0 = ((api.S7.SmartSet) self).size();
                    i1 = 1;
                    if (i0 != i1) { block = 4; continue; }
                case 3:
                    o0 = api.S7.SmartSet$c.$allocate();
                    o1 = ((api.S7.SmartSet) self).e;
                    ((api.S7.SmartSet$c) o0).$init(o1);
                    block = 7; continue;
                case 4:
                    i0 = ((api.S7.SmartSet) self).size();
                    i1 = 5;
                    if (i0 >= i1) { block = 6; continue; }
                case 5:
                    o0 = api.S7.SmartSet$a.$allocate();
                    o1 = ((api.S7.SmartSet) self).e;
                    o2 = "null cannot be cast to non-null type kotlin.Array<T of org.jetbrains.kotlin.utils.SmartSet>";
                    api.kotlin.jvm.internal.Intrinsics.d(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Object[].class);
                    ((api.S7.SmartSet$a) o0).$init(o1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.S7.SmartSet) self).e;
                    o1 = "null cannot be cast to non-null type kotlin.collections.MutableSet<T of org.jetbrains.kotlin.utils.SmartSet>";
                    api.kotlin.jvm.internal.Intrinsics.d(o0, o1);
                    o0 = api.kotlin.jvm.internal.TypeIntrinsics.e(o0);
                    o0 = ((api.java.util.Set) o0).iterator();
                case 7:
                    return o0;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.S7.SmartSet) self).b();
        return i0;
    }
}
