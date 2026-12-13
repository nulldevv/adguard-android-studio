package p020C;

import android.content.Context;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p139N8.Charsets;
import p164Q3.C1833r;
import p164Q3.HttpClient;
import p164Q3.HttpRequestBuilder;
import p164Q3.HttpResponse;
import p323e7.Unit;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p452q4.InterfaceC9980a;
import p455q7.Closeable;
import p455q7.ReadWrite2;
import p488t7.InterfaceC10177a;
import p530x5.Urlizer;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C.b, reason: use source file name */
/* JADX INFO: compiled from: ExtensionDownloader.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 \u001d2\u00020\u0001:\u0003\u0014\u000e\u0012B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LC/b;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "url", "fallbackDomain", "Lq4/a;", "fsAdapter", "LQ3/a;", "httpClient", "<init>", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lq4/a;LQ3/a;)V", "LC/b$c;", "b", "()LC/b$c;", "LQ3/l;", "response", "c", "(LQ3/l;)LC/b$c;", "a", "Landroid/content/Context;", "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "Lq4/a;", "e", "LQ3/a;", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionDownloader {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f605g = LoggerFactory.f756a.m1215b(Reflection.m34216b(ExtensionDownloader.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String url;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final String fallbackDomain;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final InterfaceC9980a fsAdapter;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: C.b$b */
    /* JADX INFO: compiled from: ExtensionDownloader.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, m34209d2 = {"LC/b$b;", "", "<init>", "(Ljava/lang/String;I)V", "LocalFileNotFound", "LocalFileNotAllowedToOpen", "FileNotDownloaded", "AllOkay", "DownloadedFileTooLarge", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        LocalFileNotFound,
        LocalFileNotAllowedToOpen,
        FileNotDownloaded,
        AllOkay,
        DownloadedFileTooLarge;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: C.b$c */
    /* JADX INFO: compiled from: ExtensionDownloader.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0012\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\n\u001a\u0004\b\u000f\u0010\f¨\u0006\u0013"}, m34209d2 = {"LC/b$c;", "", "", "source", "LC/b$b;", "explanation", "url", "<init>", "(Ljava/lang/String;LC/b$b;Ljava/lang/String;)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "LC/b$b;", "()LC/b$b;", "c", "getUrl", DateTokenConverter.CONVERTER_KEY, "stateForLog", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
            Intrinsics3.m34267g(explanation, "explanation");
            Intrinsics3.m34267g(url, "url");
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

    /* JADX INFO: renamed from: C.b$d */
    /* JADX INFO: compiled from: ExtensionDownloader.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LQ3/h;", "Le7/E;", "a", "(LQ3/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<HttpRequestBuilder, Unit> {
        public d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m1004a(HttpRequestBuilder get) {
            Intrinsics3.m34267g(get, "$this$get");
            String str = ExtensionDownloader.this.fallbackDomain;
            if (str != null) {
                get.m10192e(str);
            }
            get.m10197j(20971520L);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HttpRequestBuilder httpRequestBuilder) {
            m1004a(httpRequestBuilder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: C.b$e */
    /* JADX INFO: compiled from: ExtensionDownloader.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpResponse f616e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(HttpResponse httpResponse) {
            super(0);
            this.f616e = httpResponse;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return "'Download extension' request result: code=" + this.f616e.getStatusCode() + " success=" + this.f616e.m10215e() + " url=" + this.f616e.getUrl();
        }
    }

    public ExtensionDownloader(Context context, String url, String str, InterfaceC9980a fsAdapter, HttpClient httpClient) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        Intrinsics3.m34267g(httpClient, "httpClient");
        this.context = context;
        this.url = url;
        this.fallbackDomain = str;
        this.fsAdapter = fsAdapter;
        this.httpClient = httpClient;
    }

    /* JADX INFO: renamed from: b */
    public final c m999b() throws IOException {
        String strM37626f;
        Logger2 logger2 = f605g;
        logger2.info("Download extension from " + this.url);
        if (!Urlizer.f41809a.m39970h(this.url)) {
            HttpResponse httpResponseMo10160d = this.httpClient.mo10160d(this.url, new d());
            logger2.mo1126g(httpResponseMo10160d.getException(), new e(httpResponseMo10160d));
            Exception exception = httpResponseMo10160d.getException();
            if (exception instanceof C1833r) {
                return new c(null, b.DownloadedFileTooLarge, this.url);
            }
            return exception == null ? m1000c(httpResponseMo10160d) : new c(null, b.FileNotDownloaded, this.url);
        }
        try {
            InputStream inputStreamMo9406c = this.fsAdapter.mo9406c(Uri.parse(this.url));
            if (inputStreamMo9406c != null) {
                try {
                    InputStreamReader inputStreamReader = new InputStreamReader(inputStreamMo9406c, Charsets.UTF_8);
                    try {
                        strM37626f = ReadWrite2.m37626f(inputStreamReader);
                        Closeable.m37581a(inputStreamReader, null);
                        Closeable.m37581a(inputStreamMo9406c, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            Closeable.m37581a(inputStreamReader, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        Closeable.m37581a(inputStreamMo9406c, th3);
                        throw th4;
                    }
                }
            } else {
                strM37626f = null;
            }
            if (strM37626f != null) {
                return new c(strM37626f, b.AllOkay, this.url);
            }
            logger2.warn("File with extension not found by uri " + this.url);
            return new c(null, b.LocalFileNotFound, this.url);
        } catch (SecurityException e10) {
            f605g.error("The error occurred while opening input stream by url " + this.url, e10);
            return new c(null, b.LocalFileNotAllowedToOpen, this.url);
        }
    }

    /* JADX INFO: renamed from: c */
    public final c m1000c(HttpResponse response) {
        b bVar;
        String strM10211a = response.m10211a();
        if (strM10211a == null) {
            f605g.info("Extension has not been downloaded by URL " + this.url);
            bVar = b.FileNotDownloaded;
        } else {
            bVar = b.AllOkay;
        }
        return new c(strM10211a, bVar, this.url);
    }
}
