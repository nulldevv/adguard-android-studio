package androidx.window.layout;

/** HardwareFoldingFeature.kt */
public final class HardwareFoldingFeature implements androidx.window.layout.FoldingFeature {
    public static final androidx.window.layout.HardwareFoldingFeature$Companion Companion;
    private final androidx.window.core.Bounds featureBounds;
    private final androidx.window.layout.FoldingFeature$State state;
    private final androidx.window.layout.HardwareFoldingFeature$Type type;

    static {
        androidx.window.layout.HardwareFoldingFeature$Companion companion = new androidx.window.layout.HardwareFoldingFeature$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
    }

    public HardwareFoldingFeature(androidx.window.core.Bounds featureBounds, androidx.window.layout.HardwareFoldingFeature$Type type, androidx.window.layout.FoldingFeature$State state) {
        kotlin.jvm.internal.p.g((Object) featureBounds, "featureBounds");
        kotlin.jvm.internal.p.g((Object) type, "type");
        kotlin.jvm.internal.p.g((Object) state, "state");
        this.featureBounds = featureBounds;
        this.type = type;
        this.state = state;
        androidx.window.layout.HardwareFoldingFeature$Companion companion = androidx.window.layout.HardwareFoldingFeature.Companion;
        companion.validateFeatureBounds$window_release(featureBounds);
    }

