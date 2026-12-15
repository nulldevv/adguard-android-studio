package lowered.g6;

/** TinkFipsUtil.java (g6.b$b$b) */
public final class TinkFipsUtil$b$b {

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.g6.TinkFipsUtil$b) self).$init(arg1, arg2, o0);
        return;
    }

    /** isCompatible()Z */
    public static int isCompatible(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.g6.TinkFipsUtil.c();
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    i0 = api.g6.TinkFipsUtil.b();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                    block = 5; continue;
                case 4:
                    i0 = 1;
                case 5:
                    return i0;
            }
        }
    }
}
