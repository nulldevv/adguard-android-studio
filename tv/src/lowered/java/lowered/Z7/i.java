package lowered.Z7;

/** Z7.i */
public final class i {

    /** a(Ljava/util/concurrent/atomic/AtomicReferenceArray;ILjava/lang/Object;Ljava/lang/Object;)Z */
    public static int a(Object arg1, int arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) arg1).compareAndSet(arg2, arg3, arg4);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    return iA0;
                case 2:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReferenceArray) arg1).get(arg2);
                    if (o0 == arg3) { block = 0; continue; }
                case 3:
                    iA0 = 0;
                    arg1 = null;
                    return iA0;
            }
        }
    }
}
