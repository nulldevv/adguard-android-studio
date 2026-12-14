package I7;

/** JvmBuiltIns.kt */
public final class f$d$a extends kotlin.jvm.internal.r implements t7.a {
    public final I7.f e;

    public f$d$a(I7.f item) {
        super(0);
        this.e = item;
    }

    public final I7.f$b a() {
        I7.f item = this.e;
        t7.a item2 = I7.f.F0(item);
        if (item2 == null) {
            AssertionError assertionError = new AssertionError((Object) "JvmBuiltins instance has not been initialized properly");
            throw assertionError;
        }
        Object object = item2.invoke();
        I7.f item3 = this.e;
        I7.f$b item4 = (I7.f$b) object;
        I7.f.G0(item3, (t7.a) null);
        return item4;
    }

    public Object invoke() {
        I7.f$b item = this.a();
        return item;
    }
}
