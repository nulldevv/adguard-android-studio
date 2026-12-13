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
/* JADX INFO: loaded from: classes3.dex */
public final class HttpConnection {

    /* JADX INFO: renamed from: e */
    public static final Charset f35822e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final Proxy f35823a;

    /* JADX INFO: renamed from: b */
    public final RequestDetails f35824b;

    /* JADX INFO: renamed from: c */
    public final SentryOptions f35825c;

    /* JADX INFO: renamed from: d */
    public final RateLimiter f35826d;

    public HttpConnection(SentryOptions sentryOptions, RequestDetails requestDetails, RateLimiter rateLimiter) {
        this(sentryOptions, requestDetails, AuthenticatorWrapper.m32606a(), rateLimiter);
    }

    /* JADX INFO: renamed from: a */
    public final void m32609a(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } finally {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: renamed from: b */
    public final HttpURLConnection m32610b() throws IOException {
        HttpURLConnection httpURLConnectionM32613e = m32613e();
        for (Map.Entry<String, String> entry : this.f35824b.m31538a().entrySet()) {
            httpURLConnectionM32613e.setRequestProperty(entry.getKey(), entry.getValue());
        }
        httpURLConnectionM32613e.setRequestMethod(ShareTarget.METHOD_POST);
        httpURLConnectionM32613e.setDoOutput(true);
        httpURLConnectionM32613e.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnectionM32613e.setRequestProperty("Content-Type", "application/x-sentry-envelope");
        httpURLConnectionM32613e.setRequestProperty("Accept", "application/json");
        httpURLConnectionM32613e.setRequestProperty("Connection", "close");
        httpURLConnectionM32613e.setConnectTimeout(this.f35825c.getConnectionTimeoutMillis());
        httpURLConnectionM32613e.setReadTimeout(this.f35825c.getReadTimeoutMillis());
        SSLSocketFactory sslSocketFactory = this.f35825c.getSslSocketFactory();
        if ((httpURLConnectionM32613e instanceof HttpsURLConnection) && sslSocketFactory != null) {
            ((HttpsURLConnection) httpURLConnectionM32613e).setSSLSocketFactory(sslSocketFactory);
        }
        httpURLConnectionM32613e.connect();
        return httpURLConnectionM32613e;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0045 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public final String m32611c(HttpURLConnection httpURLConnection) {
        try {
            InputStream errorStream = httpURLConnection.getErrorStream();
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f35822e));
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
    public final boolean m32612d(int i10) {
        return i10 == 200;
    }

    /* JADX INFO: renamed from: e */
    public HttpURLConnection m32613e() {
        return (HttpURLConnection) (this.f35823a == null ? this.f35824b.m31539b().openConnection() : this.f35824b.m31539b().openConnection(this.f35823a));
    }

    /* JADX INFO: renamed from: f */
    public final TransportResult m32614f(HttpURLConnection httpURLConnection) {
        try {
            int responseCode = httpURLConnection.getResponseCode();
            m32617i(httpURLConnection, responseCode);
            if (m32612d(responseCode)) {
                this.f35825c.getLogger().mo30037c(SentryLevel.DEBUG, "Envelope sent successfully.", new Object[0]);
                return TransportResult.m32566e();
            }
            ILogger logger = this.f35825c.getLogger();
            SentryLevel sentryLevel = SentryLevel.ERROR;
            logger.mo30037c(sentryLevel, "Request failed, API returned %s", Integer.valueOf(responseCode));
            if (this.f35825c.isDebug()) {
                this.f35825c.getLogger().mo30037c(sentryLevel, "%s", m32611c(httpURLConnection));
            }
            return TransportResult.m32565b(responseCode);
        } catch (IOException e10) {
            this.f35825c.getLogger().mo30035a(SentryLevel.ERROR, e10, "Error reading and logging the response stream", new Object[0]);
            return TransportResult.m32564a();
        } finally {
            m32609a(httpURLConnection);
        }
    }

    /* JADX INFO: renamed from: g */
    public final Proxy m32615g(SentryOptions.i iVar) {
        if (iVar != null) {
            String strM32316c = iVar.m32316c();
            String strM32314a = iVar.m32314a();
            if (strM32316c != null && strM32314a != null) {
                try {
                    return new Proxy(iVar.m32317d() != null ? iVar.m32317d() : Proxy.Type.HTTP, new InetSocketAddress(strM32314a, Integer.parseInt(strM32316c)));
                } catch (NumberFormatException e10) {
                    this.f35825c.getLogger().mo30035a(SentryLevel.ERROR, e10, "Failed to parse Sentry Proxy port: " + iVar.m32316c() + ". Proxy is ignored", new Object[0]);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    public TransportResult m32616h(SentryEnvelope sentryEnvelope) throws IOException {
        HttpURLConnection httpURLConnectionM32610b = m32610b();
        try {
            OutputStream outputStream = httpURLConnectionM32610b.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f35825c.getSerializer().mo30180b(sentryEnvelope, gZIPOutputStream);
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
                this.f35825c.getLogger().mo30035a(SentryLevel.ERROR, th5, "An exception occurred while submitting the envelope to the Sentry server.", new Object[0]);
            } catch (Throwable th6) {
                m32614f(httpURLConnectionM32610b);
                throw th6;
            }
        }
        return m32614f(httpURLConnectionM32610b);
    }

    /* JADX INFO: renamed from: i */
    public void m32617i(HttpURLConnection httpURLConnection, int i10) {
        String headerField = httpURLConnection.getHeaderField("Retry-After");
        this.f35826d.m32633I0(httpURLConnection.getHeaderField("X-Sentry-Rate-Limits"), headerField, i10);
    }

    public HttpConnection(SentryOptions sentryOptions, RequestDetails requestDetails, AuthenticatorWrapper authenticatorWrapper, RateLimiter rateLimiter) {
        this.f35824b = requestDetails;
        this.f35825c = sentryOptions;
        this.f35826d = rateLimiter;
        Proxy proxyM32615g = m32615g(sentryOptions.getProxy());
        this.f35823a = proxyM32615g;
        if (proxyM32615g == null || sentryOptions.getProxy() == null) {
            return;
        }
        String strM32318e = sentryOptions.getProxy().m32318e();
        String strM32315b = sentryOptions.getProxy().m32315b();
        if (strM32318e == null || strM32315b == null) {
            return;
        }
        authenticatorWrapper.m32607b(new ProxyAuthenticator(strM32318e, strM32315b));
    }
}
