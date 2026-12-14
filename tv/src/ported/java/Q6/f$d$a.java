package Q6;

/** JvmBuiltIns.kt */
public final class f$d$a extends kotlin.jvm.internal.r implements B6.a {
    public final Q6.f e;

    public f$d$a(Q6.f item) {
        super(0);
        this.e = item;
    }

    public final Q6.f$b a() {
        Q6.f item = this.e;
        B6.a item2 = Q6.f.F0(item);
        if (item2 == null) {
            AssertionError assertionError = new AssertionError((Object) "JvmBuiltins instance has not been initialized properly");
            throw assertionError;
        }
        Object object = item2.invoke();
        Q6.f item3 = this.e;
        Q6.f$b item4 = (Q6.f$b) object;
        Q6.f.G0(item3, (B6.a) null);
        return item4;
    }

    public Object invoke() {
        Q6.f$b item = this.a();
        return item;
    }
}
