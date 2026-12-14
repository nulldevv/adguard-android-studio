package L;

/** ImpExFileExtensionResolver.kt */
public final class f$a {
    public final Q.d a;
    public final String b;

    public f$a(Q.d item, String text) {
        this.a = item;
        this.b = text;
    }

    public final String a() {
        return this.b;
    }

    public final Q.d b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof L.f$a;
            if (flag) {
                L.f$a item = (L.f$a) object;
                Q.d item2 = this.a;
                Q.d item3 = item.a;
                if (item2 == item3) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag2) {
                        return true;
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
        Q.d item = this.a;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            String text = this.b;
            if (text != null) {
                int value3 = text.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        String text2 = this.b;
        if (text2 != null) {
            int value5 = text2.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public String toString() {
        Q.d item = this.a;
        String text = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Resolution(extension=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", displayName=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
