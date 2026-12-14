package N2;

/** ExperimentStorageImpl.kt */
public final class f$a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public static final h3.c a(N2.f$a item, int value) {
        return item.b(value);
    }

    public final h3.c b(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ab_assignment_");
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        h3.d item = new h3.d(text);
        return item;
    }
}
