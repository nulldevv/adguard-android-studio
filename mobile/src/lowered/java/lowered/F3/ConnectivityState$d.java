package lowered.F3;

/** ConnectivityState.kt (F3.d) */
public final class ConnectivityState$d {

    /** <init>(LF3/j;Z)V */
    public static void initialize(Object self, Object internetState, int roaming) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = "internetState";
        api.kotlin.jvm.internal.Intrinsics.g(internetState, o0);
        o0 = api.com.adguard.mobile.multikit.common.management.connectivity.NetworkType.Cellular;
        i1 = 0;
        o1 = null;
        ((api.F3.ConnectivityState$f) self).$init(internetState, o0, roaming, o1);
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o2 = null;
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
                    i1 = (other instanceof api.F3.ConnectivityState$d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    iA1 = ((api.F3.ConnectivityState$f) self).$parent$$equals(other);
                    if (iA1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.F3.ConnectivityState$f) self).a();
        o1 = ((api.F3.ConnectivityState$f) self).b();
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "[internet state: ";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", network type: ";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = "]";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
