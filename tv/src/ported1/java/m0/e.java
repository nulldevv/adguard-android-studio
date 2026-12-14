package m0;

/** FlmCatalogue.kt */
public final class e {
    public final o3.c a;
    public final o3.c b;

    public e(o3.c metadata, o3.c locales) {
        kotlin.jvm.internal.p.f((Object) metadata, "metadata");
        kotlin.jvm.internal.p.f((Object) locales, "locales");
        this.a = metadata;
        this.b = locales;
    }

    public final o3.c a() {
        return this.b;
    }

    public final o3.c b() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof m0.e;
            if (flag) {
                m0.e item = (m0.e) object;
                o3.c item2 = this.a;
                o3.c item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    o3.c item4 = this.b;
                    o3.c item5 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.a((Object) item4, (Object) item5);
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
        o3.c item = this.a;
        int value = item.hashCode();
        int value2 = (value * 31);
        o3.c item2 = this.b;
        int value3 = item2.hashCode();
        return (value2 + value3);
    }

    public String toString() {
        o3.c item = this.a;
        o3.c item2 = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("FlmCatalogue(metadata=");
        stringBuilder.append((Object) item);
        stringBuilder.append(", locales=");
        stringBuilder.append((Object) item2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
