package p154P3;

import androidx.browser.trusted.sharing.ShareTarget;
import ch.qos.logback.core.joran.action.Action;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.zip.GZIPOutputStream;
import kotlin.Logger2;
import p106K5.StringBuilder;
import p139N8.Charsets;
import p139N8.StringsJVM;
import p139N8._Strings;
import p154P3.MethodsImpl5;
import p234X3.JsonDeserializable;
import p234X3.JsonSerializer2;
import p323e7.Tuples;
import p455q7.FileReadWrite2;
import p528x3.InputStreamExtensions;
import p528x3.OutputStreamExtensions;
import p530x5.Urlizer;
import p548z3.CountingInputStream;
import p548z3.CountingOutputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: P3.u, reason: use source file name */
/* JADX INFO: compiled from: MethodsImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0006\b&\u0018\u0000 ;*\u0004\b\u0000\u0010\u0001*\u0014\b\u0001\u0010\u0002*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0003:\u0001<B3\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00028\u00012\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ!\u0010\u0012\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0016\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J)\u0010\u0019\u001a\u00028\u00012\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0018\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0014¢\u0006\u0004\b\u001e\u0010\u001dJ\u0017\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u001b*\u00020!H\u0002¢\u0006\u0004\b'\u0010&J\u0013\u0010)\u001a\u00020\u001b*\u00020(H\u0002¢\u0006\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u0010\r\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00102\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00100R$\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0014\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010\u0018\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00100R \u0010:\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\f078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109¨\u0006="}, m34209d2 = {"LP3/u;", "T", "B", "LP3/t;", "Ljava/lang/Class;", "clazz", "LX3/a;", "deserializable", "LX3/c;", "jsonSerializer", "<init>", "(Ljava/lang/Class;LX3/a;LX3/c;)V", "", "postData", "P", "(Ljava/lang/String;)LP3/u;", Action.NAME_ATTRIBUTE, "value", "M", "(Ljava/lang/String;Ljava/lang/String;)LP3/u;", "Ljava/io/File;", Action.FILE_ATTRIBUTE, "J", "(Ljava/lang/String;Ljava/io/File;)LP3/u;", "fileName", "K", "(Ljava/lang/String;Ljava/io/File;Ljava/lang/String;)LP3/u;", "Le7/E;", "k", "()V", "C", "Lz3/b;", "countingOutputStream", "Ljava/io/OutputStream;", "O", "(Lz3/b;)Ljava/io/OutputStream;", "outputStream", "N", "(Ljava/io/OutputStream;)V", "Q", "Ljava/net/HttpURLConnection;", "L", "(Ljava/net/HttpURLConnection;)V", "", "n", "Z", "compress", "o", "Ljava/lang/String;", "p", "multipartBoundary", "Le7/n;", "q", "Le7/n;", "r", "", "s", "Ljava/util/Map;", "parameters", "t", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class MethodsImpl5<T, B extends MethodsImpl5<T, B>> extends Methods6<T, B> {

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean compress;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public String postData;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public String multipartBoundary;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Tuples<String, ? extends File> file;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public String fileName;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Map<String, String> parameters;

    /* JADX INFO: renamed from: P3.u$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MethodsImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"LP3/u$a;", "", "<init>", "()V", "", "b", "(Ljava/lang/String;)Ljava/lang/String;", "FILE_CONTENT_TYPE", "Ljava/lang/String;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: b */
        public final String m9595b(String str) {
            return StringsJVM.m8982E(StringsJVM.m8982E(StringsJVM.m8982E(str, "\r", "%0D", false, 4, null), "\n", "%0A", false, 4, null), "\"", "%22", false, 4, null);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MethodsImpl5(Class<T> clazz, JsonDeserializable<T> jsonDeserializable, JsonSerializer2 jsonSerializer2) {
        super(clazz, jsonDeserializable, jsonSerializer2);
        Intrinsics3.m34267g(clazz, "clazz");
        this.parameters = new HashMap();
    }

    /* JADX WARN: Code duplicated, block: B:42:0x010d A[Catch: all -> 0x0112, TryCatch #2 {all -> 0x0112, blocks: (B:40:0x0105, B:42:0x010d, B:46:0x0117), top: B:51:0x0105 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0116  */
    @Override // p154P3.HttpBuilder
    /* JADX INFO: renamed from: C */
    public void mo9540C() throws Throwable {
        OutputStream outputStreamM9591O;
        CountingInputStream countingInputStream;
        HttpURLConnection httpURLConnection;
        OutputStream outputStream;
        long j10;
        String str;
        int length;
        Http.Companion companion = Http.INSTANCE;
        Logger2 logger2M9580b = companion.m9580b();
        Urlizer urlizer = Urlizer.f41809a;
        String string = m9571z().toString();
        Intrinsics3.m34266f(string, "toString(...)");
        logger2M9580b.debug("Start performing POST request to " + urlizer.m39971i(string));
        HttpURLConnection httpURLConnection2 = null;
        long count = 0;
        try {
            URLConnection uRLConnectionOpenConnection = m9571z().openConnection();
            Intrinsics3.m34265e(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
            httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
            m9588L(httpURLConnection);
            httpURLConnection.setConnectTimeout(getSocketTimeout());
            httpURLConnection.setReadTimeout(getReadTimeout());
            httpURLConnection.setDoOutput(true);
            httpURLConnection.connect();
            try {
                if (this.postData == null && this.file == null) {
                    outputStreamM9591O = null;
                } else {
                    OutputStream outputStream2 = httpURLConnection.getOutputStream();
                    Intrinsics3.m34266f(outputStream2, "getOutputStream(...)");
                    CountingOutputStream countingOutputStream = new CountingOutputStream(outputStream2);
                    outputStreamM9591O = m9591O(countingOutputStream);
                    try {
                        if (this.file != null) {
                            m9593Q(outputStreamM9591O);
                        } else {
                            OutputStreamExtensions.m39832a(outputStreamM9591O, this.postData, getCharset());
                        }
                        m9590N(outputStreamM9591O);
                        count = countingOutputStream.getCount();
                    } catch (Exception e10) {
                        e = e10;
                        countingInputStream = null;
                        outputStream = outputStreamM9591O;
                        j10 = count;
                        Exception exc = e;
                        try {
                            URL urlM9571z = m9571z();
                            str = this.postData;
                            if (str != null) {
                                length = str.length();
                            } else {
                                length = 0;
                            }
                            HttpBuilder.m9537n(this, httpURLConnection, exc, "Error posting request to " + urlM9571z + ", post data length=" + length, j10, null, 16, null);
                            m9560o(httpURLConnection, outputStream, countingInputStream);
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection2 = httpURLConnection;
                            outputStreamM9591O = outputStream;
                            m9560o(httpURLConnection2, outputStreamM9591O, countingInputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        countingInputStream = null;
                        httpURLConnection2 = httpURLConnection;
                        m9560o(httpURLConnection2, outputStreamM9591O, countingInputStream);
                        throw th;
                    }
                }
                m9567v().m9606k(httpURLConnection.getResponseCode());
                InputStream inputStream = httpURLConnection.getInputStream();
                Intrinsics3.m34266f(inputStream, "getInputStream(...)");
                CountingInputStream countingInputStream2 = new CountingInputStream(inputStream);
                try {
                    companion.m9581c(m9571z(), countingInputStream2, count);
                    m9567v().m9605j(InputStreamExtensions.m39825a(countingInputStream2, getCharset()));
                    m9567v().m9608m();
                    m9560o(httpURLConnection, outputStreamM9591O, countingInputStream2);
                } catch (Exception e11) {
                    e = e11;
                    countingInputStream = countingInputStream2;
                    outputStream = outputStreamM9591O;
                    j10 = count;
                    Exception exc2 = e;
                    URL urlM9571z2 = m9571z();
                    str = this.postData;
                    if (str != null) {
                        length = str.length();
                    } else {
                        length = 0;
                    }
                    HttpBuilder.m9537n(this, httpURLConnection, exc2, "Error posting request to " + urlM9571z2 + ", post data length=" + length, j10, null, 16, null);
                    m9560o(httpURLConnection, outputStream, countingInputStream);
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection2 = httpURLConnection;
                    countingInputStream = countingInputStream2;
                    m9560o(httpURLConnection2, outputStreamM9591O, countingInputStream);
                    throw th;
                }
            } catch (Exception e12) {
                e = e12;
                outputStream = null;
                countingInputStream = null;
                j10 = 0;
                httpURLConnection = httpURLConnection;
                Exception exc3 = e;
                URL urlM9571z3 = m9571z();
                str = this.postData;
                if (str != null) {
                    length = str.length();
                } else {
                    length = 0;
                }
                HttpBuilder.m9537n(this, httpURLConnection, exc3, "Error posting request to " + urlM9571z3 + ", post data length=" + length, j10, null, 16, null);
                m9560o(httpURLConnection, outputStream, countingInputStream);
            } catch (Throwable th4) {
                th = th4;
                outputStreamM9591O = null;
                countingInputStream = null;
            }
        } catch (Exception e13) {
            e = e13;
            httpURLConnection = null;
            outputStream = null;
            countingInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            outputStreamM9591O = null;
            countingInputStream = null;
        }
    }

    /* JADX INFO: renamed from: J */
    public B m9586J(String name, File file) {
        Intrinsics3.m34267g(name, "name");
        if (file != null) {
            this.file = new Tuples<>(name, file);
            this.fileName = null;
            this.multipartBoundary = UUID.randomUUID().toString();
        }
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder");
        return this;
    }

    /* JADX INFO: renamed from: K */
    public B m9587K(String name, File file, String fileName) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(fileName, "fileName");
        m9586J(name, file);
        if (file != null) {
            this.fileName = fileName;
        }
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder");
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0033  */
    /* JADX INFO: renamed from: L */
    public final void m9588L(HttpURLConnection httpURLConnection) {
        String str;
        HashMap map = new HashMap();
        if (this.file != null) {
            map.put("Cache-Control", "no-cache");
            map.put("Accept", "*/*");
            map.put("Expect", "100-continue");
            str = "multipart/form-data;boundary=" + this.multipartBoundary;
            if (str == null) {
                str = ShareTarget.ENCODING_TYPE_URL_ENCODED;
            }
        } else {
            str = ShareTarget.ENCODING_TYPE_URL_ENCODED;
        }
        map.put("Content-Type", str);
        if (this.compress) {
            map.put("Content-Encoding", "gzip");
        }
        m9555i(httpURLConnection, map);
    }

    /* JADX INFO: renamed from: M */
    public B m9589M(String name, String value) {
        Intrinsics3.m34267g(name, "name");
        if (value != null) {
            this.parameters.put(name, value);
        }
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder");
        return this;
    }

    /* JADX INFO: renamed from: N */
    public final void m9590N(OutputStream outputStream) throws IOException {
        if (!this.compress) {
            outputStream.flush();
        } else {
            Intrinsics3.m34265e(outputStream, "null cannot be cast to non-null type java.util.zip.GZIPOutputStream");
            ((GZIPOutputStream) outputStream).finish();
        }
    }

    /* JADX INFO: renamed from: O */
    public final OutputStream m9591O(CountingOutputStream countingOutputStream) {
        return this.compress ? new GZIPOutputStream(countingOutputStream) : countingOutputStream;
    }

    /* JADX INFO: renamed from: P */
    public B m9592P(String postData) {
        Intrinsics3.m34267g(postData, "postData");
        this.postData = postData;
        Intrinsics3.m34265e(this, "null cannot be cast to non-null type B of com.adguard.mobile.multikit.common.net.http.PostImpl.Builder");
        return this;
    }

    /* JADX INFO: renamed from: Q */
    public final void m9593Q(OutputStream outputStream) throws IOException {
        Tuples<String, ? extends File> tuples = this.file;
        if (tuples == null) {
            throw new IOException("File to be posted is not specified");
        }
        String strM27664a = tuples.m27664a();
        File fileM27665b = tuples.m27665b();
        String name = this.fileName;
        if (name == null) {
            name = fileM27665b.getName();
        }
        String str = this.postData;
        if (str != null) {
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics3.m34266f(bytes, "getBytes(...)");
            outputStream.write(bytes);
        }
        String str2 = "\r\n--" + this.multipartBoundary + "\r\n";
        Charset charset = Charsets.UTF_8;
        byte[] bytes2 = str2.getBytes(charset);
        Intrinsics3.m34266f(bytes2, "getBytes(...)");
        outputStream.write(bytes2);
        Companion companion = INSTANCE;
        String strM9595b = companion.m9595b(strM27664a);
        Intrinsics3.m34264d(name);
        byte[] bytes3 = ("Content-Disposition: form-data; name=\"" + strM9595b + "\"; filename=\"" + companion.m9595b(name) + "\"\r\n").getBytes(charset);
        Intrinsics3.m34266f(bytes3, "getBytes(...)");
        outputStream.write(bytes3);
        byte[] bytes4 = "Content-Type: application/octet-stream\r\n\r\n".getBytes(charset);
        Intrinsics3.m34266f(bytes4, "getBytes(...)");
        outputStream.write(bytes4);
        outputStream.write(FileReadWrite2.m37605b(fileM27665b));
        byte[] bytes5 = ("\r\n--" + this.multipartBoundary + "--\r\n").getBytes(charset);
        Intrinsics3.m34266f(bytes5, "getBytes(...)");
        outputStream.write(bytes5);
    }

    @Override // p154P3.HttpBuilder
    /* JADX INFO: renamed from: k */
    public void mo9557k() {
        if (this.file != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : this.parameters.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                sb.append("\r\n--" + this.multipartBoundary + "\r\n");
                sb.append("Content-Disposition: form-data; name=\"" + key + "\"\r\n\r\n" + value);
            }
            this.postData = sb.toString();
        } else if (!this.parameters.isEmpty()) {
            StringBuilder stringBuilder = new StringBuilder();
            String str = this.postData;
            if (str != null && str.length() > 0) {
                stringBuilder.m7199e(str);
                if (_Strings.m8828k1(str) != '&') {
                    stringBuilder.m7199e('&');
                }
            }
            this.postData = Urlizer.f41809a.m39964b(this.parameters, stringBuilder).toString();
        }
        m9567v().m9604i(this.postData);
    }

    public /* synthetic */ MethodsImpl5(Class cls, JsonDeserializable jsonDeserializable, JsonSerializer2 jsonSerializer2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(cls, (i10 & 2) != 0 ? null : jsonDeserializable, (i10 & 4) != 0 ? null : jsonSerializer2);
    }
}
