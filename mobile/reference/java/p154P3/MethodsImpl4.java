package p154P3;

import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import kotlin.Logger2;
import p154P3.MethodsImpl4;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializer2;
import p530x5.Urlizer;
import p548z3.CountingInputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Ref2;

/* JADX INFO: renamed from: P3.k, reason: use source file name */
/* JADX INFO: compiled from: MethodsImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0005\b&\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0012R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u000e¨\u0006\u001a"}, m34209d2 = {"LP3/k;", "T", "B", "LP3/j;", "Ljava/lang/Class;", "clazz", "LX3/a;", "deserializable", "LX3/c;", "jsonSerializer", "<init>", "(Ljava/lang/Class;LX3/a;LX3/c;)V", "", "limit", "J", "(J)LP3/k;", "Le7/E;", "k", "()V", "C", "", "", "n", "Ljava/util/Map;", "parameters", "o", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class MethodsImpl4<T, B extends MethodsImpl4<T, B>> extends Methods5<T, B> {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Map<String, String> parameters;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public long limit;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MethodsImpl4(Class<T> clazz, JsonDeserializable<T> jsonDeserializable, JsonSerializer2 jsonSerializer2) {
        super(clazz, jsonDeserializable, jsonSerializer2);
        Intrinsics3.m34267g(clazz, "clazz");
        this.parameters = new HashMap();
        this.limit = -1L;
    }

    @Override // p154P3.HttpBuilder
    /* JADX INFO: renamed from: C */
    public void mo9540C() throws Throwable {
        CountingInputStream countingInputStream;
        Exception exc;
        HttpURLConnection httpURLConnection;
        Http.Companion companion = Http.INSTANCE;
        Logger2 logger2M9580b = companion.m9580b();
        Urlizer urlizer = Urlizer.f41809a;
        String string = m9571z().toString();
        Intrinsics3.m34266f(string, "toString(...)");
        logger2M9580b.debug("Start performing GET request to " + urlizer.m39971i(string));
        HttpURLConnection httpURLConnection2 = null;
        try {
            HttpURLConnection httpURLConnectionM9539B = m9539B(m9571z(), m9564s(), getOnlyOnSuccess());
            try {
                if (httpURLConnectionM9539B == null) {
                    Logger2 logger2M9580b2 = companion.m9580b();
                    String string2 = m9571z().toString();
                    Intrinsics3.m34266f(string2, "toString(...)");
                    logger2M9580b2.debug("Failed to open connection with " + urlizer.m39971i(string2));
                    m9560o(httpURLConnectionM9539B, null);
                    return;
                }
                InputStream inputStream = httpURLConnectionM9539B.getInputStream();
                Intrinsics3.m34266f(inputStream, "getInputStream(...)");
                CountingInputStream countingInputStream2 = new CountingInputStream(inputStream);
                try {
                    InputStream gZIPInputStream = Intrinsics3.m34262b("gzip", httpURLConnectionM9539B.getHeaderField("Content-Encoding")) ? new GZIPInputStream(countingInputStream2) : countingInputStream2;
                    StringBuilder sb = new StringBuilder();
                    InputStreamReader inputStreamReader = new InputStreamReader(gZIPInputStream, getCharset());
                    char[] cArr = new char[4096];
                    Ref2 ref2 = new Ref2();
                    while (true) {
                        int i10 = inputStreamReader.read(cArr);
                        ref2.f36705e = i10;
                        if (i10 == -1) {
                            Http.INSTANCE.m9581c(m9571z(), countingInputStream2, 0L);
                            m9567v().m9605j(sb.toString());
                            m9567v().m9608m();
                            m9560o(httpURLConnectionM9539B, gZIPInputStream);
                            return;
                        }
                        if (this.limit != -1 && countingInputStream2.getCount() > this.limit) {
                            m9567v().m9603h(new C1636s(this.limit, m9562q()));
                            Http.INSTANCE.m9581c(m9571z(), countingInputStream2, 0L);
                            m9560o(httpURLConnectionM9539B, gZIPInputStream);
                            return;
                        }
                        sb.append(cArr, 0, ref2.f36705e);
                    }
                } catch (Exception e10) {
                    e = e10;
                    countingInputStream = countingInputStream2;
                    httpURLConnection = httpURLConnectionM9539B;
                    exc = e;
                    try {
                        Http.Companion companion2 = Http.INSTANCE;
                        if (companion2.m9580b().mo1122c()) {
                            companion2.m9580b().warn("Error performing GET request to " + Urlizer.f41809a.m39971i(m9562q()), exc);
                        } else {
                            companion2.m9580b().warn("Cannot perform GET request to " + Urlizer.f41809a.m39971i(m9562q()) + ": " + exc.getMessage());
                        }
                        HttpBuilder.m9537n(this, httpURLConnection, exc, "Error downloading string from " + Urlizer.f41809a.m39971i(m9562q()) + " (try to get error response)", 0L, null, 24, null);
                        m9560o(httpURLConnection, countingInputStream);
                    } catch (Throwable th) {
                        th = th;
                        httpURLConnection2 = httpURLConnection;
                        m9560o(httpURLConnection2, countingInputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    countingInputStream = countingInputStream2;
                    httpURLConnection2 = httpURLConnectionM9539B;
                    m9560o(httpURLConnection2, countingInputStream);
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
            exc = e12;
            httpURLConnection = null;
            countingInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            countingInputStream = null;
        }
    }

    /* JADX INFO: renamed from: J */
    public B m9578J(long limit) {
        this.limit = limit;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.GetImpl.Builder");
        return this;
    }

    @Override // p154P3.HttpBuilder
    /* JADX INFO: renamed from: k */
    public void mo9557k() {
        m9543F(Urlizer.f41809a.m39966d(m9562q(), this.parameters));
    }

    public /* synthetic */ MethodsImpl4(Class cls, JsonDeserializable jsonDeserializable, JsonSerializer2 jsonSerializer2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, (i10 & 2) != 0 ? null : jsonDeserializable, (i10 & 4) != 0 ? null : jsonSerializer2);
    }
}
