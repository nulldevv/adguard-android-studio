package I2;

/** LicenseOrTrialExpiredViewModel.kt */
public final class M$b {
    public final R0.a a;
    public final boolean b;

    public M$b(R0.a item, boolean flag) {
        this.a = item;
        this.b = flag;
    }

    public static I2.M$b b(I2.M$b item, R0.a item2, boolean flag, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.a(item2, flag);
            }
            boolean flag2 = item.b;
            return item.a(item2, flag2);
        }
        R0.a item3 = item.a;
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.a(item3, flag);
        }
        boolean flag3 = item.b;
        return item.a(item3, flag3);
    }

    public final I2.M$b a(R0.a item, boolean flag) {
        return new I2.M$b(item, flag);
    }

    public final boolean c() {
        return this.b;
    }

    public final R0.a d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.M$b;
            if (flag) {
                I2.M$b item = (I2.M$b) object;
                R0.a item2 = this.a;
                R0.a item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    boolean flag3 = this.b;
                    boolean flag4 = item.b;
                    if (flag3 == flag4) {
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
        R0.a item = this.a;
        if (item != null) {
            int value = item.hashCode();
            int value2 = (value * 31);
            boolean flag = this.b;
            int value3 = Boolean.hashCode(flag);
            return (value2 + value3);
        }
        int value4 = (0 * 31);
        boolean flag2 = this.b;
        int value5 = Boolean.hashCode(flag2);
        return (value4 + value5);
    }

    public String toString() {
        R0.a item = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PromotionConfig(campaign=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", bannerClosed=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
