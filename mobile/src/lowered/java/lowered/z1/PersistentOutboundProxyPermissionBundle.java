package lowered.z1;

/** PersistentOutboundProxyPermissionBundle.kt (z1.n) */
public final class PersistentOutboundProxyPermissionBundle {
    /** Ljava/util/List; */
    public Object packageNames;
    /** Ljava/lang/Boolean; */
    public Object processThroughOutboundProxy;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.z1.PersistentOutboundProxyPermissionBundle) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object packageNames, Object processThroughOutboundProxy) throws Throwable {
        Object o0 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.Intrinsics.g(packageNames, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z1.PersistentOutboundProxyPermissionBundle) self).packageNames = packageNames;
        ((api.z1.PersistentOutboundProxyPermissionBundle) self).processThroughOutboundProxy = processThroughOutboundProxy;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA2 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    iA2 = 0;
                    arg2 = null;
                case 4:
                    ((api.z1.PersistentOutboundProxyPermissionBundle) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)Lz1/n; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "processThroughOutboundProxy";
                    o0 = ((api.c4.DeserializedJsonView) view).g(o0);
                    o1 = "packageNames";
                    o2 = api.z1.PersistentOutboundProxyPermissionBundle$a.e;
                    view = ((api.c4.DeserializedJsonView) view).m(o1, o2);
                    if (view == null) { block = 3; continue; }
                case 1:
                    view = api.f7.q.i0(view);
                    if (view == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    view = api.f7.q.m();
                case 4:
                    o1 = api.z1.PersistentOutboundProxyPermissionBundle.$allocate();
                    ((api.z1.PersistentOutboundProxyPermissionBundle) o1).$init(view, o0);
                    return o1;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object getPackageNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).packageNames;
        return o0;
    }

    /** d()Ljava/lang/Boolean; */
    public static Object getProcessThroughOutboundProxy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).processThroughOutboundProxy;
        return o0;
    }

    /** e(Ljava/util/List;)V */
    public static void setPackageNames(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<set-?>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        ((api.z1.PersistentOutboundProxyPermissionBundle) self).packageNames = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.z1.PersistentOutboundProxyPermissionBundle ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    o1 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).processThroughOutboundProxy;
                    other = bridge.Runtime.cast(other, api.z1.PersistentOutboundProxyPermissionBundle.class);
                    o3 = ((api.z1.PersistentOutboundProxyPermissionBundle) other).processThroughOutboundProxy;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).packageNames;
                    other = ((api.z1.PersistentOutboundProxyPermissionBundle) other).packageNames;
                    if (o1 != null) { block = 9; continue; }
                case 7:
                    if (other != null) { block = 9; continue; }
                case 8:
                    block = 19; continue;
                case 9:
                    if (o1 == null) { block = 20; continue; }
                case 10:
                    if (other != null) { block = 12; continue; }
                case 11:
                    block = 20; continue;
                case 12:
                    i3 = ((api.java.util.Collection) o1).size();
                    i4 = ((api.java.util.Collection) other).size();
                    if (i3 == i4) { block = 14; continue; }
                case 13:
                    block = 20; continue;
                case 14:
                    o1 = api.f7.q.b1(o1);
                    other = ((api.java.util.Collection) other).iterator();
                case 15:
                    i3 = ((api.java.util.Iterator) other).hasNext();
                    if (i3 == 0) { block = 19; continue; }
                case 16:
                    o3 = ((api.java.util.Iterator) other).next();
                    i4 = ((api.java.util.List) o1).contains(o3);
                    if (i4 != 0) { block = 18; continue; }
                case 17:
                    block = 20; continue;
                case 18:
                    ((api.java.util.List) o1).remove(o3);
                    block = 15; continue;
                case 19:
                    return i0;
                case 20:
                    return i2;
            }
        }
    }

    /** f(Ljava/lang/Boolean;)V */
    public static void setProcessThroughOutboundProxy(Object self, Object arg1) throws Throwable {
        ((api.z1.PersistentOutboundProxyPermissionBundle) self).processThroughOutboundProxy = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).packageNames;
                    o0 = api.f7.q.d1(o0);
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).processThroughOutboundProxy;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).packageNames;
                    o1 = api.z1.PersistentOutboundProxyPermissionBundle$b.e;
                    o2 = "packageNames";
                    ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
                    o0 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).processThroughOutboundProxy;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o1 = "processThroughOutboundProxy";
                    ((api.c4.SerializedJsonView) view).o(o1, o0);
                case 2:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).packageNames;
        o1 = ((api.z1.PersistentOutboundProxyPermissionBundle) self).processThroughOutboundProxy;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "PersistentOutboundProxyPermissionBundle(packageNames=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", processThroughOutboundProxy=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
