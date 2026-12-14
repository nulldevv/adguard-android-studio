package androidx.activity.result.contract;

/** ActivityResultContracts.kt */
public final class ActivityResultContracts$PickVisualMedia$SingleMimeType implements androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType {
    private final String mimeType;

    public ActivityResultContracts$PickVisualMedia$SingleMimeType(String mimeType) {
        kotlin.jvm.internal.p.g((Object) mimeType, "mimeType");
        this.mimeType = mimeType;
    }

    public final String getMimeType() {
        return this.mimeType;
    }
}
