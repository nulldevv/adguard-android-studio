package p531x6;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p498u6.PlayerConstants3;
import p498u6.PlayerConstants4;
import p498u6.YouTubePlayer;
import p509v6.AbstractYouTubePlayerListener;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x6.e, reason: use source file name */
/* JADX INFO: compiled from: PlaybackResumer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001bR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0018\u0010!\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010$\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, m34209d2 = {"Lx6/e;", "Lv6/a;", "<init>", "()V", "", "canLoad", "Lu6/e;", "youTubePlayer", "Le7/E;", "l", "(ZLu6/e;)V", "Lu6/d;", "state", "j", "(Lu6/e;Lu6/d;)V", "Lu6/c;", "error", "e", "(Lu6/e;Lu6/c;)V", "", "second", "k", "(Lu6/e;F)V", "", "videoId", "a", "(Lu6/e;Ljava/lang/String;)V", "Z", "isPlaying", "b", "Lu6/c;", "c", "Ljava/lang/String;", "currentVideoId", DateTokenConverter.CONVERTER_KEY, "F", "currentSecond", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PlaybackResumer extends AbstractYouTubePlayerListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public boolean isPlaying;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public PlayerConstants3 error;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String currentVideoId;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public float currentSecond;

    /* JADX INFO: renamed from: x6.e$a */
    /* JADX INFO: compiled from: PlaybackResumer.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f41825a;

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
            f41825a = iArr;
        }
    }

    @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: a */
    public void mo39414a(YouTubePlayer youTubePlayer, String videoId) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        Intrinsics3.m34267g(videoId, "videoId");
        this.currentVideoId = videoId;
    }

    @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: e */
    public void mo28949e(YouTubePlayer youTubePlayer, PlayerConstants3 error) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        Intrinsics3.m34267g(error, "error");
        if (error == PlayerConstants3.HTML_5_PLAYER) {
            this.error = error;
        }
    }

    @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: j */
    public void mo28952j(YouTubePlayer youTubePlayer, PlayerConstants4 state) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        Intrinsics3.m34267g(state, "state");
        int i10 = a.f41825a[state.ordinal()];
        if (i10 == 1 || i10 == 2) {
            this.isPlaying = false;
        } else {
            if (i10 != 3) {
                return;
            }
            this.isPlaying = true;
        }
    }

    @Override // p509v6.AbstractYouTubePlayerListener, p509v6.YouTubePlayerListener
    /* JADX INFO: renamed from: k */
    public void mo28953k(YouTubePlayer youTubePlayer, float second) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        this.currentSecond = second;
    }

    /* JADX INFO: renamed from: l */
    public final void m39985l(boolean canLoad, YouTubePlayer youTubePlayer) {
        Intrinsics3.m34267g(youTubePlayer, "youTubePlayer");
        String str = this.currentVideoId;
        if (str == null) {
            return;
        }
        boolean z9 = this.isPlaying;
        if (z9 && this.error == PlayerConstants3.HTML_5_PLAYER) {
            YouTubePlayerUtils.m39995a(youTubePlayer, canLoad, str, this.currentSecond);
        } else if (!z9 && this.error == PlayerConstants3.HTML_5_PLAYER) {
            youTubePlayer.mo38438e(str, this.currentSecond);
        }
        this.error = null;
    }
}
