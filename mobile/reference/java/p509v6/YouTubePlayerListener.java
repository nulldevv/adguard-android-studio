package p509v6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p498u6.PlayerConstants;
import p498u6.PlayerConstants2;
import p498u6.PlayerConstants3;
import p498u6.PlayerConstants4;
import p498u6.YouTubePlayer;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: v6.d, reason: use source file name */
/* JADX INFO: compiled from: YouTubePlayerListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000fH&¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u0013H&¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0017H&¢\u0006\u0004\b\u001c\u0010\u001aJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001d\u001a\u00020\u0017H&¢\u0006\u0004\b\u001e\u0010\u001aJ\u001f\u0010!\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b#\u0010\u0006J\u001f\u0010$\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u001fH&¢\u0006\u0004\b$\u0010\"¨\u0006%"}, m34209d2 = {"Lv6/d;", "", "Lu6/e;", "youTubePlayer", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Lu6/e;)V", "Lu6/d;", "state", "j", "(Lu6/e;Lu6/d;)V", "Lu6/a;", "playbackQuality", "c", "(Lu6/e;Lu6/a;)V", "Lu6/b;", "playbackRate", DateTokenConverter.CONVERTER_KEY, "(Lu6/e;Lu6/b;)V", "Lu6/c;", "error", "e", "(Lu6/e;Lu6/c;)V", "", "second", "k", "(Lu6/e;F)V", "duration", "g", "loadedFraction", "f", "", "videoId", "a", "(Lu6/e;Ljava/lang/String;)V", "b", "h", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface YouTubePlayerListener {
    /* JADX INFO: renamed from: a */
    void mo39414a(YouTubePlayer youTubePlayer, String videoId);

    /* JADX INFO: renamed from: b */
    void mo39415b(YouTubePlayer youTubePlayer);

    /* JADX INFO: renamed from: c */
    void mo39416c(YouTubePlayer youTubePlayer, PlayerConstants playbackQuality);

    /* JADX INFO: renamed from: d */
    void mo39417d(YouTubePlayer youTubePlayer, PlayerConstants2 playbackRate);

    /* JADX INFO: renamed from: e */
    void mo28949e(YouTubePlayer youTubePlayer, PlayerConstants3 error);

    /* JADX INFO: renamed from: f */
    void mo39418f(YouTubePlayer youTubePlayer, float loadedFraction);

    /* JADX INFO: renamed from: g */
    void mo28950g(YouTubePlayer youTubePlayer, float duration);

    /* JADX INFO: renamed from: h */
    void mo28951h(YouTubePlayer youTubePlayer, String videoId);

    /* JADX INFO: renamed from: i */
    void mo25955i(YouTubePlayer youTubePlayer);

    /* JADX INFO: renamed from: j */
    void mo28952j(YouTubePlayer youTubePlayer, PlayerConstants4 state);

    /* JADX INFO: renamed from: k */
    void mo28953k(YouTubePlayer youTubePlayer, float second);
}
