package lowered.androidx.work.impl.constraints;

/** NetworkState.kt (androidx.work.impl.constraints.NetworkState) */
public final class NetworkState {
    public boolean isConnected;
    public boolean isMetered;
    public boolean isNotRoaming;
    public boolean isValidated;

    /** <init>(ZZZZ)V */
    public static void initialize(Object self, int isConnected, int isValidated, int isMetered, int isNotRoaming) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.constraints.NetworkState) self).isConnected = isConnected;
        ((api.androidx.work.impl.constraints.NetworkState) self).isValidated = isValidated;
        ((api.androidx.work.impl.constraints.NetworkState) self).isMetered = isMetered;
        ((api.androidx.work.impl.constraints.NetworkState) self).isNotRoaming = isNotRoaming;
        return;
    }

    /** copy$default(Landroidx/work/impl/constraints/NetworkState;ZZZZILjava/lang/Object;)Landroidx/work/impl/constraints/NetworkState; */
    public static Object copy$default(Object arg1, int arg2, int arg3, int arg4, int arg5, int arg6, Object arg7) throws Throwable {
        int iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg6 & 1;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.work.impl.constraints.NetworkState) arg1).isConnected;
                case 2:
                    iA6 = arg6 & 2;
                    if (iA6 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.androidx.work.impl.constraints.NetworkState) arg1).isValidated;
                case 4:
                    iA6 = arg6 & 4;
                    if (iA6 == 0) { block = 6; continue; }
                case 5:
                    arg4 = ((api.androidx.work.impl.constraints.NetworkState) arg1).isMetered;
                case 6:
                    arg6 = arg6 & 8;
                    if (arg6 == 0) { block = 8; continue; }
                case 7:
                    arg5 = ((api.androidx.work.impl.constraints.NetworkState) arg1).isNotRoaming;
                case 8:
                    arg1 = ((api.androidx.work.impl.constraints.NetworkState) arg1).copy(arg2, arg3, arg4, arg5);
                    return arg1;
            }
        }
    }

    /** component1()Z */
    public static int component1(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.constraints.NetworkState) self).isConnected;
        return i0;
    }

    /** component2()Z */
    public static int component2(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.constraints.NetworkState) self).isValidated;
        return i0;
    }

    /** component3()Z */
    public static int component3(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.constraints.NetworkState) self).isMetered;
        return i0;
    }

    /** component4()Z */
    public static int component4(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.constraints.NetworkState) self).isNotRoaming;
        return i0;
    }

    /** copy(ZZZZ)Landroidx/work/impl/constraints/NetworkState; */
    public static Object copy(Object self, int isConnected, int isValidated, int isMetered, int isNotRoaming) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.work.impl.constraints.NetworkState.$allocate();
        ((api.androidx.work.impl.constraints.NetworkState) o0).$init(isConnected, isValidated, isMetered, isNotRoaming);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.androidx.work.impl.constraints.NetworkState ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.androidx.work.impl.constraints.NetworkState.class);
                    i1 = ((api.androidx.work.impl.constraints.NetworkState) self).isConnected;
                    i3 = ((api.androidx.work.impl.constraints.NetworkState) other).isConnected;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.androidx.work.impl.constraints.NetworkState) self).isValidated;
                    i3 = ((api.androidx.work.impl.constraints.NetworkState) other).isValidated;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.androidx.work.impl.constraints.NetworkState) self).isMetered;
                    i3 = ((api.androidx.work.impl.constraints.NetworkState) other).isMetered;
                    if (i1 == i3) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i1 = ((api.androidx.work.impl.constraints.NetworkState) self).isNotRoaming;
                    iA1 = ((api.androidx.work.impl.constraints.NetworkState) other).isNotRoaming;
                    if (i1 == iA1) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.work.impl.constraints.NetworkState) self).isConnected;
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = i1;
                case 2:
                    i0 = i0 * 31;
                    i2 = ((api.androidx.work.impl.constraints.NetworkState) self).isValidated;
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    i2 = i1;
                case 4:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = ((api.androidx.work.impl.constraints.NetworkState) self).isMetered;
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    i2 = i1;
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    i2 = ((api.androidx.work.impl.constraints.NetworkState) self).isNotRoaming;
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i1 = i2;
                case 9:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** isConnected()Z */
    public static int isConnected(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.constraints.NetworkState) self).isConnected;
        return i0;
    }

    /** isMetered()Z */
    public static int isMetered(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.constraints.NetworkState) self).isMetered;
        return i0;
    }

    /** isNotRoaming()Z */
    public static int isNotRoaming(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.constraints.NetworkState) self).isNotRoaming;
        return i0;
    }

    /** isValidated()Z */
    public static int isValidated(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.work.impl.constraints.NetworkState) self).isValidated;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "NetworkState(isConnected=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.impl.constraints.NetworkState) self).isConnected;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", isValidated=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.impl.constraints.NetworkState) self).isValidated;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", isMetered=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.impl.constraints.NetworkState) self).isMetered;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        o1 = ", isNotRoaming=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.work.impl.constraints.NetworkState) self).isNotRoaming;
        ((api.java.lang.StringBuilder) o0).append$2(i1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
