package t1;

/** CompaniesJson.kt */
public final class b$b implements X3.b {
    public static final t1.b$b$a l;
    public String e;
    public int i;
    public String j;
    public String k;

    static {
        t1.b$b$a item = new t1.b$b$a((kotlin.jvm.internal.h) null);
        l = item;
    }

    public b$b(String name, int value, String text, String text2) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        this.e = name;
        this.i = value;
        this.j = text;
        this.k = text2;
    }

    public final int a() {
        return this.i;
    }

    public final String b() {
        return this.k;
    }

    public final String c() {
        return this.e;
    }

    public final String d() {
        return this.j;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof t1.b$b;
            if (flag) {
                t1.b$b item = (t1.b$b) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                if (flag2) {
                    int value = this.i;
                    int value2 = item.i;
                    if (value == value2) {
                        String text3 = this.j;
                        String text4 = item.j;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                        if (flag3) {
                            String text5 = this.k;
                            String text6 = item.k;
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
            return false;
        }
        return true;
    }

    public int hashCode() {
        String text = this.e;
        int value = text.hashCode();
        int value2 = (value * 31);
        int value3 = this.i;
        int value4 = Integer.hashCode(value3);
        int value5 = (value2 + value4);
        int value6 = (value5 * 31);
        String text2 = this.j;
        if (text2 != null) {
            int value7 = text2.hashCode();
            int value8 = (value6 + value7);
            int value9 = (value8 * 31);
            String text3 = this.k;
            if (text3 != null) {
                int value10 = text3.hashCode();
                return (value9 + value10);
            }
            return (value9 + 0);
        }
        int value11 = (value6 + 0);
        int value12 = (value11 * 31);
        String text4 = this.k;
        if (text4 != null) {
            int value13 = text4.hashCode();
            return (value12 + value13);
        }
        return (value12 + 0);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        String text = this.e;
        view.e("name", text);
        int value = this.i;
        Integer integer = Integer.valueOf(value);
        view.j("categoryId", integer);
        String text2 = this.j;
        view.e("url", text2);
        String text3 = this.k;
        view.e("companyId", text3);
    }

    public String toString() {
        String text = this.e;
        int value = this.i;
        String text2 = this.j;
        String text3 = this.k;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrackerJson(name=");
        stringBuilder.append(text);
        stringBuilder.append(", categoryId=");
        stringBuilder.append(value);
        stringBuilder.append(", url=");
        stringBuilder.append(text2);
        stringBuilder.append(", companyId=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
