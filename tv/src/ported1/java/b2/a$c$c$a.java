package b2;

/** TvAboutLicenseViewModel.kt */
public final class a$c$c$a extends b2.a$c$c {
    public final String a;

    public a$c$c$a(String licenseKey) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) licenseKey, "licenseKey");
        this.a = licenseKey;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.a$c$c$a;
            if (flag) {
                b2.a$c$c$a item = (b2.a$c$c$a) object;
                String text = this.a;
                String text2 = item.a;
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
        String text = this.a;
        return text.hashCode();
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CachedPaid(licenseKey=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
