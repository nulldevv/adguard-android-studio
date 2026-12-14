package C4;

/** AbstractDialogPackager.kt */
public final class a$a extends kotlin.jvm.internal.r implements t7.a {
    public static final C4.a$a e;

    static {
        C4.a$a item = new C4.a$a();
        e = item;
    }

    public a$a() {
        super(0);
    }

    public final m3.L a() {
        v3.d item = v3.d.a;
        Class type = m3.N.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
        Object object = item.f((Object) kClass, (String) null);
        m3.N item2 = (m3.N) object;
        return item2.b("dialog-packager");
    }

    public Object invoke() {
        m3.L item = this.a();
        return item;
    }
}
