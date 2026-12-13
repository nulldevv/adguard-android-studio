package p165S2;

import androidx.browser.trusted.sharing.ShareTarget;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URLConnection;
import java.util.zip.GZIPInputStream;
import p021C2.CountingInputStream;
import p021C2.CountingOutputStream;
import p165S2.MethodsImpl3;
import p444t4.Urlizer;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref2;

/* JADX INFO: renamed from: S2.i, reason: use source file name */
/* JADX INFO: compiled from: MethodsImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00028\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000fH\u0014¢\u0006\u0004\b\u0012\u0010\u0011R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\tR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m19802d2 = {"LS2/i;", "B", "LS2/c;", "Ljava/io/OutputStream;", "out", "<init>", "(Ljava/io/OutputStream;)V", "", "body", "J", "([B)LS2/i;", "", "limit", "K", "(J)LS2/i;", "Lm6/E;", "k", "()V", "C", "n", "Ljava/io/OutputStream;", "o", "p", "[B", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class MethodsImpl3<B extends MethodsImpl3<B>> extends Methods<B> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final OutputStream out;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public long limit;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public byte[] body;

    public MethodsImpl3(OutputStream out) {
        Intrinsics.m19859f(out, "out");
        this.out = out;
        this.limit = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0167 A[Catch: all -> 0x018a, TryCatch #5 {all -> 0x018a, blocks: (B:49:0x015b, B:51:0x0167, B:55:0x01ba, B:54:0x018c), top: B:60:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:54:0x018c A[Catch: all -> 0x018a, TryCatch #5 {all -> 0x018a, blocks: (B:49:0x015b, B:51:0x0167, B:55:0x01ba, B:54:0x018c), top: B:60:0x015b }] */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0167, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:54:0x018c, please report this as an issue */
    @Override // p165S2.HttpBuilder
    /* JADX INFO: renamed from: C */
    public void mo5975C() throws Throwable {
        InputStream inputStream;
        Http.Companion companion;
        long count;
        HttpURLConnection httpURLConnection = null;
        gZIPInputStream = null;
        InputStream gZIPInputStream = null;
        httpURLConnection = null;
        RequestResult2.m6030g(m6002v(), false, 1, null);
        Logger2 logger2M6014b = Http.INSTANCE.m6014b();
        Urlizer urlizer = Urlizer.f20800a;
        String string = m6006z().toString();
        Intrinsics.m19858e(string, "toString(...)");
        logger2M6014b.debug("Start binary downloading from " + urlizer.m24776i(string));
        try {
            URLConnection uRLConnectionOpenConnection = m6006z().openConnection();
            Intrinsics.m19857d(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection2.setRequestMethod(ShareTarget.METHOD_POST);
            m5990i(httpURLConnection2, m5999s());
            httpURLConnection2.setConnectTimeout(getSocketTimeout());
            httpURLConnection2.setReadTimeout(getReadTimeout());
            httpURLConnection2.setDoOutput(true);
            httpURLConnection2.connect();
            try {
                if (this.body != null) {
                    OutputStream outputStream = httpURLConnection2.getOutputStream();
                    Intrinsics.m19858e(outputStream, "getOutputStream(...)");
                    CountingOutputStream countingOutputStream = new CountingOutputStream(outputStream);
                    countingOutputStream.write(this.body);
                    countingOutputStream.flush();
                    count = countingOutputStream.getCount();
                } else {
                    count = 0;
                }
                m6002v().m6040k(httpURLConnection2.getResponseCode());
                InputStream inputStream2 = httpURLConnection2.getInputStream();
                Intrinsics.m19858e(inputStream2, "getInputStream(...)");
                CountingInputStream countingInputStream = new CountingInputStream(inputStream2);
                try {
                    gZIPInputStream = Intrinsics.m19854a("gzip", httpURLConnection2.getHeaderField("Content-Encoding")) ? new GZIPInputStream(countingInputStream) : countingInputStream;
                    byte[] bArr = new byte[4096];
                    Ref2 ref2 = new Ref2();
                    while (true) {
                        int i9 = gZIPInputStream.read(bArr);
                        ref2.f16744e = i9;
                        if (i9 == -1) {
                            InputStream inputStream3 = gZIPInputStream;
                            Http.INSTANCE.m6015c(m6006z(), countingInputStream, count);
                            m6002v().m6042m();
                            m5995o(httpURLConnection2, this.out, inputStream3);
                            return;
                        }
                        if (this.limit != -1) {
                            inputStream = gZIPInputStream;
                            try {
                                if (countingInputStream.getCount() > this.limit) {
                                    m6002v().m6037h(new C1388s(this.limit, m5997q()));
                                    Http.INSTANCE.m6015c(m6006z(), countingInputStream, 0L);
                                    m5995o(httpURLConnection2, this.out, inputStream);
                                    return;
                                }
                            } catch (Exception e9) {
                                e = e9;
                                httpURLConnection = httpURLConnection2;
                                try {
                                    companion = Http.INSTANCE;
                                    if (companion.m6014b().mo1492d()) {
                                        companion.m6014b().warn("Error downloading from " + Urlizer.f20800a.m24776i(m5997q()), e);
                                    } else {
                                        companion.m6014b().warn("Cannot download from " + Urlizer.f20800a.m24776i(m5997q()) + ": " + e.getMessage());
                                    }
                                    m6002v().m6037h(e);
                                    m5995o(httpURLConnection, this.out, inputStream);
                                } catch (Throwable th) {
                                    th = th;
                                    m5995o(httpURLConnection, this.out, inputStream);
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                httpURLConnection = httpURLConnection2;
                                m5995o(httpURLConnection, this.out, inputStream);
                                throw th;
                            }
                        } else {
                            inputStream = gZIPInputStream;
                        }
                        this.out.write(bArr, 0, ref2.f16744e);
                        gZIPInputStream = inputStream;
                    }
                } catch (Exception e10) {
                    e = e10;
                    httpURLConnection = httpURLConnection2;
                    inputStream = countingInputStream;
                    companion = Http.INSTANCE;
                    if (companion.m6014b().mo1492d()) {
                        companion.m6014b().warn("Error downloading from " + Urlizer.f20800a.m24776i(m5997q()), e);
                    } else {
                        companion.m6014b().warn("Cannot download from " + Urlizer.f20800a.m24776i(m5997q()) + ": " + e.getMessage());
                    }
                    m6002v().m6037h(e);
                    m5995o(httpURLConnection, this.out, inputStream);
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                    inputStream = countingInputStream;
                    m5995o(httpURLConnection, this.out, inputStream);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                inputStream = gZIPInputStream;
            } catch (Throwable th4) {
                th = th4;
                inputStream = gZIPInputStream;
            }
        } catch (Exception e12) {
            e = e12;
            inputStream = null;
        } catch (Throwable th5) {
            th = th5;
            inputStream = null;
        }
    }

    /* JADX INFO: renamed from: J */
    public final MethodsImpl3<B> m6010J(byte[] body) {
        Intrinsics.m19859f(body, "body");
        this.body = body;
        return this;
    }

    /* JADX INFO: renamed from: K */
    public B m6011K(long limit) {
        this.limit = limit;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.PostBuilder");
        return this;
    }

    @Override // p165S2.HttpBuilder
    /* JADX INFO: renamed from: k */
    public void mo5992k() {
    }
}
