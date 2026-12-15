package lowered.Y5;

/** ReferenceDisposable.java (Y5.d) */
public abstract class ReferenceDisposable {

    /** b(Ljava/lang/Object;)V */
    public abstract void b(Object arg1);

    /** <init>(Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "value is null";
        api.java.util.Objects.requireNonNull(arg1, o0);
        ((api.java.util.concurrent.atomic.AtomicReference) self).$init(arg1);
        return;
    }

    /** a()Z */
    public static int a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) self).get();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** dispose()V */
    public static void dispose(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) self).get();
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    o0 = ((api.java.util.concurrent.atomic.AtomicReference) self).getAndSet(o0);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.Y5.ReferenceDisposable) self).b(o0);
                case 3:
                    return;
            }
        }
    }
}
