package lowered.S8;

/** S8.l */
public final class l {

    /** a(LS8/f;)V */
    public static void a(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.S8.B ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.S8.B.class);
                    arg1 = ((api.S8.B) arg1).e;
                    throw (Throwable) arg1;
            }
        }
    }
}
