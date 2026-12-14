package lowered.P8;

/** P8.f0 */
public final class f0 {

    /** a(Ljava/util/concurrent/Executor;)LP8/D; */
    public static Object a(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.P8.S ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.P8.S.class);
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.P8.S) o0).e;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.P8.e0.$allocate();
                    ((api.P8.e0) o0).$init(arg1);
                case 6:
                    return o0;
            }
        }
    }
}
