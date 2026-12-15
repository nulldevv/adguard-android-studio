package lowered.F3;

/** ConnectivityState.kt (F3.c) */
public final class ConnectivityState$c {
    public String networkName;

    /** <init>(LF3/j;Ljava/lang/String;Z)V */
    public static void initialize(Object self, Object internetState, Object networkName, int roaming) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "internetState";
        api.kotlin.jvm.internal.Intrinsics.g(internetState, o0);
        o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Any;
        i1 = 0;
        o1 = null;
        ((api.F3.ConnectivityState$f) self).$init(internetState, o0, roaming, o1);
        ((api.F3.ConnectivityState$c) self).networkName = networkName;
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
                    i1 = (other instanceof api.F3.ConnectivityState$c ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = ((api.F3.ConnectivityState$f) self).$parent$$equals(other);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.F3.ConnectivityState$c) self).networkName;
                    other = bridge.Runtime.cast(other, api.F3.ConnectivityState$c.class);
                    other = ((api.F3.ConnectivityState$c) other).networkName;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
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
                    i0 = ((api.F3.ConnectivityState$f) self).$parent$$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.F3.ConnectivityState$c) self).networkName;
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
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null;
        int i3 = 0;
        o0 = ((api.F3.ConnectivityState$f) self).a();
        o1 = ((api.F3.ConnectivityState$f) self).b();
        o2 = ((api.F3.ConnectivityState$c) self).networkName;
        i3 = ((api.F3.ConnectivityState$f) self).c();
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "[internet state: ";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append$2(o0);
        o0 = ", network type: ";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o1);
        o0 = ", network name: ";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(o2);
        o0 = ", roaming: ";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(i3);
        o0 = "]";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
