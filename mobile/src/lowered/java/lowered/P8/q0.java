package lowered.P8;

/** P8.q0 */
public final class q0 {
    public boolean j;

    /** <init>(LP8/n0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = 1;
        ((api.P8.u0) self).$init(i0);
        ((api.P8.u0) self).V(arg1);
        iA1 = ((api.P8.q0) self).F0();
        ((api.P8.q0) self).j = iA1;
        return;
    }

    /** F0()Z */
    public static int F0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.P8.u0) self).Q();
                    i1 = (o0 instanceof api.P8.s ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.P8.s.class);
                    block = 3; continue;
                case 2:
                    o0 = o2;
                case 3:
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 13; continue; }
                case 4:
                    o0 = ((api.P8.t0) o0).u();
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    block = 13; continue;
                case 6:
                    i3 = ((api.P8.u0) o0).M();
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    i0 = 1;
                    return i0;
                case 8:
                    o0 = ((api.P8.u0) o0).Q();
                    i3 = (o0 instanceof api.P8.s ? 1 : 0);
                    if (i3 == 0) { block = 10; continue; }
                case 9:
                    o0 = bridge.Runtime.cast(o0, api.P8.s.class);
                    block = 11; continue;
                case 10:
                    o0 = o2;
                case 11:
                    if (o0 == null) { block = 13; continue; }
                case 12:
                    o0 = ((api.P8.t0) o0).u();
                    if (o0 != null) { block = 6; continue; }
                case 13:
                    return i1;
            }
        }
    }

    /** M()Z */
    public static int M(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.P8.q0) self).j;
        return i0;
    }

    /** O()Z */
    public static int O(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }
}
