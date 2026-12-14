package W6;

/** RuntimeModuleData.kt */
public final class k$a {
    public k$a() {}

    public k$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final W6.k a(ClassLoader classLoader) {
        kotlin.jvm.internal.p.f((Object) classLoader, "classLoader");
        W6.g item = new W6.g(classLoader);
        j7.h$a item2 = j7.h.b;
        Class type = m6.E.class;
        ClassLoader classLoader2 = type.getClassLoader();
        kotlin.jvm.internal.p.e((Object) classLoader2, "getClassLoader(...)");
        W6.g item3 = new W6.g(classLoader2);
        W6.d item4 = new W6.d(classLoader);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("runtime module for ");
        stringBuilder.append((Object) classLoader);
        String text = stringBuilder.toString();
        W6.j item5 = W6.j.b;
        W6.l item6 = W6.l.a;
        j7.h$a$a item7 = item2.a((j7.r) item, (j7.r) item3, (a7.p) item4, text, (E7.r) item5, (g7.b) item6);
        j7.h item8 = item7.a();
        E7.k item9 = item8.a();
        j7.j item10 = item7.b();
        W6.a item11 = new W6.a(item10, item);
        return new W6.k(item9, item11, (kotlin.jvm.internal.h) null);
    }
}
