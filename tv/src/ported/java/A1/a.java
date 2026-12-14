package A1;

/** LocalizationInfo_N93_3707ec4543.kt */
public final class a implements a3.b {
    public static final A1.a$a j;
    public String e;
    public String i;

    static {
        A1.a$a item = new A1.a$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public a(String name, String description) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        kotlin.jvm.internal.p.f((Object) description, "description");
        this.e = name;
        this.i = description;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof A1.a;
            if (flag) {
                A1.a item = (A1.a) object;
                String text = this.e;
                String text2 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) text, (Object) text2);
                if (flag2) {
                    String text3 = this.i;
                    String text4 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) text3, (Object) text4);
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
        int value = text.hashCode();
        int value2 = (value * 31);
        String text2 = this.i;
        int value3 = text2.hashCode();
        return (value2 + value3);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        String text = this.e;
        view.b("name", text);
        String text2 = this.i;
        view.b("description", text2);
    }

    public String toString() {
        String text = this.e;
        String text2 = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LocalizationInfo_N93_3707ec4543(name=");
        stringBuilder.append(text);
        stringBuilder.append(", description=");
        stringBuilder.append(text2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
