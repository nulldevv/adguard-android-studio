package o1;

/** PersistentFilteringPermissionsBundle.kt */
public final class m$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final o1.m$b e;

    static {
        o1.m$b item = new o1.m$b();
        e = item;
    }

    public m$b() {
        super(2);
    }

    public final void a(f3.b arrayView, String packageName) {
        kotlin.jvm.internal.p.f((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.f((Object) packageName, "packageName");
        arrayView.d(packageName);
    }

    public Object invoke(Object object, Object object2) {
        f3.b item = (f3.b) object;
        String text = (String) object2;
        this.a(item, text);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
