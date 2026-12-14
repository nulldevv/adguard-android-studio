package androidx.window.layout;

/** HardwareFoldingFeature.kt */
public final class HardwareFoldingFeature$Type {
    public static final androidx.window.layout.HardwareFoldingFeature$Type$Companion Companion;
    private static final androidx.window.layout.HardwareFoldingFeature$Type FOLD;
    private static final androidx.window.layout.HardwareFoldingFeature$Type HINGE;
    private final String description;

    static {
        androidx.window.layout.HardwareFoldingFeature$Type$Companion companion = new androidx.window.layout.HardwareFoldingFeature$Type$Companion((kotlin.jvm.internal.h) null);
        Companion = companion;
        androidx.window.layout.HardwareFoldingFeature$Type type = new androidx.window.layout.HardwareFoldingFeature$Type("FOLD");
        FOLD = type;
        androidx.window.layout.HardwareFoldingFeature$Type type2 = new androidx.window.layout.HardwareFoldingFeature$Type("HINGE");
        HINGE = type2;
    }

    private HardwareFoldingFeature$Type(String text) {
        this.description = text;
    }

    public static final androidx.window.layout.HardwareFoldingFeature$Type access$getFOLD$cp() {
        return androidx.window.layout.HardwareFoldingFeature$Type.FOLD;
    }

    public static final androidx.window.layout.HardwareFoldingFeature$Type access$getHINGE$cp() {
        return androidx.window.layout.HardwareFoldingFeature$Type.HINGE;
    }

    public String toString() {
        return this.description;
    }
}
