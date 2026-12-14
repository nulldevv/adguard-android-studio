package androidx.activity.result;

/** PickVisualMediaRequest.kt */
public final class PickVisualMediaRequest {
    private androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType mediaType;

    public PickVisualMediaRequest() {
        androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageAndVideo imageAndVideo = androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageAndVideo.INSTANCE;
        this.mediaType = imageAndVideo;
    }

    public final androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType getMediaType() {
        return this.mediaType;
    }

    public final void setMediaType$activity_release(androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType visualMediaType) {
        kotlin.jvm.internal.p.g((Object) visualMediaType, "<set-?>");
        this.mediaType = visualMediaType;
    }
}
