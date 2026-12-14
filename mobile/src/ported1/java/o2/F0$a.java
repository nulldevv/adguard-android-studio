package o2;

/** SettingText.kt */
public final class F0$a extends o2.F0 {
    public final int a;
    public final o2.F0 b;

    public F0$a(int value, o2.F0 text) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) text, "text");
        this.a = value;
        this.b = text;
    }

    public final int e() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.F0$a;
            if (flag) {
                o2.F0$a item = (o2.F0$a) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    o2.F0 item2 = this.b;
                    o2.F0 item3 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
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

    public final o2.F0 f() {
        return this.b;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        o2.F0 item = this.b;
        int value4 = item.hashCode();
        return (value3 + value4);
    }

    public String toString() {
        int value = this.a;
        o2.F0 item = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Colored(attr=");
        stringBuilder.append(value);
        stringBuilder.append(", text=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
