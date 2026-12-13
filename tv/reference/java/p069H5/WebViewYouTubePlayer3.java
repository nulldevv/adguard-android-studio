package p069H5;

import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import p033D5.YouTubePlayer;
import p042E5.YouTubePlayerListener;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: H5.f, reason: use source file name */
/* JADX INFO: compiled from: WebViewYouTubePlayer.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\r\u0010\u0016\u001a\u00020\n¢\u0006\u0004\b\u0016\u0010\u000fJ/\u0010\u001b\u001a\u00020\n*\u00020\u00022\u0006\u0010\u0017\u001a\u00020\u00062\u0012\u0010\u001a\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00190\u0018\"\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u001d\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100!8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\"\u001a\u0004\b#\u0010$¨\u0006&"}, m19802d2 = {"LH5/f;", "LD5/e;", "Landroid/webkit/WebView;", "webView", "<init>", "(Landroid/webkit/WebView;)V", "", "videoId", "", "startSeconds", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;F)V", "b", "a", "()V", "LE5/d;", "listener", "", "e", "(LE5/d;)Z", "c", "j", "function", "", "", "args", "h", "(Landroid/webkit/WebView;Ljava/lang/String;[Ljava/lang/Object;)V", "Landroid/webkit/WebView;", "Landroid/os/Handler;", "Landroid/os/Handler;", "mainThread", "", "Ljava/util/Set;", "g", "()Ljava/util/Set;", "listeners", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class WebViewYouTubePlayer3 implements YouTubePlayer {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WebView webView;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Handler mainThread;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Set<YouTubePlayerListener> listeners;

    public WebViewYouTubePlayer3(WebView webView) {
        Intrinsics.m19859f(webView, "webView");
        this.webView = webView;
        this.mainThread = new Handler(Looper.getMainLooper());
        this.listeners = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: i */
    public static final void m2228i(WebView this_invoke, String function, List stringArgs) {
        Intrinsics.m19859f(this_invoke, "$this_invoke");
        Intrinsics.m19859f(function, "$function");
        Intrinsics.m19859f(stringArgs, "$stringArgs");
        this_invoke.loadUrl("javascript:" + function + "(" + _Collections.m21932v0(stringArgs, ",", null, null, 0, null, null, 62, null) + ")");
    }

    @Override // p033D5.YouTubePlayer
    /* JADX INFO: renamed from: a */
    public void mo772a() {
        m2230h(this.webView, "pauseVideo", new Object[0]);
    }

    @Override // p033D5.YouTubePlayer
    /* JADX INFO: renamed from: b */
    public void mo773b(String videoId, float startSeconds) {
        Intrinsics.m19859f(videoId, "videoId");
        m2230h(this.webView, "cueVideo", videoId, Float.valueOf(startSeconds));
    }

    @Override // p033D5.YouTubePlayer
    /* JADX INFO: renamed from: c */
    public boolean mo774c(YouTubePlayerListener listener) {
        Intrinsics.m19859f(listener, "listener");
        return this.listeners.remove(listener);
    }

    @Override // p033D5.YouTubePlayer
    /* JADX INFO: renamed from: d */
    public void mo775d(String videoId, float startSeconds) {
        Intrinsics.m19859f(videoId, "videoId");
        m2230h(this.webView, "loadVideo", videoId, Float.valueOf(startSeconds));
    }

    @Override // p033D5.YouTubePlayer
    /* JADX INFO: renamed from: e */
    public boolean mo776e(YouTubePlayerListener listener) {
        Intrinsics.m19859f(listener, "listener");
        return this.listeners.add(listener);
    }

    /* JADX INFO: renamed from: g */
    public final Set<YouTubePlayerListener> m2229g() {
        return this.listeners;
    }

    /* JADX INFO: renamed from: h */
    public final void m2230h(final WebView webView, final String str, Object... objArr) {
        final ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList.add(obj instanceof String ? "'" + obj + "'" : obj.toString());
        }
        this.mainThread.post(new Runnable() { // from class: H5.e
            @Override // java.lang.Runnable
            public final void run() {
                WebViewYouTubePlayer3.m2228i(webView, str, arrayList);
            }
        });
    }

    /* JADX INFO: renamed from: j */
    public final void m2231j() {
        this.listeners.clear();
        this.mainThread.removeCallbacksAndMessages(null);
    }
}
