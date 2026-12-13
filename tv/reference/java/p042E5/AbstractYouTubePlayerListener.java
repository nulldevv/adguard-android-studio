package p042E5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p033D5.PlayerConstants;
import p033D5.PlayerConstants2;
import p033D5.PlayerConstants3;
import p033D5.PlayerConstants4;
import p033D5.YouTubePlayer;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E5.a, reason: use source file name */
/* JADX INFO: compiled from: AbstractYouTubePlayerListener.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0019\u0010\bJ\u001f\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u001f\u0010!\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u001aH\u0016¢\u0006\u0004\b!\u0010\u001dJ\u001f\u0010$\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b&\u0010%¨\u0006'"}, m19802d2 = {"LE5/a;", "LE5/d;", "<init>", "()V", "LD5/e;", "youTubePlayer", "Lm6/E;", "h", "(LD5/e;)V", "LD5/d;", "state", "k", "(LD5/e;LD5/d;)V", "LD5/a;", "playbackQuality", "a", "(LD5/e;LD5/a;)V", "LD5/b;", "playbackRate", "e", "(LD5/e;LD5/b;)V", "LD5/c;", "error", "f", "(LD5/e;LD5/c;)V", "b", "", "second", IntegerTokenConverter.CONVERTER_KEY, "(LD5/e;F)V", "duration", "j", "loadedFraction", "c", "", "videoId", "g", "(LD5/e;Ljava/lang/String;)V", DateTokenConverter.CONVERTER_KEY, "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class AbstractYouTubePlayerListener implements YouTubePlayerListener {
    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: a */
    public void mo1175a(YouTubePlayer youTubePlayer, PlayerConstants playbackQuality) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        Intrinsics.m19859f(playbackQuality, "playbackQuality");
    }

    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: b */
    public void mo1176b(YouTubePlayer youTubePlayer) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
    }

    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: c */
    public void mo1177c(YouTubePlayer youTubePlayer, float loadedFraction) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
    }

    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: d */
    public void mo1178d(YouTubePlayer youTubePlayer, String videoId) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        Intrinsics.m19859f(videoId, "videoId");
    }

    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: e */
    public void mo1179e(YouTubePlayer youTubePlayer, PlayerConstants2 playbackRate) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        Intrinsics.m19859f(playbackRate, "playbackRate");
    }

    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: f */
    public void mo1180f(YouTubePlayer youTubePlayer, PlayerConstants3 error) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        Intrinsics.m19859f(error, "error");
    }

    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: g */
    public void mo1181g(YouTubePlayer youTubePlayer, String videoId) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        Intrinsics.m19859f(videoId, "videoId");
    }

    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: h */
    public void mo1182h(YouTubePlayer youTubePlayer) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
    }

    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: i */
    public void mo1183i(YouTubePlayer youTubePlayer, float second) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
    }

    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: j */
    public void mo1184j(YouTubePlayer youTubePlayer, float duration) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
    }

    @Override // p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: k */
    public void mo1185k(YouTubePlayer youTubePlayer, PlayerConstants4 state) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        Intrinsics.m19859f(state, "state");
    }
}
