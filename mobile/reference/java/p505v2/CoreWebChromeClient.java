package p505v2;

import android.graphics.Bitmap;
import android.net.Uri;
import android.view.View;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Closeable;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p488t7.InterfaceC10192p;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: v2.e, reason: use source file name */
/* JADX INFO: compiled from: CoreWebChromeClient.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u001e\u0018\u0000 G2\u00020\u00012\u00020\u0002:\u0001HBy\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012*\u0010\t\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u0005\u0012\u001c\u0010\f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\b0\n\u0012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0017\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0016\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010 \u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!JA\u0010$\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\u0010\"\u001a\u0004\u0018\u00010\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b$\u0010%J7\u0010&\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b&\u0010!J7\u0010'\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\u0010\u001d\u001a\u0004\u0018\u00010\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b'\u0010!J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010)J#\u0010-\u001a\u00020\b2\b\u0010\u0015\u001a\u0004\u0018\u00010*2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\bH\u0016¢\u0006\u0004\b/\u00100J-\u00101\u001a\u00020\b2\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\bH\u0016¢\u0006\u0004\b3\u00100R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R8\u0010\t\u001a&\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\b0\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R*\u0010\f\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\b0\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R$\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010@\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010C\u001a\u0004\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010BR\u001e\u0010F\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bD\u00105\u0012\u0004\bE\u00100¨\u0006I"}, m34209d2 = {"Lv2/e;", "Landroid/webkit/WebChromeClient;", "Ljava/io/Closeable;", "", "namespaceId", "Lkotlin/Function4;", "Landroid/webkit/WebView;", "", "Le7/E;", "onProgressChangedListener", "Lkotlin/Function2;", "Landroid/graphics/Bitmap;", "onReceivedIconListener", "Lkotlin/Function1;", "Lv2/p;", "", "browserDialogListener", "Lv2/l;", "fullscreenEventListener", "<init>", "(Ljava/lang/String;Lt7/p;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lv2/l;)V", "view", "newProgress", "onProgressChanged", "(Landroid/webkit/WebView;I)V", "icon", "onReceivedIcon", "(Landroid/webkit/WebView;Landroid/graphics/Bitmap;)V", "url", "jsMessage", "Landroid/webkit/JsResult;", "result", "onJsAlert", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)Z", "defaultValue", "Landroid/webkit/JsPromptResult;", "onJsPrompt", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)Z", "onJsConfirm", "onJsBeforeUnload", "getDefaultVideoPoster", "()Landroid/graphics/Bitmap;", "Landroid/view/View;", "Landroid/webkit/WebChromeClient$CustomViewCallback;", "callback", "onShowCustomView", "(Landroid/view/View;Landroid/webkit/WebChromeClient$CustomViewCallback;)V", "onHideCustomView", "()V", "f", "(Lkotlin/jvm/functions/Function1;Lv2/l;)V", "close", "e", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "Lt7/p;", "j", "Lkotlin/jvm/functions/Function2;", "k", "Lkotlin/jvm/functions/Function1;", "l", "Lv2/l;", "m", "Landroid/view/View;", "customView", "n", "Landroid/webkit/JsResult;", "jsResult", "o", "getLastBeforeUnloadUrl$annotations", "lastBeforeUnloadUrl", "p", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CoreWebChromeClient extends WebChromeClient implements Closeable {

    /* JADX INFO: renamed from: q */
    public static final AsyncLoggerDecorator f41027q = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(CoreWebChromeClient.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String namespaceId;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final InterfaceC10192p<WebView, Integer, String, String, Unit> onProgressChangedListener;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Function2<String, Bitmap, Unit> onReceivedIconListener;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public FullscreenEventListener fullscreenEventListener;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public View customView;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public JsResult jsResult;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public String lastBeforeUnloadUrl;

    /* JADX WARN: Multi-variable type inference failed */
    public CoreWebChromeClient(String namespaceId, InterfaceC10192p<? super WebView, ? super Integer, ? super String, ? super String, Unit> onProgressChangedListener, Function2<? super String, ? super Bitmap, Unit> onReceivedIconListener, Function1<? super PrivateBrowserDialog, Boolean> function1, FullscreenEventListener fullscreenEventListener) {
        Intrinsics3.m34267g(namespaceId, "namespaceId");
        Intrinsics3.m34267g(onProgressChangedListener, "onProgressChangedListener");
        Intrinsics3.m34267g(onReceivedIconListener, "onReceivedIconListener");
        this.namespaceId = namespaceId;
        this.onProgressChangedListener = onProgressChangedListener;
        this.onReceivedIconListener = onReceivedIconListener;
        this.browserDialogListener = function1;
        this.fullscreenEventListener = fullscreenEventListener;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JsResult jsResult = this.jsResult;
        if (jsResult != null) {
            jsResult.cancel();
        }
        this.jsResult = null;
        this.lastBeforeUnloadUrl = null;
        this.browserDialogListener = null;
        this.fullscreenEventListener = null;
    }

    /* JADX INFO: renamed from: f */
    public final void m39186f(Function1<? super PrivateBrowserDialog, Boolean> browserDialogListener, FullscreenEventListener fullscreenEventListener) {
        this.browserDialogListener = browserDialogListener;
        this.fullscreenEventListener = fullscreenEventListener;
    }

    @Override // android.webkit.WebChromeClient
    public Bitmap getDefaultVideoPoster() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
        Intrinsics3.m34266f(bitmapCreateBitmap, "createBitmap(...)");
        return bitmapCreateBitmap;
    }

    @Override // android.webkit.WebChromeClient
    public void onHideCustomView() {
        if (this.customView == null) {
            return;
        }
        FullscreenEventListener fullscreenEventListener = this.fullscreenEventListener;
        if (fullscreenEventListener != null) {
            fullscreenEventListener.mo27894e();
        }
        this.customView = null;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsAlert(WebView view, String url, String jsMessage, JsResult result) {
        this.jsResult = result;
        Function1<? super PrivateBrowserDialog, Boolean> function1 = this.browserDialogListener;
        if (function1 != null) {
            return function1.invoke(new PrivateBrowserDialog.JsAlert(view, url, jsMessage, result)).booleanValue();
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsBeforeUnload(WebView view, String url, String jsMessage, JsResult result) {
        String str = this.lastBeforeUnloadUrl;
        if (str != null) {
            try {
                if (!Intrinsics3.m34262b(str, url) && Intrinsics3.m34262b(Uri.parse(str).buildUpon().scheme(Uri.parse(url).getScheme()).build().toString(), url)) {
                    if (result != null) {
                        result.confirm();
                    }
                    this.lastBeforeUnloadUrl = null;
                    return true;
                }
                this.lastBeforeUnloadUrl = null;
            } catch (Throwable th) {
                f41027q.error("Failed to compare old OnBeforeUnloadUrl: " + str + " and new OnBeforeUnloadUrl: " + url, th);
            }
        }
        this.lastBeforeUnloadUrl = url;
        this.jsResult = result;
        Function1<? super PrivateBrowserDialog, Boolean> function1 = this.browserDialogListener;
        if (function1 != null) {
            return function1.invoke(new PrivateBrowserDialog.JsBeforeUnload(view, url, jsMessage, result)).booleanValue();
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsConfirm(WebView view, String url, String jsMessage, JsResult result) {
        this.jsResult = result;
        Function1<? super PrivateBrowserDialog, Boolean> function1 = this.browserDialogListener;
        if (function1 != null) {
            return function1.invoke(new PrivateBrowserDialog.JsConfirm(view, url, jsMessage, result)).booleanValue();
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public boolean onJsPrompt(WebView view, String url, String jsMessage, String defaultValue, JsPromptResult result) {
        this.jsResult = result;
        Function1<? super PrivateBrowserDialog, Boolean> function1 = this.browserDialogListener;
        if (function1 != null) {
            return function1.invoke(new PrivateBrowserDialog.JsPrompt(view, url, jsMessage, defaultValue, result)).booleanValue();
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView view, int newProgress) {
        f41027q.debug("onProgressChanged: url=" + (view != null ? view.getUrl() : null) + ", viewProgress=" + (view != null ? Integer.valueOf(view.getProgress()) : null) + ", progress=" + newProgress);
        this.onProgressChangedListener.invoke(view, Integer.valueOf(view != null ? view.getProgress() : newProgress), view != null ? view.getUrl() : null, view != null ? view.getTitle() : null);
        if (Intrinsics3.m34262b(this.lastBeforeUnloadUrl, view != null ? view.getUrl() : null) && newProgress == 100) {
            this.lastBeforeUnloadUrl = null;
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onReceivedIcon(WebView view, Bitmap icon) {
        super.onReceivedIcon(view, icon);
        Function2<String, Bitmap, Unit> function2 = this.onReceivedIconListener;
        String url = view != null ? view.getUrl() : null;
        if (view == null || view.getProgress() <= 10) {
            icon = null;
        }
        function2.mo40893invoke(url, icon);
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback callback) {
        if (this.customView != null || view == null || callback == null) {
            return;
        }
        this.customView = view;
        FullscreenEventListener fullscreenEventListener = this.fullscreenEventListener;
        if (fullscreenEventListener != null) {
            fullscreenEventListener.mo27889a(view, callback);
        }
    }
}
