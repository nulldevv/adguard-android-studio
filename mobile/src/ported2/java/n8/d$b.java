package n8;

/** CapturedTypeConstructor.kt */
public final class d$b extends A8.q {
    public final boolean d;

    public d$b(A8.o0 item, boolean flag) {
        super(item);
        this.d = flag;
    }

    public boolean b() {
        return this.d;
    }

    public A8.l0 e(A8.G key) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        A8.l0 item = super.e(key);
        if (item == null) {
            return null;
        }
        A8.h0 item2 = key.J0();
        J7.h item3 = item2.r();
        boolean flag = item3 instanceof J7.g0;
        if (!flag) {
            return n8.d.a(item, (J7.g0) null);
        }
        J7.g0 item4 = (J7.g0) item3;
        return n8.d.a(item, item4);
    }
}
