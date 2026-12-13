package p498u6;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import androidx.annotation.RestrictTo;
import java.util.Collection;
import java.util.Iterator;
import p139N8.StringsJVM;
import p509v6.YouTubePlayerListener;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u6.q, reason: use source file name */
/* JADX INFO: compiled from: YouTubePlayerBridge.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 02\u00020\u0001:\u0002*-B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0012\u0010\u000eJ\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0014\u0010\u000eJ\u000f\u0010\u0015\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0017\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0018\u0010\u000eJ\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001a\u0010\u000eJ\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020$2\u0006\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010\u0013\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.¨\u00061"}, m34209d2 = {"Lu6/q;", "", "Lu6/q$b;", "youTubePlayerOwner", "<init>", "(Lu6/q$b;)V", "", "sendYouTubeIFrameAPIReady", "()Z", "sendReady", "", "state", "Le7/E;", "sendStateChange", "(Ljava/lang/String;)V", "quality", "sendPlaybackQualityChange", "rate", "sendPlaybackRateChange", "error", "sendError", "sendApiChange", "seconds", "sendVideoCurrentTime", "sendVideoDuration", "fraction", "sendVideoLoadedFraction", "videoId", "sendVideoId", "(Ljava/lang/String;)Z", "Lu6/d;", "o", "(Ljava/lang/String;)Lu6/d;", "Lu6/a;", "l", "(Ljava/lang/String;)Lu6/a;", "Lu6/b;", "m", "(Ljava/lang/String;)Lu6/b;", "Lu6/c;", "n", "(Ljava/lang/String;)Lu6/c;", "a", "Lu6/q$b;", "Landroid/os/Handler;", "b", "Landroid/os/Handler;", "mainThreadHandler", "c", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
public final class YouTubePlayerBridge {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final b youTubePlayerOwner;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Handler mainThreadHandler;

    /* JADX INFO: renamed from: u6.q$b */
    /* JADX INFO: compiled from: YouTubePlayerBridge.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\t0\b8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000b¨\u0006\r"}, m34209d2 = {"Lu6/q$b;", "", "Lu6/e;", "getInstance", "()Lu6/e;", "Le7/E;", "a", "()V", "", "Lv6/d;", "getListeners", "()Ljava/util/Collection;", "listeners", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo38468a();

        YouTubePlayer getInstance();

        Collection<YouTubePlayerListener> getListeners();
    }

    public YouTubePlayerBridge(b youTubePlayerOwner) {
        Intrinsics3.m34267g(youTubePlayerOwner, "youTubePlayerOwner");
        this.youTubePlayerOwner = youTubePlayerOwner;
        this.mainThreadHandler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: renamed from: p */
    public static final void m38453p(YouTubePlayerBridge this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo39415b(this$0.youTubePlayerOwner.getInstance());
        }
    }

    /* JADX INFO: renamed from: q */
    public static final void m38454q(YouTubePlayerBridge this$0, PlayerConstants3 playerError) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(playerError, "$playerError");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo28949e(this$0.youTubePlayerOwner.getInstance(), playerError);
        }
    }

    /* JADX INFO: renamed from: r */
    public static final void m38455r(YouTubePlayerBridge this$0, PlayerConstants playbackQuality) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(playbackQuality, "$playbackQuality");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo39416c(this$0.youTubePlayerOwner.getInstance(), playbackQuality);
        }
    }

    /* JADX INFO: renamed from: s */
    public static final void m38456s(YouTubePlayerBridge this$0, PlayerConstants2 playbackRate) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(playbackRate, "$playbackRate");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo39417d(this$0.youTubePlayerOwner.getInstance(), playbackRate);
        }
    }

    /* JADX INFO: renamed from: t */
    public static final void m38457t(YouTubePlayerBridge this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo25955i(this$0.youTubePlayerOwner.getInstance());
        }
    }

    /* JADX INFO: renamed from: u */
    public static final void m38458u(YouTubePlayerBridge this$0, PlayerConstants4 playerState) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(playerState, "$playerState");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo28952j(this$0.youTubePlayerOwner.getInstance(), playerState);
        }
    }

    /* JADX INFO: renamed from: v */
    public static final void m38459v(YouTubePlayerBridge this$0, float f10) {
        Intrinsics3.m34267g(this$0, "this$0");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo28953k(this$0.youTubePlayerOwner.getInstance(), f10);
        }
    }

    /* JADX INFO: renamed from: w */
    public static final void m38460w(YouTubePlayerBridge this$0, float f10) {
        Intrinsics3.m34267g(this$0, "this$0");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo28950g(this$0.youTubePlayerOwner.getInstance(), f10);
        }
    }

    /* JADX INFO: renamed from: x */
    public static final void m38461x(YouTubePlayerBridge this$0, String videoId) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(videoId, "$videoId");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo39414a(this$0.youTubePlayerOwner.getInstance(), videoId);
        }
    }

    /* JADX INFO: renamed from: y */
    public static final void m38462y(YouTubePlayerBridge this$0, float f10) {
        Intrinsics3.m34267g(this$0, "this$0");
        Iterator<T> it = this$0.youTubePlayerOwner.getListeners().iterator();
        while (it.hasNext()) {
            ((YouTubePlayerListener) it.next()).mo39418f(this$0.youTubePlayerOwner.getInstance(), f10);
        }
    }

    /* JADX INFO: renamed from: z */
    public static final void m38463z(YouTubePlayerBridge this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.youTubePlayerOwner.mo38468a();
    }

    /* JADX INFO: renamed from: l */
    public final PlayerConstants m38464l(String quality) {
        if (StringsJVM.m8996x(quality, "small", true)) {
            return PlayerConstants.SMALL;
        }
        if (StringsJVM.m8996x(quality, "medium", true)) {
            return PlayerConstants.MEDIUM;
        }
        if (StringsJVM.m8996x(quality, "large", true)) {
            return PlayerConstants.LARGE;
        }
        if (StringsJVM.m8996x(quality, "hd720", true)) {
            return PlayerConstants.HD720;
        }
        if (StringsJVM.m8996x(quality, "hd1080", true)) {
            return PlayerConstants.HD1080;
        }
        if (StringsJVM.m8996x(quality, "highres", true)) {
            return PlayerConstants.HIGH_RES;
        }
        return StringsJVM.m8996x(quality, "default", true) ? PlayerConstants.DEFAULT : PlayerConstants.UNKNOWN;
    }

    /* JADX INFO: renamed from: m */
    public final PlayerConstants2 m38465m(String rate) {
        if (StringsJVM.m8996x(rate, "0.25", true)) {
            return PlayerConstants2.RATE_0_25;
        }
        if (StringsJVM.m8996x(rate, "0.5", true)) {
            return PlayerConstants2.RATE_0_5;
        }
        if (StringsJVM.m8996x(rate, "1", true)) {
            return PlayerConstants2.RATE_1;
        }
        if (StringsJVM.m8996x(rate, "1.5", true)) {
            return PlayerConstants2.RATE_1_5;
        }
        return StringsJVM.m8996x(rate, "2", true) ? PlayerConstants2.RATE_2 : PlayerConstants2.UNKNOWN;
    }

    /* JADX INFO: renamed from: n */
    public final PlayerConstants3 m38466n(String error) {
        if (StringsJVM.m8996x(error, "2", true)) {
            return PlayerConstants3.INVALID_PARAMETER_IN_REQUEST;
        }
        if (StringsJVM.m8996x(error, "5", true)) {
            return PlayerConstants3.HTML_5_PLAYER;
        }
        if (StringsJVM.m8996x(error, "100", true)) {
            return PlayerConstants3.VIDEO_NOT_FOUND;
        }
        if (StringsJVM.m8996x(error, "101", true)) {
            return PlayerConstants3.VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER;
        }
        return StringsJVM.m8996x(error, "150", true) ? PlayerConstants3.VIDEO_NOT_PLAYABLE_IN_EMBEDDED_PLAYER : PlayerConstants3.UNKNOWN;
    }

    /* JADX INFO: renamed from: o */
    public final PlayerConstants4 m38467o(String state) {
        if (StringsJVM.m8996x(state, "UNSTARTED", true)) {
            return PlayerConstants4.UNSTARTED;
        }
        if (StringsJVM.m8996x(state, "ENDED", true)) {
            return PlayerConstants4.ENDED;
        }
        if (StringsJVM.m8996x(state, "PLAYING", true)) {
            return PlayerConstants4.PLAYING;
        }
        if (StringsJVM.m8996x(state, "PAUSED", true)) {
            return PlayerConstants4.PAUSED;
        }
        if (StringsJVM.m8996x(state, "BUFFERING", true)) {
            return PlayerConstants4.BUFFERING;
        }
        return StringsJVM.m8996x(state, "CUED", true) ? PlayerConstants4.VIDEO_CUED : PlayerConstants4.UNKNOWN;
    }

    @JavascriptInterface
    public final boolean sendApiChange() {
        return this.mainThreadHandler.post(new Runnable() { // from class: u6.l
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m38453p(this.f40290e);
            }
        });
    }

    @JavascriptInterface
    public final void sendError(String error) {
        Intrinsics3.m34267g(error, "error");
        final PlayerConstants3 playerConstants3M38466n = m38466n(error);
        this.mainThreadHandler.post(new Runnable() { // from class: u6.o
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m38454q(this.f40294e, playerConstants3M38466n);
            }
        });
    }

    @JavascriptInterface
    public final void sendPlaybackQualityChange(String quality) {
        Intrinsics3.m34267g(quality, "quality");
        final PlayerConstants playerConstantsM38464l = m38464l(quality);
        this.mainThreadHandler.post(new Runnable() { // from class: u6.h
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m38455r(this.f40282e, playerConstantsM38464l);
            }
        });
    }

    @JavascriptInterface
    public final void sendPlaybackRateChange(String rate) {
        Intrinsics3.m34267g(rate, "rate");
        final PlayerConstants2 playerConstants2M38465m = m38465m(rate);
        this.mainThreadHandler.post(new Runnable() { // from class: u6.j
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m38456s(this.f40286e, playerConstants2M38465m);
            }
        });
    }

    @JavascriptInterface
    public final boolean sendReady() {
        return this.mainThreadHandler.post(new Runnable() { // from class: u6.m
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m38457t(this.f40291e);
            }
        });
    }

    @JavascriptInterface
    public final void sendStateChange(String state) {
        Intrinsics3.m34267g(state, "state");
        final PlayerConstants4 playerConstants4M38467o = m38467o(state);
        this.mainThreadHandler.post(new Runnable() { // from class: u6.p
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m38458u(this.f40296e, playerConstants4M38467o);
            }
        });
    }

    @JavascriptInterface
    public final void sendVideoCurrentTime(String seconds) {
        Intrinsics3.m34267g(seconds, "seconds");
        try {
            final float f10 = Float.parseFloat(seconds);
            this.mainThreadHandler.post(new Runnable() { // from class: u6.f
                @Override // java.lang.Runnable
                public final void run() {
                    YouTubePlayerBridge.m38459v(this.f40279e, f10);
                }
            });
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    @JavascriptInterface
    public final void sendVideoDuration(String seconds) {
        Intrinsics3.m34267g(seconds, "seconds");
        try {
            if (TextUtils.isEmpty(seconds)) {
                seconds = "0";
            }
            final float f10 = Float.parseFloat(seconds);
            this.mainThreadHandler.post(new Runnable() { // from class: u6.i
                @Override // java.lang.Runnable
                public final void run() {
                    YouTubePlayerBridge.m38460w(this.f40284e, f10);
                }
            });
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    @JavascriptInterface
    public final boolean sendVideoId(final String videoId) {
        Intrinsics3.m34267g(videoId, "videoId");
        return this.mainThreadHandler.post(new Runnable() { // from class: u6.k
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m38461x(this.f40288e, videoId);
            }
        });
    }

    @JavascriptInterface
    public final void sendVideoLoadedFraction(String fraction) {
        Intrinsics3.m34267g(fraction, "fraction");
        try {
            final float f10 = Float.parseFloat(fraction);
            this.mainThreadHandler.post(new Runnable() { // from class: u6.n
                @Override // java.lang.Runnable
                public final void run() {
                    YouTubePlayerBridge.m38462y(this.f40292e, f10);
                }
            });
        } catch (NumberFormatException e10) {
            e10.printStackTrace();
        }
    }

    @JavascriptInterface
    public final boolean sendYouTubeIFrameAPIReady() {
        return this.mainThreadHandler.post(new Runnable() { // from class: u6.g
            @Override // java.lang.Runnable
            public final void run() {
                YouTubePlayerBridge.m38463z(this.f40281e);
            }
        });
    }
}
