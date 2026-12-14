package A;

/** EventInfo.kt */
public final class b implements X3.b {
    public static final A.b$a o;
    public final String e;
    public final String i;
    public final String j;
    public final A.e k;
    public final A.d l;
    public final A.a m;
    public final A.c n;

    static {
        A.b$a item = new A.b$a((kotlin.jvm.internal.h) null);
        o = item;
    }

    public b(String syntheticId, String appType, String version, A.e userAgent, A.d item, A.a item2, A.c item3) {
        kotlin.jvm.internal.p.g((Object) syntheticId, "syntheticId");
        kotlin.jvm.internal.p.g((Object) appType, "appType");
        kotlin.jvm.internal.p.g((Object) version, "version");
        kotlin.jvm.internal.p.g((Object) userAgent, "userAgent");
        this.e = syntheticId;
        this.i = appType;
        this.j = version;
        this.k = userAgent;
        this.l = item;
        this.m = item2;
        this.n = item3;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("synthetic_id", text);
        String text2 = this.i;
        view.e("app_type", text2);
        String text3 = this.j;
        view.e("version", text3);
        A.e item = this.k;
        view.c("user_agent", (X3.b) item);
        A.d item2 = this.l;
        if (item2 == null) {
            A.a item3 = this.m;
            if (item3 == null) {
                A.c item4 = this.n;
                if (item4 == null) {
                    return;
                }
                view.c("props", (X3.b) item4);
                return;
            }
            view.c("event", (X3.b) item3);
            A.c item5 = this.n;
            if (item5 == null) {
                return;
            }
            view.c("props", (X3.b) item5);
            return;
        }
        view.c("pageview", (X3.b) item2);
        A.a item6 = this.m;
        if (item6 == null) {
            A.c item7 = this.n;
            if (item7 == null) {
                return;
            }
            view.c("props", (X3.b) item7);
            return;
        }
        view.c("event", (X3.b) item6);
        A.c item8 = this.n;
        if (item8 == null) {
            return;
        }
        view.c("props", (X3.b) item8);
    }
}
