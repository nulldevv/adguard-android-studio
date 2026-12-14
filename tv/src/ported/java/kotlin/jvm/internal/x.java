package kotlin.jvm.internal;

/** PackageReference.kt */
public final class x implements kotlin.jvm.internal.e {
    public final Class e;
    public final String i;

    public x(Class jClass, String moduleName) {
        kotlin.jvm.internal.p.f((Object) jClass, "jClass");
        kotlin.jvm.internal.p.f((Object) moduleName, "moduleName");
        this.e = jClass;
        this.i = moduleName;
    }

    public java.util.Collection a() {
        A6.c item = new A6.c();
        throw item;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof kotlin.jvm.internal.x;
        if (!flag) {
            return false;
        }
        Class type = this.i();
        kotlin.jvm.internal.x item = (kotlin.jvm.internal.x) object;
        Class type2 = item.i();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) type, (Object) type2);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        Class type = this.i();
        return type.hashCode();
    }

    public Class i() {
        return this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = this.i();
        String text = type.toString();
        stringBuilder.append(text);
        stringBuilder.append(" (Kotlin reflection is not available)");
        return stringBuilder.toString();
    }
}
