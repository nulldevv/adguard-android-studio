package androidx.window.layout;

/** FoldingFeature.kt */
public final class FoldingFeature$Orientation {
    public static final androidx.window.layout.FoldingFeature$Orientation$Companion Companion;
    public static final androidx.window.layout.FoldingFeature$Orientation HORIZONTAL;
    public static final androidx.window.layout.FoldingFeature$Orientation VERTICAL;
    private final String description;

    static {
        androidx.window.layout.FoldingFeature$Orientation$Companion companion = new androidx.window.layout.FoldingFeature$Orientation$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
        androidx.window.layout.FoldingFeature$Orientation orientation = new androidx.window.layout.FoldingFeature$Orientation("VERTICAL");
        VERTICAL = orientation;
        androidx.window.layout.FoldingFeature$Orientation orientation2 = new androidx.window.layout.FoldingFeature$Orientation("HORIZONTAL");
        HORIZONTAL = orientation2;
    }

    private FoldingFeature$Orientation(String text) {
        this.description = text;
    }

    public String toString() {
        return this.description;
    }
}
