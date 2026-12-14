package l8;

/** ClassifierNamePolicy.kt */
public final class b$c implements l8.b {
    public static final l8.b$c a;

    static {
        l8.b$c item = new l8.b$c();
        a = item;
    }

    public b$c() {}

    public String a(J7.h classifier, l8.c renderer) {
        kotlin.jvm.internal.p.g((Object) classifier, "classifier");
        kotlin.jvm.internal.p.g((Object) renderer, "renderer");
        return this.b(classifier);
    }

    public final String b(J7.h item) {
        i8.f item2 = ((J7.J) item).getName();
        kotlin.jvm.internal.p.f((Object) item2, "getName(...)");
        String text = l8.n.b(item2);
        boolean flag = item instanceof J7.g0;
        if (!flag) {
            J7.m item3 = ((J7.n) item).b();
            kotlin.jvm.internal.p.f((Object) item3, "getContainingDeclaration(...)");
            String text2 = this.c(item3);
            if (text2 == null) {
                return text;
            }
            boolean flag2 = kotlin.jvm.internal.p.b((Object) text2, (Object) "");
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

    public final String c(J7.m item) {
        boolean flag = item instanceof J7.e;
        if (!flag) {
            boolean flag2 = item instanceof J7.L;
            if (!flag2) {
                return null;
            }
            J7.L item2 = (J7.L) item;
            i8.c item3 = item2.d();
            i8.d item4 = item3.j();
            kotlin.jvm.internal.p.f((Object) item4, "toUnsafe(...)");
            String text = l8.n.a(item4);
            return text;
        }
        J7.h item5 = (J7.h) item;
        String text2 = this.b(item5);
        return text2;
    }
}
