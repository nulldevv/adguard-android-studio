package J3;

/** EventInfo.kt */
public final class c implements X3.b {
    public final String e;
    public final String i;
    public final String j;
    public final J3.o k;
    public final J3.h l;
    public final J3.b m;
    public final J3.d n;

    public c(String syntheticId, String appType, String version, J3.o userAgent, J3.h item, J3.b item2, J3.d item3) {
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

    public final String a() {
        return this.i;
    }

    public final J3.b b() {
        return this.m;
    }

    public final J3.h c() {
        return this.l;
    }

    public final J3.d d() {
        return this.n;
    }

    public final String e() {
        return this.e;
    }

    public final J3.o f() {
        return this.k;
    }

    public final String g() {
        return this.j;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("synthetic_id", text);
        String text2 = this.i;
        view.e("app_type", text2);
        String text3 = this.j;
        view.e("version", text3);
        J3.o item = this.k;
        view.c("user_agent", (X3.b) item);
        J3.h item2 = this.l;
        if (item2 == null) {
            J3.b item3 = this.m;
            if (item3 == null) {
                J3.d item4 = this.n;
                if (item4 == null) {
                    return;
                }
                view.c("props", (X3.b) item4);
                return;
            }
            view.c("event", (X3.b) item3);
            J3.d item5 = this.n;
            if (item5 == null) {
                return;
            }
            view.c("props", (X3.b) item5);
            return;
        }
        view.c("pageview", (X3.b) item2);
        J3.b item6 = this.m;
        if (item6 == null) {
            J3.d item7 = this.n;
            if (item7 == null) {
                return;
            }
            view.c("props", (X3.b) item7);
            return;
        }
        view.c("event", (X3.b) item6);
        J3.d item8 = this.n;
        if (item8 == null) {
            return;
        }
        view.c("props", (X3.b) item8);
    }
}
