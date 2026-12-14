package L1;

/** PersistentFilteringPermissionsBundle_N93_3707ec4543.kt */
public final class C$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public static final L1.C$b e;

    static {
        L1.C$b item = new L1.C$b();
        e = item;
    }

    public C$b() {
        super(2);
    }

    public final void a(c4.b arrayView, String packageName) {
        kotlin.jvm.internal.p.g((Object) arrayView, "arrayView");
        kotlin.jvm.internal.p.g((Object) packageName, "packageName");
        arrayView.g(packageName);
    }

    public Object invoke(Object object, Object object2) {
        c4.b item = (c4.b) object;
        String text = (String) object2;
        this.a(item, text);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
