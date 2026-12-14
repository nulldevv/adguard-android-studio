package h1;

/** FilterTag.kt */
public final class c implements a3.b {
    public static final h1.c$a j;
    public int e;
    public final String i;

    static {
        h1.c$a item = new h1.c$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public c(int value, String keyword) {
        kotlin.jvm.internal.p.f((Object) keyword, "keyword");
        this.e = value;
        this.i = keyword;
    }

    public final boolean a() {
        int value = this.e;
        if (value != 46) {
            return false;
        }
        return true;
    }

    public final boolean b() {
        int value = this.e;
        if (value != 10) {
            return false;
        }
        return true;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof h1.c;
            if (flag) {
                h1.c item = (h1.c) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    String text = this.i;
                    String text2 = item.i;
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
        int value = this.e;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        String text = this.i;
        int value4 = text.hashCode();
        return (value3 + value4);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.g("id", integer);
        String text = this.i;
        view.b("keyword", text);
    }

    public String toString() {
        int value = this.e;
        String text = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilterTag(id=");
        stringBuilder.append(value);
        stringBuilder.append(", keyword=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
