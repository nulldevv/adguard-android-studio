package P7;

/** ReflectJavaPackage.kt */
public final class w extends P7.p implements Z7.u {
    public final i8.c a;

    public w(i8.c fqName) {
        super();
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        this.a = fqName;
    }

    public java.util.Collection B() {
        java.util.List list = f7.q.m();
        return list;
    }

    public i8.c d() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof P7.w;
        if (!flag) {
            return false;
        }
        i8.c item = this.d();
        P7.w item2 = (P7.w) object;
        i8.c item3 = item2.d();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) item, (Object) item3);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public Z7.a f(i8.c fqName) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        return null;
    }

    public java.util.Collection getAnnotations() {
        java.util.List list = this.getAnnotationsTyped();
        return list;
    }

    public java.util.List getAnnotationsTyped() {
        return f7.q.m();
    }

    public int hashCode() {
        i8.c item = this.d();
        return item.hashCode();
    }

    public boolean o() {
        return false;
    }

    public java.util.Collection s(kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.g((Object) nameFilter, "nameFilter");
        java.util.List list = f7.q.m();
        return list;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = P7.w.class;
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        i8.c item = this.d();
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
