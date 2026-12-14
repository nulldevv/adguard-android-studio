package lowered.y2;

/** y2.f */
public final class f {

    /** <init>(Ljava/lang/String;Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = "scopeName";
        api.kotlin.jvm.internal.p.f(arg1, o0);
        o0 = "className";
        api.kotlin.jvm.internal.p.f(arg2, o0);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Dependency for the class \'";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = "\' (hash=";
        ((api.java.lang.StringBuilder) o0).append(arg2);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg2 = ") hasn\'t been found, scope: ";
        ((api.java.lang.StringBuilder) o0).append(arg2);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        ((api.java.lang.Exception) self).$init(arg1);
        return;
    }
}
