package K3;

/** ExperimentStorageImpl.kt */
public final class f$a {
    public f$a() {}

    public f$a(kotlin.jvm.internal.h item) {
        this();
    }

    public static final e4.c a(K3.f$a item, int value) {
        return item.b(value);
    }

    public final e4.c b(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ab_assignment_");
        stringBuilder.append(value);
        String text = stringBuilder.toString();
        e4.d item = new e4.d(text);
        return item;
    }
}
