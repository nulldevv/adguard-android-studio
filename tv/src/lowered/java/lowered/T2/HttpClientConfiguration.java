package lowered.T2;

/** HttpClientConfiguration.kt (T2.b) */
public final class HttpClientConfiguration {
    public String appName;
    public String appVersion;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.T2.HttpClientConfiguration) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;)V */
    public static void initialize$2(Object self, Object appName, Object appVersion) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.T2.HttpClientConfiguration) self).appName = appName;
        ((api.T2.HttpClientConfiguration) self).appVersion = appVersion;
        return;
    }

    /** <init>(Ljava/lang/String;Ljava/lang/String;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = o0;
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = o0;
                case 4:
                    ((api.T2.HttpClientConfiguration) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()Ljava/lang/String; */
    public static Object getAppName(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.HttpClientConfiguration) self).appName;
        return o0;
    }

    /** b()Ljava/lang/String; */
    public static Object getAppVersion(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.T2.HttpClientConfiguration) self).appVersion;
        return o0;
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
                    i1 = (other instanceof api.T2.HttpClientConfiguration ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.T2.HttpClientConfiguration.class);
                    o1 = ((api.T2.HttpClientConfiguration) self).appName;
                    o3 = ((api.T2.HttpClientConfiguration) other).appName;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.T2.HttpClientConfiguration) self).appVersion;
                    other = ((api.T2.HttpClientConfiguration) other).appVersion;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.T2.HttpClientConfiguration) self).appName;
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
                    o2 = ((api.T2.HttpClientConfiguration) self).appVersion;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.String) o2).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.T2.HttpClientConfiguration) self).appName;
        o1 = ((api.T2.HttpClientConfiguration) self).appVersion;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "HttpClientConfiguration(appName=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ", appVersion=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
