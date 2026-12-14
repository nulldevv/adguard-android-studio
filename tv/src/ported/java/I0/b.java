package I0;

/** PrivateBrowserManagerImpl.kt */
public final class b implements I0.a {
    public static final I0.b$b h;
    public static final F2.n i;
    public final android.content.Context c;
    public final t1.N d;
    public final m6.g e;
    public final Object f;
    public final I0.b$a g;

    static {
        I0.b$b item = new I0.b$b((kotlin.jvm.internal.h) null);
        h = item;
        F2.q item2 = F2.q.a;
        Class type = I0.a.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        F2.n item3 = item2.b(kClass);
        i = item3;
    }

    public b(android.content.Context context, t1.N storage) {
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.internal.p.f((Object) storage, "storage");
        this.c = context;
        this.d = storage;
        I0.b$c item = I0.b$c.e;
        m6.g item2 = m6.h.a((B6.a) item);
        this.e = item2;
        Object object = new Object();
        this.f = object;
        I0.b$a item3 = new I0.b$a();
        this.g = item3;
    }

    public boolean O0() {
        t1.N item = this.d;
        Boolean item2 = item.b();
        if (item2 == null) {
            I0.b$a item3 = this.g;
            return item3.a();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public Object P1() {
        Z.b item = this.z0();
        return item;
    }

    public boolean R1() {
        t1.N item = this.d;
        Boolean item2 = item.e();
        if (item2 == null) {
            I0.b$a item3 = this.g;
            return item3.b();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public int S1() {
        t1.N item = this.d;
        Integer integer = item.g();
        if (integer == null) {
            I0.b$a item2 = this.g;
            return item2.c();
        }
        int value = integer.intValue();
        return value;
    }

    public boolean T1() {
        t1.N item = this.d;
        Boolean item2 = item.d();
        if (item2 == null) {
            I0.b$a item3 = this.g;
            return item3.d();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public boolean U1() {
        t1.N item = this.d;
        Boolean item2 = item.a();
        if (item2 == null) {
            I0.b$a item3 = this.g;
            return item3.f();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public com.adguard.android.model.private_browser.SearchEngine V1() {
        t1.N item = this.d;
        com.adguard.android.model.private_browser.SearchEngine searchEngine = item.c();
        if (searchEngine != null) {
            return searchEngine;
        }
        I0.b$a item2 = this.g;
        return item2.e();
    }

    public boolean W1() {
        t1.N item = this.d;
        Boolean item2 = item.f();
        if (item2 == null) {
            I0.b$a item3 = this.g;
            return item3.g();
        }
        boolean flag = item2.booleanValue();
        return flag;
    }

    public Z.b z0() {
        com.adguard.android.model.private_browser.SearchEngine searchEngine = this.V1();
        boolean flag = this.O0();
        Boolean item = Boolean.valueOf(flag);
        boolean flag2 = this.W1();
        Boolean item2 = Boolean.valueOf(flag2);
        boolean flag3 = this.U1();
        Boolean item3 = Boolean.valueOf(flag3);
        boolean flag4 = this.T1();
        Boolean item4 = Boolean.valueOf(flag4);
        int value = this.S1();
        Integer integer = Integer.valueOf(value);
        boolean flag5 = this.R1();
        Boolean item5 = Boolean.valueOf(flag5);
        Z.b item6 = new Z.b(searchEngine, item, item2, item3, item4, integer, item5);
        return item6;
    }
}
