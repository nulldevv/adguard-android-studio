package b0;

/** SamsungPaySettingsImpExData.kt */
public final class a implements a3.b {
    public static final b0.a$a i;
    public final Boolean e;

    static {
        b0.a$a item = new b0.a$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a(Boolean item) {
        this.e = item;
    }

    public final b0.a a(Boolean item) {
        return new b0.a(item);
    }

    public final Boolean b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b0.a;
            if (flag) {
                b0.a item = (b0.a) object;
                Boolean item2 = this.e;
                Boolean item3 = item.e;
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
        Boolean item = this.e;
        if (item != null) {
            return item.hashCode();
        }
        return 0;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.DetectSamsungPayEnabled;
        String text = item.getIdentifier();
        Boolean item2 = this.e;
        view.l(text, item2);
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
