package A2;

import kotlin.jvm.internal.p;

/** EnumExtensions.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0014\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a;\u0010\u0005\u001a\u00020\u0004\"\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00002\u0012\u0010\u0003\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0002\"\u00028\u0000\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"},
    d2 = {"", "E", "", "values", "", "a", "(Ljava/lang/Enum;[Ljava/lang/Enum;)Z", "common_release"},
    k = 2,
    mv = {1, 9, 0}
)
public final class k {
    private k() {}

    public static final boolean a(Enum value, Enum... values) {
        p.f(value, "<this>");
        p.f(values, "values");
        int number = values.length;

        for (int index = 0; index < number; index++) {
            if (p.a(value, values[index])) {
                return true;
            }
        }

        return false;
    }
}
