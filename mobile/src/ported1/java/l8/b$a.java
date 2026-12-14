package l8;

/** ClassifierNamePolicy.kt */
public final class b$a implements l8.b {
    public static final l8.b$a a;

    static {
        l8.b$a item = new l8.b$a();
        a = item;
    }

    public b$a() {}

    public String a(J7.h classifier, l8.c renderer) {
        kotlin.jvm.internal.p.g((Object) classifier, "classifier");
        kotlin.jvm.internal.p.g((Object) renderer, "renderer");
        boolean flag = classifier instanceof J7.g0;
        if (!flag) {
            i8.d item = m8.f.m((J7.m) classifier);
            kotlin.jvm.internal.p.f((Object) item, "getFqName(...)");
            return renderer.u(item);
        }
        J7.g0 item2 = (J7.g0) classifier;
        i8.f item3 = ((J7.J) item2).getName();
        kotlin.jvm.internal.p.f((Object) item3, "getName(...)");
        return renderer.v(item3, false);
    }
}
