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

/* JADX INFO: loaded from: classes3.dex */
public final class SpotlightIntegration implements Integration, SentryOptions.c, Closeable {

    /* JADX INFO: renamed from: e */
    public SentryOptions f34093e;

    /* JADX INFO: renamed from: i */
    public ILogger f34094i = NoOpLogger.m30034e();

    /* JADX INFO: renamed from: j */
    public ISentryExecutorService f34095j = NoOpSentryExecutorService.m30154e();

    /* JADX INFO: renamed from: D */
    public String m30366D() {
        SentryOptions sentryOptions = this.f34093e;
        if (sentryOptions == null || sentryOptions.getSpotlightConnectionUrl() == null) {
            return Platform.m32757a() ? "http://10.0.2.2:8969/stream" : "http://localhost:8969/stream";
        }
        return this.f34093e.getSpotlightConnectionUrl();
    }

    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public final void m30367K(SentryEnvelope sentryEnvelope) {
        try {
            if (this.f34093e == null) {
                throw new IllegalArgumentException("SentryOptions are required to send envelopes.");
            }
            HttpURLConnection httpURLConnectionM30371p = m30371p(m30366D());
            try {
                OutputStream outputStream = httpURLConnectionM30371p.getOutputStream();
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                    try {
                        this.f34093e.getSerializer().mo30180b(sentryEnvelope, gZIPOutputStream);
                        gZIPOutputStream.close();
                        if (outputStream != null) {
                            outputStream.close();
                        }
                        this.f34094i.mo30037c(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionM30371p.getResponseCode()));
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
                    this.f34094i.mo30036b(SentryLevel.ERROR, "An exception occurred while submitting the envelope to the Sentry server.", th5);
                    this.f34094i.mo30037c(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionM30371p.getResponseCode()));
                } finally {
                    this.f34094i.mo30037c(SentryLevel.DEBUG, "Envelope sent to spotlight: %d", Integer.valueOf(httpURLConnectionM30371p.getResponseCode()));
                    m30370n(httpURLConnectionM30371p);
                }
            }
        } catch (Exception e10) {
            this.f34094i.mo30036b(SentryLevel.ERROR, "An exception occurred while creating the connection to spotlight.", e10);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f34095j.mo30157a(0L);
        SentryOptions sentryOptions = this.f34093e;
        if (sentryOptions == null || sentryOptions.getBeforeEnvelopeCallback() != this) {
            return;
        }
        this.f34093e.setBeforeEnvelopeCallback(null);
    }

    @Override // io.sentry.SentryOptions.c
    /* JADX INFO: renamed from: f */
    public void mo30369f(final SentryEnvelope sentryEnvelope, Hint hint) {
        try {
            this.f34095j.submit(new Runnable() { // from class: io.sentry.Q2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f34072e.m30367K(sentryEnvelope);
                }
            });
        } catch (RejectedExecutionException e10) {
            this.f34094i.mo30036b(SentryLevel.WARNING, "Spotlight envelope submission rejected.", e10);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m30370n(HttpURLConnection httpURLConnection) {
        try {
            httpURLConnection.getInputStream().close();
        } catch (IOException unused) {
        } finally {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: renamed from: p */
    public final HttpURLConnection m30371p(String str) throws IOException {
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
    /* JADX INFO: renamed from: v */
    public void mo30364v(IHub iHub, SentryOptions sentryOptions) {
        this.f34093e = sentryOptions;
        this.f34094i = sentryOptions.getLogger();
        if (sentryOptions.getBeforeEnvelopeCallback() != null || !sentryOptions.isEnableSpotlight()) {
            this.f34094i.mo30037c(SentryLevel.DEBUG, "SpotlightIntegration is not enabled. BeforeEnvelopeCallback is already set or spotlight is not enabled.", new Object[0]);
            return;
        }
        this.f34095j = new SentryExecutorService();
        sentryOptions.setBeforeEnvelopeCallback(this);
        this.f34094i.mo30037c(SentryLevel.DEBUG, "SpotlightIntegration enabled.", new Object[0]);
    }
}
