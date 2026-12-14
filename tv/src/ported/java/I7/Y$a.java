package I7;

/** TypeAliasExpander.kt */
public final class Y$a {
    public Y$a() {}

    public Y$a(kotlin.jvm.internal.h item) {
        this();
    }

    public static final void a(I7.Y$a item, int value, R6.f0 item2) {
        item.b(value, item2);
    }

    public final void b(int value, R6.f0 item) {
        if (value > 100) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Too deep recursion while expanding type alias ");
            q7.f item2 = ((R6.J) item).getName();
            stringBuilder.append((Object) item2);
            String text = stringBuilder.toString();
            AssertionError assertionError = new AssertionError((Object) text);
            throw assertionError;
        }
    }
}
