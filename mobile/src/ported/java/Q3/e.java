package Q3;

/** HttpFilePart.kt */
public final class e {
    public final String a;
    public final String b;
    public final String c;

    public e(String name, String fileName, String path) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) fileName, "fileName");
        kotlin.jvm.internal.p.g((Object) path, "path");
        this.a = name;
        this.b = fileName;
        this.c = path;
    }

    public final String a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof Q3.e;
            if (flag) {
                Q3.e item = (Q3.e) object;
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
        stringBuilder.append("HttpFilePart(name=");
        stringBuilder.append(text);
        stringBuilder.append(", fileName=");
        stringBuilder.append(text2);
        stringBuilder.append(", path=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
