package v0;

/** Adaptation_N87.kt */
public final class a extends n4.a {
    public final android.content.Context d;

    public a(n4.g adapterFactory, android.content.Context context) {
        super(adapterFactory);
        kotlin.jvm.internal.p.g((Object) adapterFactory, "adapterFactory");
        kotlin.jvm.internal.p.g((Object) context, "context");
        this.d = context;
    }

    public n4.b a() {
        android.content.Context context = this.d;
        o4.c$a item = new o4.c$a("base", context);
        n4.g item2 = this.c();
        o4.b item3 = item2.e((o4.c) item);
        e4.d item4 = new e4.d("firewall_notification_rules");
        boolean flag = item3.l((e4.c) item4);
        if (flag) {
            item3.t((e4.c) item4, (Integer) null);
            n4.b$a item5 = n4.b$a.a;
            return item5;
        }
        n4.b$c item6 = new n4.b$c("Firewall notification rules haven\'t been removed");
        return item6;
    }
}
