package S2;
import h.d$d;

/** HttpsFilteredAppsViewModel.kt */
public final class b$e {
    public final d$d a;
    public final boolean b;
    public boolean c;
    public final boolean d;

    public b$e(d$d app, boolean flag, boolean flag2, boolean flag3) {
        kotlin.jvm.internal.p.g((Object) app, "app");
        this.a = app;
        this.b = flag;
        this.c = flag2;
        this.d = flag3;
    }

    public final d$d a() {
        return this.a;
    }

    public final boolean b() {
        return this.d;
    }

    public final boolean c() {
        return this.c;
    }

    public final boolean d() {
        return this.b;
    }

    public final void e(boolean flag) {
        this.c = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof S2.b$e;
            if (flag) {
                S2.b$e item = (S2.b$e) object;
                d$d item2 = this.a;
                d$d item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
                        boolean flag5 = this.c;
                        boolean flag6 = item.c;
                        if (flag5 == flag6) {
                            boolean flag7 = this.d;
                            boolean flag8 = item.d;
                            if (flag7 == flag8) {
                                return true;
                            }
                            return false;
                        }
                        return false;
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
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        boolean flag2 = this.c;
        int value6 = Boolean.hashCode(flag2);
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        boolean flag3 = this.d;
        int value9 = Boolean.hashCode(flag3);
        return (value8 + value9);
    }

    public String toString() {
        d$d item = this.a;
        boolean flag = this.b;
        boolean flag2 = this.c;
        boolean flag3 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppToShow(app=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", trafficRoutingEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", httpsAllowed=");
        stringBuilder.append(flag2);
        stringBuilder.append(", functionalityAvailable=");
        stringBuilder.append(flag3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
