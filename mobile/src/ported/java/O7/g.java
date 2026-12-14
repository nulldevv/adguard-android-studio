package O7;

/** ReflectKotlinClassFinder.kt */
public final class g implements b8.r {
    public final ClassLoader a;
    public final x8.d b;

    public g(ClassLoader classLoader) {
        kotlin.jvm.internal.p.g((Object) classLoader, "classLoader");
        this.a = classLoader;
        x8.d item = new x8.d();
        this.b = item;
    }

    public b8.r$a a(Z7.g javaClass, h8.e jvmMetadataVersion) {
        kotlin.jvm.internal.p.g((Object) javaClass, "javaClass");
        kotlin.jvm.internal.p.g((Object) jvmMetadataVersion, "jvmMetadataVersion");
        i8.c item = javaClass.d();
        if (item == null) {
            return null;
        }
        String text = item.b();
        if (text != null) {
            return this.d(text);
        }
        return null;
    }

    public b8.r$a b(i8.b classId, h8.e jvmMetadataVersion) {
        kotlin.jvm.internal.p.g((Object) classId, "classId");
        kotlin.jvm.internal.p.g((Object) jvmMetadataVersion, "jvmMetadataVersion");
        String text = O7.h.a(classId);
        return this.d(text);
    }

    public java.io.InputStream c(i8.c packageFqName) {
        kotlin.jvm.internal.p.g((Object) packageFqName, "packageFqName");
        i8.f item = G7.k.x;
        boolean flag = packageFqName.i(item);
        if (flag) {
            x8.d item2 = this.b;
            x8.a item3 = x8.a.r;
            String text = item3.r(packageFqName);
            return item2.a(text);
        }
        return null;
    }

    public final b8.r$a d(String text) {
        ClassLoader classLoader = this.a;
        Class type = O7.e.a(classLoader, text);
        if (type == null) {
            return null;
        }
        O7.f$a item = O7.f.c;
        O7.f item2 = item.a(type);
        if (item2 == null) {
            return null;
        }
        b8.r$a$b item3 = new b8.r$a$b((b8.t) item2, (byte[]) null, 2, (kotlin.jvm.internal.h) null);
        return item3;
    }
}
