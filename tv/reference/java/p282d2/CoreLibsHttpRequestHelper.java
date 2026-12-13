package p282d2;

import androidx.browser.trusted.sharing.ShareTarget;
import com.adguard.corelibs.HttpRequestHelper;
import java.io.IOException;
import java.io.OutputStream;
import p003A2.CloseableExtensions;
import p174T2.HttpClient;
import p174T2.HttpRequest;
import p174T2.HttpRequestBody;
import p174T2.HttpRequestMethod;
import p174T2.HttpResponse;
import p174T2.OutputStreamHttpResponseSink;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: d2.e, reason: use source file name */
/* JADX INFO: compiled from: CoreLibsHttpRequestHelper.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\r\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ \u0010\u000f\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R4\u0010\u001d\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00182\u000e\u0010\u0019\u001a\n\u0018\u00010\u0017j\u0004\u0018\u0001`\u00188\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001e"}, m19802d2 = {"Ld2/e;", "Lcom/adguard/corelibs/HttpRequestHelper;", "LT2/a;", "httpClient", "<init>", "(LT2/a;)V", "", "url", "", "body", "Ljava/io/OutputStream;", "out", "", "post", "(Ljava/lang/String;[BLjava/io/OutputStream;)I", "get", "(Ljava/lang/String;Ljava/io/OutputStream;)I", "LT2/l;", "response", "method", "a", "(LT2/l;Ljava/lang/String;)I", "LT2/a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<set-?>", "b", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "exception", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CoreLibsHttpRequestHelper implements HttpRequestHelper {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final HttpClient httpClient;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Exception exception;

    public CoreLibsHttpRequestHelper(HttpClient httpClient) {
        Intrinsics.m19859f(httpClient, "httpClient");
        this.httpClient = httpClient;
    }

    /* JADX INFO: renamed from: a */
    public final int m14322a(HttpResponse response, String method) throws IOException {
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
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(out, "out");
        try {
            return m14322a(HttpClient.a.m6227d(this.httpClient, url, new OutputStreamHttpResponseSink(out), null, 4, null), ShareTarget.METHOD_GET);
        } finally {
            CloseableExtensions.m84a(out);
        }
    }

    @Override // com.adguard.corelibs.HttpRequestHelper
    public int post(String url, byte[] body, OutputStream out) {
        Intrinsics.m19859f(url, "url");
        Intrinsics.m19859f(body, "body");
        Intrinsics.m19859f(out, "out");
        try {
            return m14322a(this.httpClient.mo6220a(new HttpRequest(url, HttpRequestMethod.POST, null, new HttpRequestBody.Raw(body, null, 2, null), null, new OutputStreamHttpResponseSink(out), 20, null)), ShareTarget.METHOD_POST);
        } finally {
            CloseableExtensions.m84a(out);
        }
    }
}
