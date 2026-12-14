package o2;

/** SettingConfirmationRequest.kt */
public final class w0$g extends o2.w0 {
    public final String a;

    public w0$g(String privacyUrl) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) privacyUrl, "privacyUrl");
        this.a = privacyUrl;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.w0$g;
            if (flag) {
                o2.w0$g item = (o2.w0$g) object;
                String text = this.a;
                String text2 = item.a;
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
        String text = this.a;
        return text.hashCode();
    }

    public String toString() {
        String text = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SamsungPayPermissions(privacyUrl=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
