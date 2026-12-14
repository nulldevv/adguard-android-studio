package G5;

/** YouTubePlayerUtils.kt */
public final class h {
    private h() {}

    public static final void a(D5.e item, boolean flag, String videoId, float value) {
        kotlin.jvm.internal.p.f((Object) item, "<this>");
        kotlin.jvm.internal.p.f((Object) videoId, "videoId");
        if (!flag) {
            item.b(videoId, value);
            return;
        }
        item.d(videoId, value);
    }
}
