package b2;

/** TvAdGuardVpnViewModel.kt */
public final class c$e$d implements b2.c$e {
    public final String a;

    public c$e$d(String downloadUrl) {
        kotlin.jvm.internal.p.f((Object) downloadUrl, "downloadUrl");
        this.a = downloadUrl;
    }

    public final String a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.c$e$d;
            if (flag) {
                b2.c$e$d item = (b2.c$e$d) object;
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
        stringBuilder.append("ShowQrDialog(downloadUrl=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
