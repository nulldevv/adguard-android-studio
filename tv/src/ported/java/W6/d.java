package W6;

/** ReflectJavaClassFinder.kt */
public final class d implements a7.p {
    public final ClassLoader a;

    public d(ClassLoader classLoader) {
        kotlin.jvm.internal.p.f((Object) classLoader, "classLoader");
        this.a = classLoader;
    }

    public java.util.Set a(q7.c packageFqName) {
        kotlin.jvm.internal.p.f((Object) packageFqName, "packageFqName");
        return null;
    }

    public h7.g b(a7.p$a request) {
        kotlin.jvm.internal.p.f((Object) request, "request");
        q7.b item = request.a();
        q7.c item2 = item.h();
        kotlin.jvm.internal.p.e((Object) item2, "getPackageFqName(...)");
        q7.c item3 = item.i();
        String text = item3.b();
        kotlin.jvm.internal.p.e((Object) text, "asString(...)");
        String text2 = V7.o.D(text, (char) 46, (char) 36, false, 4, (Object) null);
        boolean flag = item2.d();
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            String text3 = item2.b();
            stringBuilder.append(text3);
            stringBuilder.append((char) 46);
            stringBuilder.append(text2);
            String text4 = stringBuilder.toString();
            ClassLoader classLoader = this.a;
            Class type = W6.e.a(classLoader, text4);
            if (type == null) {
                return null;
            }
            X6.l item4 = new X6.l(type);
            return item4;
        }
        ClassLoader classLoader2 = this.a;
        Class type2 = W6.e.a(classLoader2, text2);
        if (type2 == null) {
            return null;
        }
        X6.l item5 = new X6.l(type2);
        return item5;
    }

    public h7.u c(q7.c fqName, boolean flag) {
        kotlin.jvm.internal.p.f((Object) fqName, "fqName");
        X6.w item = new X6.w(fqName);
        return item;
    }
}
