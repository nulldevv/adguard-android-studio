package N0;

/** PlusState.kt */
public final class k$e implements N0.k {
    public final String e;

    public k$e() {
        this((String) null, 1, (kotlin.jvm.internal.h) null);
    }

    public k$e(String licenseKey) {
        kotlin.jvm.internal.p.g((Object) licenseKey, "licenseKey");
        this.e = licenseKey;
    }

    public k$e(String text, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? "" : text));
    }

    public final String a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof N0.k$e;
            if (flag) {
                N0.k$e item = (N0.k$e) object;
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

    public void serialize(c4.b item) {
        N0.k$h.a((N0.k) this, item);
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
