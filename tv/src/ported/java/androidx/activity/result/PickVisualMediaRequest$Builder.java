package androidx.activity.result;

/** PickVisualMediaRequest.kt */
public final class PickVisualMediaRequest$Builder {
    private androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType mediaType;

    public PickVisualMediaRequest$Builder() {
        androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageAndVideo imageAndVideo = androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$ImageAndVideo.INSTANCE;
        this.mediaType = imageAndVideo;
    }

    public final androidx.activity.result.PickVisualMediaRequest build() {
        androidx.activity.result.PickVisualMediaRequest pickVisualMediaRequest = new androidx.activity.result.PickVisualMediaRequest();
        androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType visualMediaType = this.mediaType;
        pickVisualMediaRequest.setMediaType$activity_release(visualMediaType);
        return pickVisualMediaRequest;
    }

    public final androidx.activity.result.PickVisualMediaRequest$Builder setMediaType(androidx.activity.result.contract.ActivityResultContracts$PickVisualMedia$VisualMediaType mediaType) {
        kotlin.jvm.internal.p.f((Object) mediaType, "mediaType");
        this.mediaType = mediaType;
        return this;
    }
}
