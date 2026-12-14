package W7;

/** LazyJavaScope.kt */
public final class j$i extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final W7.j e;

    public j$i(W7.j item) {
        super(1);
        this.e = item;
    }

    public final java.util.Collection a(i8.f name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        W7.j item = this.e;
        z8.g item2 = W7.j.i(item);
        Object object = ((kotlin.jvm.functions.Function1) item2).invoke((Object) name);
        java.util.Collection collection = (java.util.Collection) object;
        java.util.LinkedHashSet linkedHashSet = new java.util.LinkedHashSet(collection);
        W7.j item3 = this.e;
        W7.j.k(item3, (java.util.Set) linkedHashSet);
        W7.j item4 = this.e;
        item4.r((java.util.Collection) linkedHashSet, name);
        W7.j item5 = this.e;
        V7.g item6 = item5.w();
        V7.b item7 = item6.a();
        a8.l item8 = item7.r();
        W7.j item9 = this.e;
        V7.g item10 = item9.w();
        java.util.Collection collection2 = item8.g(item10, (java.util.Collection) linkedHashSet);
        java.util.List list = f7.q.Z0((Iterable) collection2);
        return list;
    }

    public Object invoke(Object object) {
        i8.f item = (i8.f) object;
        java.util.Collection collection = this.a(item);
        return collection;
    }
}
