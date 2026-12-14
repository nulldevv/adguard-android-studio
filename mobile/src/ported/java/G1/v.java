package G1;

/** PlusState_N85_7efee084.kt */
public final class v implements X3.b {
    public final String e;

    public v() {
        this((String) null, 1, (kotlin.jvm.internal.h) null);
    }

    public v(String licenseKey) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        this.e = licenseKey;
    }

    public v(String text, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? "" : text));
    }

    public final String a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof G1.v;
            if (flag) {
                G1.v item = (G1.v) object;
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
        return text.hashCode();
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        G1.v$a item = new G1.v$a(this);
        view.b("cachedPaid", (kotlin.jvm.functions.Function1) item);
    }

    public String toString() {
        String text = this.e;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CachedPaid(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
