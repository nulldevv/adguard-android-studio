package p154P3;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.zip.GZIPInputStream;
import kotlin.Logger2;
import p154P3.MethodsImpl2;
import p530x5.Urlizer;
import p548z3.CountingInputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P3.h, reason: use source file name */
/* JADX INFO: compiled from: MethodsImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\u000e\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00002\b\u0012\u0004\u0012\u00028\u00000\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00028\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LP3/h;", "B", "LP3/d;", "LP3/e;", "holder", "<init>", "(LP3/e;)V", "", TypedValues.Cycle.S_WAVE_OFFSET, "J", "(I)LP3/h;", "Le7/E;", "k", "()V", "C", "n", "LP3/e;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class MethodsImpl2<B extends MethodsImpl2<B>> extends Methods2<B> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Methods3 holder;

    public MethodsImpl2(Methods3 holder) {
        Intrinsics3.m34267g(holder, "holder");
        this.holder = holder;
    }

    @Override // p154P3.HttpBuilder
    /* JADX INFO: renamed from: C */
    public void mo9540C() throws Throwable {
        CountingInputStream countingInputStream;
        int i10;
        Http.Companion companion = Http.INSTANCE;
        Logger2 logger2M9580b = companion.m9580b();
        Urlizer urlizer = Urlizer.f41809a;
        String string = m9571z().toString();
        Intrinsics3.m34266f(string, "toString(...)");
        logger2M9580b.debug("Start binary downloading from " + urlizer.m39971i(string) + " by ChunkBuilder");
        this.holder.mo1722e(Methods4.InProgress);
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnectionM9539B = m9539B(m9571z(), m9564s(), true);
            try {
                if (httpURLConnectionM9539B == null) {
                    this.holder.mo1722e(Methods4.Canceled.with(Methods4.a.NoOpenConnection));
                    Logger2 logger2M9580b2 = companion.m9580b();
                    String string2 = m9571z().toString();
                    Intrinsics3.m34266f(string2, "toString(...)");
                    logger2M9580b2.debug("Failed to download binary from " + urlizer.m39971i(string2) + " by ChunkBuilder");
                    m9560o(httpURLConnectionM9539B, null);
                    return;
                }
                int contentLength = httpURLConnectionM9539B.getContentLength();
                this.holder.mo1721d(contentLength);
                InputStream inputStream = httpURLConnectionM9539B.getInputStream();
                Intrinsics3.m34266f(inputStream, "getInputStream(...)");
                countingInputStream = new CountingInputStream(inputStream);
                try {
                    InputStream gZIPInputStream = Intrinsics3.m34262b("gzip", httpURLConnectionM9539B.getHeaderField("Content-Encoding")) ? new GZIPInputStream(countingInputStream) : countingInputStream;
                    byte[] bArr = new byte[4096];
                    int i11 = 0;
                    while (!this.holder.getCanceled() && i11 < contentLength && (i10 = gZIPInputStream.read(bArr, 0, 4096)) != -1) {
                        this.holder.mo1720c(i10, bArr);
                        i11 += i10;
                    }
                    Http.INSTANCE.m9581c(m9571z(), countingInputStream, 0L);
                    if (this.holder.getCanceled()) {
                        this.holder.mo1722e(Methods4.Canceled.with(Methods4.a.ByUser));
                    } else {
                        this.holder.mo1722e(Methods4.Done);
                    }
                    m9567v().m9608m();
                    m9560o(httpURLConnectionM9539B, gZIPInputStream);
                } catch (Exception e10) {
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
                        this.holder.mo1722e(Methods4.Canceled.with(Methods4.a.ByException));
                        m9560o(httpURLConnection, countingInputStream);
                    } catch (Throwable th) {
                        th = th;
                        m9560o(httpURLConnection, countingInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    httpURLConnection = httpURLConnectionM9539B;
                    m9560o(httpURLConnection, countingInputStream);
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
    public B m9575J(int offset) {
        if (offset <= 0) {
            Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.DownloadImpl.ChunkBuilder");
            return this;
        }
        return mo9550d("Range", "bytes=" + offset + "-");
    }

    @Override // p154P3.HttpBuilder
    /* JADX INFO: renamed from: k */
    public void mo9557k() {
    }
}
