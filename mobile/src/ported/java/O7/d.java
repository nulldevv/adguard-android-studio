package O7;

/** ReflectJavaClassFinder.kt */
public final class d implements S7.p {
    public final ClassLoader a;

    public d(ClassLoader classLoader) {
        kotlin.jvm.internal.p.g((Object) classLoader, "classLoader");
        this.a = classLoader;
    }

    public Z7.g a(S7.p$a request) {
        kotlin.jvm.internal.p.g((Object) request, "request");
        i8.b item = request.a();
        i8.c item2 = item.h();
        kotlin.jvm.internal.p.f((Object) item2, "getPackageFqName(...)");
        i8.c item3 = item.i();
        String text = item3.b();
        kotlin.jvm.internal.p.f((Object) text, "asString(...)");
        String text2 = N8.o.D(text, (char) 46, (char) 36, false, 4, (Object) null);
        boolean flag = item2.d();
        if (!flag) {
            StringBuilder stringBuilder = new StringBuilder();
            String text3 = item2.b();
            stringBuilder.append(text3);
            stringBuilder.append((char) 46);
            stringBuilder.append(text2);
            String text4 = stringBuilder.toString();
            ClassLoader classLoader = this.a;
            Class type = O7.e.a(classLoader, text4);
            if (type == null) {
                return null;
            }
            P7.l item4 = new P7.l(type);
            return item4;
        }
        ClassLoader classLoader2 = this.a;
        Class type2 = O7.e.a(classLoader2, text2);
        if (type2 == null) {
            return null;
        }
        P7.l item5 = new P7.l(type2);
        return item5;
    }

    public java.util.Set b(i8.c packageFqName) {
        kotlin.jvm.internal.p.g((Object) packageFqName, "packageFqName");
        return null;
    }

    public Z7.u c(i8.c fqName, boolean flag) {
        kotlin.jvm.internal.p.g((Object) fqName, "fqName");
        P7.w item = new P7.w(fqName);
        return item;
    }
}
