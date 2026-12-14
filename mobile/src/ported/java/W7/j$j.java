package W7;

/** LazyJavaScope.kt */
public final class j$j extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W7.j e;

    public j$j(W7.j item) {
        super(1);
        this.e = item;
    }

    public final java.util.List a(i8.f name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        java.util.ArrayList arrayList = new java.util.ArrayList();
        W7.j item = this.e;
        z8.h item2 = W7.j.h(item);
        Object object = ((kotlin.jvm.functions.Function1) item2).invoke((Object) name);
        K8.a.a((java.util.Collection) arrayList, object);
        W7.j item3 = this.e;
        item3.s(name, (java.util.Collection) arrayList);
        W7.j item4 = this.e;
        J7.m item5 = item4.C();
        boolean flag = m8.f.t(item5);
        if (!flag) {
            W7.j item6 = this.e;
            V7.g item7 = item6.w();
            V7.b item8 = item7.a();
            a8.l item9 = item8.r();
            W7.j item10 = this.e;
            V7.g item11 = item10.w();
            java.util.Collection collection = item9.g(item11, (java.util.Collection) arrayList);
            return f7.q.Z0((Iterable) collection);
        }
        java.util.List list = f7.q.Z0((Iterable) arrayList);
        return list;
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        java.util.List list = this.a(item);
        return list;
    }
}
