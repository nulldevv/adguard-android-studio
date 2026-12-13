package p033D5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p042E5.YouTubePlayerListener;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: D5.e, reason: use source file name */
/* JADX INFO: compiled from: YouTubePlayer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0012"}, m19802d2 = {"LD5/e;", "", "", "videoId", "", "startSeconds", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;F)V", "b", "a", "()V", "LE5/d;", "listener", "", "e", "(LE5/d;)Z", "c", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface YouTubePlayer {
    /* JADX INFO: renamed from: a */
    void mo772a();

    /* JADX INFO: renamed from: b */
    void mo773b(String videoId, float startSeconds);

    /* JADX INFO: renamed from: c */
    boolean mo774c(YouTubePlayerListener listener);

    /* JADX INFO: renamed from: d */
    void mo775d(String videoId, float startSeconds);

    /* JADX INFO: renamed from: e */
    boolean mo776e(YouTubePlayerListener listener);
}
