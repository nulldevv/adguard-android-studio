package S8;

/** Emitters.kt */
@kotlin.Metadata(
    d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"},
    d2 = {"LS8/f;", "Le7/E;", "a", "(LS8/f;)V", "kotlinx-coroutines-core"},
    k = 5,
    mv = {1, 8, 0},
    xs = "kotlinx/coroutines/flow/FlowKt"
)
public final class l {
    private l() {}

    public static final void a(f value) {
        if (value instanceof B) {
            throw propagate(((B)value).e);
        }
    }

    // Match the Android signature while preserving the original exception object.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(Throwable failure) throws T {
        throw (T) failure;
    }
}
