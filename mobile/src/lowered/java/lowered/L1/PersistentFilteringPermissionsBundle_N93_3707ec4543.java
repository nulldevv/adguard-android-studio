package lowered.L1;

/** PersistentFilteringPermissionsBundle_N93_3707ec4543.kt (L1.C) */
public final class PersistentFilteringPermissionsBundle_N93_3707ec4543 {
    /** Ljava/util/List; */
    public Object packageNames;
    /** Ljava/lang/Boolean; */
    public Object filterTraffic;
    /** Ljava/lang/Boolean; */
    public Object blockAds;
    /** Ljava/lang/Boolean; */
    public Object filterHttpsTraffic;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        i5 = 15;
        i6 = 0;
        o6 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        o0 = self;
        ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) o0).$init(o1, o2, o3, o4, i5, o6);
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V */
    public static void initialize$2(Object self, Object packageNames, Object filterTraffic, Object blockAds, Object filterHttpsTraffic) throws Throwable {
        Object o0 = null;
        o0 = "packageNames";
        api.kotlin.jvm.internal.Intrinsics.g(packageNames, o0);
        ((api.java.lang.Object) self).$init();
        ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).packageNames = packageNames;
        ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterTraffic = filterTraffic;
        ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).blockAds = blockAds;
        ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterHttpsTraffic = filterHttpsTraffic;
        return;
    }

    /** <init>(Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.m();
                case 2:
                    iA6 = arg5 & 2;
                    i0 = 0;
                    o0 = null;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg3 = o0;
                case 6:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 8; continue; }
                case 7:
                    arg4 = o0;
                case 8:
                    ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** a(Lc4/a;)Ljava/lang/Object; */
    public static Object a(Object self, Object arg1) throws Throwable {
        arg1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).b(arg1);
        return arg1;
    }

    /** b(Lc4/a;)LL1/C; */
    public static Object b(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(view, o0);
                    o0 = "packageNames";
                    o1 = api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543$a.e;
                    o0 = ((api.c4.DeserializedJsonView) view).m(o0, o1);
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = api.f7.q.i0(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    o0 = api.f7.q.m();
                case 4:
                    o1 = "filterTraffic";
                    o1 = ((api.c4.DeserializedJsonView) view).g(o1);
                    o2 = "blockAds";
                    o2 = ((api.c4.DeserializedJsonView) view).g(o2);
                    o3 = "filterHttpsTraffic";
                    view = ((api.c4.DeserializedJsonView) view).g(o3);
                    o3 = api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543.$allocate();
                    ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) o3).$init(o0, o1, o2, view);
                    return o3;
            }
        }
    }

    /** c()Ljava/util/List; */
    public static Object getPackageNames(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).packageNames;
        return o0;
    }

    /** d(Ljava/lang/Boolean;)V */
    public static void setBlockAds(Object self, Object arg1) throws Throwable {
        ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).blockAds = arg1;
        return;
    }

    /** e(Ljava/lang/Boolean;)V */
    public static void setFilterHttpsTraffic(Object self, Object arg1) throws Throwable {
        ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterHttpsTraffic = arg1;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543 ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543.class);
                    o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).packageNames;
                    o3 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) other).packageNames;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterTraffic;
                    o3 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) other).filterTraffic;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).blockAds;
                    o3 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) other).blockAds;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterHttpsTraffic;
                    other = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) other).filterHttpsTraffic;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** f(Ljava/lang/Boolean;)V */
    public static void setFilterTraffic(Object self, Object arg1) throws Throwable {
        ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterTraffic = arg1;
        return;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).packageNames;
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterTraffic;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).blockAds;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterHttpsTraffic;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        o0 = "filterTraffic";
        o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterTraffic;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "blockAds";
        o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).blockAds;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "filterHttpsTraffic";
        o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterHttpsTraffic;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).packageNames;
        o1 = api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543$b.e;
        o2 = "packageNames";
        ((api.c4.SerializedJsonView) view).h(o2, o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        o0 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).packageNames;
        o1 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterTraffic;
        o2 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).blockAds;
        o3 = ((api.L1.PersistentFilteringPermissionsBundle_N93_3707ec4543) self).filterHttpsTraffic;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "PersistentFilteringPermissionsBundle_N93_3707ec4543(packageNames=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(o0);
        o0 = ", filterTraffic=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o1);
        o0 = ", blockAds=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", filterHttpsTraffic=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
