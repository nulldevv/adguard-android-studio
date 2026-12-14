package A;

/** SessionStartRequestDto.kt */
public final class h implements X3.b {
    public final String e;
    public final String i;
    public final String j;
    public final A.e k;
    public final A.c l;
    public final java.util.Map m;

    public h(String syntheticId, String appType, String version, A.e userAgent, A.c item, java.util.Map tests) {
        kotlin.jvm.internal.p.g((Object) syntheticId, "syntheticId");
        kotlin.jvm.internal.p.g((Object) appType, "appType");
        kotlin.jvm.internal.p.g((Object) version, "version");
        kotlin.jvm.internal.p.g((Object) userAgent, "userAgent");
        kotlin.jvm.internal.p.g((Object) tests, "tests");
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
        A.c item2 = this.l;
        if (item2 == null) {
            java.util.Map map = this.m;
            boolean flag = map.isEmpty();
            boolean flag2 = (flag ^ true);
            if (!flag2) {
                return;
            }
            A.h$a item3 = new A.h$a(this);
            view.b("tests", (kotlin.jvm.functions.Function1) item3);
            return;
        }
        view.c("props", (X3.b) item2);
        java.util.Map map2 = this.m;
        boolean flag3 = map2.isEmpty();
        boolean flag4 = (flag3 ^ true);
        if (!flag4) {
            return;
        }
        A.h$a item4 = new A.h$a(this);
        view.b("tests", (kotlin.jvm.functions.Function1) item4);
    }
}
