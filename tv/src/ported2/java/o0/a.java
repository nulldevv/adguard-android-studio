package o0;

/** Adaptation_N101.kt */
public final class a extends q3.a {
    public static final o0.a$a f;
    public final android.content.Context d;
    public final B6.a e;

    static {
        o0.a$a item = new o0.a$a((kotlin.jvm.internal.h) null);
        f = item;
    }

    public a(q3.g adapterFactory, android.content.Context context, B6.a secretsAdapterProvider) {
        super(adapterFactory);
        kotlin.jvm.internal.p.f((Object) adapterFactory, "adapterFactory");
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) secretsAdapterProvider, "secretsAdapterProvider");
        this.d = context;
        this.e = secretsAdapterProvider;
    }

    public q3.b a() {
        q3.g item = this.c();
        android.content.Context context = this.d;
        r3.c$a item2 = new r3.c$a("base", context);
        r3.b item3 = item.a((r3.c) item2);
        B6.a item4 = this.e;
        Object object = item4.invoke();
        r3.b item5 = (r3.b) object;
        o1.p item6 = o1.p.CertKeyPairInPem;
        boolean flag = this.d(item3, item5, item6);
        o1.p item7 = o1.p.SecondaryCertKeyPairInPem;
        boolean flag2 = this.d(item3, item5, item7);
        if (!flag) {
            q3.b$c item8 = new q3.b$c("A certificate key pair could not be stored encrypted and was dropped: the CA will be regenerated");
            return item8;
        }
        if (!flag2) {
            q3.b$c item9 = new q3.b$c("A certificate key pair could not be stored encrypted and was dropped: the CA will be regenerated");
            return item9;
        }
        q3.b$a item10 = q3.b$a.a;
        return item10;
    }

    public final boolean d(r3.b item, r3.b item2, o1.p item3) {
        String text = item.c((h3.c) item3, (String) null);
        if (text != null) {
            item2.r((h3.c) item3, text);
            String text2 = item2.c((h3.c) item3, (String) null);
            boolean flag = kotlin.jvm.internal.p.a((Object) text2, (Object) text);
            item.r((h3.c) item3, (String) null);
            return flag;
        }
        return true;
    }
}
