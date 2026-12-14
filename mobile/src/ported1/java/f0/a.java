package f0;

/** SamsungPaySettingsImpExData.kt */
public final class a implements X3.b {
    public static final f0.a$a i;
    public final Boolean e;

    static {
        f0.a$a item = new f0.a$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a(Boolean item) {
        this.e = item;
    }

    public final f0.a a(Boolean item) {
        return new f0.a(item);
    }

    public final Boolean b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof f0.a;
            if (flag) {
                f0.a item = (f0.a) object;
                Boolean item2 = this.e;
                Boolean item3 = item.e;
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
        Boolean item = this.e;
        if (item != null) {
            return item.hashCode();
        }
        return 0;
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.DetectSamsungPayEnabled;
        String text = item.getIdentifier();
        Boolean item2 = this.e;
        view.o(text, item2);
    }

    public String toString() {
        Boolean item = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SamsungPaySettingsImpExData(enableSamsungPayDetection=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
