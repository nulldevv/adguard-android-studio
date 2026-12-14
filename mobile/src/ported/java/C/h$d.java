package C;

/** ExtensionsManagerImpl.kt */
public final class h$d {
    public final String a;
    public final String b;
    public final String c;
    public final String d;

    public h$d(String name, String version, String downloadUrl, String urlForUpdate) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) version, "version");
        kotlin.jvm.internal.p.g((Object) downloadUrl, "downloadUrl");
        kotlin.jvm.internal.p.g((Object) urlForUpdate, "urlForUpdate");
        this.a = name;
        this.b = version;
        this.c = downloadUrl;
        this.d = urlForUpdate;
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.d;
    }

    public final String d() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof C.h$d;
            if (flag) {
                C.h$d item = (C.h$d) object;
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
                            String text7 = this.d;
                            String text8 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) text7, (Object) text8);
                            if (flag5) {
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
        int value7 = (value5 + value6);
        int value8 = (value7 * 31);
        String text4 = this.d;
        int value9 = text4.hashCode();
        return (value8 + value9);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        String text4 = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MetaToUpdate(name=");
        stringBuilder.append(text);
        stringBuilder.append(", version=");
        stringBuilder.append(text2);
        stringBuilder.append(", downloadUrl=");
        stringBuilder.append(text3);
        stringBuilder.append(", urlForUpdate=");
        stringBuilder.append(text4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
