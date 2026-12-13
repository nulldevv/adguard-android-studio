package p033D5;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import androidx.annotation.RestrictTo;
import java.util.Collection;
import java.util.Iterator;
import p042E5.YouTubePlayerListener;
import p197V7.StringsJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D5.q, reason: use source file name */
/* JADX INFO: compiled from: YouTubePlayerBridge.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 02\u00020\u0001:\u0002*-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0018\u0010\u000eJ\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001a\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, m19802d2 = {"LD5/q;", "", "LD5/q$b;", "youTubePlayerOwner", "<init>", "(LD5/q$b;)V", "", "sendYouTubeIFrameAPIReady", "()Z", "sendReady", "", "state", "Lm6/E;", "sendStateChange", "(Ljava/lang/String;)V", "quality", "sendPlaybackQualityChange", "rate", "sendPlaybackRateChange", "error", "sendError", "sendApiChange", "seconds", "sendVideoCurrentTime", "sendVideoDuration", "fraction", "sendVideoLoadedFraction", "videoId", "sendVideoId", "(Ljava/lang/String;)Z", "LD5/d;", "o", "(Ljava/lang/String;)LD5/d;", "LD5/a;", "l", "(Ljava/lang/String;)LD5/a;", "LD5/b;", "m", "(Ljava/lang/String;)LD5/b;", "LD5/c;", "n", "(Ljava/lang/String;)LD5/c;", "a", "LD5/q$b;", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "mainThreadHandler", "c", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class YouTubePlayerBridge {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final b youTubePlayerOwner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Handler mainThreadHandler;

    /* JADX INFO: renamed from: D5.q$b */
    /* JADX INFO: compiled from: YouTubePlayerBridge.kt */
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m19802d2 = {"LD5/q$b;", "", "LD5/e;", "getInstance", "()LD5/e;", "Lm6/E;", "a", "()V", "", "LE5/d;", "getListeners", "()Ljava/util/Collection;", "listeners", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo803a();

        YouTubePlayer getInstance();

        Collection<YouTubePlayerListener> getListeners();
    }

    public YouTubePlayerBridge(b youTubePlayerOwner) {
        Intrinsics.m19859f(youTubePlayerOwner, "youTubePlayerOwner");
        this.youTubePlayerOwner = youTubePlayerOwner;
        this.mainThreadHandler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: p */
    public static final void m788p(YouTubePlayerBridge this$0) {
        Intrinsics.m19859f(this$0, "this$0");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo1176b(this$0.youTubePlayerOwner.getInstance());
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m789q(YouTubePlayerBridge this$0, PlayerConstants3 playerError) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(playerError, "$playerError");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo1180f(this$0.youTubePlayerOwner.getInstance(), playerError);
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m790r(YouTubePlayerBridge this$0, PlayerConstants playbackQuality) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(playbackQuality, "$playbackQuality");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo1175a(this$0.youTubePlayerOwner.getInstance(), playbackQuality);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m791s(YouTubePlayerBridge this$0, PlayerConstants2 playbackRate) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(playbackRate, "$playbackRate");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo1179e(this$0.youTubePlayerOwner.getInstance(), playbackRate);
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m792t(YouTubePlayerBridge this$0) {
        Intrinsics.m19859f(this$0, "this$0");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo1182h(this$0.youTubePlayerOwner.getInstance());
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m793u(YouTubePlayerBridge this$0, PlayerConstants4 playerState) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(playerState, "$playerState");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo1185k(this$0.youTubePlayerOwner.getInstance(), playerState);
        }
    }

    /* JADX INFO: renamed from: v */
    public static final void m794v(YouTubePlayerBridge this$0, float f9) {
        Intrinsics.m19859f(this$0, "this$0");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo1183i(this$0.youTubePlayerOwner.getInstance(), f9);
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m795w(YouTubePlayerBridge this$0, float f9) {
        Intrinsics.m19859f(this$0, "this$0");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo1184j(this$0.youTubePlayerOwner.getInstance(), f9);
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m796x(YouTubePlayerBridge this$0, String videoId) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(videoId, "$videoId");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo1181g(this$0.youTubePlayerOwner.getInstance(), videoId);
        }
    }

    /* JADX INFO: renamed from: y */
    public static final void m797y(YouTubePlayerBridge this$0, float f9) {
        Intrinsics.m19859f(this$0, "this$0");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo1177c(this$0.youTubePlayerOwner.getInstance(), f9);
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m798z(YouTubePlayerBridge this$0) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.youTubePlayerOwner.mo803a();
    }

    /* JADX INFO: renamed from: l */
    public final PlayerConstants m799l(String quality) {
        if (StringsJVM.m7142x(quality, "small", true)) {
            return PlayerConstants.SMALL;
        }
        if (StringsJVM.m7142x(quality, "medium", true)) {
            return PlayerConstants.MEDIUM;
        }
        if (StringsJVM.m7142x(quality, "large", true)) {
            return PlayerConstants.LARGE;
        }
        if (StringsJVM.m7142x(quality, "hd720", true)) {
            return PlayerConstants.HD720;
        }
        if (StringsJVM.m7142x(quality, "hd1080", true)) {
            return PlayerConstants.HD1080;
        }
        if (StringsJVM.m7142x(quality, "highres", true)) {
            return PlayerConstants.HIGH_RES;
        }
        return StringsJVM.m7142x(quality, "default", true) ? PlayerConstants.DEFAULT : PlayerConstants.UNKNOWN;
    }

    /* JADX INFO: renamed from: m */
    public final PlayerConstants2 m800m(String rate) {
        if (StringsJVM.m7142x(rate, "0.25", true)) {
            return PlayerConstants2.RATE_0_25;
        }
        if (StringsJVM.m7142x(rate, "0.5", true)) {
            return PlayerConstants2.RATE_0_5;
        }
        if (StringsJVM.m7142x(rate, "1", true)) {
            return PlayerConstants2.RATE_1;
        }
        if (StringsJVM.m7142x(rate, "1.5", true)) {
            return PlayerConstants2.RATE_1_5;
        }
        return StringsJVM.m7142x(rate, "2", true) ? PlayerConstants2.RATE_2 : PlayerConstants2.UNKNOWN;
    }

    /* JADX INFO: renamed from: n */
    public final PlayerConstants3 m801n(String error) {
        if (StringsJVM.m7142x(error, "2", true)) {
            return PlayerConstants3.INVALID_PARAMETER_IN_REQUEST;
        }
        if (StringsJVM.m7142x(error, "5", true)) {
            return PlayerConstants3.HTML_5_PLAYER;
        }
        if (StringsJVM.m7142x(error, "100", true)) {
            return PlayerConstants3.VIDEO_NOT_FOUND;
        }
        if (StringsJVM.m7142x(error, "101", true)) {
            return PlayerConstants3.VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER;
        }
        return StringsJVM.m7142x(error, "150", true) ? PlayerConstants3.VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER : PlayerConstants3.UNKNOWN;
    }

    /* JADX INFO: renamed from: o */
    public final PlayerConstants4 m802o(String state) {
        if (StringsJVM.m7142x(state, "UNSTARTED", true)) {
            return PlayerConstants4.UNSTARTED;
        }
        if (StringsJVM.m7142x(state, "ENDED", true)) {
            return PlayerConstants4.ENDED;
        }
        if (StringsJVM.m7142x(state, "PLAYING", true)) {
            return PlayerConstants4.PLAYING;
        }
        if (StringsJVM.m7142x(state, "PAUSED", true)) {
            return PlayerConstants4.PAUSED;
        }
        if (StringsJVM.m7142x(state, "BUFFERING", true)) {
            return PlayerConstants4.BUFFERING;
        }
        return StringsJVM.m7142x(state, "CUED", true) ? PlayerConstants4.VIDEO_CUED : PlayerConstants4.UNKNOWN;
    }

    @JavascriptInterface
    public final boolean sendApiChange() {
        return this.mainThreadHandler.post(new Runnable() { // from class: D5.l
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m788p(this.f627e);
            }
        });
    }

    @JavascriptInterface
    public final void sendError(String error) {
        Intrinsics.m19859f(error, "error");
        final PlayerConstants3 playerConstants3M801n = m801n(error);
        this.mainThreadHandler.post(new Runnable() { // from class: D5.o
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m789q(this.f631e, playerConstants3M801n);
            }
        });
    }

    @JavascriptInterface
    public final void sendPlaybackQualityChange(String quality) {
        Intrinsics.m19859f(quality, "quality");
        final PlayerConstants playerConstantsM799l = m799l(quality);
        this.mainThreadHandler.post(new Runnable() { // from class: D5.h
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m790r(this.f619e, playerConstantsM799l);
            }
        });
    }

    @JavascriptInterface
    public final void sendPlaybackRateChange(String rate) {
        Intrinsics.m19859f(rate, "rate");
        final PlayerConstants2 playerConstants2M800m = m800m(rate);
        this.mainThreadHandler.post(new Runnable() { // from class: D5.j
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m791s(this.f623e, playerConstants2M800m);
            }
        });
    }

    @JavascriptInterface
    public final boolean sendReady() {
        return this.mainThreadHandler.post(new Runnable() { // from class: D5.m
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m792t(this.f628e);
            }
        });
    }

    @JavascriptInterface
    public final void sendStateChange(String state) {
        Intrinsics.m19859f(state, "state");
        final PlayerConstants4 playerConstants4M802o = m802o(state);
        this.mainThreadHandler.post(new Runnable() { // from class: D5.p
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m793u(this.f633e, playerConstants4M802o);
            }
        });
    }

    @JavascriptInterface
    public final void sendVideoCurrentTime(String seconds) {
        Intrinsics.m19859f(seconds, "seconds");
        try {
            final float f9 = Float.parseFloat(seconds);
            this.mainThreadHandler.post(new Runnable() { // from class: D5.f
                @Override // java.lang.Runnable
                public final void run() {
                    YouTubePlayerBridge.m794v(this.f616e, f9);
                }
            });
        } catch (NumberFormatException e9) {
            e9.printStackTrace();
        }
    }

    @JavascriptInterface
    public final void sendVideoDuration(String seconds) {
        Intrinsics.m19859f(seconds, "seconds");
        try {
            if (TextUtils.isEmpty(seconds)) {
                seconds = "0";
            }
            final float f9 = Float.parseFloat(seconds);
            this.mainThreadHandler.post(new Runnable() { // from class: D5.i
                @Override // java.lang.Runnable
                public final void run() {
                    YouTubePlayerBridge.m795w(this.f621e, f9);
                }
            });
        } catch (NumberFormatException e9) {
            e9.printStackTrace();
        }
    }

    @JavascriptInterface
    public final boolean sendVideoId(final String videoId) {
        Intrinsics.m19859f(videoId, "videoId");
        return this.mainThreadHandler.post(new Runnable() { // from class: D5.k
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m796x(this.f625e, videoId);
            }
        });
    }

    @JavascriptInterface
    public final void sendVideoLoadedFraction(String fraction) {
        Intrinsics.m19859f(fraction, "fraction");
        try {
            final float f9 = Float.parseFloat(fraction);
            this.mainThreadHandler.post(new Runnable() { // from class: D5.n
                @Override // java.lang.Runnable
                public final void run() {
                    YouTubePlayerBridge.m797y(this.f629e, f9);
                }
            });
        } catch (NumberFormatException e9) {
            e9.printStackTrace();
        }
    }

    @JavascriptInterface
    public final boolean sendYouTubeIFrameAPIReady() {
        return this.mainThreadHandler.post(new Runnable() { // from class: D5.g
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m798z(this.f618e);
            }
        });
    }
}
