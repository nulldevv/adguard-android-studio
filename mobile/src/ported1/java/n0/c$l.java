package n0;

/** IntegrationManagerImpl.kt */
public final class c$l extends kotlin.jvm.internal.r implements t7.o {
    public static final n0.c$l e;

    static {
        n0.c$l item = new n0.c$l();
        e = item;
    }

    public c$l() {
        super(3);
    }

    public final void a(String key, String typeName, RuntimeException error) {
        kotlin.jvm.internal.p.g((Object) key, "key");
        kotlin.jvm.internal.p.g((Object) typeName, "typeName");
        kotlin.jvm.internal.p.g((Object) error, "error");
        e3.b$b item = e3.b.l;
        C3.n item2 = n0.c.Ab();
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
        e7.E item = e7.E.a;
        return item;
    }
}
