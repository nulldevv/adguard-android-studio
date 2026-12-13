package io.sentry;

import androidx.browser.trusted.sharing.ShareTarget;
import io.sentry.util.Platform;
import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.util.concurrent.RejectedExecutionException;
import java.util.zip.GZIPOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class SpotlightIntegration implements Integration, SentryOptions.c, Closeable {

    /* JADX INFO: renamed from: e */
    public SentryOptions f14241e;

    /* JADX INFO: renamed from: i */
    public ILogger f14242i = NoOpLogger.m15854e();

    /* JADX INFO: renamed from: j */
    public ISentryExecutorService f14243j = NoOpSentryExecutorService.m15974e();

    /* JADX INFO: renamed from: B */
    public String m16186B() {
        SentryOptions sentryOptions = this.f14241e;
        if (sentryOptions == null || sentryOptions.getSpotlightConnectionUrl() == null) {
            return Platform.m18577a() ? "http://10.0.2.2:8969/stream" : "http://localhost:8969/stream";
        }
        return this.f14241e.getSpotlightConnectionUrl();
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final void m16187J(SentryEnvelope sentryEnvelope) {
        try {
            if (this.f14241e == null) {
                throw new IllegalArgumentException("SentryOptions are required to send envelopes.");
            }
            HttpURLConnection httpURLConnectionM16191o = m16191o(m16186B());
            try {
                OutputStream outputStream = httpURLConnectionM16191o.getOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                    try {
                        this.f14241e.getSerializer().mo16000b(sentryEnvelope, gZIPOutputStream);
                        gZIPOutputStream.close();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        this.f14242i.mo15857c(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionM16191o.getResponseCode()));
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
                    this.f14242i.mo15856b(SentryLevel.ERROR, "An exception occurred while submitting the envelope to the Sentry server.", th5);
                    this.f14242i.mo15857c(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionM16191o.getResponseCode()));
                } finally {
                    this.f14242i.mo15857c(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionM16191o.getResponseCode()));
                    m16190m(httpURLConnectionM16191o);
                }
            }
        } catch (Exception e9) {
            this.f14242i.mo15856b(SentryLevel.ERROR, "An exception occurred while creating the connection to spotlight.", e9);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f14243j.mo15977a(0L);
        SentryOptions sentryOptions = this.f14241e;
        if (sentryOptions == null || sentryOptions.getBeforeEnvelopeCallback() != this) {
            return;
        }
        this.f14241e.setBeforeEnvelopeCallback(null);
    }

    @Override // io.sentry.SentryOptions.c
    /* JADX INFO: renamed from: f */
    public void mo16189f(final SentryEnvelope sentryEnvelope, Hint hint) {
        try {
            this.f14243j.submit(new Runnable() { // from class: io.sentry.Q2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f14220e.m16187J(sentryEnvelope);
                }
            });
        } catch (RejectedExecutionException e9) {
            this.f14242i.mo15856b(SentryLevel.WARNING, "Spotlight envelope submission rejected.", e9);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m16190m(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } finally {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: renamed from: o */
    public final HttpURLConnection m16191o(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) URI.create(str).toURL().openConnection();
        httpURLConnection.setReadTimeout(1000);
        httpURLConnection.setConnectTimeout(1000);
        httpURLConnection.setRequestMethod(ShareTarget.METHOD_POST);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", "application/x-sentry-envelope");
        httpURLConnection.setRequestProperty("Accept", "application/json");
        httpURLConnection.setRequestProperty("Connection", "close");
        httpURLConnection.connect();
        return httpURLConnection;
    }

    @Override // io.sentry.Integration
    /* JADX INFO: renamed from: u */
    public void mo16184u(IHub iHub, SentryOptions sentryOptions) {
        this.f14241e = sentryOptions;
        this.f14242i = sentryOptions.getLogger();
        if (sentryOptions.getBeforeEnvelopeCallback() != null || !sentryOptions.isEnableSpotlight()) {
            this.f14242i.mo15857c(SentryLevel.DEBUG, "SpotlightIntegration is not enabled. BeforeEnvelopeCallback is already set or spotlight is not enabled.", new Object[0]);
            return;
        }
        this.f14243j = new SentryExecutorService();
        sentryOptions.setBeforeEnvelopeCallback(this);
        this.f14242i.mo15857c(SentryLevel.DEBUG, "SpotlightIntegration enabled.", new Object[0]);
    }
}
