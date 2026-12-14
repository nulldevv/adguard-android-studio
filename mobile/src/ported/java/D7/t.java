package D7;

/** KPackageImpl.kt */
public final class t extends D7.n {
    public final Class k;
    public final e7.g l;

    public t(Class jClass) {
        super();
        kotlin.jvm.internal.p.g((Object) jClass, "jClass");
        this.k = jClass;
        e7.k item = e7.k.PUBLICATION;
        D7.t$b item2 = new D7.t$b(this);
        e7.g item3 = e7.h.a(item, (t7.a) item2);
        this.l = item3;
    }

    public java.util.Collection D() {
        java.util.List list = f7.q.m();
        return list;
    }

    public java.util.Collection E(i8.f name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        t8.h item = this.P();
        R7.d item2 = R7.d.FROM_REFLECTION;
        return item.c(name, (R7.b) item2);
    }

    public J7.V F(int value) {
        e7.g item = this.l;
        Object object = item.getValue();
        D7.t$a item2 = (D7.t$a) object;
        e7.s item3 = item2.e();
        if (item3 == null) {
            return null;
        }
        Object object2 = item3.a();
        h8.f item4 = (h8.f) object2;
        Object object3 = item3.b();
        d8.l item5 = (d8.l) object3;
        Object object4 = item3.c();
        h8.e item6 = (h8.e) object4;
        k8.i$f item7 = g8.a.n;
        kotlin.jvm.internal.p.f((Object) item7, "packageLocalVariable");
        Object object5 = f8.e.b((k8.i$d) item5, item7, value);
        d8.n item8 = (d8.n) object5;
        if (item8 == null) {
            return null;
        }
        Class type = this.k();
        d8.t item9 = item5.V();
        kotlin.jvm.internal.p.f((Object) item9, "getTypeTable(...)");
        f8.g item10 = new f8.g(item9);
        D7.t$c item11 = D7.t$c.e;
        J7.a item12 = D7.N.h(type, (k8.q) item8, (f8.c) item4, item10, (f8.a) item6, (kotlin.jvm.functions.Function2) item11);
        return (J7.V) item12;
    }

    public Class H() {
        e7.g item = this.l;
        Object object = item.getValue();
        D7.t$a item2 = (D7.t$a) object;
        Class type = item2.f();
        if (type != null) {
            return type;
        }
        return this.k();
    }

    public java.util.Collection I(i8.f name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        t8.h item = this.P();
        R7.d item2 = R7.d.FROM_REFLECTION;
        return item.a(name, (R7.b) item2);
    }

    public final t8.h P() {
        e7.g item = this.l;
        Object object = item.getValue();
        D7.t$a item2 = (D7.t$a) object;
        return item2.g();
    }

    public java.util.Collection a() {
        e7.g item = this.l;
        Object object = item.getValue();
        D7.t$a item2 = (D7.t$a) object;
        return item2.d();
    }

    public boolean equals(Object object) {
        boolean flag = object instanceof D7.t;
        if (!flag) {
            return false;
        }
        Class type = this.k();
        D7.t item = (D7.t) object;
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
        return this.k;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("file class ");
        Class type = this.k();
        i8.b item = P7.d.a(type);
        i8.c item2 = item.b();
        stringBuilder.append((Object) item2);
        return stringBuilder.toString();
    }
}
