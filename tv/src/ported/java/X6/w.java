package X6;

/** ReflectJavaPackage.kt */
public final class w extends X6.p implements h7.u {
    public final q7.c a;

    public w(q7.c fqName) {
        super();
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        this.a = fqName;
    }

    public java.util.Collection B() {
        java.util.List list = n6.q.m();
        return list;
    }

    public q7.c d() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof X6.w;
        if (!flag) {
            return false;
        }
        q7.c item = this.d();
        X6.w item2 = (X6.w) object;
        q7.c item3 = item2.d();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) item, (Object) item3);
        if (!flag2) {
            return false;
        }
        return true;
    }

    public h7.a f(q7.c fqName) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        return null;
    }

    public java.util.Collection getAnnotations() {
        java.util.List list = this.getAnnotationsTyped();
        return list;
    }

    public java.util.List getAnnotationsTyped() {
        return n6.q.m();
    }

    public int hashCode() {
        q7.c item = this.d();
        return item.hashCode();
    }

    public boolean p() {
        return false;
    }

    public java.util.Collection s(kotlin.jvm.functions.Function1 nameFilter) {
        kotlin.jvm.internal.p.f((Object) nameFilter, "nameFilter");
        java.util.List list = n6.q.m();
        return list;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = X6.w.class;
        String text = type.getName();
        stringBuilder.append(text);
        stringBuilder.append(": ");
        q7.c item = this.d();
        stringBuilder.append((Object) item);
        return stringBuilder.toString();
    }
}
