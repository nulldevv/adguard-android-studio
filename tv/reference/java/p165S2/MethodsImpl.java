package p165S2;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;
import p021C2.CountingInputStream;
import p165S2.MethodsImpl;
import p444t4.Urlizer;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref2;

/* JADX INFO: renamed from: S2.g, reason: use source file name */
/* JADX INFO: compiled from: MethodsImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\t¨\u0006\u0012"}, m19802d2 = {"LS2/g;", "B", "LS2/c;", "Ljava/io/OutputStream;", "out", "<init>", "(Ljava/io/OutputStream;)V", "", "limit", "J", "(J)LS2/g;", "Lm6/E;", "k", "()V", "C", "n", "Ljava/io/OutputStream;", "o", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class MethodsImpl<B extends MethodsImpl<B>> extends Methods<B> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final OutputStream out;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public long limit;

    public MethodsImpl(OutputStream out) {
        Intrinsics.m19859f(out, "out");
        this.out = out;
        this.limit = -1L;
    }

    @Override // p165S2.HttpBuilder
    /* JADX INFO: renamed from: C */
    public void mo5975C() throws Throwable {
        CountingInputStream countingInputStream;
        HttpURLConnection httpURLConnection = null;
        RequestResult2.m6030g(m6002v(), false, 1, null);
        Http.Companion companion = Http.INSTANCE;
        Logger2 logger2M6014b = companion.m6014b();
        Urlizer urlizer = Urlizer.f20800a;
        String string = m6006z().toString();
        Intrinsics.m19858e(string, "toString(...)");
        logger2M6014b.debug("Start binary downloading from " + urlizer.m24776i(string));
        try {
            HttpURLConnection httpURLConnectionM5974B = m5974B(m6006z(), m5999s(), true);
            try {
                if (httpURLConnectionM5974B == null) {
                    Logger2 logger2M6014b2 = companion.m6014b();
                    String string2 = m6006z().toString();
                    Intrinsics.m19858e(string2, "toString(...)");
                    logger2M6014b2.debug("Failed to download binary from " + urlizer.m24776i(string2));
                    m5995o(httpURLConnectionM5974B, this.out, null);
                    return;
                }
                InputStream inputStream = httpURLConnectionM5974B.getInputStream();
                Intrinsics.m19858e(inputStream, "getInputStream(...)");
                CountingInputStream countingInputStream2 = new CountingInputStream(inputStream);
                try {
                    InputStream gZIPInputStream = Intrinsics.m19854a("gzip", httpURLConnectionM5974B.getHeaderField("Content-Encoding")) ? new GZIPInputStream(countingInputStream2) : countingInputStream2;
                    byte[] bArr = new byte[4096];
                    Ref2 ref2 = new Ref2();
                    while (true) {
                        int i9 = gZIPInputStream.read(bArr);
                        ref2.f16744e = i9;
                        if (i9 == -1) {
                            Http.INSTANCE.m6015c(m6006z(), countingInputStream2, 0L);
                            m6002v().m6042m();
                            m5995o(httpURLConnectionM5974B, this.out, gZIPInputStream);
                            return;
                        } else {
                            if (this.limit != -1 && countingInputStream2.getCount() > this.limit) {
                                m6002v().m6037h(new C1388s(this.limit, m5997q()));
                                Http.INSTANCE.m6015c(m6006z(), countingInputStream2, 0L);
                                m5995o(httpURLConnectionM5974B, this.out, gZIPInputStream);
                                return;
                            }
                            this.out.write(bArr, 0, ref2.f16744e);
                        }
                    }
                } catch (Exception e9) {
                    countingInputStream = countingInputStream2;
                    e = e9;
                    httpURLConnection = httpURLConnectionM5974B;
                    try {
                        Http.Companion companion2 = Http.INSTANCE;
                        if (companion2.m6014b().mo1492d()) {
                            companion2.m6014b().warn("Error downloading from " + Urlizer.f20800a.m24776i(m5997q()), e);
                        } else {
                            companion2.m6014b().warn("Cannot download from " + Urlizer.f20800a.m24776i(m5997q()) + ": " + e.getMessage());
                        }
                        m6002v().m6037h(e);
                        m5995o(httpURLConnection, this.out, countingInputStream);
                    } catch (Throwable th) {
                        th = th;
                        m5995o(httpURLConnection, this.out, countingInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    countingInputStream = countingInputStream2;
                    th = th2;
                    httpURLConnection = httpURLConnectionM5974B;
                    m5995o(httpURLConnection, this.out, countingInputStream);
                    throw th;
                }
            } catch (Exception e10) {
                e = e10;
                countingInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                countingInputStream = null;
            }
        } catch (Exception e11) {
            e = e11;
            countingInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            countingInputStream = null;
        }
    }

    /* JADX INFO: renamed from: J */
    public B m6008J(long limit) {
        this.limit = limit;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.Builder");
        return this;
    }

    @Override // p165S2.HttpBuilder
    /* JADX INFO: renamed from: k */
    public void mo5992k() {
    }
}
