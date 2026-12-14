package o2;

/** SettingText.kt */
public final class F0$b extends o2.F0 {
    public final int a;
    public final java.util.Date b;

    public F0$b(int value, java.util.Date date) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.g((Object) date, "date");
        this.a = value;
        this.b = date;
    }

    public final java.util.Date e() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.F0$b;
            if (flag) {
                o2.F0$b item = (o2.F0$b) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    java.util.Date date = this.b;
                    java.util.Date date2 = item.b;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) date, (Object) date2);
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

    public final int f() {
        return this.a;
    }

    public int hashCode() {
        int value = this.a;
        int value2 = Integer.hashCode(value);
        int value3 = (value2 * 31);
        java.util.Date date = this.b;
        int value4 = date.hashCode();
        return (value3 + value4);
    }

    public String toString() {
        int value = this.a;
        java.util.Date date = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Dated(resId=");
        stringBuilder.append(value);
        stringBuilder.append(", date=");
        stringBuilder.append((Object) date);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
