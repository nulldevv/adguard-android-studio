package lowered.P8;

/** P8.O0 */
public final class O0 {

    /** a(Lj7/d;)Ljava/lang/Object; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.j7.d) arg1).getContext();
                    api.P8.r0.f(o0);
                    o1 = api.k7.b.c(arg1);
                    i2 = (o1 instanceof api.U8.j ? 1 : 0);
                    if (i2 == 0) { block = 2; continue; }
                case 1:
                    o1 = bridge.Runtime.cast(o1, api.U8.j.class);
                    block = 3; continue;
                case 2:
                    i1 = 0;
                    o1 = null;
                case 3:
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    o0 = api.e7.E.a;
                    block = 12; continue;
                case 5:
                    o2 = ((api.U8.j) o1).k;
                    i2 = ((api.P8.D) o2).isDispatchNeeded(o0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o2 = api.e7.E.a;
                    ((api.U8.j) o1).n(o0, o2);
                    block = 11; continue;
                case 7:
                    o2 = api.P8.N0.$allocate();
                    ((api.P8.N0) o2).$init();
                    o0 = ((api.j7.g) o0).plus(o2);
                    o3 = api.e7.E.a;
                    ((api.U8.j) o1).n(o0, o3);
                    i0 = ((api.P8.N0) o2).e;
                    if (i0 == 0) { block = 11; continue; }
                case 8:
                    i0 = api.U8.k.d(o1);
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    o0 = api.k7.b.d();
                    block = 12; continue;
                case 10:
                    o0 = o3;
                    block = 12; continue;
                case 11:
                    o0 = api.k7.b.d();
                case 12:
                    o1 = api.k7.b.d();
                    if (o0 != o1) { block = 14; continue; }
                case 13:
                    api.l7.h.c(arg1);
                case 14:
                    arg1 = api.k7.b.d();
                    if (o0 != arg1) { block = 16; continue; }
                case 15:
                    return o0;
                case 16:
                    arg1 = api.e7.E.a;
                    return arg1;
            }
        }
    }
}