    public boolean equals(Object object) {
        if (this != object) {
            if (object != null) {
                Class type = object.getClass();
                Class type2 = androidx.window.layout.HardwareFoldingFeature.class;
                boolean flag = kotlin.jvm.internal.p.b((Object) type2, (Object) type);
                if (flag) {
                    if (object == null) {
                        NullPointerException nullPointerException = new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
                        throw nullPointerException;
                    }
                    androidx.window.layout.HardwareFoldingFeature hardwareFoldingFeature = (androidx.window.layout.HardwareFoldingFeature) object;
                    androidx.window.core.Bounds bounds = this.featureBounds;
                    androidx.window.core.Bounds bounds2 = hardwareFoldingFeature.featureBounds;
                    boolean flag2 = kotlin.jvm.internal.p.b((Object) bounds, (Object) bounds2);
                    if (flag2) {
                        androidx.window.layout.HardwareFoldingFeature$Type type3 = this.type;
                        androidx.window.layout.HardwareFoldingFeature$Type type4 = hardwareFoldingFeature.type;
                        boolean flag3 = kotlin.jvm.internal.p.b((Object) type3, (Object) type4);
                        if (flag3) {
                            androidx.window.layout.FoldingFeature$State state = this.getState();
                            androidx.window.layout.FoldingFeature$State state2 = hardwareFoldingFeature.getState();
                            boolean flag4 = kotlin.jvm.internal.p.b((Object) state, (Object) state2);
                            if (flag4) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            Class type5 = androidx.window.layout.HardwareFoldingFeature.class;
            boolean flag5 = kotlin.jvm.internal.p.b((Object) type5, (Object) null);
            if (flag5) {
                if (object == null) {
                    NullPointerException nullPointerException2 = new NullPointerException("null cannot be cast to non-null type androidx.window.layout.HardwareFoldingFeature");
                    throw nullPointerException2;
                }
                androidx.window.layout.HardwareFoldingFeature hardwareFoldingFeature2 = (androidx.window.layout.HardwareFoldingFeature) object;
                androidx.window.core.Bounds bounds3 = this.featureBounds;
                androidx.window.core.Bounds bounds4 = hardwareFoldingFeature2.featureBounds;
                boolean flag6 = kotlin.jvm.internal.p.b((Object) bounds3, (Object) bounds4);
                if (flag6) {
                    androidx.window.layout.HardwareFoldingFeature$Type type6 = this.type;
                    androidx.window.layout.HardwareFoldingFeature$Type type7 = hardwareFoldingFeature2.type;
                    boolean flag7 = kotlin.jvm.internal.p.b((Object) type6, (Object) type7);
                    if (flag7) {
                        androidx.window.layout.FoldingFeature$State state3 = this.getState();
                        androidx.window.layout.FoldingFeature$State state4 = hardwareFoldingFeature2.getState();
                        boolean flag8 = kotlin.jvm.internal.p.b((Object) state3, (Object) state4);
                        if (flag8) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public android.graphics.Rect getBounds() {
        androidx.window.core.Bounds bounds = this.featureBounds;
        return bounds.toRect();
    }

    public androidx.window.layout.FoldingFeature$OcclusionType getOcclusionType() {
        androidx.window.core.Bounds bounds = this.featureBounds;
        int value = bounds.getWidth();
        if (value == 0) {
            return androidx.window.layout.FoldingFeature$OcclusionType.NONE;
        }
        androidx.window.core.Bounds bounds2 = this.featureBounds;
        int value2 = bounds2.getHeight();
        if (value2 != 0) {
            androidx.window.layout.FoldingFeature$OcclusionType occlusionType = androidx.window.layout.FoldingFeature$OcclusionType.FULL;
            return occlusionType;
        }
        return androidx.window.layout.FoldingFeature$OcclusionType.NONE;
    }

    public androidx.window.layout.FoldingFeature$Orientation getOrientation() {
        androidx.window.core.Bounds bounds = this.featureBounds;
        int value = bounds.getWidth();
        androidx.window.core.Bounds bounds2 = this.featureBounds;
        int value2 = bounds2.getHeight();
        if (value <= value2) {
            return androidx.window.layout.FoldingFeature$Orientation.VERTICAL;
        }
        androidx.window.layout.FoldingFeature$Orientation orientation = androidx.window.layout.FoldingFeature$Orientation.HORIZONTAL;
        return orientation;
    }

    public androidx.window.layout.FoldingFeature$State getState() {
        return this.state;
    }

    public final androidx.window.layout.HardwareFoldingFeature$Type getType$window_release() {
        return this.type;
    }

    public int hashCode() {
        androidx.window.core.Bounds bounds = this.featureBounds;
        int value = bounds.hashCode();
        int value2 = (value * 31);
        androidx.window.layout.HardwareFoldingFeature$Type type2 = this.type;
        int value3 = type2.hashCode();
        int value4 = (value2 + value3);
        int value5 = (value4 * 31);
        androidx.window.layout.FoldingFeature$State state = this.getState();
        int value6 = state.hashCode();
        return (value5 + value6);
    }

    public boolean isSeparating() {
        androidx.window.layout.HardwareFoldingFeature$Type type2 = this.type;
        androidx.window.layout.HardwareFoldingFeature$Type$Companion companion = androidx.window.layout.HardwareFoldingFeature$Type.Companion;
        androidx.window.layout.HardwareFoldingFeature$Type type3 = companion.getHINGE();
        boolean flag = kotlin.jvm.internal.p.b((Object) type2, (Object) type3);
        if (!flag) {
            androidx.window.layout.HardwareFoldingFeature$Type type4 = this.type;
            androidx.window.layout.HardwareFoldingFeature$Type type5 = companion.getFOLD();
            boolean flag2 = kotlin.jvm.internal.p.b((Object) type4, (Object) type5);
            if (!flag2) {
                return false;
            }
            androidx.window.layout.FoldingFeature$State state = this.getState();
            androidx.window.layout.FoldingFeature$State state2 = androidx.window.layout.FoldingFeature$State.HALF_OPENED;
            boolean flag3 = kotlin.jvm.internal.p.b((Object) state, (Object) state2);
            if (!flag3) {
                return false;
            }
            return true;
        }
        return true;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        Class type = androidx.window.layout.HardwareFoldingFeature.class;
        String text = type.getSimpleName();
        stringBuilder.append((Object) text);
        stringBuilder.append(" { ");
        androidx.window.core.Bounds bounds = this.featureBounds;
        stringBuilder.append((Object) bounds);
        stringBuilder.append(", type=");
        androidx.window.layout.HardwareFoldingFeature$Type type2 = this.type;
        stringBuilder.append((Object) type2);
        stringBuilder.append(", state=");
        androidx.window.layout.FoldingFeature$State state = this.getState();
        stringBuilder.append((Object) state);
        stringBuilder.append(" }");
        return stringBuilder.toString();
    }
}
