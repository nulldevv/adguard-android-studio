package p165S2;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;
import p021C2.CountingInputStream;
import p165S2.MethodsImpl2;
import p444t4.Urlizer;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: S2.h, reason: use source file name */
/* JADX INFO: compiled from: MethodsImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LS2/h;", "B", "LS2/d;", "LS2/e;", "holder", "<init>", "(LS2/e;)V", "", TypedValues.Cycle.S_WAVE_OFFSET, "J", "(I)LS2/h;", "Lm6/E;", "k", "()V", "C", "n", "LS2/e;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class MethodsImpl2<B extends MethodsImpl2<B>> extends Methods2<B> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Methods3 holder;

    public MethodsImpl2(Methods3 holder) {
        Intrinsics.m19859f(holder, "holder");
        this.holder = holder;
    }

    @Override // p165S2.HttpBuilder
    /* JADX INFO: renamed from: C */
    public void mo5975C() throws Throwable {
        CountingInputStream countingInputStream;
        int i9;
        Http.Companion companion = Http.INSTANCE;
        Logger2 logger2M6014b = companion.m6014b();
        Urlizer urlizer = Urlizer.f20800a;
        String string = m6006z().toString();
        Intrinsics.m19858e(string, "toString(...)");
        logger2M6014b.debug("Start binary downloading from " + urlizer.m24776i(string) + " by ChunkBuilder");
        this.holder.mo1707d(Methods4.InProgress);
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnectionM5974B = m5974B(m6006z(), m5999s(), true);
            try {
                if (httpURLConnectionM5974B == null) {
                    this.holder.mo1707d(Methods4.Canceled.with(Methods4.a.NoOpenConnection));
                    Logger2 logger2M6014b2 = companion.m6014b();
                    String string2 = m6006z().toString();
                    Intrinsics.m19858e(string2, "toString(...)");
                    logger2M6014b2.debug("Failed to download binary from " + urlizer.m24776i(string2) + " by ChunkBuilder");
                    m5995o(httpURLConnectionM5974B, null);
                    return;
                }
                int contentLength = httpURLConnectionM5974B.getContentLength();
                this.holder.mo1706c(contentLength);
                InputStream inputStream = httpURLConnectionM5974B.getInputStream();
                Intrinsics.m19858e(inputStream, "getInputStream(...)");
                countingInputStream = new CountingInputStream(inputStream);
                try {
                    InputStream gZIPInputStream = Intrinsics.m19854a("gzip", httpURLConnectionM5974B.getHeaderField("Content-Encoding")) ? new GZIPInputStream(countingInputStream) : countingInputStream;
                    byte[] bArr = new byte[4096];
                    int i10 = 0;
                    while (!this.holder.getCanceled() && i10 < contentLength && (i9 = gZIPInputStream.read(bArr, 0, 4096)) != -1) {
                        this.holder.mo1705b(i9, bArr);
                        i10 += i9;
                    }
                    Http.INSTANCE.m6015c(m6006z(), countingInputStream, 0L);
                    if (this.holder.getCanceled()) {
                        this.holder.mo1707d(Methods4.Canceled.with(Methods4.a.ByUser));
                    } else {
                        this.holder.mo1707d(Methods4.Done);
                    }
                    m6002v().m6042m();
                    m5995o(httpURLConnectionM5974B, gZIPInputStream);
                } catch (Exception e9) {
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
                        this.holder.mo1707d(Methods4.Canceled.with(Methods4.a.ByException));
                        m5995o(httpURLConnection, countingInputStream);
                    } catch (Throwable th) {
                        th = th;
                        m5995o(httpURLConnection, countingInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpURLConnectionM5974B;
                    m5995o(httpURLConnection, countingInputStream);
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
    public B m6009J(int offset) {
        if (offset <= 0) {
            Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.ChunkBuilder");
            return this;
        }
        return mo5985d("Range", "bytes=" + offset + "-");
    }

    @Override // p165S2.HttpBuilder
    /* JADX INFO: renamed from: k */
    public void mo5992k() {
    }
}
