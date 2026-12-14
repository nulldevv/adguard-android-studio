package b2;

/** TvDialogAdGuardVpnQrViewModel.kt */
public final class g$b$a implements b2.g$b {
    public final String a;

    public g$b$a(String downloadUrl) {
        kotlin.jvm.internal.p.f((Object) downloadUrl, "downloadUrl");
        this.a = downloadUrl;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.g$b$a;
            if (flag) {
                b2.g$b$a item = (b2.g$b$a) object;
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
        stringBuilder.append("ShowQrCode(downloadUrl=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
