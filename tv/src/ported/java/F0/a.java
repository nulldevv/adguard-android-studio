package F0;

/** ExtTrialInfo.kt */
public final class a implements a3.b {
    public static final F0.a$a j;
    public final Boolean e;
    public final Integer i;

    static {
        F0.a$a item = new F0.a$a((kotlin.jvm.internal.h) null);
        j = item;
    }

    public a(Boolean item, Integer integer) {
        this.e = item;
        this.i = integer;
    }

    public final Boolean a() {
        return this.e;
    }

    public final Integer b() {
        return this.i;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof F0.a;
            if (flag) {
                F0.a item = (F0.a) object;
                Boolean item2 = this.e;
                Boolean item3 = item.e;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    Integer integer = this.i;
                    Integer integer2 = item.i;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) integer, (Object) integer2);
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
            Integer integer = this.i;
            if (integer != null) {
                int value3 = integer.hashCode();
                return (value2 + value3);
            }
            return (value2 + 0);
        }
        int value4 = (0 * 31);
        Integer integer2 = this.i;
        if (integer2 != null) {
            int value5 = integer2.hashCode();
            return (value4 + value5);
        }
        return (value4 + 0);
    }

    public void serialize(f3.b view) {
        kotlin.jvm.internal.p.f((Object) view, "view");
        Boolean item = this.e;
        view.l("available", item);
        Integer integer = this.i;
        view.g("duration_days", integer);
    }

    public String toString() {
        Boolean item = this.e;
        Integer integer = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ExtTrialInfo(available=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", durationInDays=");
        stringBuilder.append((Object) integer);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
