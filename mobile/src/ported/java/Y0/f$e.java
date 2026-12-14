package Y0;

/** ProtectionSettingsManagerImpl.kt */
public final class f$e extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public static final Y0.f$e e;

    static {
        Y0.f$e item = new Y0.f$e();
        e = item;
    }

    public f$e() {
        super(1);
    }

    public final Boolean invoke(String it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        G5.e item = G5.e.n;
        boolean flag = G5.f.f((G5.f) item, it, false, 2, (Object) null);
        if (flag) {
            return Boolean.valueOf(true);
        }
        boolean flag2 = G5.f.i((G5.f) item, it, false, 2, (Object) null);
        if (!flag2) {
            return Boolean.valueOf(false);
        }
        return Boolean.valueOf(true);
    }

    public Object invoke(Object object) {
        String text = (String) object;
        Boolean item = this.invoke(text);
        return item;
    }
}
