package v7;

/** CapturedTypeConstructor.kt */
public final class d$b extends I7.q {
    public final boolean d;

    public d$b(I7.o0 item, boolean flag) {
        super(item);
        this.d = flag;
    }

    public boolean b() {
        return this.d;
    }

    public I7.l0 e(I7.G key) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        I7.l0 item = super.e(key);
        if (item == null) {
            return null;
        }
        I7.h0 item2 = key.J0();
        R6.h item3 = item2.q();
        boolean flag = item3 instanceof R6.g0;
        if (!flag) {
            return v7.d.a(item, (R6.g0) null);
        }
        R6.g0 item4 = (R6.g0) item3;
        return v7.d.a(item, item4);
    }
}
