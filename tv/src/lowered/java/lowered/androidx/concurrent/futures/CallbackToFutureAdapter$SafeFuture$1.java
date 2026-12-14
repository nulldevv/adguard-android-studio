package lowered.androidx.concurrent.futures;

/** androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture$1 */
public final class CallbackToFutureAdapter$SafeFuture$1 {
    /** Landroidx/concurrent/futures/CallbackToFutureAdapter$SafeFuture; */
    public Object this$0;

    /** <init>(Landroidx/concurrent/futures/CallbackToFutureAdapter$SafeFuture;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture$1) self).this$0 = arg1;
        ((api.androidx.concurrent.futures.AbstractResolvableFuture) self).$init();
        return;
    }

    /** pendingToString()Ljava/lang/String; */
    public static Object pendingToString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture$1) self).this$0;
                    o0 = ((api.androidx.concurrent.futures.CallbackToFutureAdapter$SafeFuture) o0).completerWeakReference;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "Completer object has been garbage collected, future will fail soon";
                    return o0;
                case 2:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o2 = "tag=[";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o0 = ((api.androidx.concurrent.futures.CallbackToFutureAdapter$Completer) o0).tag;
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    o0 = "]";
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
