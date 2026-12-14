package v2;

/** PrivateBrowserDialog.kt */
public final class p$a extends v2.p {
    public final String a;
    public final String b;
    public final String c;

    public p$a(String url, String contentDisposition, String mimeType) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) url, "url");
        kotlin.jvm.internal.p.g((Object) contentDisposition, "contentDisposition");
        kotlin.jvm.internal.p.g((Object) mimeType, "mimeType");
        this.a = url;
        this.b = contentDisposition;
        this.c = mimeType;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof v2.p$a;
            if (flag) {
                v2.p$a item = (v2.p$a) object;
                String text = this.a;
                String text2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.b;
                    String text4 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                    if (flag3) {
                        String text5 = this.c;
                        String text6 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text5, (Object) text6);
                        if (flag4) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.a;
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.b;
        int value3 = text2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        String text3 = this.c;
        int value6 = text3.hashCode();
        return (value5 + value6);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FileDownload(url=");
        stringBuilder.append(text);
        stringBuilder.append(", contentDisposition=");
        stringBuilder.append(text2);
        stringBuilder.append(", mimeType=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
