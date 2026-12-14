package x8;

/** BuiltInsPackageFragmentImpl.kt */
public final class c$a {
    public c$a() {}

    public c$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final x8.c a(i8.c fqName, z8.n storageManager, J7.H module, java.io.InputStream inputStream, boolean flag) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        kotlin.jvm.internal.p.g((Object) storageManager, "storageManager");
        kotlin.jvm.internal.p.g((Object) module, "module");
        kotlin.jvm.internal.p.g((Object) inputStream, "inputStream");
        e7.n item = e8.c.a(inputStream);
        Object object = item.a();
        d8.m item2 = (d8.m) object;
        Object object2 = item.b();
        e8.a item3 = (e8.a) object2;
        if (item2 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Kotlin built-in definition format version is not supported: expected ");
            e8.a item4 = e8.a.h;
            stringBuilder.append((Object) item4);
            stringBuilder.append(", actual ");
            stringBuilder.append((Object) item3);
            stringBuilder.append(". Please update Kotlin");
            String text = stringBuilder.toString();
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException(text);
            throw unsupportedOperationException;
        }
        x8.c item5 = new x8.c(fqName, storageManager, module, item2, item3, flag, (kotlin.jvm.internal.h) null);
        return item5;
    }
}
