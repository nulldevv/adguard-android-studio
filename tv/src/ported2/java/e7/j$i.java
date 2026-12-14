package e7;

/** LazyJavaScope.kt */
public final class j$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final e7.j e;

    public j$i(e7.j item) {
        super(1);
        this.e = item;
    }

    public final java.util.Collection a(q7.f name) {
        kotlin.jvm.internal.p.f((Object) name, "name");
        e7.j item = this.e;
        H7.g item2 = e7.j.i(item);
        Object object = ((kotlin.jvm.functions.Function1) item2).invoke((Object) name);
        java.util.Collection collection = (java.util.Collection) object;
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(collection);
        e7.j item3 = this.e;
        e7.j.k(item3, (java.util.Set) linkedHashSet);
        e7.j item4 = this.e;
        item4.r((java.util.Collection) linkedHashSet, name);
        e7.j item5 = this.e;
        d7.g item6 = item5.w();
        d7.b item7 = item6.a();
        i7.l item8 = item7.r();
        e7.j item9 = this.e;
        d7.g item10 = item9.w();
        java.util.Collection collection2 = item8.g(item10, (java.util.Collection) linkedHashSet);
        java.util.List list = n6.q.Z0((Iterable) collection2);
        return list;
    }

    public Object invoke(Object object) {
        q7.f item = (q7.f) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
