package lowered.androidx.core.text;

/** androidx.core.text.PrecomputedTextCompat$PrecomputedTextFutureTask */
public final class PrecomputedTextCompat$PrecomputedTextFutureTask {

    /** <init>(Landroidx/core/text/PrecomputedTextCompat$Params;Ljava/lang/CharSequence;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.text.PrecomputedTextCompat$PrecomputedTextFutureTask$PrecomputedTextCallback.$allocate();
        ((api.androidx.core.text.PrecomputedTextCompat$PrecomputedTextFutureTask$PrecomputedTextCallback) o0).$init(arg1, arg2);
        ((api.java.util.concurrent.FutureTask) self).$init(o0);
        return;
    }
}
