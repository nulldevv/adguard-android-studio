package a8;

/** NullabilityQualifierWithMigrationStatus.kt */
public final class i {
    public final a8.h a;
    public final boolean b;

    public i(a8.h qualifier, boolean flag) {
        kotlin.jvm.internal.p.g((Object) qualifier, "qualifier");
        this.a = qualifier;
        this.b = flag;
    }

    public i(a8.h item, boolean flag, int value, kotlin.jvm.internal.h item2) {
        this(item, ((value & 2) != 0 ? false : flag));
    }

    public static a8.i b(a8.i item, a8.h item2, boolean flag, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            int value3 = (value & 2);
            if (value3 == 0) {
                return item.a(item2, flag);
            }
            boolean flag2 = item.b;
            return item.a(item2, flag2);
        }
        a8.h item3 = item.a;
        int value4 = (value & 2);
        if (value4 == 0) {
            return item.a(item3, flag);
        }
        boolean flag3 = item.b;
        return item.a(item3, flag3);
    }

    public final a8.i a(a8.h qualifier, boolean flag) {
        kotlin.jvm.internal.p.g((Object) qualifier, "qualifier");
        return new a8.i(qualifier, flag);
    }

    public final a8.h c() {
        return this.a;
    }

    public final boolean d() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof a8.i;
            if (flag) {
                a8.i item = (a8.i) object;
                a8.h item2 = this.a;
                a8.h item3 = item.a;
                if (item2 == item3) {
                    boolean flag2 = this.b;
                    boolean flag3 = item.b;
                    if (flag2 == flag3) {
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
        a8.h item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        boolean flag = this.b;
        int value3 = Boolean.hashCode(flag);
        return (value2 + value3);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NullabilityQualifierWithMigrationStatus(qualifier=");
        a8.h item = this.a;
        stringBuilder.append((Object) item);
        stringBuilder.append(", isForWarningOnly=");
        boolean flag = this.b;
        stringBuilder.append(flag);
        stringBuilder.append((char) 41);
        return stringBuilder.toString();
    }
}
