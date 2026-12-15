package lowered.Z5;

/** UndeliverableException.java (Z5.f) */
public final class UndeliverableException {

    /** <init>(Ljava/lang/Throwable;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "The exception could not be delivered to the consumer because it has already canceled/disposed the flow or the exception has nowhere to go to begin with. Further reading: https://github.com/ReactiveX/RxJava/wiki/What\'s-different-in-2.0#error-handling | ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append$2(arg1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.IllegalStateException) self).$init(o0, arg1);
        return;
    }
}
