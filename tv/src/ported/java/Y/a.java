package Y;

/** PlusSettingsImpExData.kt */
public final class a implements a3.b {
    public static final Y.a$a i;
    public final String e;

    static {
        Y.a$a item = new Y.a$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a(String text) {
        this.e = text;
    }

    public final Y.a a(String text) {
        return new Y.a(text);
    }

    public final String b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Y.a;
            if (flag) {
                Y.a item = (Y.a) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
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
        String text = this.e;
        if (text != null) {
            return text.hashCode();
        }
        return 0;
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        J.b item = J.b.LicenseKey;
        String text = item.getIdentifier();
        String text2 = this.e;
        view.b(text, text2);
    }

    public String toString() {
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlusSettingsImpExData(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
