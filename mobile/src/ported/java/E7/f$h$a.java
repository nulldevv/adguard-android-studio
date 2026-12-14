package E7;

/** CallerImpl.kt */
public final class f$h$a extends E7.f$h implements E7.d {
    public final Object g;

    public f$h$a(java.lang.reflect.Method method, Object object) {
        super(method, false, (java.lang.reflect.Type[]) null, 4, (kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) method, "method");
        this.g = object;
    }

    public Object call(Object[] args) {
        kotlin.jvm.internal.p.g((Object) args, "args");
        this.b(args);
        Object object = this.g;
        return this.e(object, args);
    }
}
