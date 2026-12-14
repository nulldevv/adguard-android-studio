package b2;
import h.d$d;

/** TvAppsManagementViewModel.kt */
public final class e$c {
    public final d$d a;
    public final boolean b;

    public e$c(d$d app, boolean flag) {
        kotlin.jvm.internal.p.f((Object) app, "app");
        this.a = app;
        this.b = flag;
    }

    public final d$d a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.e$c;
            if (flag) {
                b2.e$c item = (b2.e$c) object;
                d$d item2 = this.a;
                d$d item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        d$d item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        d$d item = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppToShow(app=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", trafficRoutingEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
