package R2;

/** SettingsSearchViewModel.kt */
public final class c$c$b implements R2.c$c {
    public final q2.c a;

    public c$c$b(q2.c setting) {
        kotlin.jvm.internal.p.g((Object) setting, "setting");
        this.a = setting;
    }

    public final q2.c a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof R2.c$c$b;
            if (flag) {
                R2.c$c$b item = (R2.c$c$b) object;
                q2.c item2 = this.a;
                q2.c item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        q2.c item = this.a;
        return item.hashCode();
    }

    public String toString() {
        q2.c item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Row(setting=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
