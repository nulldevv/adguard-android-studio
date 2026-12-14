package L1;

/** PlusState_N93_3707ec4543.kt */
public final class E implements X3.b {
    public final String e;

    public E() {
        this((String) null, 1, (kotlin.jvm.internal.h) null);
    }

    public E(String licenseKey) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        this.e = licenseKey;
    }

    public E(String text, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? "" : text));
    }

    public final String a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L1.E;
            if (flag) {
                L1.E item = (L1.E) object;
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
        L1.E$a item = new L1.E$a(this);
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
