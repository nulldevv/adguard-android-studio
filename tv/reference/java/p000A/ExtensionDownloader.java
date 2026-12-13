package p000A;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import p016B6.InterfaceC0107a;
import p174T2.C1478r;
import p174T2.HttpClient;
import p174T2.HttpRequestBuilder;
import p174T2.HttpResponse;
import p197V7.Charsets;
import p376m6.Unit;
import p443t3.InterfaceC7168a;
import p444t4.Urlizer;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p496y6.Closeable;
import p496y6.ReadWrite2;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: A.b, reason: use source file name */
/* JADX INFO: compiled from: ExtensionDownloader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u001d2\u00020\u0001:\u0003\u0014\u000e\u0012B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"LA/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "url", "fallbackDomain", "Lt3/a;", "fsAdapter", "LT2/a;", "httpClient", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lt3/a;LT2/a;)V", "LA/b$c;", "b", "()LA/b$c;", "LT2/l;", "response", "c", "(LT2/l;)LA/b$c;", "a", "Landroid/content/Context;", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "Lt3/a;", "e", "LT2/a;", "f", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ExtensionDownloader {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f9g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(ExtensionDownloader.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String fallbackDomain;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC7168a fsAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: A.b$b */
    /* JADX INFO: compiled from: ExtensionDownloader.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m19802d2 = {"LA/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "LocalFileNotFound", "LocalFileNotAllowedToOpen", "FileNotDownloaded", "AllOkay", "DownloadedFileTooLarge", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum b {
        LocalFileNotFound,
        LocalFileNotAllowedToOpen,
        FileNotDownloaded,
        AllOkay,
        DownloadedFileTooLarge;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: A.b$c */
    /* JADX INFO: compiled from: ExtensionDownloader.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0013"}, m19802d2 = {"LA/b$c;", "", "", "source", "LA/b$b;", "explanation", "url", "<init>", "(Ljava/lang/String;LA/b$b;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "LA/b$b;", "()LA/b$b;", "c", "getUrl", DateTokenConverter.CONVERTER_KEY, "stateForLog", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String source;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final b explanation;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final String stateForLog;

        public c(String str, b explanation, String url) {
            Intrinsics.m19859f(explanation, "explanation");
            Intrinsics.m19859f(url, "url");
            this.source = str;
            this.explanation = explanation;
            this.url = url;
            this.stateForLog = "'Download extension' result explanation=" + explanation + " url=" + url;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final b getExplanation() {
            return this.explanation;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getStateForLog() {
            return this.stateForLog;
        }
    }

    /* JADX INFO: renamed from: A.b$d */
    /* JADX INFO: compiled from: ExtensionDownloader.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LT2/h;", "Lm6/E;", "a", "(LT2/h;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m16a(HttpRequestBuilder get) {
            Intrinsics.m19859f(get, "$this$get");
            String str = ExtensionDownloader.this.fallbackDomain;
            if (str != null) {
                get.m6255e(str);
            }
            get.m6260j(20971520L);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m16a(httpRequestBuilder);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: A.b$e */
    /* JADX INFO: compiled from: ExtensionDownloader.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class e extends Lambda implements InterfaceC0107a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpResponse f20e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(HttpResponse httpResponse) {
            super(0);
            this.f20e = httpResponse;
        }

        @Override // p016B6.InterfaceC0107a
        public final String invoke() {
            return "'Download extension' request result: code=" + this.f20e.getStatusCode() + " success=" + this.f20e.m6278e() + " url=" + this.f20e.getUrl();
        }
    }

    public ExtensionDownloader(Context context, String url, String str, InterfaceC7168a fsAdapter, HttpClient httpClient) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        Intrinsics.m19859f(httpClient, "httpClient");
        this.context = context;
        this.url = url;
        this.fallbackDomain = str;
        this.fsAdapter = fsAdapter;
        this.httpClient = httpClient;
    }

    /* JADX INFO: renamed from: b */
    public final c m11b() throws IOException {
        String strM26251f;
        Logger2 logger2 = f9g;
        logger2.info("Download extension from " + this.url);
        if (!Urlizer.f20800a.m24775h(this.url)) {
            HttpResponse httpResponseMo6223d = this.httpClient.mo6223d(this.url, new d());
            logger2.mo1498n(httpResponseMo6223d.getException(), new e(httpResponseMo6223d));
            Exception exception = httpResponseMo6223d.getException();
            if (exception instanceof C1478r) {
                return new c(null, b.DownloadedFileTooLarge, this.url);
            }
            return exception == null ? m12c(httpResponseMo6223d) : new c(null, b.FileNotDownloaded, this.url);
        }
        try {
            InputStream inputStreamMo18809d = this.fsAdapter.mo18809d(Uri.parse(this.url));
            if (inputStreamMo18809d != null) {
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(inputStreamMo18809d, Charsets.UTF_8);
                    try {
                        strM26251f = ReadWrite2.m26251f(inputStreamReader);
                        Closeable.m26207a(inputStreamReader, null);
                        Closeable.m26207a(inputStreamMo18809d, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Closeable.m26207a(inputStreamReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        Closeable.m26207a(inputStreamMo18809d, th3);
                        throw th4;
                    }
                }
            } else {
                strM26251f = null;
            }
            if (strM26251f != null) {
                return new c(strM26251f, b.AllOkay, this.url);
            }
            logger2.warn("File with extension not found by uri " + this.url);
            return new c(null, b.LocalFileNotFound, this.url);
        } catch (SecurityException e9) {
            f9g.error("The error occurred while opening input stream by url " + this.url, e9);
            return new c(null, b.LocalFileNotAllowedToOpen, this.url);
        }
    }

    /* JADX INFO: renamed from: c */
    public final c m12c(HttpResponse response) {
        b bVar;
        String strM6274a = response.m6274a();
        if (strM6274a == null) {
            f9g.info("Extension has not been downloaded by URL " + this.url);
            bVar = b.FileNotDownloaded;
        } else {
            bVar = b.AllOkay;
        }
        return new c(strM6274a, bVar, this.url);
    }
}
