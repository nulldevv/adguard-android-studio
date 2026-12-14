package y;

/** EventInfo.kt */
public final class b implements a3.b {
    public static final y.b$a o;
    public final String e;
    public final String i;
    public final String j;
    public final y.e k;
    public final y.d l;
    public final y.a m;
    public final y.c n;

    static {
        y.b$a item = new y.b$a((kotlin.jvm.internal.h) null);
        o = item;
    }

    public b(String syntheticId, String appType, String version, y.e userAgent, y.d item, y.a item2, y.c item3) {
        kotlin.jvm.internal.p.f((Object) syntheticId, "syntheticId");
        kotlin.jvm.internal.p.f((Object) appType, "appType");
        kotlin.jvm.internal.p.f((Object) version, "version");
        kotlin.jvm.internal.p.f((Object) userAgent, "userAgent");
        this.e = syntheticId;
        this.i = appType;
        this.j = version;
        this.k = userAgent;
        this.l = item;
        this.m = item2;
        this.n = item3;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.e;
        view.b("synthetic_id", text);
        String text2 = this.i;
        view.b("app_type", text2);
        String text3 = this.j;
        view.b("version", text3);
        y.e item = this.k;
        view.n("user_agent", (a3.b) item);
        y.d item2 = this.l;
        if (item2 == null) {
            y.a item3 = this.m;
            if (item3 == null) {
                y.c item4 = this.n;
                if (item4 == null) {
                    return;
                }
                view.n("props", (a3.b) item4);
                return;
            }
            view.n("event", (a3.b) item3);
            y.c item5 = this.n;
            if (item5 == null) {
                return;
            }
            view.n("props", (a3.b) item5);
            return;
        }
        view.n("pageview", (a3.b) item2);
        y.a item6 = this.m;
        if (item6 == null) {
            y.c item7 = this.n;
            if (item7 == null) {
                return;
            }
            view.n("props", (a3.b) item7);
            return;
        }
        view.n("event", (a3.b) item6);
        y.c item8 = this.n;
        if (item8 == null) {
            return;
        }
        view.n("props", (a3.b) item8);
    }
}
