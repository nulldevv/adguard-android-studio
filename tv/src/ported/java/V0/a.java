package V0;

/** WebmasterIdSupporter.kt */
public final class a {
    public static final V0.a$a f;
    public final String a;
    public final t4.c b;
    public final V0.a$b c;
    public final boolean d;
    public final boolean e;

    static {
        V0.a$a item = new V0.a$a((kotlin.jvm.internal.h) null);
        f = item;
    }

    public a(String text, t4.c buildAuthenticity) {
        kotlin.jvm.internal.p.f((Object) buildAuthenticity, "buildAuthenticity");
        this.a = text;
        this.b = buildAuthenticity;
        V0.a$b$a item = V0.a$b.Companion;
        V0.a$b item2 = item.a(text);
        this.c = item2;
        if (item2 == null) {
            this.d = true;
            if (item2 == null) {
                this.e = true;
                return;
            }
            boolean flag = item2.getCryptoPaymentAllowed();
            this.e = flag;
            return;
        }
        boolean flag2 = item2.getAdGuardVpnPromotionAllowed();
        this.d = flag2;
        if (item2 == null) {
            this.e = true;
            return;
        }
        boolean flag3 = item2.getCryptoPaymentAllowed();
        this.e = flag3;
    }

    public final String a() {
        t4.c item = this.b;
        Boolean item2 = item.a();
        Boolean item3 = Boolean.FALSE;
        boolean flag = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
        if (flag) {
            return "24059";
        }
        String text = this.a;
        return text;
    }

    public final boolean b() {
        return this.e;
    }
}
