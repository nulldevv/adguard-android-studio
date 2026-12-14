package androidx.activity.result.contract;

/** ActivityResultContracts.kt */
public final class ActivityResultContracts$PickMultipleVisualMedia$Companion {
    private ActivityResultContracts$PickMultipleVisualMedia$Companion() {}

    public ActivityResultContracts$PickMultipleVisualMedia$Companion(kotlin.jvm.internal.h item) {
        this();
    }

    public final int getMaxItems$activity_release() {
        androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$Companion companion = androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia.Companion;
        boolean flag = companion.isSystemPickerAvailable$activity_release();
        if (!flag) {
            return 0x7fffffff;
        }
        int value = b.a.a();
        return value;
    }
}
