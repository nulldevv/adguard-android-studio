package p1;

/** FilterTag.kt */
public final class c implements X3.b {
    public static final p1.c$a j;
    public int e;
    public final String i;

    static {
        p1.c$a item = new p1.c$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public c(int value, String keyword) {
        kotlin.jvm.internal.p.g((Object) keyword, "keyword");
        this.e = value;
        this.i = keyword;
    }

    public final int a() {
        return this.e;
    }

    public final String b() {
        String text = this.i;
        return N8.o.Q0(text, ":", (String) null, 2, (Object) null);
    }

    public final boolean c() {
        String text = this.i;
        return N8.o.K(text, "lang:", false, 2, (Object) null);
    }

    public final boolean d() {
        int value = this.e;
        if (value != 46) {
            return false;
        }
        return true;
    }

    public final boolean e() {
        int value = this.e;
        if (value != 45) {
            return false;
        }
        return true;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof p1.c;
            if (flag) {
                p1.c item = (p1.c) object;
                int value = this.e;
                int value2 = item.e;
                if (value == value2) {
                    String text = this.i;
                    String text2 = item.i;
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

    public final boolean f() {
        int value = this.e;
        if (value != 10) {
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

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.j("id", integer);
        String text = this.i;
        view.e("keyword", text);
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
