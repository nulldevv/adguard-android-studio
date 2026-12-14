package lowered.A8;

/** A8.y0 */
public abstract class y0 {

    /** N0()LA8/G; */
    public abstract Object N0();

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.A8.G) self).$init(o0);
        return;
    }

    /** H0()Ljava/util/List; */
    public static Object H0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.y0) self).N0();
        o0 = ((api.A8.G) o0).H0();
        return o0;
    }

    /** I0()LA8/d0; */
    public static Object I0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.y0) self).N0();
        o0 = ((api.A8.G) o0).I0();
        return o0;
    }

    /** J0()LA8/h0; */
    public static Object J0(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.y0) self).N0();
        o0 = ((api.A8.G) o0).J0();
        return o0;
    }

    /** K0()Z */
    public static int K0(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.A8.y0) self).N0();
        i0 = ((api.A8.G) o0).K0();
        return i0;
    }

    /** M0()LA8/w0; */
    public static Object M0(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A8.y0) self).N0();
                case 1:
                    i1 = (o0 instanceof api.A8.y0 ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = bridge.Runtime.cast(o0, api.A8.y0.class);
                    o0 = ((api.A8.y0) o0).N0();
                    block = 1; continue;
                case 3:
                    o1 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType";
                    api.kotlin.jvm.internal.p.e(o0, o1);
                    o0 = bridge.Runtime.cast(o0, api.A8.w0.class);
                    return o0;
            }
        }
    }

    /** O0()Z */
    public static int O0(Object self) throws Throwable {
        int i0 = 0;
        i0 = 1;
        return i0;
    }

    /** p()Lt8/h; */
    public static Object p(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A8.y0) self).N0();
        o0 = ((api.A8.G) o0).p();
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.A8.y0) self).O0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.A8.y0) self).N0();
                    o0 = ((api.java.lang.Object) o0).$toString();
                    block = 3; continue;
                case 2:
                    o0 = "<Not computed yet>";
                case 3:
                    return o0;
            }
        }
    }
}
