package i;

/** ApplicationUpdateManager.kt */
public final class d$d$c extends i.d$d {
    public final i.c a;

    public d$d$c(i.c appBackendUpdateInfo) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) appBackendUpdateInfo, "appBackendUpdateInfo");
        this.a = appBackendUpdateInfo;
    }

    public final i.c a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof i.d$d$c;
            if (flag) {
                i.d$d$c item = (i.d$d$c) object;
                i.c item2 = this.a;
                i.c item3 = item.a;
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
        i.c item = this.a;
        return item.hashCode();
    }

    public String toString() {
        i.c item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UpdateAvailable(appBackendUpdateInfo=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
