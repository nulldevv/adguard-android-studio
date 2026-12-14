package N2;

/** ImportViewModel.kt */
public final class c {
    private c() {}

    public static final O2.j a(O2.j item, O2.m item2) {
        return N2.c.c(item, item2);
    }

    public static final String b(O2.j item) {
        return N2.c.d(item);
    }

    public static final O2.j c(O2.j item, O2.m item2) {
        item.h(item2);
        item.g(true);
        return item;
    }

    public static final String d(O2.j item) {
        O2.k item2 = item.e();
        Class type = item2.getClass();
        String text = type.getSimpleName();
        O2.m item3 = item.c();
        boolean flag = item.b();
        O2.c item4 = item.a();
        if (item4 == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ui=");
            stringBuilder.append(text);
            stringBuilder.append(", pending check=");
            stringBuilder.append((Object) item3);
            stringBuilder.append(", resume needed=");
            stringBuilder.append(flag);
            stringBuilder.append(", data to import=");
            stringBuilder.append(false);
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append("ui=");
        stringBuilder2.append(text);
        stringBuilder2.append(", pending check=");
        stringBuilder2.append((Object) item3);
        stringBuilder2.append(", resume needed=");
        stringBuilder2.append(flag);
        stringBuilder2.append(", data to import=");
        stringBuilder2.append(true);
        return stringBuilder2.toString();
    }
}
