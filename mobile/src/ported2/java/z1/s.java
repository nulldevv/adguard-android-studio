package z1;

/** Webmaster.kt */
public final class s implements X3.b {
    public static final z1.s$a j;
    public final String e;
    public final Integer i;

    static {
        z1.s$a item = new z1.s$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public s(String text, Integer integer) {
        this.e = text;
        this.i = integer;
    }

    public final String a() {
        return this.e;
    }

    public final Integer b() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof z1.s;
            if (flag) {
                z1.s item = (z1.s) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    Integer integer = this.i;
                    Integer integer2 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) integer, (Object) integer2);
                    if (flag3) {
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
        String text = this.e;
        if (text != null) {
            int value = text.hashCode();
            int value2 = (value * 31);
            Integer integer = this.i;
            if (integer != null) {
                int value3 = integer.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        Integer integer2 = this.i;
        if (integer2 != null) {
            int value5 = integer2.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        if (text == null) {
            Integer integer = this.i;
            if (integer == null) {
                return;
            }
            int value = ((Number) integer).intValue();
            Integer integer2 = Integer.valueOf(value);
            view.j("cid", integer2);
            return;
        }
        view.e("aid", text);
        Integer integer3 = this.i;
        if (integer3 == null) {
            return;
        }
        int value2 = ((Number) integer3).intValue();
        Integer integer4 = Integer.valueOf(value2);
        view.j("cid", integer4);
    }

    public String toString() {
        String text = this.e;
        Integer integer = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Webmaster(aid=");
        stringBuilder.append(text);
        stringBuilder.append(", cid=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
