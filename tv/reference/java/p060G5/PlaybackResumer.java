package p060G5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p033D5.PlayerConstants3;
import p033D5.PlayerConstants4;
import p033D5.YouTubePlayer;
import p042E5.AbstractYouTubePlayerListener;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G5.e, reason: use source file name */
/* JADX INFO: compiled from: PlaybackResumer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001d\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010\"\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0016\u0010%\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$¨\u0006&"}, m19802d2 = {"LG5/e;", "LE5/a;", "<init>", "()V", "", "canLoad", "LD5/e;", "youTubePlayer", "Lm6/E;", "l", "(ZLD5/e;)V", "LD5/d;", "state", "k", "(LD5/e;LD5/d;)V", "LD5/c;", "error", "f", "(LD5/e;LD5/c;)V", "", "second", IntegerTokenConverter.CONVERTER_KEY, "(LD5/e;F)V", "", "videoId", "g", "(LD5/e;Ljava/lang/String;)V", "a", "Z", "isPlaying", "b", "LD5/c;", "c", "Ljava/lang/String;", "currentVideoId", DateTokenConverter.CONVERTER_KEY, "F", "currentSecond", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PlaybackResumer extends AbstractYouTubePlayerListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean isPlaying;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlayerConstants3 error;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String currentVideoId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float currentSecond;

    /* JADX INFO: renamed from: G5.e$a */
    /* JADX INFO: compiled from: PlaybackResumer.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1498a;

        static {
            int[] iArr = new int[PlayerConstants4.values().length];
            try {
                iArr[PlayerConstants4.ENDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayerConstants4.PAUSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayerConstants4.PLAYING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1498a = iArr;
        }
    }

    @Override // p042E5.AbstractYouTubePlayerListener, p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: f */
    public void mo1180f(YouTubePlayer youTubePlayer, PlayerConstants3 error) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        Intrinsics.m19859f(error, "error");
        if (error == PlayerConstants3.HTML_5_PLAYER) {
            this.error = error;
        }
    }

    @Override // p042E5.AbstractYouTubePlayerListener, p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: g */
    public void mo1181g(YouTubePlayer youTubePlayer, String videoId) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        Intrinsics.m19859f(videoId, "videoId");
        this.currentVideoId = videoId;
    }

    @Override // p042E5.AbstractYouTubePlayerListener, p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: i */
    public void mo1183i(YouTubePlayer youTubePlayer, float second) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        this.currentSecond = second;
    }

    @Override // p042E5.AbstractYouTubePlayerListener, p042E5.YouTubePlayerListener
    /* JADX INFO: renamed from: k */
    public void mo1185k(YouTubePlayer youTubePlayer, PlayerConstants4 state) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        Intrinsics.m19859f(state, "state");
        int i9 = a.f1498a[state.ordinal()];
        if (i9 == 1 || i9 == 2) {
            this.isPlaying = false;
        } else {
            if (i9 != 3) {
                return;
            }
            this.isPlaying = true;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m1754l(boolean canLoad, YouTubePlayer youTubePlayer) {
        Intrinsics.m19859f(youTubePlayer, "youTubePlayer");
        String str = this.currentVideoId;
        if (str == null) {
            return;
        }
        boolean z9 = this.isPlaying;
        if (z9 && this.error == PlayerConstants3.HTML_5_PLAYER) {
            YouTubePlayerUtils.m1763a(youTubePlayer, canLoad, str, this.currentSecond);
        } else if (!z9 && this.error == PlayerConstants3.HTML_5_PLAYER) {
            youTubePlayer.mo773b(str, this.currentSecond);
        }
        this.error = null;
    }
}
