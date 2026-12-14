package I2;

/** UpdatesViewModel.kt */
public final class d0$b {
    public final boolean a;
    public final boolean b;

    public d0$b(boolean flag, boolean flag2) {
        this.a = flag;
        this.b = flag2;
    }

    public final I2.d0$b a(boolean flag, boolean flag2) {
        return new I2.d0$b(flag, flag2);
    }

    public final boolean b() {
        return this.a;
    }

    public final boolean c() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.d0$b;
            if (flag) {
                I2.d0$b item = (I2.d0$b) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    boolean flag4 = this.b;
                    boolean flag5 = item.b;
                    if (flag4 == flag5) {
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
        boolean flag = this.a;
        int value = Boolean.hashCode(flag);
        int value2 = (value * 31);
        boolean flag2 = this.b;
        int value3 = Boolean.hashCode(flag2);
        return (value2 + value3);
    }

    public String toString() {
        boolean flag = this.a;
        boolean flag2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ButtonsState(checkUpdatesEnabled=");
        stringBuilder.append(flag);
        stringBuilder.append(", updateAppEnabled=");
        stringBuilder.append(flag2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
