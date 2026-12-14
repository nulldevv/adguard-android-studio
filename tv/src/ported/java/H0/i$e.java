package H0;

/** PlusState.kt */
public final class i$e implements H0.i {
    public final String e;

    public i$e() {
        this((String) null, 1, (kotlin.jvm.internal.h) null);
    }

    public i$e(String licenseKey) {
        kotlin.jvm.internal.p.f((Object) licenseKey, "licenseKey");
        this.e = licenseKey;
    }

    public i$e(String text, int value, kotlin.jvm.internal.h item) {
        this(((value & 1) != 0 ? "" : text));
    }

    public final String a() {
        return this.e;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof H0.i$e;
            if (flag) {
                H0.i$e item = (H0.i$e) object;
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
        return text.hashCode();
    }

    public void serialize(f3.b item) {
        H0.i$h.a((H0.i) this, item);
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
