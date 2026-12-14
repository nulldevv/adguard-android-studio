package K2;

/** TabConfiguration.kt */
public final class h$b extends K2.h {
    public final String a;

    public h$b(String url) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) url, "url");
        this.a = url;
    }

    public final String d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof K2.h$b;
            if (flag) {
                K2.h$b item = (K2.h$b) object;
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
        stringBuilder.append("Load(url=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
