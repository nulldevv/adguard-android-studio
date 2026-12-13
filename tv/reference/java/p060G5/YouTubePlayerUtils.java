package p060G5;

import p033D5.YouTubePlayer;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G5.h, reason: use source file name */
/* JADX INFO: compiled from: YouTubePlayerUtils.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a+\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LD5/e;", "", "canLoad", "", "videoId", "", "startSeconds", "Lm6/E;", "a", "(LD5/e;ZLjava/lang/String;F)V", "core_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class YouTubePlayerUtils {
    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ void m1763a(YouTubePlayer youTubePlayer, boolean z9, String videoId, float f9) {
        Intrinsics.m19859f(youTubePlayer, "<this>");
        Intrinsics.m19859f(videoId, "videoId");
        if (z9) {
            youTubePlayer.mo775d(videoId, f9);
        } else {
            youTubePlayer.mo773b(videoId, f9);
        }
    }
}
