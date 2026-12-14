package F7;

/** BuiltInsPackageFragmentImpl.kt */
public final class c$a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final F7.c a(q7.c fqName, H7.n storageManager, R6.H module, java.io.InputStream inputStream, boolean flag) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        kotlin.jvm.internal.p.f((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.f((Object) module, "module");
        kotlin.jvm.internal.p.f((Object) inputStream, "inputStream");
        m6.n item = m7.c.a(inputStream);
        Object object = item.a();
        l7.m item2 = (l7.m) object;
        Object object2 = item.b();
        m7.a item3 = (m7.a) object2;
        if (item2 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Kotlin built-in definition format version is not supported: expected ");
            m7.a item4 = m7.a.h;
            stringBuilder.append((Object) item4);
            stringBuilder.append(", actual ");
            stringBuilder.append((Object) item3);
            stringBuilder.append(". Please update Kotlin");
            String text = stringBuilder.toString();
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text);
            throw unsupportedOperationException;
        }
        F7.c item5 = new F7.c(fqName, storageManager, module, item2, item3, flag, (kotlin.jvm.internal.h) null);
        return item5;
    }
}
