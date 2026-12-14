package v1;

/** BaseRespawnConfigurator.kt */
public final class d$c$O1 extends kotlin.jvm.internal.r implements t7.a {
    public final v3.g e;

    public d$c$O1(v3.g item) {
        super(0);
        this.e = item;
    }

    public final x5.c a() {
        v3.g item = this.e;
        android.content.Context context = item.a();
        x5.k item2 = new x5.k(context, "/serial.txt");
        return item2;
    }

    public Object invoke() {
        x5.c item = this.a();
        return item;
    }
}
