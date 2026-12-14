package i;

/** ApplicationUpdateManager.kt */
public final class d$b$a implements P2.d$a, i.d$b {
    public final i.d$d a;

    public d$b$a(i.d$d updateInfo) {
        kotlin.jvm.internal.p.f((Object) updateInfo, "updateInfo");
        this.a = updateInfo;
    }

    public final i.d$d a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof i.d$b$a;
            if (flag) {
                i.d$b$a item = (i.d$b$a) object;
                i.d$d item2 = this.a;
                i.d$d item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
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
        i.d$d item = this.a;
        return item.hashCode();
    }

    public String toString() {
        i.d$d item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Finished(updateInfo=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
