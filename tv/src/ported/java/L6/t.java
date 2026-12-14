package L6;

/** KPackageImpl.kt */
public final class t extends L6.n {
    public final Class k;
    public final m6.g l;

    public t(Class jClass) {
        super();
        kotlin.jvm.internal.p.f((Object) jClass, "jClass");
        this.k = jClass;
        m6.k item = m6.k.PUBLICATION;
        L6.t$b item2 = new L6.t$b(this);
        m6.g item3 = m6.h.b(item, (B6.a) item2);
        this.l = item3;
    }

    public java.util.Collection D() {
        java.util.List list = n6.q.m();
        return list;
    }

    public java.util.Collection E(q7.f name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        B7.h item = this.P();
        Z6.d item2 = Z6.d.FROM_REFLECTION;
        return item.a(name, (Z6.b) item2);
    }

    public R6.V F(int value) {
        m6.g item = this.l;
        Object object = item.getValue();
        L6.t$a item2 = (L6.t$a) object;
        m6.s item3 = item2.e();
        if (item3 == null) {
            return null;
        }
        Object object2 = item3.a();
        p7.f item4 = (p7.f) object2;
        Object object3 = item3.b();
        l7.l item5 = (l7.l) object3;
        Object object4 = item3.c();
        p7.e item6 = (p7.e) object4;
        s7.i$f item7 = o7.a.n;
        kotlin.jvm.internal.p.e((Object) item7, "packageLocalVariable");
        Object object5 = n7.e.b((s7.i$d) item5, item7, value);
        l7.n item8 = (l7.n) object5;
        if (item8 == null) {
            return null;
        }
        Class type = this.i();
        l7.t item9 = item5.V();
        kotlin.jvm.internal.p.e((Object) item9, "getTypeTable(...)");
        n7.g item10 = new n7.g(item9);
        L6.t$c item11 = L6.t$c.e;
        R6.a item12 = L6.N.h(type, (s7.q) item8, (n7.c) item4, item10, (n7.a) item6, (kotlin.jvm.functions.Function2) item11);
        return (R6.V) item12;
    }

    public Class H() {
        m6.g item = this.l;
        Object object = item.getValue();
        L6.t$a item2 = (L6.t$a) object;
        Class type = item2.f();
        if (type != null) {
            return type;
        }
        return this.i();
    }

    public java.util.Collection I(q7.f name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        B7.h item = this.P();
        Z6.d item2 = Z6.d.FROM_REFLECTION;
        return item.c(name, (Z6.b) item2);
    }

    public final B7.h P() {
        m6.g item = this.l;
        Object object = item.getValue();
        L6.t$a item2 = (L6.t$a) object;
        return item2.g();
    }

    public java.util.Collection a() {
        m6.g item = this.l;
        Object object = item.getValue();
        L6.t$a item2 = (L6.t$a) object;
        return item2.d();
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof L6.t;
        if (!flag) {
            return false;
        }
        Class type = this.i();
        L6.t item = (L6.t) object;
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
        return this.k;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("file class ");
        Class type = this.i();
        q7.b item = X6.d.a(type);
        q7.c item2 = item.b();
        stringBuilder.append((Object) item2);
        return stringBuilder.toString();
    }
}
