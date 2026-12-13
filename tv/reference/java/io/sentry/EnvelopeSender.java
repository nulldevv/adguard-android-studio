package io.sentry;

import io.sentry.hints.Flushable;
import io.sentry.hints.Retryable;
import io.sentry.util.HintUtils;
import io.sentry.util.Objects;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: renamed from: io.sentry.x, reason: use source file name */
/* JADX INFO: compiled from: EnvelopeSender.java */
/* JADX INFO: loaded from: classes2.dex */
public final class EnvelopeSender extends DirectoryProcessor implements IEnvelopeSender {

    /* JADX INFO: renamed from: e */
    public final IHub f16092e;

    /* JADX INFO: renamed from: f */
    public final ISerializer f16093f;

    /* JADX INFO: renamed from: g */
    public final ILogger f16094g;

    public EnvelopeSender(IHub iHub, ISerializer iSerializer, ILogger iLogger, long j9, int i9) {
        super(iHub, iLogger, j9, i9);
        this.f16092e = (IHub) Objects.m18574c(iHub, "Hub is required.");
        this.f16093f = (ISerializer) Objects.m18574c(iSerializer, "Serializer is required.");
        this.f16094g = (ILogger) Objects.m18574c(iLogger, "Logger is required.");
    }

    @Override // io.sentry.IEnvelopeSender
    /* JADX INFO: renamed from: a */
    public void mo16119a(String str, Hint hint) {
        Objects.m18574c(str, "Path is required.");
        mo16158f(new File(str), hint);
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: c */
    public boolean mo16156c(String str) {
        return str.endsWith(".envelope");
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ void mo16157e(File file) {
        super.mo16157e(file);
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: f */
    public void mo16158f(final File file, Hint hint) {
        ILogger iLogger;
        HintUtils.a aVar;
        if (!file.isFile()) {
            this.f16094g.mo15857c(SentryLevel.DEBUG, "'%s' is not a file.", file.getAbsolutePath());
            return;
        }
        if (!mo16156c(file.getName())) {
            this.f16094g.mo15857c(SentryLevel.DEBUG, "File '%s' doesn't match extension expected.", file.getAbsolutePath());
            return;
        }
        try {
            if (!file.getParentFile().canWrite()) {
                this.f16094g.mo15857c(SentryLevel.WARNING, "File '%s' cannot be deleted so it will not be processed.", file.getAbsolutePath());
                return;
            }
            try {
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        SentryEnvelope sentryEnvelopeMo16002d = this.f16093f.mo16002d(bufferedInputStream);
                        if (sentryEnvelopeMo16002d == null) {
                            this.f16094g.mo15857c(SentryLevel.ERROR, "Failed to deserialize cached envelope %s", file.getAbsolutePath());
                        } else {
                            this.f16092e.mo16029m(sentryEnvelopeMo16002d, hint);
                        }
                        HintUtils.m18553q(hint, Flushable.class, this.f16094g, new HintUtils.a() { // from class: io.sentry.u
                            @Override // io.sentry.util.HintUtils.a
                            public final void accept(Object obj) {
                                this.f15994a.m18699j((Flushable) obj);
                            }
                        });
                        bufferedInputStream.close();
                        iLogger = this.f16094g;
                        aVar = new HintUtils.a() { // from class: io.sentry.v
                            @Override // io.sentry.util.HintUtils.a
                            public final void accept(Object obj) {
                                this.f16032a.m18701l(file, (Retryable) obj);
                            }
                        };
                    } catch (Throwable th) {
                        try {
                            bufferedInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (FileNotFoundException e9) {
                    this.f16094g.mo15855a(SentryLevel.ERROR, e9, "File '%s' cannot be found.", file.getAbsolutePath());
                    iLogger = this.f16094g;
                    aVar = new HintUtils.a() { // from class: io.sentry.v
                        @Override // io.sentry.util.HintUtils.a
                        public final void accept(Object obj) {
                            this.f16032a.m18701l(file, (Retryable) obj);
                        }
                    };
                }
            } catch (IOException e10) {
                this.f16094g.mo15855a(SentryLevel.ERROR, e10, "I/O on file '%s' failed.", file.getAbsolutePath());
                iLogger = this.f16094g;
                aVar = new HintUtils.a() { // from class: io.sentry.v
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        this.f16032a.m18701l(file, (Retryable) obj);
                    }
                };
            } catch (Throwable th3) {
                this.f16094g.mo15855a(SentryLevel.ERROR, th3, "Failed to capture cached envelope %s", file.getAbsolutePath());
                HintUtils.m18553q(hint, Retryable.class, this.f16094g, new HintUtils.a() { // from class: io.sentry.w
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        this.f16075a.m18700k(th3, file, (Retryable) obj);
                    }
                });
                iLogger = this.f16094g;
                aVar = new HintUtils.a() { // from class: io.sentry.v
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        this.f16032a.m18701l(file, (Retryable) obj);
                    }
                };
            }
            HintUtils.m18553q(hint, Retryable.class, iLogger, aVar);
        } catch (Throwable th4) {
            HintUtils.m18553q(hint, Retryable.class, this.f16094g, new HintUtils.a() { // from class: io.sentry.v
                @Override // io.sentry.util.HintUtils.a
                public final void accept(Object obj) {
                    this.f16032a.m18701l(file, (Retryable) obj);
                }
            });
            throw th4;
        }
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m18699j(Flushable flushable) {
        if (flushable.mo16712e()) {
            return;
        }
        this.f16094g.mo15857c(SentryLevel.WARNING, "Timed out waiting for envelope submission.", new Object[0]);
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m18700k(Throwable th, File file, Retryable retryable) {
        retryable.mo16711c(false);
        this.f16094g.mo15855a(SentryLevel.INFO, th, "File '%s' won't retry.", file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m18701l(File file, Retryable retryable) {
        if (retryable.mo16709a()) {
            this.f16094g.mo15857c(SentryLevel.INFO, "File not deleted since retry was marked. %s.", file.getAbsolutePath());
        } else {
            m18702m(file, "after trying to capture it");
            this.f16094g.mo15857c(SentryLevel.DEBUG, "Deleted file %s.", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m18702m(File file, String str) {
        try {
            if (file.delete()) {
                return;
            }
            this.f16094g.mo15857c(SentryLevel.ERROR, "Failed to delete '%s' %s", file.getAbsolutePath(), str);
        } catch (Throwable th) {
            this.f16094g.mo15855a(SentryLevel.ERROR, th, "Failed to delete '%s' %s", file.getAbsolutePath(), str);
        }
    }
}
