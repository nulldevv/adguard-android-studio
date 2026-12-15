package lowered.I2;

/** ConnectivityState.kt (I2.m) */
public final class ConnectivityState$m {
    public String networkName;

    /** <init>(LI2/j;Ljava/lang/String;)V */
    public static void initialize(Object self, Object internetState, Object networkName) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0;
        o0 = "internetState";
        api.kotlin.jvm.internal.Intrinsics.f(internetState, o0);
        o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.WiFi;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        ((api.I2.ConnectivityState$f) self).$init(internetState, o0, i1, o2);
        ((api.I2.ConnectivityState$m) self).networkName = networkName;
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null;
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
                    i1 = (other instanceof api.I2.ConnectivityState$m ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.I2.ConnectivityState$f) self).$parent$$equals(other);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.I2.ConnectivityState$m) self).networkName;
                    other = bridge.Runtime.cast(other, api.I2.ConnectivityState$m.class);
                    other = ((api.I2.ConnectivityState$m) other).networkName;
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
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.I2.ConnectivityState$f) self).$parent$$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.I2.ConnectivityState$m) self).networkName;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    i1 = ((api.java.lang.String) o1).$hashCode();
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

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        o0 = ((api.I2.ConnectivityState$f) self).a();
        o1 = ((api.I2.ConnectivityState$f) self).b();
        o2 = ((api.I2.ConnectivityState$m) self).networkName;
        o3 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o3).$init();
        o4 = "[internet state: ";
        ((api.java.lang.StringBuilder) o3).append(o4);
        ((api.java.lang.StringBuilder) o3).append$2(o0);
        o0 = ", network type: ";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append$2(o1);
        o0 = ", networkName: ";
        ((api.java.lang.StringBuilder) o3).append(o0);
        ((api.java.lang.StringBuilder) o3).append(o2);
        o0 = "]";
        ((api.java.lang.StringBuilder) o3).append(o0);
        o0 = ((api.java.lang.StringBuilder) o3).$toString();
        return o0;
    }
}
