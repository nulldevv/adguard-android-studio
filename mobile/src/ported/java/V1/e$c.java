package V1;

/** BasePaywallFragment.kt */
public final class e$c extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final V1.e e;

    public e$c(V1.e item) {
        super(1);
        this.e = item;
    }

    public final void a(I2.T$b it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        boolean flag = it instanceof I2.T$b$b;
        if (!flag) {
            boolean flag2 = it instanceof I2.T$b$a;
            if (!flag2) {
                return;
            }
            V1.e item = this.e;
            I2.T$b$a item2 = (I2.T$b$a) it;
            V1.e.p(item, item2);
            V1.e item3 = this.e;
            I2.T$d item4 = item2.g();
            V1.e$a item5 = V1.e.s(item3, item4);
            V1.e.q(item3, item5);
            V1.e item6 = this.e;
            V1.e$a item7 = V1.e.l(item6);
            item6.D(item7);
            V1.e item8 = this.e;
            V1.e.o(item8);
            return;
        }
        V1.e item9 = this.e;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) item9).getActivity();
        if (fragmentActivity != null) {
            V1.e item10 = this.e;
            z.e item11 = item10.u();
            V1.e item12 = this.e;
            V1.e$c$a item13 = new V1.e$c$a(item12);
            w2.i.b((w2.d) item9, (android.app.Activity) fragmentActivity, item11, (t7.a) item13);
            return;
        }
    }

    public Object invoke(Object object) {
        I2.T$b item = (I2.T$b) object;
        this.a(item);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
