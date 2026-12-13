package p531x6;

import p498u6.YouTubePlayer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x6.h, reason: use source file name */
/* JADX INFO: compiled from: YouTubePlayerUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lu6/e;", "", "canLoad", "", "videoId", "", "startSeconds", "Le7/E;", "a", "(Lu6/e;ZLjava/lang/String;F)V", "core_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class YouTubePlayerUtils {
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m39995a(YouTubePlayer youTubePlayer, boolean z9, String videoId, float f10) {
        Intrinsics3.m34267g(youTubePlayer, "<this>");
        Intrinsics3.m34267g(videoId, "videoId");
        if (z9) {
            youTubePlayer.mo38441h(videoId, f10);
        } else {
            youTubePlayer.mo38438e(videoId, f10);
        }
    }
}
