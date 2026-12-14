package I2;

/** AddFilterRuleViewModel.kt */
public final class f$d {
    public final T2.j a;
    public final boolean b;

    public f$d(T2.j template, boolean flag) {
        kotlin.jvm.internal.p.g((Object) template, "template");
        this.a = template;
        this.b = flag;
    }

    public static I2.f$d b(I2.f$d item, T2.j item2, boolean flag, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.a(item2, flag);
            }
            boolean flag2 = item.b;
            return item.a(item2, flag2);
        }
        T2.j item3 = item.a;
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.a(item3, flag);
        }
        boolean flag3 = item.b;
        return item.a(item3, flag3);
    }

    public final I2.f$d a(T2.j template, boolean flag) {
        kotlin.jvm.internal.p.g((Object) template, "template");
        return new I2.f$d(template, flag);
    }

    public final boolean c() {
        return this.b;
    }

    public final T2.j d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof I2.f$d;
            if (flag) {
                I2.f$d item = (I2.f$d) object;
                T2.j item2 = this.a;
                T2.j item3 = item.a;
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
        T2.j item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        T2.j item = this.a;
        boolean flag = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TemplateItem(template=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", selected=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
