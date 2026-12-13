package p165S2;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import p021C2.CountingInputStream;
import p165S2.MethodsImpl4;
import p238a3.JsonDeserializable;
import p238a3.JsonSerializer2;
import p444t4.Urlizer;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Ref2;

/* JADX INFO: renamed from: S2.k, reason: use source file name */
/* JADX INFO: compiled from: MethodsImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0012R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, m19802d2 = {"LS2/k;", "T", "B", "LS2/j;", "Ljava/lang/Class;", "clazz", "La3/a;", "deserializable", "La3/c;", "jsonSerializer", "<init>", "(Ljava/lang/Class;La3/a;La3/c;)V", "", "limit", "J", "(J)LS2/k;", "Lm6/E;", "k", "()V", "C", "", "", "n", "Ljava/util/Map;", "parameters", "o", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class MethodsImpl4<T, B extends MethodsImpl4<T, B>> extends Methods5<T, B> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Map<String, String> parameters;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public long limit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MethodsImpl4(Class<T> clazz, JsonDeserializable<T> jsonDeserializable, JsonSerializer2 jsonSerializer2) {
        super(clazz, jsonDeserializable, jsonSerializer2);
        Intrinsics.m19859f(clazz, "clazz");
        this.parameters = new HashMap();
        this.limit = -1L;
    }

    @Override // p165S2.HttpBuilder
    /* JADX INFO: renamed from: C */
    public void mo5975C() throws Throwable {
        CountingInputStream countingInputStream;
        Exception exc;
        HttpURLConnection httpURLConnection;
        Http.Companion companion = Http.INSTANCE;
        Logger2 logger2M6014b = companion.m6014b();
        Urlizer urlizer = Urlizer.f20800a;
        String string = m6006z().toString();
        Intrinsics.m19858e(string, "toString(...)");
        logger2M6014b.debug("Start performing GET request to " + urlizer.m24776i(string));
        HttpURLConnection httpURLConnection2 = null;
        try {
            HttpURLConnection httpURLConnectionM5974B = m5974B(m6006z(), m5999s(), getOnlyOnSuccess());
            try {
                if (httpURLConnectionM5974B == null) {
                    Logger2 logger2M6014b2 = companion.m6014b();
                    String string2 = m6006z().toString();
                    Intrinsics.m19858e(string2, "toString(...)");
                    logger2M6014b2.debug("Failed to open connection with " + urlizer.m24776i(string2));
                    m5995o(httpURLConnectionM5974B, null);
                    return;
                }
                InputStream inputStream = httpURLConnectionM5974B.getInputStream();
                Intrinsics.m19858e(inputStream, "getInputStream(...)");
                CountingInputStream countingInputStream2 = new CountingInputStream(inputStream);
                try {
                    InputStream gZIPInputStream = Intrinsics.m19854a("gzip", httpURLConnectionM5974B.getHeaderField("Content-Encoding")) ? new GZIPInputStream(countingInputStream2) : countingInputStream2;
                    StringBuilder sb = new StringBuilder();
                    InputStreamReader inputStreamReader = new InputStreamReader(gZIPInputStream, getCharset());
                    char[] cArr = new char[4096];
                    Ref2 ref2 = new Ref2();
                    while (true) {
                        int i9 = inputStreamReader.read(cArr);
                        ref2.f16744e = i9;
                        if (i9 == -1) {
                            Http.INSTANCE.m6015c(m6006z(), countingInputStream2, 0L);
                            m6002v().m6039j(sb.toString());
                            m6002v().m6042m();
                            m5995o(httpURLConnectionM5974B, gZIPInputStream);
                            return;
                        }
                        if (this.limit != -1 && countingInputStream2.getCount() > this.limit) {
                            m6002v().m6037h(new C1388s(this.limit, m5997q()));
                            Http.INSTANCE.m6015c(m6006z(), countingInputStream2, 0L);
                            m5995o(httpURLConnectionM5974B, gZIPInputStream);
                            return;
                        }
                        sb.append(cArr, 0, ref2.f16744e);
                    }
                } catch (Exception e9) {
                    e = e9;
                    countingInputStream = countingInputStream2;
                    httpURLConnection = httpURLConnectionM5974B;
                    exc = e;
                    try {
                        Http.Companion companion2 = Http.INSTANCE;
                        if (companion2.m6014b().mo1492d()) {
                            companion2.m6014b().warn("Error performing GET request to " + Urlizer.f20800a.m24776i(m5997q()), exc);
                        } else {
                            companion2.m6014b().warn("Cannot perform GET request to " + Urlizer.f20800a.m24776i(m5997q()) + ": " + exc.getMessage());
                        }
                        HttpBuilder.m5972n(this, httpURLConnection, exc, "Error downloading string from " + Urlizer.f20800a.m24776i(m5997q()) + " (try to get error response)", 0L, null, 24, null);
                        m5995o(httpURLConnection, countingInputStream);
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection2 = httpURLConnection;
                        m5995o(httpURLConnection2, countingInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    countingInputStream = countingInputStream2;
                    httpURLConnection2 = httpURLConnectionM5974B;
                    m5995o(httpURLConnection2, countingInputStream);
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
            exc = e11;
            httpURLConnection = null;
            countingInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            countingInputStream = null;
        }
    }

    /* JADX INFO: renamed from: J */
    public B m6012J(long limit) {
        this.limit = limit;
        Intrinsics.m19857d(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.GetImpl.Builder");
        return this;
    }

    @Override // p165S2.HttpBuilder
    /* JADX INFO: renamed from: k */
    public void mo5992k() {
        m5978F(Urlizer.f20800a.m24771d(m5997q(), this.parameters));
    }

    public /* synthetic */ MethodsImpl4(Class cls, JsonDeserializable jsonDeserializable, JsonSerializer2 jsonSerializer2, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, (i9 & 2) != 0 ? null : jsonDeserializable, (i9 & 4) != 0 ? null : jsonSerializer2);
    }
}
