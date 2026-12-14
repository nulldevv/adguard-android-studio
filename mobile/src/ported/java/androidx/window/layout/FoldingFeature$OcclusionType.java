package androidx.window.layout;

/** FoldingFeature.kt */
public final class FoldingFeature$OcclusionType {
    public static final androidx.window.layout.FoldingFeature$OcclusionType$Companion Companion;
    public static final androidx.window.layout.FoldingFeature$OcclusionType FULL;
    public static final androidx.window.layout.FoldingFeature$OcclusionType NONE;
    private final String description;

    static {
        androidx.window.layout.FoldingFeature$OcclusionType$Companion companion = new androidx.window.layout.FoldingFeature$OcclusionType$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
        androidx.window.layout.FoldingFeature$OcclusionType occlusionType = new androidx.window.layout.FoldingFeature$OcclusionType("NONE");
        NONE = occlusionType;
        androidx.window.layout.FoldingFeature$OcclusionType occlusionType2 = new androidx.window.layout.FoldingFeature$OcclusionType("FULL");
        FULL = occlusionType2;
    }

    private FoldingFeature$OcclusionType(String text) {
        this.description = text;
    }

    public String toString() {
        return this.description;
    }
}
