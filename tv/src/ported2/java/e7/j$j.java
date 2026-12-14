package e7;

/** LazyJavaScope.kt */
public final class j$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final e7.j e;

    public j$j(e7.j item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(q7.f name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        e7.j item = this.e;
        H7.h item2 = e7.j.h(item);
        Object object = ((kotlin.jvm.functions.Function1) item2).invoke((Object) name);
        S7.a.a((java.util.Collection) arrayList, object);
        e7.j item3 = this.e;
        item3.s(name, (java.util.Collection) arrayList);
        e7.j item4 = this.e;
        R6.m item5 = item4.C();
        boolean flag = u7.f.t(item5);
        if (!flag) {
            e7.j item6 = this.e;
            d7.g item7 = item6.w();
            d7.b item8 = item7.a();
            i7.l item9 = item8.r();
            e7.j item10 = this.e;
            d7.g item11 = item10.w();
            java.util.Collection collection = item9.g(item11, (java.util.Collection) arrayList);
            return n6.q.Z0((Iterable) collection);
        }
        java.util.List list = n6.q.Z0((Iterable) arrayList);
        return list;
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        java.util.List list = this.a(item);
        return list;
    }
}
