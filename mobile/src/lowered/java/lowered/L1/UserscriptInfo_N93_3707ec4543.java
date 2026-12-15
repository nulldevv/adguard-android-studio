package lowered.L1;

/** UserscriptInfo_N93_3707ec4543.kt (L1.M) */
public final class UserscriptInfo_N93_3707ec4543 {
    /** LL1/M$a; */
    public static Object n;
    public String name;
    public String url;
    /** Ljava/lang/Boolean; */
    public Object enabled;
    public String sourcePath;
    public String metaPath;
    /** Ljava/lang/Long; */
    public Object lastUpdateTime;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.L1.UserscriptInfo_N93_3707ec4543$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.L1.UserscriptInfo_N93_3707ec4543$a) o0).$init(o1);
        api.L1.UserscriptInfo_N93_3707ec4543.n = o0;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V */
    public static void initialize(Object self, Object name, Object url, Object enabled, Object sourcePath, Object metaPath, Object lastUpdateTime) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.L1.UserscriptInfo_N93_3707ec4543) self).name = name;
        ((api.L1.UserscriptInfo_N93_3707ec4543) self).url = url;
        ((api.L1.UserscriptInfo_N93_3707ec4543) self).enabled = enabled;
        ((api.L1.UserscriptInfo_N93_3707ec4543) self).sourcePath = sourcePath;
        ((api.L1.UserscriptInfo_N93_3707ec4543) self).metaPath = metaPath;
        ((api.L1.UserscriptInfo_N93_3707ec4543) self).lastUpdateTime = lastUpdateTime;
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
                    i1 = (other instanceof api.L1.UserscriptInfo_N93_3707ec4543 ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.L1.UserscriptInfo_N93_3707ec4543.class);
                    o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).name;
                    o3 = ((api.L1.UserscriptInfo_N93_3707ec4543) other).name;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).url;
                    o3 = ((api.L1.UserscriptInfo_N93_3707ec4543) other).url;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).enabled;
                    o3 = ((api.L1.UserscriptInfo_N93_3707ec4543) other).enabled;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).sourcePath;
                    o3 = ((api.L1.UserscriptInfo_N93_3707ec4543) other).sourcePath;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).metaPath;
                    o3 = ((api.L1.UserscriptInfo_N93_3707ec4543) other).metaPath;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).lastUpdateTime;
                    other = ((api.L1.UserscriptInfo_N93_3707ec4543) other).lastUpdateTime;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).name;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.String) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).url;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).enabled;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).sourcePath;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).metaPath;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.String) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).lastUpdateTime;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** serialize(Lc4/b;)V */
    public static void serialize(Object self, Object view) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "view";
        api.kotlin.jvm.internal.Intrinsics.g(view, o0);
        o0 = "name";
        o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).name;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = "url";
        o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).url;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = "enabled";
        o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).enabled;
        ((api.c4.SerializedJsonView) view).o(o0, o1);
        o0 = "sourcePath";
        o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).sourcePath;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = "metaPath";
        o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).metaPath;
        ((api.c4.SerializedJsonView) view).e(o0, o1);
        o0 = "lastUpdateTime";
        o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).lastUpdateTime;
        ((api.c4.SerializedJsonView) view).f(o0, o1);
        return;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        o0 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).name;
        o1 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).url;
        o2 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).enabled;
        o3 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).sourcePath;
        o4 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).metaPath;
        o5 = ((api.L1.UserscriptInfo_N93_3707ec4543) self).lastUpdateTime;
        o6 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o6).$init();
        o7 = "UserscriptInfo_N93_3707ec4543(name=";
        ((api.java.lang.StringBuilder) o6).append(o7);
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ", url=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o1);
        o0 = ", enabled=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o2);
        o0 = ", sourcePath=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o3);
        o0 = ", metaPath=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append(o4);
        o0 = ", lastUpdateTime=";
        ((api.java.lang.StringBuilder) o6).append(o0);
        ((api.java.lang.StringBuilder) o6).append$2(o5);
        o0 = ")";
        ((api.java.lang.StringBuilder) o6).append(o0);
        o0 = ((api.java.lang.StringBuilder) o6).$toString();
        return o0;
    }
}
