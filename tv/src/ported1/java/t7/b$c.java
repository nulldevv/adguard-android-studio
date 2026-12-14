package t7;

/** ClassifierNamePolicy.kt */
public final class b$c implements t7.b {
    public static final t7.b$c a;

    static {
        t7.b$c item = new t7.b$c();
        a = item;
    }

    public b$c() {}

    public String a(R6.h classifier, t7.c renderer) {
        kotlin.jvm.internal.p.f((Object) classifier, "classifier");
        kotlin.jvm.internal.p.f((Object) renderer, "renderer");
        return this.b(classifier);
    }

    public final String b(R6.h item) {
        q7.f item2 = ((R6.J) item).getName();
        kotlin.jvm.internal.p.e((Object) item2, "getName(...)");
        String text = t7.n.b(item2);
        boolean flag = item instanceof R6.g0;
        if (!flag) {
            R6.m item3 = ((R6.n) item).b();
            kotlin.jvm.internal.p.e((Object) item3, "getContainingDeclaration(...)");
            String text2 = this.c(item3);
            if (text2 == null) {
                return text;
            }
            boolean flag2 = kotlin.jvm.internal.p.a((Object) text2, (Object) "");
            if (flag2) {
                return text;
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(text2);
            stringBuilder.append((char) 46);
            stringBuilder.append(text);
            return stringBuilder.toString();
        }
        return text;
    }

    public final String c(R6.m item) {
        boolean flag = item instanceof R6.e;
        if (!flag) {
            boolean flag2 = item instanceof R6.L;
            if (!flag2) {
                return null;
            }
            R6.L item2 = (R6.L) item;
            q7.c item3 = item2.d();
            q7.d item4 = item3.j();
            kotlin.jvm.internal.p.e((Object) item4, "toUnsafe(...)");
            String text = t7.n.a(item4);
            return text;
        }
        R6.h item5 = (R6.h) item;
        String text2 = this.b(item5);
        return text2;
    }
}
