package androidx.window.layout;

/** FoldingFeature.kt */
public interface FoldingFeature extends androidx.window.layout.DisplayFeature {
    androidx.window.layout.FoldingFeature$OcclusionType getOcclusionType();

    androidx.window.layout.FoldingFeature$Orientation getOrientation();

    androidx.window.layout.FoldingFeature$State getState();

    boolean isSeparating();
}
