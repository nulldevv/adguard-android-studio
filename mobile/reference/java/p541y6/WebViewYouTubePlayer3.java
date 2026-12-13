package p541y6;

import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p334f7._Collections;
import p498u6.YouTubePlayer;
import p509v6.YouTubePlayerListener;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y6.f, reason: use source file name */
/* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\n¢\u0006\u0004\b\u001b\u0010\u000fJ/\u0010 \u001a\u00020\n*\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u00062\u0012\u0010\u001f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u001e0\u001d\"\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\"R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010$R\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00150&8\u0006¢\u0006\f\n\u0004\b\u000e\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m34209d2 = {"Ly6/f;", "Lu6/e;", "Landroid/webkit/WebView;", "webView", "<init>", "(Landroid/webkit/WebView;)V", "", "videoId", "", "startSeconds", "Le7/E;", "h", "(Ljava/lang/String;F)V", "e", "c", "()V", "a", "time", "f", "(F)V", DateTokenConverter.CONVERTER_KEY, "Lv6/d;", "listener", "", "b", "(Lv6/d;)Z", "g", "m", "function", "", "", "args", "k", "(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V", "Landroid/webkit/WebView;", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainThread", "", "Ljava/util/Set;", "j", "()Ljava/util/Set;", "listeners", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WebViewYouTubePlayer3 implements YouTubePlayer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WebView webView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Handler mainThread;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Set<YouTubePlayerListener> listeners;

    public WebViewYouTubePlayer3(WebView webView) {
        Intrinsics3.m34267g(webView, "webView");
        this.webView = webView;
        this.mainThread = new Handler(Looper.getMainLooper());
        this.listeners = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: l */
    public static final void m40444l(WebView this_invoke, String function, List stringArgs) {
        Intrinsics3.m34267g(this_invoke, "$this_invoke");
        Intrinsics3.m34267g(function, "$function");
        Intrinsics3.m34267g(stringArgs, "$stringArgs");
        this_invoke.loadUrl("javascript:" + function + "(" + _Collections.m28223u0(stringArgs, ",", null, null, 0, null, null, 62, null) + ")");
    }

    @Override // p498u6.YouTubePlayer
    /* JADX INFO: renamed from: a */
    public void mo38434a() {
        m40446k(this.webView, "pauseVideo", new Object[0]);
    }

    @Override // p498u6.YouTubePlayer
    /* JADX INFO: renamed from: b */
    public boolean mo38435b(YouTubePlayerListener listener) {
        Intrinsics3.m34267g(listener, "listener");
        return this.listeners.add(listener);
    }

    @Override // p498u6.YouTubePlayer
    /* JADX INFO: renamed from: c */
    public void mo38436c() {
        m40446k(this.webView, "playVideo", new Object[0]);
    }

    @Override // p498u6.YouTubePlayer
    /* JADX INFO: renamed from: d */
    public void mo38437d() {
        m40446k(this.webView, "toggleFullscreen", new Object[0]);
    }

    @Override // p498u6.YouTubePlayer
    /* JADX INFO: renamed from: e */
    public void mo38438e(String videoId, float startSeconds) {
        Intrinsics3.m34267g(videoId, "videoId");
        m40446k(this.webView, "cueVideo", videoId, Float.valueOf(startSeconds));
    }

    @Override // p498u6.YouTubePlayer
    /* JADX INFO: renamed from: f */
    public void mo38439f(float time) {
        m40446k(this.webView, "seekTo", Float.valueOf(time));
    }

    @Override // p498u6.YouTubePlayer
    /* JADX INFO: renamed from: g */
    public boolean mo38440g(YouTubePlayerListener listener) {
        Intrinsics3.m34267g(listener, "listener");
        return this.listeners.remove(listener);
    }

    @Override // p498u6.YouTubePlayer
    /* JADX INFO: renamed from: h */
    public void mo38441h(String videoId, float startSeconds) {
        Intrinsics3.m34267g(videoId, "videoId");
        m40446k(this.webView, "loadVideo", videoId, Float.valueOf(startSeconds));
    }

    /* JADX INFO: renamed from: j */
    public final Set<YouTubePlayerListener> m40445j() {
        return this.listeners;
    }

    /* JADX INFO: renamed from: k */
    public final void m40446k(final WebView webView, final String str, Object... objArr) {
        final ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(obj instanceof String ? "'" + obj + "'" : obj.toString());
        }
        this.mainThread.post(new Runnable() { // from class: y6.e
            @Override // java.lang.Runnable
            public final void run() {
                WebViewYouTubePlayer3.m40444l(webView, str, arrayList);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final void m40447m() {
        this.listeners.clear();
        this.mainThread.removeCallbacksAndMessages(null);
    }
}
