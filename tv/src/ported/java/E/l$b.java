package E;

/** FilteringLogManager.kt */
public final class l$b {
    public final java.util.Set a;
    public final java.util.Set b;
    public final java.util.Set c;
    public final java.util.Set d;
    public final java.util.Set e;
    public final java.util.Set f;

    public l$b() {
        u6.a item = E.g.getEntries();
        java.util.Set set = n6.q.d1((Iterable) item);
        this.a = set;
        u6.a item2 = E.f.getEntries();
        java.util.Set set2 = n6.q.d1((Iterable) item2);
        this.b = set2;
        u6.a item3 = E.e.getEntries();
        java.util.Set set3 = n6.q.d1((Iterable) item3);
        this.c = set3;
        Class type = i2.a.class;
        java.util.EnumSet enumSet = java.util.EnumSet.allOf(type);
        i2.a item4 = i2.a.ANY;
        ((java.util.AbstractCollection) enumSet).remove((Object) item4);
        kotlin.jvm.internal.p.e((Object) enumSet, "apply(...)");
        this.d = enumSet;
        java.util.Set set4 = n6.V.d();
        this.e = set4;
        java.util.Set set5 = n6.V.d();
        this.f = set5;
    }
}
