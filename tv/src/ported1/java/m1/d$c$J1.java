package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$J1 extends kotlin.jvm.internal.r implements B6.a {
    public final m1.d e;
    public final y2.g i;

    public d$c$J1(m1.d item, y2.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final k2.f a() {
        m1.d item = this.e;
        y2.g item2 = this.i;
        android.content.Context context = item2.a();
        return m1.d.F(item, context);
    }

    public Object invoke() {
        k2.f item = this.a();
        return item;
    }
}
