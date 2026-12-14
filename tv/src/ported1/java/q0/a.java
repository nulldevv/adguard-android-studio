package q0;

/** Adaptation_N87.kt */
public final class a extends q3.a {
    public final android.content.Context d;

    public a(q3.g adapterFactory, android.content.Context context) {
        super(adapterFactory);
        kotlin.jvm.internal.p.f((Object) adapterFactory, "adapterFactory");
        kotlin.jvm.internal.p.f((Object) context, "context");
        this.d = context;
    }

    public q3.b a() {
        android.content.Context context = this.d;
        r3.c$a item = new r3.c$a("base", context);
        q3.g item2 = this.c();
        r3.b item3 = item2.a((r3.c) item);
        h3.d item4 = new h3.d("firewall_notification_rules");
        boolean flag = item3.b((h3.c) item4);
        if (flag) {
            item3.n((h3.c) item4, (Integer) null);
            q3.b$a item5 = q3.b$a.a;
            return item5;
        }
        q3.b$c item6 = new q3.b$c("Firewall notification rules haven\'t been removed");
        return item6;
    }
}
