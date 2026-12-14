package E7;

/** CallerImpl.kt */
public final class f$h$e extends E7.f$h {
    public f$h$e(java.lang.reflect.Method method) {
        super(method, false, (java.lang.reflect.Type[]) null, 6, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) method, "method");
    }

    public Object call(Object[] args) {
        kotlin.jvm.internal.p.g((Object) args, "args");
        this.b(args);
        Object object = args[0];
        int length = args.length;
        if (length > 1) {
            int length2 = args.length;
            Object[] array = f7.i.l(args, 1, length2);
            return this.e(object, array);
        }
        Object[] array2 = new Object[0];
        return this.e(object, array2);
    }
}
