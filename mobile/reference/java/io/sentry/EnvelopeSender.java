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
/* JADX INFO: loaded from: classes3.dex */
public final class EnvelopeSender extends DirectoryProcessor implements IEnvelopeSender {

    /* JADX INFO: renamed from: e */
    public final IHub f35944e;

    /* JADX INFO: renamed from: f */
    public final ISerializer f35945f;

    /* JADX INFO: renamed from: g */
    public final ILogger f35946g;

    public EnvelopeSender(IHub iHub, ISerializer iSerializer, ILogger iLogger, long j10, int i10) {
        super(iHub, iLogger, j10, i10);
        this.f35944e = (IHub) Objects.m32754c(iHub, "Hub is required.");
        this.f35945f = (ISerializer) Objects.m32754c(iSerializer, "Serializer is required.");
        this.f35946g = (ILogger) Objects.m32754c(iLogger, "Logger is required.");
    }

    @Override // io.sentry.IEnvelopeSender
    /* JADX INFO: renamed from: a */
    public void mo30299a(String str, Hint hint) {
        Objects.m32754c(str, "Path is required.");
        mo30338f(new File(str), hint);
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: c */
    public boolean mo30336c(String str) {
        return str.endsWith(".envelope");
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: e */
    public /* bridge */ /* synthetic */ void mo30337e(File file) {
        super.mo30337e(file);
    }

    @Override // io.sentry.DirectoryProcessor
    /* JADX INFO: renamed from: f */
    public void mo30338f(final File file, Hint hint) {
        ILogger iLogger;
        HintUtils.a aVar;
        if (!file.isFile()) {
            this.f35946g.mo30037c(SentryLevel.DEBUG, "'%s' is not a file.", file.getAbsolutePath());
            return;
        }
        if (!mo30336c(file.getName())) {
            this.f35946g.mo30037c(SentryLevel.DEBUG, "File '%s' doesn't match extension expected.", file.getAbsolutePath());
            return;
        }
        try {
            if (!file.getParentFile().canWrite()) {
                this.f35946g.mo30037c(SentryLevel.WARNING, "File '%s' cannot be deleted so it will not be processed.", file.getAbsolutePath());
                return;
            }
            try {
                try {
                    BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                    try {
                        SentryEnvelope sentryEnvelopeMo30182d = this.f35945f.mo30182d(bufferedInputStream);
                        if (sentryEnvelopeMo30182d == null) {
                            this.f35946g.mo30037c(SentryLevel.ERROR, "Failed to deserialize cached envelope %s", file.getAbsolutePath());
                        } else {
                            this.f35944e.mo30209m(sentryEnvelopeMo30182d, hint);
                        }
                        HintUtils.m32733q(hint, Flushable.class, this.f35946g, new HintUtils.a() { // from class: io.sentry.u
                            @Override // io.sentry.util.HintUtils.a
                            public final void accept(Object obj) {
                                this.f35846a.m32879j((Flushable) obj);
                            }
                        });
                        bufferedInputStream.close();
                        iLogger = this.f35946g;
                        aVar = new HintUtils.a() { // from class: io.sentry.v
                            @Override // io.sentry.util.HintUtils.a
                            public final void accept(Object obj) {
                                this.f35884a.m32881l(file, (Retryable) obj);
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
                } catch (FileNotFoundException e10) {
                    this.f35946g.mo30035a(SentryLevel.ERROR, e10, "File '%s' cannot be found.", file.getAbsolutePath());
                    iLogger = this.f35946g;
                    aVar = new HintUtils.a() { // from class: io.sentry.v
                        @Override // io.sentry.util.HintUtils.a
                        public final void accept(Object obj) {
                            this.f35884a.m32881l(file, (Retryable) obj);
                        }
                    };
                }
            } catch (IOException e11) {
                this.f35946g.mo30035a(SentryLevel.ERROR, e11, "I/O on file '%s' failed.", file.getAbsolutePath());
                iLogger = this.f35946g;
                aVar = new HintUtils.a() { // from class: io.sentry.v
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        this.f35884a.m32881l(file, (Retryable) obj);
                    }
                };
            } catch (Throwable th3) {
                this.f35946g.mo30035a(SentryLevel.ERROR, th3, "Failed to capture cached envelope %s", file.getAbsolutePath());
                HintUtils.m32733q(hint, Retryable.class, this.f35946g, new HintUtils.a() { // from class: io.sentry.w
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        this.f35927a.m32880k(th3, file, (Retryable) obj);
                    }
                });
                iLogger = this.f35946g;
                aVar = new HintUtils.a() { // from class: io.sentry.v
                    @Override // io.sentry.util.HintUtils.a
                    public final void accept(Object obj) {
                        this.f35884a.m32881l(file, (Retryable) obj);
                    }
                };
            }
            HintUtils.m32733q(hint, Retryable.class, iLogger, aVar);
        } catch (Throwable th4) {
            HintUtils.m32733q(hint, Retryable.class, this.f35946g, new HintUtils.a() { // from class: io.sentry.v
                @Override // io.sentry.util.HintUtils.a
                public final void accept(Object obj) {
                    this.f35884a.m32881l(file, (Retryable) obj);
                }
            });
            throw th4;
        }
    }

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ void m32879j(Flushable flushable) {
        if (flushable.mo30892e()) {
            return;
        }
        this.f35946g.mo30037c(SentryLevel.WARNING, "Timed out waiting for envelope submission.", new Object[0]);
    }

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ void m32880k(Throwable th, File file, Retryable retryable) {
        retryable.mo30891c(false);
        this.f35946g.mo30035a(SentryLevel.INFO, th, "File '%s' won't retry.", file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ void m32881l(File file, Retryable retryable) {
        if (retryable.mo30889a()) {
            this.f35946g.mo30037c(SentryLevel.INFO, "File not deleted since retry was marked. %s.", file.getAbsolutePath());
        } else {
            m32882m(file, "after trying to capture it");
            this.f35946g.mo30037c(SentryLevel.DEBUG, "Deleted file %s.", file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m32882m(File file, String str) {
        try {
            if (file.delete()) {
                return;
            }
            this.f35946g.mo30037c(SentryLevel.ERROR, "Failed to delete '%s' %s", file.getAbsolutePath(), str);
        } catch (Throwable th) {
            this.f35946g.mo30035a(SentryLevel.ERROR, th, "Failed to delete '%s' %s", file.getAbsolutePath(), str);
        }
    }
}
