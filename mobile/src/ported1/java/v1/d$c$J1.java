package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$J1 extends kotlin.jvm.internal.r implements t7.a {
    public final v1.d e;
    public final v3.g i;

    public d$c$J1(v1.d item, v3.g item2) {
        super(0);
        this.e = item;
        this.i = item2;
    }

    public final f3.f a() {
        v1.d item = this.e;
        v3.g item2 = this.i;
        android.content.Context context = item2.a();
        return v1.d.F(item, context);
    }

    public Object invoke() {
        f3.f item = this.a();
        return item;
    }
}
