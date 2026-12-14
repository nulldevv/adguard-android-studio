package i0;

/** IntegrationManagerImpl.kt */
public final class d$l extends kotlin.jvm.internal.r implements B6.o {
    public static final i0.d$l e;

    static {
        i0.d$l item = new i0.d$l();
        e = item;
    }

    public d$l() {
        super(3);
    }

    public final void a(String key, String typeName, RuntimeException error) {
        kotlin.jvm.internal.p.f((Object) key, "key");
        kotlin.jvm.internal.p.f((Object) typeName, "typeName");
        kotlin.jvm.internal.p.f((Object) error, "error");
        j2.b$b item = j2.b.l;
        F2.n item2 = i0.d.j2();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Failed to read \'");
        stringBuilder.append(key);
        stringBuilder.append("\' as ");
        stringBuilder.append(typeName);
        stringBuilder.append(" from bundle");
        String text = stringBuilder.toString();
        item2.warn(text, (Throwable) error);
    }

    public Object invoke(Object object, Object object2, Object object3) {
        String text = (String) object;
        String text2 = (String) object2;
        RuntimeException runtimeException = (RuntimeException) object3;
        this.a(text, text2, runtimeException);
        m6.E item = m6.E.a;
        return item;
    }
}
