package O7;

/** RuntimeModuleData.kt */
public final class k$a {
    public k$a() {}

    public k$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final O7.k a(ClassLoader classLoader) {
        kotlin.jvm.internal.p.g((Object) classLoader, "classLoader");
        O7.g item = new O7.g(classLoader);
        b8.h$a item2 = b8.h.b;
        Class type = e7.E.class;
        ClassLoader classLoader2 = type.getClassLoader();
        kotlin.jvm.internal.p.f((Object) classLoader2, "getClassLoader(...)");
        O7.g item3 = new O7.g(classLoader2);
        O7.d item4 = new O7.d(classLoader);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("runtime module for ");
        stringBuilder.append((Object) classLoader);
        String text = stringBuilder.toString();
        O7.j item5 = O7.j.b;
        O7.l item6 = O7.l.a;
        b8.h$a$a item7 = item2.a((b8.r) item, (b8.r) item3, (S7.p) item4, text, (w8.r) item5, (Y7.b) item6);
        b8.h item8 = item7.a();
        w8.k item9 = item8.a();
        b8.j item10 = item7.b();
        O7.a item11 = new O7.a(item10, item);
        return new O7.k(item9, item11, (kotlin.jvm.internal.h) null);
    }
}
