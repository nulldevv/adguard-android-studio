package b1;

/** WebmasterIdSupporter.kt */
public final class a {
    public static final b1.a$a f;
    public final String a;
    public final x5.c b;
    public final b1.a$b c;
    public final boolean d;
    public final boolean e;

    static {
        b1.a$a item = new b1.a$a((kotlin.jvm.internal.h) null);
        f = item;
    }

    public a(String text, x5.c buildAuthenticity) {
        kotlin.jvm.internal.p.g((Object) buildAuthenticity, "buildAuthenticity");
        this.a = text;
        this.b = buildAuthenticity;
        b1.a$b$a item = b1.a$b.Companion;
        b1.a$b item2 = item.a(text);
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
        x5.c item = this.b;
        Boolean item2 = item.a();
        Boolean item3 = Boolean.FALSE;
        boolean flag = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
        if (flag) {
            return "24059";
        }
        String text = this.a;
        return text;
    }

    public final boolean b() {
        return this.d;
    }

    public final boolean c() {
        return this.e;
    }
}
