package lowered.z6;

/** AutoCloseableJVM.kt (z6.a) */
public final class AutoCloseableJVM {

    /** a(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V */
    public static void a(Object arg1, Object arg2) throws Throwable {
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 6; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    ((api.java.lang.AutoCloseable) arg1).close();
                    block = 6; continue;
                case 3:
                    try {
                        ((api.java.lang.AutoCloseable) arg1).close();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    block = 6; continue;
                case 5:
                    arg1 = caughtError;
                    api.m6.Exceptions$a.a(arg2, arg1);
                case 6:
                    return;
            }
        }
    }
}
