package D;

/** FilterRemovalResult.kt */
public final class c {
    public final int a;
    public final String b;

    public c(int value, String filterBody) {
        kotlin.jvm.internal.p.g((Object) filterBody, "filterBody");
        this.a = value;
        this.b = filterBody;
    }

    public final String a() {
        return this.b;
    }

    public final int b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof D.c;
            if (flag) {
                D.c item = (D.c) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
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
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        String text = this.b;
        int value4 = text.hashCode();
        return (value3 + value4);
    }

    public String toString() {
        int value = this.a;
        String text = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilterRemovalResult(index=");
        stringBuilder.append(value);
        stringBuilder.append(", filterBody=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
