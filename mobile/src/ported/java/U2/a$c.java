package U2;

/** StartupStep.kt */
public final class a$c extends U2.a {
    public final boolean a;

    public a$c(boolean flag) {
        super((kotlin.jvm.internal.h) null);
        this.a = flag;
    }

    public final boolean a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof U2.a$c;
            if (flag) {
                U2.a$c item = (U2.a$c) object;
                boolean flag2 = this.a;
                boolean flag3 = item.a;
                if (flag2 == flag3) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        boolean flag = this.a;
        return Boolean.hashCode(flag);
    }

    public String toString() {
        boolean flag = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MigrationOutcome(succeeded=");
        stringBuilder.append(flag);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
