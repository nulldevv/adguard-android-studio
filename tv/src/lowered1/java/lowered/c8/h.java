package lowered.c8;

/** c8.h */
public final class h {

    /** a(Lr6/g;Ljava/lang/Throwable;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.c8.g.a();
                    o0 = ((api.java.util.Collection) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.X7.E.class);
                case 3:
                    try {
                        ((api.X7.E) o1).J(arg1, arg2);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 1; continue;
                case 5:
                    o1 = caughtError;
                    o1 = api.X7.F.b(arg2, o1);
                    api.c8.g.b(o1);
                    block = 1; continue;
                case 6:
                    try {
                        o0 = api.c8.i.$allocate();
                        ((api.c8.i) o0).$init(arg1);
                        api.m6.a.a(arg2, o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    api.c8.g.b(arg2);
                    return;
            }
        }
    }
}
