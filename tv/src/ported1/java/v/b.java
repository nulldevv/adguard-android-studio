package v;

/** DistributionManagerImpl.kt */
public final class b implements v.a {
    public final t1.g a;

    public b(t1.g storage) {
        kotlin.jvm.internal.p.f((Object) storage, "storage");
        this.a = storage;
    }

    public boolean a() {
        t1.g item = this.a;
        Boolean item2 = item.a();
        if (item2 == null) {
            v.b$a item3 = v.b$a.a;
            return item3.b();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public boolean b() {
        t1.g item = this.a;
        Boolean item2 = item.b();
        if (item2 == null) {
            v.b$a item3 = v.b$a.a;
            return item3.a();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }
}
