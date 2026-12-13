package p243Y2;

import androidx.browser.trusted.sharing.ShareTarget;
import com.adguard.corelibs.HttpRequestHelper;
import java.io.IOException;
import java.io.OutputStream;
import p164Q3.HttpClient;
import p164Q3.HttpRequest;
import p164Q3.HttpRequestBody;
import p164Q3.HttpRequestMethod;
import p164Q3.HttpResponse;
import p164Q3.OutputStreamHttpResponseSink;
import p528x3.CloseableExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Y2.e, reason: use source file name */
/* JADX INFO: compiled from: CoreLibsHttpRequestHelper.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R4\u0010\u001d\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\u000e\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LY2/e;", "Lcom/adguard/corelibs/HttpRequestHelper;", "LQ3/a;", "httpClient", "<init>", "(LQ3/a;)V", "", "url", "", "body", "Ljava/io/OutputStream;", "out", "", "post", "(Ljava/lang/String;[BLjava/io/OutputStream;)I", "get", "(Ljava/lang/String;Ljava/io/OutputStream;)I", "LQ3/l;", "response", "method", "a", "(LQ3/l;Ljava/lang/String;)I", "LQ3/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<set-?>", "b", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "exception", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CoreLibsHttpRequestHelper implements HttpRequestHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Exception exception;

    public CoreLibsHttpRequestHelper(HttpClient httpClient) {
        Intrinsics3.m34267g(httpClient, "httpClient");
        this.httpClient = httpClient;
    }

    /* JADX INFO: renamed from: a */
    public final int m13793a(HttpResponse response, String method) throws IOException {
        if (response.getException() != null) {
            this.exception = response.getException();
            throw new IOException(response.getException());
        }
        Integer numValueOf = Integer.valueOf(response.getStatusCode());
        if (numValueOf.intValue() <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        throw new IOException("Unknown response code for " + method + " request: " + response.getStatusCode());
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final Exception getException() {
        return this.exception;
    }

    @Override // com.adguard.corelibs.HttpRequestHelper
    public int get(String url, OutputStream out) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(out, "out");
        try {
            return m13793a(HttpClient.a.m10164d(this.httpClient, url, new OutputStreamHttpResponseSink(out), null, 4, null), ShareTarget.METHOD_GET);
        } finally {
            CloseableExtensions.m39813a(out);
        }
    }

    @Override // com.adguard.corelibs.HttpRequestHelper
    public int post(String url, byte[] body, OutputStream out) {
        Intrinsics3.m34267g(url, "url");
        Intrinsics3.m34267g(body, "body");
        Intrinsics3.m34267g(out, "out");
        try {
            return m13793a(this.httpClient.mo10157a(new HttpRequest(url, HttpRequestMethod.POST, null, new HttpRequestBody.Raw(body, null, 2, null), null, new OutputStreamHttpResponseSink(out), 20, null)), ShareTarget.METHOD_POST);
        } finally {
            CloseableExtensions.m39813a(out);
        }
    }
}
