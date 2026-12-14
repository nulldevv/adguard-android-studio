package M2;

/** EventInfo.kt */
public final class c implements a3.b {
    public final String e;
    public final String i;
    public final String j;
    public final M2.n k;
    public final M2.b l;
    public final M2.d m;

    public c(String syntheticId, String appType, String version, M2.n userAgent, M2.g item, M2.b item2, M2.d item3) {
        kotlin.jvm.internal.p.f((Object) syntheticId, "syntheticId");
        kotlin.jvm.internal.p.f((Object) appType, "appType");
        kotlin.jvm.internal.p.f((Object) version, "version");
        kotlin.jvm.internal.p.f((Object) userAgent, "userAgent");
        this.e = syntheticId;
        this.i = appType;
        this.j = version;
        this.k = userAgent;
        this.l = item2;
        this.m = item3;
    }

    public final String a() {
        return this.i;
    }

    public final M2.b b() {
        return this.l;
    }

    public final M2.g c() {
        return null;
    }

    public final M2.d d() {
        return this.m;
    }

    public final String e() {
        return this.e;
    }

    public final M2.n f() {
        return this.k;
    }

    public final String g() {
        return this.j;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.e;
        view.b("synthetic_id", text);
        String text2 = this.i;
        view.b("app_type", text2);
        String text3 = this.j;
        view.b("version", text3);
        M2.n item = this.k;
        view.n("user_agent", (a3.b) item);
        M2.b item2 = this.l;
        if (item2 == null) {
            M2.d item3 = this.m;
            if (item3 == null) {
                return;
            }
            view.n("props", (a3.b) item3);
            return;
        }
        view.n("event", (a3.b) item2);
        M2.d item4 = this.m;
        if (item4 == null) {
            return;
        }
        view.n("props", (a3.b) item4);
    }
}
