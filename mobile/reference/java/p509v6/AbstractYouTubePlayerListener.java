package p509v6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p498u6.PlayerConstants;
import p498u6.PlayerConstants2;
import p498u6.PlayerConstants3;
import p498u6.PlayerConstants4;
import p498u6.YouTubePlayer;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v6.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractYouTubePlayerListener.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\bJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001dJ\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010%¨\u0006'"}, m34209d2 = {"Lv6/a;", "Lv6/d;", "<init>", "()V", "Lu6/e;", "youTubePlayer", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(Lu6/e;)V", "Lu6/d;", "state", "j", "(Lu6/e;Lu6/d;)V", "Lu6/a;", "playbackQuality", "c", "(Lu6/e;Lu6/a;)V", "Lu6/b;", "playbackRate", DateTokenConverter.CONVERTER_KEY, "(Lu6/e;Lu6/b;)V", "Lu6/c;", "error", "e", "(Lu6/e;Lu6/c;)V", "b", "", "second", "k", "(Lu6/e;F)V", "duration", "g", "loadedFraction", "f", "", "videoId", "a", "(Lu6/e;Ljava/lang/String;)V", "h", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class AbstractYouTubePlayerListener implements YouTubePlayerListener {
    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: a */
    public void mo39414a(YouTubePlayer youTubePlayer, String videoId) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        Intrinsics3.m34267g(videoId, "videoId");
    }

    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: b */
    public void mo39415b(YouTubePlayer youTubePlayer) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
    }

    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: c */
    public void mo39416c(YouTubePlayer youTubePlayer, PlayerConstants playbackQuality) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        Intrinsics3.m34267g(playbackQuality, "playbackQuality");
    }

    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: d */
    public void mo39417d(YouTubePlayer youTubePlayer, PlayerConstants2 playbackRate) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        Intrinsics3.m34267g(playbackRate, "playbackRate");
    }

    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: e */
    public void mo28949e(YouTubePlayer youTubePlayer, PlayerConstants3 error) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        Intrinsics3.m34267g(error, "error");
    }

    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: f */
    public void mo39418f(YouTubePlayer youTubePlayer, float loadedFraction) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
    }

    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: g */
    public void mo28950g(YouTubePlayer youTubePlayer, float duration) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
    }

    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: h */
    public void mo28951h(YouTubePlayer youTubePlayer, String videoId) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        Intrinsics3.m34267g(videoId, "videoId");
    }

    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: i */
    public void mo25955i(YouTubePlayer youTubePlayer) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
    }

    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: j */
    public void mo28952j(YouTubePlayer youTubePlayer, PlayerConstants4 state) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        Intrinsics3.m34267g(state, "state");
    }

    @Override // p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: k */
    public void mo28953k(YouTubePlayer youTubePlayer, float second) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
    }
}
