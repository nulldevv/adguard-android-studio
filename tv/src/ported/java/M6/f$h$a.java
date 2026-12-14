package M6;

/** CallerImpl.kt */
public final class f$h$a extends M6.f$h implements M6.d {
    public final Object g;

    public f$h$a(java.lang.reflect.Method method, Object object) {
        super(method, false, (java.lang.reflect.Type[]) null, 4, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) method, "method");
        this.g = object;
    }

    public Object call(Object[] args) {
        kotlin.jvm.internal.p.f((Object) args, "args");
        this.b(args);
        Object object = this.g;
        return this.e(object, args);
    }
}
