package W6;

/** ReflectKotlinClassFinder.kt */
public final class g implements j7.r {
    public final ClassLoader a;
    public final F7.d b;

    public g(ClassLoader classLoader) {
        kotlin.jvm.internal.p.f((Object) classLoader, "classLoader");
        this.a = classLoader;
        F7.d item = new F7.d();
        this.b = item;
    }

    public j7.r$a a(q7.b classId, p7.e jvmMetadataVersion) {
        kotlin.jvm.internal.p.f((Object) classId, "classId");
        kotlin.jvm.internal.p.f((Object) jvmMetadataVersion, "jvmMetadataVersion");
        String text = W6.h.a(classId);
        return this.d(text);
    }

    public j7.r$a b(h7.g javaClass, p7.e jvmMetadataVersion) {
        kotlin.jvm.internal.p.f((Object) javaClass, "javaClass");
        kotlin.jvm.internal.p.f((Object) jvmMetadataVersion, "jvmMetadataVersion");
        q7.c item = javaClass.d();
        if (item == null) {
            return null;
        }
        String text = item.b();
        if (text != null) {
            return this.d(text);
        }
        return null;
    }

    public java.io.InputStream c(q7.c packageFqName) {
        kotlin.jvm.internal.p.f((Object) packageFqName, "packageFqName");
        q7.f item = O6.k.x;
        boolean flag = packageFqName.i(item);
        if (flag) {
            F7.d item2 = this.b;
            F7.a item3 = F7.a.r;
            String text = item3.r(packageFqName);
            return item2.a(text);
        }
        return null;
    }

    public final j7.r$a d(String text) {
        ClassLoader classLoader = this.a;
        Class type = W6.e.a(classLoader, text);
        if (type == null) {
            return null;
        }
        W6.f$a item = W6.f.c;
        W6.f item2 = item.a(type);
        if (item2 == null) {
            return null;
        }
        j7.r$a$b item3 = new j7.r$a$b((j7.t) item2, (byte[]) null, 2, (kotlin.jvm.internal.h) null);
        return item3;
    }
}
