package androidx.work;

import kotlin.jvm.internal.p;

/** InputMerger.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"},
    d2 = {"TAG", "", "fromClassName", "Landroidx/work/InputMerger;", "className", "work-runtime_release"},
    k = 2,
    mv = {1, 8, 0},
    xi = 48
)
public final class InputMergerKt {
    private InputMergerKt() {}

    private static final String TAG;

    static {
        String text = Logger.tagWithPrefix("InputMerger");
        p.e(text, "tagWithPrefix(\"InputMerger\")");
        TAG = text;
    }

    public static final InputMerger fromClassName(String className) {
        p.f(className, "className");

        try {
            Object value = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            p.d(value, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (InputMerger)value;
        } catch (Exception error) {
            Logger logger = Logger.get();
            String text = TAG;
            StringBuilder builder = new StringBuilder();
            builder.append("Trouble instantiating ");
            builder.append(className);
            logger.error(text, builder.toString(), error);
            return null;
        }
    }
}
