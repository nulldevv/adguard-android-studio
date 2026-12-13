package p498u6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p509v6.YouTubePlayerListener;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: u6.e, reason: use source file name */
/* JADX INFO: compiled from: YouTubePlayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H&¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0004H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0006H&¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0016\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"Lu6/e;", "", "", "videoId", "", "startSeconds", "Le7/E;", "h", "(Ljava/lang/String;F)V", "e", "c", "()V", "a", "time", "f", "(F)V", DateTokenConverter.CONVERTER_KEY, "Lv6/d;", "listener", "", "b", "(Lv6/d;)Z", "g", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface YouTubePlayer {
    /* JADX INFO: renamed from: a */
    void mo38434a();

    /* JADX INFO: renamed from: b */
    boolean mo38435b(YouTubePlayerListener listener);

    /* JADX INFO: renamed from: c */
    void mo38436c();

    /* JADX INFO: renamed from: d */
    void mo38437d();

    /* JADX INFO: renamed from: e */
    void mo38438e(String videoId, float startSeconds);

    /* JADX INFO: renamed from: f */
    void mo38439f(float time);

    /* JADX INFO: renamed from: g */
    boolean mo38440g(YouTubePlayerListener listener);

    /* JADX INFO: renamed from: h */
    void mo38441h(String videoId, float startSeconds);
}
