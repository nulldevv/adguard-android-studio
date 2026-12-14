package m1;

/** BaseRespawnConfigurator.kt */
public final class d$c$O1 extends kotlin.jvm.internal.r implements B6.a {
    public final y2.g e;

    public d$c$O1(y2.g item) {
        super(0);
        this.e = item;
    }

    public final t4.c a() {
        y2.g item = this.e;
        android.content.Context context = item.a();
        t4.k item2 = new t4.k(context, "/serial.txt");
        return item2;
    }

    public Object invoke() {
        t4.c item = this.a();
        return item;
    }
}
