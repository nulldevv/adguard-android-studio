package androidx.window.layout;

/** FoldingFeature.kt */
public final class FoldingFeature$State {
    public static final androidx.window.layout.FoldingFeature$State$Companion Companion;
    public static final androidx.window.layout.FoldingFeature$State FLAT;
    public static final androidx.window.layout.FoldingFeature$State HALF_OPENED;
    private final String description;

    static {
        androidx.window.layout.FoldingFeature$State$Companion companion = new androidx.window.layout.FoldingFeature$State$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
        androidx.window.layout.FoldingFeature$State state = new androidx.window.layout.FoldingFeature$State("FLAT");
        FLAT = state;
        androidx.window.layout.FoldingFeature$State state2 = new androidx.window.layout.FoldingFeature$State("HALF_OPENED");
        HALF_OPENED = state2;
    }

    private FoldingFeature$State(String text) {
        this.description = text;
    }

    public String toString() {
        return this.description;
    }
}
