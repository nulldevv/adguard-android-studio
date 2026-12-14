package o2;

/** SettingCategory.kt */
public final class v0$a {
    public final o2.F0 a;
    public final o2.F0 b;

    public v0$a(o2.F0 title, o2.F0 item) {
        kotlin.jvm.internal.p.g((Object) title, "title");
        this.a = title;
        this.b = item;
    }

    public final o2.F0 a() {
        return this.b;
    }

    public final o2.F0 b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.v0$a;
            if (flag) {
                o2.v0$a item = (o2.v0$a) object;
                o2.F0 item2 = this.a;
                o2.F0 item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    o2.F0 item4 = this.b;
                    o2.F0 item5 = item.b;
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
        o2.F0 item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        o2.F0 item2 = this.b;
        if (item2 != null) {
            int value3 = item2.hashCode();
            return (value2 + value3);
        }
        return (value2 + 0);
    }

    public String toString() {
        o2.F0 item = this.a;
        o2.F0 item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Screen(title=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", summary=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
