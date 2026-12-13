package p154P3;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;
import kotlin.Logger2;
import p154P3.MethodsImpl;
import p530x5.Urlizer;
import p548z3.CountingInputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Ref2;

/* JADX INFO: renamed from: P3.g, reason: use source file name */
/* JADX INFO: compiled from: MethodsImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0016\u0010\b\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\t¨\u0006\u0012"}, m34209d2 = {"LP3/g;", "B", "LP3/c;", "Ljava/io/OutputStream;", "out", "<init>", "(Ljava/io/OutputStream;)V", "", "limit", "J", "(J)LP3/g;", "Le7/E;", "k", "()V", "C", "n", "Ljava/io/OutputStream;", "o", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class MethodsImpl<B extends MethodsImpl<B>> extends Methods<B> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final OutputStream out;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public long limit;

    public MethodsImpl(OutputStream out) {
        Intrinsics3.m34267g(out, "out");
        this.out = out;
        this.limit = -1L;
    }

    @Override // p154P3.HttpBuilder
    /* JADX INFO: renamed from: C */
    public void mo9540C() throws Throwable {
        CountingInputStream countingInputStream;
        HttpURLConnection httpURLConnection = null;
        RequestResult2.m9596g(m9567v(), false, 1, null);
        Http.Companion companion = Http.INSTANCE;
        Logger2 logger2M9580b = companion.m9580b();
        Urlizer urlizer = Urlizer.f41809a;
        String string = m9571z().toString();
        Intrinsics3.m34266f(string, "toString(...)");
        logger2M9580b.debug("Start binary downloading from " + urlizer.m39971i(string));
        try {
            HttpURLConnection httpURLConnectionM9539B = m9539B(m9571z(), m9564s(), true);
            try {
                if (httpURLConnectionM9539B == null) {
                    Logger2 logger2M9580b2 = companion.m9580b();
                    String string2 = m9571z().toString();
                    Intrinsics3.m34266f(string2, "toString(...)");
                    logger2M9580b2.debug("Failed to download binary from " + urlizer.m39971i(string2));
                    m9560o(httpURLConnectionM9539B, this.out, null);
                    return;
                }
                InputStream inputStream = httpURLConnectionM9539B.getInputStream();
                Intrinsics3.m34266f(inputStream, "getInputStream(...)");
                CountingInputStream countingInputStream2 = new CountingInputStream(inputStream);
                try {
                    InputStream gZIPInputStream = Intrinsics3.m34262b("gzip", httpURLConnectionM9539B.getHeaderField("Content-Encoding")) ? new GZIPInputStream(countingInputStream2) : countingInputStream2;
                    byte[] bArr = new byte[4096];
                    Ref2 ref2 = new Ref2();
                    while (true) {
                        int i10 = gZIPInputStream.read(bArr);
                        ref2.f36705e = i10;
                        if (i10 == -1) {
                            Http.INSTANCE.m9581c(m9571z(), countingInputStream2, 0L);
                            m9567v().m9608m();
                            m9560o(httpURLConnectionM9539B, this.out, gZIPInputStream);
                            return;
                        } else {
                            if (this.limit != -1 && countingInputStream2.getCount() > this.limit) {
                                m9567v().m9603h(new C1636s(this.limit, m9562q()));
                                Http.INSTANCE.m9581c(m9571z(), countingInputStream2, 0L);
                                m9560o(httpURLConnectionM9539B, this.out, gZIPInputStream);
                                return;
                            }
                            this.out.write(bArr, 0, ref2.f36705e);
                        }
                    }
                } catch (Exception e10) {
                    countingInputStream = countingInputStream2;
                    e = e10;
                    httpURLConnection = httpURLConnectionM9539B;
                    try {
                        Http.Companion companion2 = Http.INSTANCE;
                        if (companion2.m9580b().mo1122c()) {
                            companion2.m9580b().warn("Error downloading from " + Urlizer.f41809a.m39971i(m9562q()), e);
                        } else {
                            companion2.m9580b().warn("Cannot download from " + Urlizer.f41809a.m39971i(m9562q()) + ": " + e.getMessage());
                        }
                        m9567v().m9603h(e);
                        m9560o(httpURLConnection, this.out, countingInputStream);
                    } catch (Throwable th) {
                        th = th;
                        m9560o(httpURLConnection, this.out, countingInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    countingInputStream = countingInputStream2;
                    th = th2;
                    httpURLConnection = httpURLConnectionM9539B;
                    m9560o(httpURLConnection, this.out, countingInputStream);
                    throw th;
                }
            } catch (Exception e11) {
                e = e11;
                countingInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                countingInputStream = null;
            }
        } catch (Exception e12) {
            e = e12;
            countingInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            countingInputStream = null;
        }
    }

    /* JADX INFO: renamed from: J */
    public B m9574J(long limit) {
        this.limit = limit;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.Builder");
        return this;
    }

    @Override // p154P3.HttpBuilder
    /* JADX INFO: renamed from: k */
    public void mo9557k() {
    }
}
