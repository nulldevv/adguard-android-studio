package io.sentry.instrumentation.file;

import io.sentry.IHub;
import io.sentry.ISpan;
import io.sentry.SentryIntegrationPackageStorage;
import io.sentry.SentryOptions;
import io.sentry.SentryStackTraceFactory;
import io.sentry.SpanStatus;
import io.sentry.util.Platform;
import io.sentry.util.StringUtils;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: io.sentry.instrumentation.file.a, reason: use source file name */
/* JADX INFO: compiled from: FileIOSpanManager.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FileIOSpanManager {

    /* JADX INFO: renamed from: a */
    public final ISpan f35304a;

    /* JADX INFO: renamed from: b */
    public final File f35305b;

    /* JADX INFO: renamed from: c */
    public final SentryOptions f35306c;

    /* JADX INFO: renamed from: d */
    public SpanStatus f35307d = SpanStatus.OK;

    /* JADX INFO: renamed from: e */
    public long f35308e;

    /* JADX INFO: renamed from: f */
    public final SentryStackTraceFactory f35309f;

    /* JADX INFO: renamed from: io.sentry.instrumentation.file.a$a */
    /* JADX INFO: compiled from: FileIOSpanManager.java */
    @FunctionalInterface
    public interface a<T> {
        T call();
    }

    public FileIOSpanManager(ISpan iSpan, File file, SentryOptions sentryOptions) {
        this.f35304a = iSpan;
        this.f35305b = file;
        this.f35306c = sentryOptions;
        this.f35309f = new SentryStackTraceFactory(sentryOptions);
        SentryIntegrationPackageStorage.m31731c().m31732a("FileIO");
    }

    /* JADX INFO: renamed from: d */
    public static ISpan m31758d(IHub iHub, String str) {
        ISpan iSpanMo30207k = Platform.m32757a() ? iHub.mo30207k() : iHub.mo30205i();
        if (iSpanMo30207k != null) {
            return iSpanMo30207k.mo30128o(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m31759a(Closeable closeable) {
        try {
            try {
                closeable.close();
                m31760b();
            } catch (IOException e10) {
                this.f35307d = SpanStatus.INTERNAL_ERROR;
                if (this.f35304a != null) {
                    this.f35304a.mo30116g(e10);
                }
                throw e10;
            }
        } catch (Throwable th) {
            m31760b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m31760b() {
        if (this.f35304a != null) {
            String strM32776a = StringUtils.m32776a(this.f35308e);
            if (this.f35305b != null) {
                this.f35304a.mo30126m(this.f35305b.getName() + " (" + strM32776a + ")");
                if (Platform.m32757a() || this.f35306c.isSendDefaultPii()) {
                    this.f35304a.mo30108c("file.path", this.f35305b.getAbsolutePath());
                }
            } else {
                this.f35304a.mo30126m(strM32776a);
            }
            this.f35304a.mo30108c("file.size", Long.valueOf(this.f35308e));
            boolean zMo30992a = this.f35306c.getMainThreadChecker().mo30992a();
            this.f35304a.mo30108c("blocked_main_thread", Boolean.valueOf(zMo30992a));
            if (zMo30992a) {
                this.f35304a.mo30108c("call_stack", this.f35309f.m32872c());
            }
            this.f35304a.mo30118h(this.f35307d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public <T> T m31761c(a<T> aVar) throws IOException {
        try {
            T tCall = aVar.call();
            if (tCall instanceof Integer) {
                int iIntValue = ((Integer) tCall).intValue();
                if (iIntValue != -1) {
                    this.f35308e += (long) iIntValue;
                }
            } else if (tCall instanceof Long) {
                long jLongValue = ((Long) tCall).longValue();
                if (jLongValue != -1) {
                    this.f35308e += jLongValue;
                }
            }
            return tCall;
        } catch (IOException e10) {
            this.f35307d = SpanStatus.INTERNAL_ERROR;
            ISpan iSpan = this.f35304a;
            if (iSpan != null) {
                iSpan.mo30116g(e10);
            }
            throw e10;
        }
    }
}
