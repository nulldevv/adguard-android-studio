package kotlin.jvm.internal;

/** PackageReference.kt */
public final class x implements kotlin.jvm.internal.e {
    public final Class e;
    public final String i;

    public x(Class jClass, String moduleName) {
        kotlin.jvm.internal.p.g((Object) jClass, "jClass");
        kotlin.jvm.internal.p.g((Object) moduleName, "moduleName");
        this.e = jClass;
        this.i = moduleName;
    }

    public java.util.Collection a() {
        s7.c item = new s7.c();
        throw item;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof kotlin.jvm.internal.x;
        if (!flag) {
            return false;
        }
        Class type = this.k();
        kotlin.jvm.internal.x item = (kotlin.jvm.internal.x) object;
        Class type2 = item.k();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) type, (Object) type2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Class type = this.k();
        return type.hashCode();
    }

    public Class k() {
        return this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.k();
        String text = type.toString();
        stringBuilder.append(text);
        stringBuilder.append(" (Kotlin reflection is not available)");
        return stringBuilder.toString();
    }
}
