package R2;

/** SettingsSearchViewModel.kt */
public final class c$c$a implements R2.c$c {
    public final String a;
    public final String b;
    public final String c;

    public c$c$a(String id, String title, String text) {
        kotlin.jvm.internal.p.g((Object) id, "id");
        kotlin.jvm.internal.p.g((Object) title, "title");
        this.a = id;
        this.b = title;
        this.c = text;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof R2.c$c$a;
            if (flag) {
                R2.c$c$a item = (R2.c$c$a) object;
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
        if (text3 != null) {
            int value6 = text3.hashCode();
            return (value5 + value6);
        }
        return (value5 + 0);
    }

    public String toString() {
        String text = this.a;
        String text2 = this.b;
        String text3 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Category(id=");
        stringBuilder.append(text);
        stringBuilder.append(", title=");
        stringBuilder.append(text2);
        stringBuilder.append(", summary=");
        stringBuilder.append(text3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
