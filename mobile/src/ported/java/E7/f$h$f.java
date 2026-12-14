package E7;

/** CallerImpl.kt */
public final class f$h$f extends E7.f$h {
    public f$h$f(java.lang.reflect.Method method) {
        super(method, true, (java.lang.reflect.Type[]) null, 4, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) method, "method");
    }

    public Object call(Object[] args) {
        kotlin.jvm.internal.p.g((Object) args, "args");
        this.b(args);
        Object object = f7.i.J(args);
        this.c(object);
        int length = args.length;
        if (length > 1) {
            int length2 = args.length;
            Object[] array = f7.i.l(args, 1, length2);
            return this.e((Object) null, array);
        }
        Object[] array2 = new Object[0];
        return this.e((Object) null, array2);
    }
}
