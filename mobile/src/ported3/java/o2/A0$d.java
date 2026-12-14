package o2;

/** SettingKey.kt */
public final class A0$d extends o2.A0 {
    public final o2.K0 a;

    public A0$d(o2.K0 id) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) id, "id");
        this.a = id;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.A0$d;
            if (flag) {
                o2.A0$d item = (o2.A0$d) object;
                o2.K0 item2 = this.a;
                o2.K0 item3 = item.a;
                if (item2 == item3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        o2.K0 item = this.a;
        return item.hashCode();
    }

    public String toString() {
        o2.K0 item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Static(id=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
