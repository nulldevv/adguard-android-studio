package o2;

/** SettingKey.kt */
public final class A0$c extends o2.A0 {
    public final int a;

    public A0$c(int value) {
        super((kotlin.jvm.internal.h) null);
        this.a = value;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.A0$c;
            if (flag) {
                o2.A0$c item = (o2.A0$c) object;
                int value = this.a;
                int value2 = item.a;
                if (value == value2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int value = this.a;
        return Integer.hashCode(value);
    }

    public String toString() {
        int value = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FilterGroup(groupCode=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
