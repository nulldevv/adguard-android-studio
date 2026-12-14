package t0;

/** Adaptation_N101.kt */
public final class a extends n4.a {
    public static final t0.a$a f;
    public final android.content.Context d;
    public final t7.a e;

    static {
        t0.a$a item = new t0.a$a((kotlin.jvm.internal.h) null);
        f = item;
    }

    public a(n4.g adapterFactory, android.content.Context context, t7.a secretsAdapterProvider) {
        super(adapterFactory);
        kotlin.jvm.internal.p.g((Object) adapterFactory, "adapterFactory");
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) secretsAdapterProvider, "secretsAdapterProvider");
        this.d = context;
        this.e = secretsAdapterProvider;
    }

    public n4.b a() {
        n4.g item = this.c();
        android.content.Context context = this.d;
        o4.c$a item2 = new o4.c$a("base", context);
        o4.b item3 = item.e((o4.c) item2);
        t7.a item4 = this.e;
        Object object = item4.invoke();
        o4.b item5 = (o4.b) object;
        z1.p item6 = z1.p.CertKeyPairInPem;
        boolean flag = this.d(item3, item5, item6);
        z1.p item7 = z1.p.SecondaryCertKeyPairInPem;
        boolean flag2 = this.d(item3, item5, item7);
        if (!flag) {
            n4.b$c item8 = new n4.b$c("A certificate key pair could not be stored encrypted and was dropped: the CA will be regenerated");
            return item8;
        }
        if (!flag2) {
            n4.b$c item9 = new n4.b$c("A certificate key pair could not be stored encrypted and was dropped: the CA will be regenerated");
            return item9;
        }
        n4.b$a item10 = n4.b$a.a;
        return item10;
    }

    public final boolean d(o4.b item, o4.b item2, z1.p item3) {
        String text = item.n((e4.c) item3, (String) null);
        if (text != null) {
            item2.j((e4.c) item3, text);
            String text2 = item2.n((e4.c) item3, (String) null);
            boolean flag = kotlin.jvm.internal.p.b((Object) text2, (Object) text);
            item.j((e4.c) item3, (String) null);
            return flag;
        }
        return true;
    }
}
