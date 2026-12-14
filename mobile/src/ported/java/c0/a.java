package c0;

/** PlusSettingsImpExData.kt */
public final class a implements X3.b {
    public static final c0.a$a i;
    public final String e;

    static {
        c0.a$a item = new c0.a$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a(String text) {
        this.e = text;
    }

    public final c0.a a(String text) {
        return new c0.a(text);
    }

    public final String b() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof c0.a;
            if (flag) {
                c0.a item = (c0.a) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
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

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.LicenseKey;
        String text = item.getIdentifier();
        String text2 = this.e;
        view.e(text, text2);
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
