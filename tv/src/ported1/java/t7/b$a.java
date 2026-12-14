package t7;

/** ClassifierNamePolicy.kt */
public final class b$a implements t7.b {
    public static final t7.b$a a;

    static {
        t7.b$a item = new t7.b$a();
        a = item;
    }

    public b$a() {}

    public String a(R6.h classifier, t7.c renderer) {
        kotlin.jvm.internal.p.f((Object) classifier, "classifier");
        kotlin.jvm.internal.p.f((Object) renderer, "renderer");
        boolean flag = classifier instanceof R6.g0;
        if (!flag) {
            q7.d item = u7.f.m((R6.m) classifier);
            kotlin.jvm.internal.p.e((Object) item, "getFqName(...)");
            return renderer.u(item);
        }
        R6.g0 item2 = (R6.g0) classifier;
        q7.f item3 = ((R6.J) item2).getName();
        kotlin.jvm.internal.p.e((Object) item3, "getName(...)");
        return renderer.v(item3, false);
    }
}
