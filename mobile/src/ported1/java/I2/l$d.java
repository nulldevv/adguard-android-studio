package I2;
import h.d$d;

/** AppsOperatingThroughOutboundProxyViewModel.kt */
public final class l$d {
    public final d$d a;
    public final boolean b;
    public boolean c;

    public l$d(d$d app, boolean flag, boolean flag2) {
        kotlin.jvm.internal.p.g((Object) app, "app");
        this.a = app;
        this.b = flag;
        this.c = flag2;
    }

    public final d$d a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final boolean c() {
        return this.b;
    }

    public final void d(boolean flag) {
        this.c = flag;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.l$d;
            if (flag) {
                I2.l$d item = (I2.l$d) object;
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
        return (value5 + value6);
    }

    public String toString() {
        d$d item = this.a;
        boolean flag = this.b;
        boolean flag2 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppToShow(app=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", trafficRoutingEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", operatingThroughOutboundProxyAllowed=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
