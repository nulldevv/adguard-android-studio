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
/* JADX INFO: loaded from: classes2.dex */
public final class FileIOSpanManager {

    /* JADX INFO: renamed from: a */
    public final ISpan f15452a;

    /* JADX INFO: renamed from: b */
    public final File f15453b;

    /* JADX INFO: renamed from: c */
    public final SentryOptions f15454c;

    /* JADX INFO: renamed from: d */
    public SpanStatus f15455d = SpanStatus.OK;

    /* JADX INFO: renamed from: e */
    public long f15456e;

    /* JADX INFO: renamed from: f */
    public final SentryStackTraceFactory f15457f;

    /* JADX INFO: renamed from: io.sentry.instrumentation.file.a$a */
    /* JADX INFO: compiled from: FileIOSpanManager.java */
    @FunctionalInterface
    public interface a<T> {
        T call();
    }

    public FileIOSpanManager(ISpan iSpan, File file, SentryOptions sentryOptions) {
        this.f15452a = iSpan;
        this.f15453b = file;
        this.f15454c = sentryOptions;
        this.f15457f = new SentryStackTraceFactory(sentryOptions);
        SentryIntegrationPackageStorage.m17551c().m17552a("FileIO");
    }

    /* JADX INFO: renamed from: d */
    public static ISpan m17578d(IHub iHub, String str) {
        ISpan iSpanMo16027k = Platform.m18577a() ? iHub.mo16027k() : iHub.mo16025i();
        if (iSpanMo16027k != null) {
            return iSpanMo16027k.mo15948o(str);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m17579a(Closeable closeable) {
        try {
            try {
                closeable.close();
                m17580b();
            } catch (IOException e9) {
                this.f15455d = SpanStatus.INTERNAL_ERROR;
                if (this.f15452a != null) {
                    this.f15452a.mo15936g(e9);
                }
                throw e9;
            }
        } catch (Throwable th) {
            m17580b();
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m17580b() {
        if (this.f15452a != null) {
            String strM18596a = StringUtils.m18596a(this.f15456e);
            if (this.f15453b != null) {
                this.f15452a.mo15946m(this.f15453b.getName() + " (" + strM18596a + ")");
                if (Platform.m18577a() || this.f15454c.isSendDefaultPii()) {
                    this.f15452a.mo15928c("file.path", this.f15453b.getAbsolutePath());
                }
            } else {
                this.f15452a.mo15946m(strM18596a);
            }
            this.f15452a.mo15928c("file.size", Long.valueOf(this.f15456e));
            boolean zMo16812a = this.f15454c.getMainThreadChecker().mo16812a();
            this.f15452a.mo15928c("blocked_main_thread", Boolean.valueOf(zMo16812a));
            if (zMo16812a) {
                this.f15452a.mo15928c("call_stack", this.f15457f.m18692c());
            }
            this.f15452a.mo15938h(this.f15455d);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public <T> T m17581c(a<T> aVar) throws IOException {
        try {
            T tCall = aVar.call();
            if (tCall instanceof Integer) {
                int iIntValue = ((Integer) tCall).intValue();
                if (iIntValue != -1) {
                    this.f15456e += (long) iIntValue;
                }
            } else if (tCall instanceof Long) {
                long jLongValue = ((Long) tCall).longValue();
                if (jLongValue != -1) {
                    this.f15456e += jLongValue;
                }
            }
            return tCall;
        } catch (IOException e9) {
            this.f15455d = SpanStatus.INTERNAL_ERROR;
            ISpan iSpan = this.f15452a;
            if (iSpan != null) {
                iSpan.mo15936g(e9);
            }
            throw e9;
        }
    }
}
