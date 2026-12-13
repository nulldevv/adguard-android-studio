package p505v2;

import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p323e7.Unit;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: v2.p, reason: use source file name */
/* JADX INFO: compiled from: PrivateBrowserDialog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\b\u0004\u0005\u0006\u0007\b\t\n\u000bB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\f\r\u000e\u000f\u0010\u0011\u0012¨\u0006\u0013"}, m34209d2 = {"Lv2/p;", "", "<init>", "()V", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", "Lv2/p$a;", "Lv2/p$b;", "Lv2/p$c;", "Lv2/p$d;", "Lv2/p$e;", "Lv2/p$f;", "Lv2/p$h;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class PrivateBrowserDialog {

    /* JADX INFO: renamed from: v2.p$a, reason: from toString */
    /* JADX INFO: compiled from: PrivateBrowserDialog.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0012\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\t¨\u0006\u0016"}, m34209d2 = {"Lv2/p$a;", "Lv2/p;", "", "url", "contentDisposition", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class FileDownload extends PrivateBrowserDialog {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String contentDisposition;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String mimeType;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FileDownload(String url, String contentDisposition, String mimeType) {
            super(null);
            Intrinsics3.m34267g(url, "url");
            Intrinsics3.m34267g(contentDisposition, "contentDisposition");
            Intrinsics3.m34267g(mimeType, "mimeType");
            this.url = url;
            this.contentDisposition = contentDisposition;
            this.mimeType = mimeType;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getContentDisposition() {
            return this.contentDisposition;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getMimeType() {
            return this.mimeType;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FileDownload)) {
                return false;
            }
            FileDownload fileDownload = (FileDownload) other;
            return Intrinsics3.m34262b(this.url, fileDownload.url) && Intrinsics3.m34262b(this.contentDisposition, fileDownload.contentDisposition) && Intrinsics3.m34262b(this.mimeType, fileDownload.mimeType);
        }

        public int hashCode() {
            return (((this.url.hashCode() * 31) + this.contentDisposition.hashCode()) * 31) + this.mimeType.hashCode();
        }

        public String toString() {
            return "FileDownload(url=" + this.url + ", contentDisposition=" + this.contentDisposition + ", mimeType=" + this.mimeType + ")";
        }
    }

    /* JADX INFO: renamed from: v2.p$b, reason: from toString */
    /* JADX INFO: compiled from: PrivateBrowserDialog.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"Lv2/p$b;", "Lv2/p;", "Landroid/webkit/WebView;", "view", "", "url", "jsMessage", "Landroid/webkit/JsResult;", "result", "<init>", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/webkit/WebView;", DateTokenConverter.CONVERTER_KEY, "()Landroid/webkit/WebView;", "b", "Ljava/lang/String;", "c", "Landroid/webkit/JsResult;", "()Landroid/webkit/JsResult;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class JsAlert extends PrivateBrowserDialog {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final WebView view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String jsMessage;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final JsResult result;

        public JsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            super(null);
            this.view = webView;
            this.url = str;
            this.jsMessage = str2;
            this.result = jsResult;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getJsMessage() {
            return this.jsMessage;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final JsResult getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final WebView getView() {
            return this.view;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JsAlert)) {
                return false;
            }
            JsAlert jsAlert = (JsAlert) other;
            return Intrinsics3.m34262b(this.view, jsAlert.view) && Intrinsics3.m34262b(this.url, jsAlert.url) && Intrinsics3.m34262b(this.jsMessage, jsAlert.jsMessage) && Intrinsics3.m34262b(this.result, jsAlert.result);
        }

        public int hashCode() {
            WebView webView = this.view;
            int iHashCode = (webView == null ? 0 : webView.hashCode()) * 31;
            String str = this.url;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.jsMessage;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            JsResult jsResult = this.result;
            return iHashCode3 + (jsResult != null ? jsResult.hashCode() : 0);
        }

        public String toString() {
            return "JsAlert(view=" + this.view + ", url=" + this.url + ", jsMessage=" + this.jsMessage + ", result=" + this.result + ")";
        }
    }

    /* JADX INFO: renamed from: v2.p$c, reason: from toString */
    /* JADX INFO: compiled from: PrivateBrowserDialog.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"Lv2/p$c;", "Lv2/p;", "Landroid/webkit/WebView;", "view", "", "url", "jsMessage", "Landroid/webkit/JsResult;", "result", "<init>", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/webkit/WebView;", DateTokenConverter.CONVERTER_KEY, "()Landroid/webkit/WebView;", "b", "Ljava/lang/String;", "c", "Landroid/webkit/JsResult;", "()Landroid/webkit/JsResult;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class JsBeforeUnload extends PrivateBrowserDialog {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final WebView view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String jsMessage;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final JsResult result;

        public JsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
            super(null);
            this.view = webView;
            this.url = str;
            this.jsMessage = str2;
            this.result = jsResult;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getJsMessage() {
            return this.jsMessage;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final JsResult getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final WebView getView() {
            return this.view;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JsBeforeUnload)) {
                return false;
            }
            JsBeforeUnload jsBeforeUnload = (JsBeforeUnload) other;
            return Intrinsics3.m34262b(this.view, jsBeforeUnload.view) && Intrinsics3.m34262b(this.url, jsBeforeUnload.url) && Intrinsics3.m34262b(this.jsMessage, jsBeforeUnload.jsMessage) && Intrinsics3.m34262b(this.result, jsBeforeUnload.result);
        }

        public int hashCode() {
            WebView webView = this.view;
            int iHashCode = (webView == null ? 0 : webView.hashCode()) * 31;
            String str = this.url;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.jsMessage;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            JsResult jsResult = this.result;
            return iHashCode3 + (jsResult != null ? jsResult.hashCode() : 0);
        }

        public String toString() {
            return "JsBeforeUnload(view=" + this.view + ", url=" + this.url + ", jsMessage=" + this.jsMessage + ", result=" + this.result + ")";
        }
    }

    /* JADX INFO: renamed from: v2.p$d, reason: from toString */
    /* JADX INFO: compiled from: PrivateBrowserDialog.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u0015\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"Lv2/p$d;", "Lv2/p;", "Landroid/webkit/WebView;", "view", "", "url", "jsMessage", "Landroid/webkit/JsResult;", "result", "<init>", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsResult;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/webkit/WebView;", DateTokenConverter.CONVERTER_KEY, "()Landroid/webkit/WebView;", "b", "Ljava/lang/String;", "c", "Landroid/webkit/JsResult;", "()Landroid/webkit/JsResult;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class JsConfirm extends PrivateBrowserDialog {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final WebView view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String jsMessage;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final JsResult result;

        public JsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            super(null);
            this.view = webView;
            this.url = str;
            this.jsMessage = str2;
            this.result = jsResult;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getJsMessage() {
            return this.jsMessage;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final JsResult getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final WebView getView() {
            return this.view;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JsConfirm)) {
                return false;
            }
            JsConfirm jsConfirm = (JsConfirm) other;
            return Intrinsics3.m34262b(this.view, jsConfirm.view) && Intrinsics3.m34262b(this.url, jsConfirm.url) && Intrinsics3.m34262b(this.jsMessage, jsConfirm.jsMessage) && Intrinsics3.m34262b(this.result, jsConfirm.result);
        }

        public int hashCode() {
            WebView webView = this.view;
            int iHashCode = (webView == null ? 0 : webView.hashCode()) * 31;
            String str = this.url;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.jsMessage;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            JsResult jsResult = this.result;
            return iHashCode3 + (jsResult != null ? jsResult.hashCode() : 0);
        }

        public String toString() {
            return "JsConfirm(view=" + this.view + ", url=" + this.url + ", jsMessage=" + this.jsMessage + ", result=" + this.result + ")";
        }
    }

    /* JADX INFO: renamed from: v2.p$e, reason: from toString */
    /* JADX INFO: compiled from: PrivateBrowserDialog.kt */
    @Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001b\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m34209d2 = {"Lv2/p$e;", "Lv2/p;", "Landroid/webkit/WebView;", "view", "", "url", "jsMessage", "defaultValue", "Landroid/webkit/JsPromptResult;", "result", "<init>", "(Landroid/webkit/WebView;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/webkit/JsPromptResult;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/webkit/WebView;", "e", "()Landroid/webkit/WebView;", "b", "Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "c", "Landroid/webkit/JsPromptResult;", "()Landroid/webkit/JsPromptResult;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class JsPrompt extends PrivateBrowserDialog {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final WebView view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String jsMessage;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final String defaultValue;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final JsPromptResult result;

        public JsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            super(null);
            this.view = webView;
            this.url = str;
            this.jsMessage = str2;
            this.defaultValue = str3;
            this.result = jsPromptResult;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getDefaultValue() {
            return this.defaultValue;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getJsMessage() {
            return this.jsMessage;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final JsPromptResult getResult() {
            return this.result;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final WebView getView() {
            return this.view;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof JsPrompt)) {
                return false;
            }
            JsPrompt jsPrompt = (JsPrompt) other;
            return Intrinsics3.m34262b(this.view, jsPrompt.view) && Intrinsics3.m34262b(this.url, jsPrompt.url) && Intrinsics3.m34262b(this.jsMessage, jsPrompt.jsMessage) && Intrinsics3.m34262b(this.defaultValue, jsPrompt.defaultValue) && Intrinsics3.m34262b(this.result, jsPrompt.result);
        }

        public int hashCode() {
            WebView webView = this.view;
            int iHashCode = (webView == null ? 0 : webView.hashCode()) * 31;
            String str = this.url;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.jsMessage;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.defaultValue;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            JsPromptResult jsPromptResult = this.result;
            return iHashCode4 + (jsPromptResult != null ? jsPromptResult.hashCode() : 0);
        }

        public String toString() {
            return "JsPrompt(view=" + this.view + ", url=" + this.url + ", jsMessage=" + this.jsMessage + ", defaultValue=" + this.defaultValue + ", result=" + this.result + ")";
        }
    }

    /* JADX INFO: renamed from: v2.p$f, reason: from toString */
    /* JADX INFO: compiled from: PrivateBrowserDialog.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u001cR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001d\u001a\u0004\b\u001a\u0010\r¨\u0006\u001e"}, m34209d2 = {"Lv2/p$f;", "Lv2/p;", "Landroid/webkit/WebView;", "view", "Lkotlin/Function1;", "Lv2/p$g;", "Le7/E;", "handler", "", "host", "<init>", "(Landroid/webkit/WebView;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/webkit/WebView;", "c", "()Landroid/webkit/WebView;", "b", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class LogIn extends PrivateBrowserDialog {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final WebView view;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Function1<LogInCredentials, Unit> handler;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final String host;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public LogIn(WebView webView, Function1<? super LogInCredentials, Unit> handler, String str) {
            super(null);
            Intrinsics3.m34267g(handler, "handler");
            this.view = webView;
            this.handler = handler;
            this.host = str;
        }

        /* JADX INFO: renamed from: a */
        public final Function1<LogInCredentials, Unit> m39237a() {
            return this.handler;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getHost() {
            return this.host;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final WebView getView() {
            return this.view;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogIn)) {
                return false;
            }
            LogIn logIn = (LogIn) other;
            return Intrinsics3.m34262b(this.view, logIn.view) && Intrinsics3.m34262b(this.handler, logIn.handler) && Intrinsics3.m34262b(this.host, logIn.host);
        }

        public int hashCode() {
            WebView webView = this.view;
            int iHashCode = (((webView == null ? 0 : webView.hashCode()) * 31) + this.handler.hashCode()) * 31;
            String str = this.host;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "LogIn(view=" + this.view + ", handler=" + this.handler + ", host=" + this.host + ")";
        }
    }

    /* JADX INFO: renamed from: v2.p$g, reason: from toString */
    /* JADX INFO: compiled from: PrivateBrowserDialog.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0010B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0013\u0010\b¨\u0006\u0014"}, m34209d2 = {"Lv2/p$g;", "", "", "login", "password", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class LogInCredentials {

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);

        /* JADX INFO: renamed from: d */
        public static final LogInCredentials f41097d = new LogInCredentials(null, null);

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String login;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final String password;

        /* JADX INFO: renamed from: v2.p$g$a, reason: from kotlin metadata */
        /* JADX INFO: compiled from: PrivateBrowserDialog.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lv2/p$g$a;", "", "<init>", "()V", "Lv2/p$g;", "emptyCredentials", "Lv2/p$g;", "a", "()Lv2/p$g;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class Companion {
            public Companion() {
            }

            /* JADX INFO: renamed from: a */
            public final LogInCredentials m39243a() {
                return LogInCredentials.f41097d;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public LogInCredentials(String str, String str2) {
            this.login = str;
            this.password = str2;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getLogin() {
            return this.login;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof LogInCredentials)) {
                return false;
            }
            LogInCredentials logInCredentials = (LogInCredentials) other;
            return Intrinsics3.m34262b(this.login, logInCredentials.login) && Intrinsics3.m34262b(this.password, logInCredentials.password);
        }

        public int hashCode() {
            String str = this.login;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.password;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "LogInCredentials(login=" + this.login + ", password=" + this.password + ")";
        }
    }

    /* JADX INFO: renamed from: v2.p$h, reason: from toString */
    /* JADX INFO: compiled from: PrivateBrowserDialog.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0007¨\u0006\u0012"}, m34209d2 = {"Lv2/p$h;", "Lv2/p;", "", "url", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ShareYouTube extends PrivateBrowserDialog {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String url;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareYouTube(String url) {
            super(null);
            Intrinsics3.m34267g(url, "url");
            this.url = url;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShareYouTube) && Intrinsics3.m34262b(this.url, ((ShareYouTube) other).url);
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        public String toString() {
            return "ShareYouTube(url=" + this.url + ")";
        }
    }

    public PrivateBrowserDialog() {
    }

    public /* synthetic */ PrivateBrowserDialog(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
