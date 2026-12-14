package I2;
import h.d$d;
import I2.B$g;

/** FirewallAppRulesViewModel.kt */
public final class B$d {
    public final d$d a;
    public final B$g b;

    public B$d(d$d app, B$g firewallAppSettings) {
        kotlin.jvm.internal.p.g((Object) app, "app");
        kotlin.jvm.internal.p.g((Object) firewallAppSettings, "firewallAppSettings");
        this.a = app;
        this.b = firewallAppSettings;
    }

    public final d$d a() {
        return this.a;
    }

    public final B$g b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.B$d;
            if (flag) {
                I2.B$d item = (I2.B$d) object;
                d$d item2 = this.a;
                d$d item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    B$g item4 = this.b;
                    B$g item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
                    if (flag3) {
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
        B$g item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        d$d item = this.a;
        B$g item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AppToShow(app=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", firewallAppSettings=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
