package androidx.activity.result;

/** PickVisualMediaRequest.kt */
public final class PickVisualMediaRequestKt {
    private PickVisualMediaRequestKt() {}

    public static final androidx.activity.result.PickVisualMediaRequest PickVisualMediaRequest(androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType mediaType) {
        kotlin.jvm.internal.p.f((Object) mediaType, "mediaType");
        androidx.activity.result.PickVisualMediaRequest$Builder builder = new androidx.activity.result.PickVisualMediaRequest$Builder();
        androidx.activity.result.PickVisualMediaRequest$Builder builder2 = builder.setMediaType(mediaType);
        return builder2.build();
    }

    public static androidx.activity.result.PickVisualMediaRequest PickVisualMediaRequest$default(androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType visualMediaType, int value, Object object) {
        int value2 = (value & 1);
        if (value2 == 0) {
            return androidx.activity.result.PickVisualMediaRequestKt.PickVisualMediaRequest(visualMediaType);
        }
        androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageAndVideo imageAndVideo = androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageAndVideo.INSTANCE;
        return androidx.activity.result.PickVisualMediaRequestKt.PickVisualMediaRequest((androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType) imageAndVideo);
    }
}
