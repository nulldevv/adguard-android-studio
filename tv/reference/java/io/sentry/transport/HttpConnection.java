package io.sentry.transport;

import androidx.browser.trusted.sharing.ShareTarget;
import io.sentry.ILogger;
import io.sentry.RequestDetails;
import io.sentry.SentryEnvelope;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: renamed from: io.sentry.transport.o, reason: use source file name */
/* JADX INFO: compiled from: HttpConnection.java */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpConnection {

    /* JADX INFO: renamed from: e */
    public static final Charset f15970e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final Proxy f15971a;

    /* JADX INFO: renamed from: b */
    public final RequestDetails f15972b;

    /* JADX INFO: renamed from: c */
    public final SentryOptions f15973c;

    /* JADX INFO: renamed from: d */
    public final RateLimiter f15974d;

    public HttpConnection(SentryOptions sentryOptions, RequestDetails requestDetails, RateLimiter rateLimiter) {
        this(sentryOptions, requestDetails, AuthenticatorWrapper.m18426a(), rateLimiter);
    }

    /* JADX INFO: renamed from: a */
    public final void m18429a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } finally {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: renamed from: b */
    public final HttpURLConnection m18430b() throws IOException {
        HttpURLConnection httpURLConnectionM18433e = m18433e();
        for (Map.Entry<String, String> entry : this.f15972b.m17358a().entrySet()) {
            httpURLConnectionM18433e.setRequestProperty(entry.getKey(), entry.getValue());
        }
        httpURLConnectionM18433e.setRequestMethod(ShareTarget.METHOD_POST);
        httpURLConnectionM18433e.setDoOutput(true);
        httpURLConnectionM18433e.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnectionM18433e.setRequestProperty("Content-Type", "application/x-sentry-envelope");
        httpURLConnectionM18433e.setRequestProperty("Accept", "application/json");
        httpURLConnectionM18433e.setRequestProperty("Connection", "close");
        httpURLConnectionM18433e.setConnectTimeout(this.f15973c.getConnectionTimeoutMillis());
        httpURLConnectionM18433e.setReadTimeout(this.f15973c.getReadTimeoutMillis());
        SSLSocketFactory sslSocketFactory = this.f15973c.getSslSocketFactory();
        if ((httpURLConnectionM18433e instanceof HttpsURLConnection) && sslSocketFactory != null) {
            ((HttpsURLConnection) httpURLConnectionM18433e).setSSLSocketFactory(sslSocketFactory);
        }
        httpURLConnectionM18433e.connect();
        return httpURLConnectionM18433e;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final String m18431c(HttpURLConnection httpURLConnection) {
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f15970e));
                try {
                    StringBuilder sb = new StringBuilder();
                    boolean z9 = true;
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (!z9) {
                            sb.append("\n");
                        }
                        sb.append(line);
                        z9 = false;
                        if (errorStream != null) {
                            try {
                                errorStream.close();
                            } catch (Throwable th) {
                                th.addSuppressed(th);
                            }
                        }
                        throw th;
                    }
                    String string = sb.toString();
                    bufferedReader.close();
                    if (errorStream != null) {
                        errorStream.close();
                    }
                    return string;
                } catch (Throwable th2) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                if (errorStream != null) {
                    errorStream.close();
                }
                throw th4;
            }
        } catch (IOException unused) {
            return "Failed to obtain error message while analyzing send failure.";
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m18432d(int i9) {
        return i9 == 200;
    }

    /* JADX INFO: renamed from: e */
    public HttpURLConnection m18433e() {
        return (HttpURLConnection) (this.f15971a == null ? this.f15972b.m17359b().openConnection() : this.f15972b.m17359b().openConnection(this.f15971a));
    }

    /* JADX INFO: renamed from: f */
    public final TransportResult m18434f(HttpURLConnection httpURLConnection) {
        try {
            int responseCode = httpURLConnection.getResponseCode();
            m18437i(httpURLConnection, responseCode);
            if (m18432d(responseCode)) {
                this.f15973c.getLogger().mo15857c(SentryLevel.DEBUG, "Envelope sent successfully.", new Object[0]);
                return TransportResult.m18386e();
            }
            ILogger logger = this.f15973c.getLogger();
            SentryLevel sentryLevel = SentryLevel.ERROR;
            logger.mo15857c(sentryLevel, "Request failed, API returned %s", Integer.valueOf(responseCode));
            if (this.f15973c.isDebug()) {
                this.f15973c.getLogger().mo15857c(sentryLevel, "%s", m18431c(httpURLConnection));
            }
            return TransportResult.m18385b(responseCode);
        } catch (IOException e9) {
            this.f15973c.getLogger().mo15855a(SentryLevel.ERROR, e9, "Error reading and logging the response stream", new Object[0]);
            return TransportResult.m18384a();
        } finally {
            m18429a(httpURLConnection);
        }
    }

    /* JADX INFO: renamed from: g */
    public final Proxy m18435g(SentryOptions.i iVar) {
        if (iVar != null) {
            String strM18136c = iVar.m18136c();
            String strM18134a = iVar.m18134a();
            if (strM18136c != null && strM18134a != null) {
                try {
                    return new Proxy(iVar.m18137d() != null ? iVar.m18137d() : Proxy.Type.HTTP, new InetSocketAddress(strM18134a, Integer.parseInt(strM18136c)));
                } catch (NumberFormatException e9) {
                    this.f15973c.getLogger().mo15855a(SentryLevel.ERROR, e9, "Failed to parse Sentry Proxy port: " + iVar.m18136c() + ". Proxy is ignored", new Object[0]);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public TransportResult m18436h(SentryEnvelope sentryEnvelope) throws IOException {
        HttpURLConnection httpURLConnectionM18430b = m18430b();
        try {
            OutputStream outputStream = httpURLConnectionM18430b.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f15973c.getSerializer().mo16000b(sentryEnvelope, gZIPOutputStream);
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                } catch (Throwable th) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (Throwable th5) {
            try {
                this.f15973c.getLogger().mo15855a(SentryLevel.ERROR, th5, "An exception occurred while submitting the envelope to the Sentry server.", new Object[0]);
            } catch (Throwable th6) {
                m18434f(httpURLConnectionM18430b);
                throw th6;
            }
        }
        return m18434f(httpURLConnectionM18430b);
    }

    /* JADX INFO: renamed from: i */
    public void m18437i(HttpURLConnection httpURLConnection, int i9) {
        String headerField = httpURLConnection.getHeaderField("Retry-After");
        this.f15974d.m18453D0(httpURLConnection.getHeaderField("X-Sentry-Rate-Limits"), headerField, i9);
    }

    public HttpConnection(SentryOptions sentryOptions, RequestDetails requestDetails, AuthenticatorWrapper authenticatorWrapper, RateLimiter rateLimiter) {
        this.f15972b = requestDetails;
        this.f15973c = sentryOptions;
        this.f15974d = rateLimiter;
        Proxy proxyM18435g = m18435g(sentryOptions.getProxy());
        this.f15971a = proxyM18435g;
        if (proxyM18435g == null || sentryOptions.getProxy() == null) {
            return;
        }
        String strM18138e = sentryOptions.getProxy().m18138e();
        String strM18135b = sentryOptions.getProxy().m18135b();
        if (strM18138e == null || strM18135b == null) {
            return;
        }
        authenticatorWrapper.m18427b(new ProxyAuthenticator(strM18138e, strM18135b));
    }
}
