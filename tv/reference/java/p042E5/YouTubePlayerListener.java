package p042E5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p033D5.PlayerConstants;
import p033D5.PlayerConstants2;
import p033D5.PlayerConstants3;
import p033D5.PlayerConstants4;
import p033D5.YouTubePlayer;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: E5.d, reason: use source file name */
/* JADX INFO: compiled from: YouTubePlayerListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0017H&¢\u0006\u0004\b\u001c\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0017H&¢\u0006\u0004\b\u001e\u0010\u001aJ\u001f\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b#\u0010\u0006J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b$\u0010\"¨\u0006%"}, m19802d2 = {"LE5/d;", "", "LD5/e;", "youTubePlayer", "Lm6/E;", "h", "(LD5/e;)V", "LD5/d;", "state", "k", "(LD5/e;LD5/d;)V", "LD5/a;", "playbackQuality", "a", "(LD5/e;LD5/a;)V", "LD5/b;", "playbackRate", "e", "(LD5/e;LD5/b;)V", "LD5/c;", "error", "f", "(LD5/e;LD5/c;)V", "", "second", IntegerTokenConverter.CONVERTER_KEY, "(LD5/e;F)V", "duration", "j", "loadedFraction", "c", "", "videoId", "g", "(LD5/e;Ljava/lang/String;)V", "b", DateTokenConverter.CONVERTER_KEY, "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface YouTubePlayerListener {
    /* JADX INFO: renamed from: a */
    void mo1175a(YouTubePlayer youTubePlayer, PlayerConstants playbackQuality);

    /* JADX INFO: renamed from: b */
    void mo1176b(YouTubePlayer youTubePlayer);

    /* JADX INFO: renamed from: c */
    void mo1177c(YouTubePlayer youTubePlayer, float loadedFraction);

    /* JADX INFO: renamed from: d */
    void mo1178d(YouTubePlayer youTubePlayer, String videoId);

    /* JADX INFO: renamed from: e */
    void mo1179e(YouTubePlayer youTubePlayer, PlayerConstants2 playbackRate);

    /* JADX INFO: renamed from: f */
    void mo1180f(YouTubePlayer youTubePlayer, PlayerConstants3 error);

    /* JADX INFO: renamed from: g */
    void mo1181g(YouTubePlayer youTubePlayer, String videoId);

    /* JADX INFO: renamed from: h */
    void mo1182h(YouTubePlayer youTubePlayer);

    /* JADX INFO: renamed from: i */
    void mo1183i(YouTubePlayer youTubePlayer, float second);

    /* JADX INFO: renamed from: j */
    void mo1184j(YouTubePlayer youTubePlayer, float duration);

    /* JADX INFO: renamed from: k */
    void mo1185k(YouTubePlayer youTubePlayer, PlayerConstants4 state);
}
