package I2;

/** AddFilterRuleViewModel.kt */
public final class f$c {
    public final T2.i a;
    public final boolean b;

    public f$c(T2.i modifier, boolean flag) {
        kotlin.jvm.internal.p.g((Object) modifier, "modifier");
        this.a = modifier;
        this.b = flag;
    }

    public static I2.f$c b(I2.f$c item, T2.i item2, boolean flag, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.a(item2, flag);
            }
            boolean flag2 = item.b;
            return item.a(item2, flag2);
        }
        T2.i item3 = item.a;
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.a(item3, flag);
        }
        boolean flag3 = item.b;
        return item.a(item3, flag3);
    }

    public final I2.f$c a(T2.i modifier, boolean flag) {
        kotlin.jvm.internal.p.g((Object) modifier, "modifier");
        return new I2.f$c(modifier, flag);
    }

    public final boolean c() {
        return this.b;
    }

    public final T2.i d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.f$c;
            if (flag) {
                I2.f$c item = (I2.f$c) object;
                T2.i item2 = this.a;
                T2.i item3 = item.a;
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
        T2.i item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        T2.i item = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ModifierItem(modifier=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", enabled=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
