package R;

/** AutomationSettingsImpExData.kt */
public final class a implements X3.b {
    public static final R.a$a j;
    public final Boolean e;
    public final String i;

    static {
        R.a$a item = new R.a$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public a(Boolean item, String text) {
        this.e = item;
        this.i = text;
    }

    public final R.a a(Boolean item, String text) {
        return new R.a(item, text);
    }

    public final Boolean b() {
        return this.e;
    }

    public final String c() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof R.a;
            if (flag) {
                R.a item = (R.a) object;
                Boolean item2 = this.e;
                Boolean item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    String text = this.i;
                    String text2 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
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
        Boolean item = this.e;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            String text = this.i;
            if (text != null) {
                int value3 = text.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        String text2 = this.i;
        if (text2 != null) {
            int value5 = text2.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        L.c item = L.c.AutomationEnabled;
        String text = item.getIdentifier();
        Boolean item2 = this.e;
        view.o(text, item2);
        L.c item3 = L.c.AutomationPinCode;
        String text2 = item3.getIdentifier();
        String text3 = this.i;
        view.e(text2, text3);
    }

    public String toString() {
        Boolean item = this.e;
        String text = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AutomationSettingsImpExData(automationEnabled=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", automationPinCode=");
        stringBuilder.append(text);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
