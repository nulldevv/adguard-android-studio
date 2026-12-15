package lowered.Z5;

/** OnErrorNotImplementedException.java (Z5.d) */
public final class OnErrorNotImplementedException {

    /** <init>(Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = api.java.lang.NullPointerException.$allocate();
                    ((api.java.lang.NullPointerException) arg2).$init();
                case 3:
                    ((api.java.lang.RuntimeException) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.Z5.OnErrorNotImplementedException) self).$init(o0, arg1);
        return;
    }
}
