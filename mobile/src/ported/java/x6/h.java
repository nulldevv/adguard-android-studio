package x6;

/** YouTubePlayerUtils.kt */
public final class h {
    private h() {}

    public static final void a(u6.e item, boolean flag, String videoId, float value) {
        kotlin.jvm.internal.p.g((Object) item, "<this>");
        kotlin.jvm.internal.p.g((Object) videoId, "videoId");
        if (!flag) {
            item.e(videoId, value);
            return;
        }
        item.h(videoId, value);
    }
}
