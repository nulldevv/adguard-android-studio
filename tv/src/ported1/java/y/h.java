package y;

/** SessionStartRequestDto.kt */
public final class h implements a3.b {
    public final String e;
    public final String i;
    public final String j;
    public final y.e k;
    public final y.c l;
    public final java.util.Map m;

    public h(String syntheticId, String appType, String version, y.e userAgent, y.c item, java.util.Map tests) {
        kotlin.jvm.internal.p.f((Object) syntheticId, "syntheticId");
        kotlin.jvm.internal.p.f((Object) appType, "appType");
        kotlin.jvm.internal.p.f((Object) version, "version");
        kotlin.jvm.internal.p.f((Object) userAgent, "userAgent");
        kotlin.jvm.internal.p.f((Object) tests, "tests");
        this.e = syntheticId;
        this.i = appType;
        this.j = version;
        this.k = userAgent;
        this.l = item;
        this.m = tests;
    }

    public final java.util.Map a() {
        return this.m;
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
        y.c item2 = this.l;
        if (item2 == null) {
            java.util.Map map = this.m;
            boolean flag = map.isEmpty();
            boolean flag2 = (flag ^ true);
            if (!flag2) {
                return;
            }
            y.h$a item3 = new y.h$a(this);
            view.a("tests", (kotlin.jvm.functions.Function1) item3);
            return;
        }
        view.n("props", (a3.b) item2);
        java.util.Map map2 = this.m;
        boolean flag3 = map2.isEmpty();
        boolean flag4 = (flag3 ^ true);
        if (!flag4) {
            return;
        }
        y.h$a item4 = new y.h$a(this);
        view.a("tests", (kotlin.jvm.functions.Function1) item4);
    }
}
