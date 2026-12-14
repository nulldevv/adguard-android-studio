package o2;

/** RowSnack.kt */
public final class r0$b extends o2.r0 {
    public final int a;

    public r0$b(int value) {
        super((kotlin.jvm.internal.h) null);
        this.a = value;
    }

    public final int a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof o2.r0$b;
            if (flag) {
                o2.r0$b item = (o2.r0$b) object;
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
        stringBuilder.append("Message(resId=");
        stringBuilder.append(value);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
