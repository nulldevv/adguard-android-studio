package r0;

/** FlmCatalogue.kt */
public final class e {
    public final l4.e a;
    public final l4.e b;

    public e(l4.e metadata, l4.e locales) {
        kotlin.jvm.internal.p.g((Object) metadata, "metadata");
        kotlin.jvm.internal.p.g((Object) locales, "locales");
        this.a = metadata;
        this.b = locales;
    }

    public final l4.e a() {
        return this.b;
    }

    public final l4.e b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof r0.e;
            if (flag) {
                r0.e item = (r0.e) object;
                l4.e item2 = this.a;
                l4.e item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) item2, (Object) item3);
                if (flag2) {
                    l4.e item4 = this.b;
                    l4.e item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) item4, (Object) item5);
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
        l4.e item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        l4.e item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        l4.e item = this.a;
        l4.e item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FlmCatalogue(metadata=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", locales=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
