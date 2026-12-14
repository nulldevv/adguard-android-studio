package R6;

/** InvalidModuleException.kt */
public final class B {
    public static final R6.G a;

    private B() {}

    static {
        R6.G item = new R6.G("InvalidModuleNotifier");
        a = item;
    }

    public static final void a(R6.H item) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        R6.G item2 = R6.B.a;
        Object object = item.w(item2);
        R6.C item3 = (R6.C) object;
        if (item3 == null) {
            if (0 == 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Accessing invalid module descriptor ");
                stringBuilder.append((Object) item);
                String text = stringBuilder.toString();
                R6.A item4 = new R6.A(text);
                throw item4;
            }
            return;
        }
        item3.a(item);
        m6.E item5 = m6.E.a;
        if (item5 == null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Accessing invalid module descriptor ");
            stringBuilder2.append((Object) item);
            String text2 = stringBuilder2.toString();
            R6.A item6 = new R6.A(text2);
            throw item6;
        }
    }
}
