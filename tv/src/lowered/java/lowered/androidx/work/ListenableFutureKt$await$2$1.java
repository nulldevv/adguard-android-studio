package lowered.androidx.work;

/** ListenableFuture.kt (androidx.work.ListenableFutureKt$await$2$1) */
public final class ListenableFutureKt$await$2$1 {
    /** LX7/l; */
    public Object $cancellableContinuation;
    /** LW4/a; */
    public Object $this_await;

    /** <init>(LX7/l;LW4/a;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.work.ListenableFutureKt$await$2$1) self).$cancellableContinuation = arg1;
        ((api.androidx.work.ListenableFutureKt$await$2$1) self).$this_await = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = ((api.androidx.work.ListenableFutureKt$await$2$1) self).$cancellableContinuation;
                        o1 = api.m6.Result$o.e;
                        o1 = ((api.androidx.work.ListenableFutureKt$await$2$1) self).$this_await;
                        o1 = ((api.java.util.concurrent.Future) o1).get();
                        o1 = api.m6.Result$o.a(o1);
                        ((api.r6.Continuation$d) o0).resumeWith(o1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 7; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.java.lang.Throwable) o0).getCause();
                    if (o1 != null) { block = 4; continue; }
                case 3:
                    o1 = o0;
                case 4:
                    i0 = (o0 instanceof api.java.util.concurrent.CancellationException ? 1 : 0);
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    o0 = ((api.androidx.work.ListenableFutureKt$await$2$1) self).$cancellableContinuation;
                    ((api.X7.CancellableContinuation$l) o0).j(o1);
                    block = 7; continue;
                case 6:
                    o0 = ((api.androidx.work.ListenableFutureKt$await$2$1) self).$cancellableContinuation;
                    o2 = api.m6.Result$o.e;
                    o1 = api.m6.Result$p.a(o1);
                    o1 = api.m6.Result$o.a(o1);
                    ((api.r6.Continuation$d) o0).resumeWith(o1);
                case 7:
                    return;
            }
        }
    }
}
