package J;

/** ImpExFileExtensionResolver.kt */
public final class e$a {
    public final M.d a;
    public final String b;

    public e$a(M.d item, String text) {
        this.a = item;
        this.b = text;
    }

    public final String a() {
        return this.b;
    }

    public final M.d b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof J.e$a;
            if (flag) {
                J.e$a item = (J.e$a) object;
                M.d item2 = this.a;
                M.d item3 = item.a;
                if (item2 == item3) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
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
        M.d item = this.a;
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
        M.d item = this.a;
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
