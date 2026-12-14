package androidx.window.layout;

/** HardwareFoldingFeature.kt */
public final class HardwareFoldingFeature$Companion {
    private HardwareFoldingFeature$Companion() {}

    public HardwareFoldingFeature$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final void validateFeatureBounds$window_release(androidx.window.core.Bounds bounds) {
        kotlin.jvm.internal.p.g((Object) bounds, "bounds");
        int value = bounds.getWidth();
        if (value != 0) {
            int value2 = bounds.getLeft();
            if (value2 == 0) {
                return;
            }
            int value3 = bounds.getTop();
            if (value3 != 0) {
                String text = "Bounding rectangle must start at the top or left window edge for folding features".toString();
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
                throw illegalArgumentException;
            }
            return;
        }
        int value4 = bounds.getHeight();
        if (value4 == 0) {
            String text2 = "Bounds must be non zero".toString();
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException(text2);
            throw illegalArgumentException2;
        }
        int value5 = bounds.getLeft();
        if (value5 == 0) {
            return;
        }
        int value6 = bounds.getTop();
        if (value6 != 0) {
            String text3 = "Bounding rectangle must start at the top or left window edge for folding features".toString();
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException(text3);
            throw illegalArgumentException3;
        }
    }
}
