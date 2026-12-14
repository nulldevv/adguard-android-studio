package J7;

/** InvalidModuleException.kt */
public final class B {
    public static final J7.G a;

    private B() {}

    static {
        J7.G item = new J7.G("InvalidModuleNotifier");
        a = item;
    }

    public static final void a(J7.H item) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        J7.G item2 = J7.B.a;
        Object object = item.A(item2);
        J7.C item3 = (J7.C) object;
        if (item3 == null) {
            if (0 == 0) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Accessing invalid module descriptor ");
                stringBuilder.append((Object) item);
                String text = stringBuilder.toString();
                J7.A item4 = new J7.A(text);
                throw item4;
            }
            return;
        }
        item3.a(item);
        e7.E item5 = e7.E.a;
        if (item5 == null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Accessing invalid module descriptor ");
            stringBuilder2.append((Object) item);
            String text2 = stringBuilder2.toString();
            J7.A item6 = new J7.A(text2);
            throw item6;
        }
    }
}
