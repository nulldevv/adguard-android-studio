package p465v5;

import ch.qos.logback.core.net.SyslogConstants;

/* JADX INFO: renamed from: v5.e, reason: use source file name */
/* JADX INFO: compiled from: Code39Reader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Code39Reader extends OneDReader {

    /* JADX INFO: renamed from: e */
    public static final int[] f21116e = {52, 289, 97, 352, 49, 304, SyslogConstants.LOG_ALERT, 37, 292, 100, 265, 73, 328, 25, 280, 88, 13, 268, 76, 28, 259, 67, 322, 19, 274, 82, 7, 262, 70, 22, 385, 193, 448, 145, 400, 208, 133, 388, 196, SyslogConstants.LOG_LOCAL5, 162, 138, 42};

    /* JADX INFO: renamed from: a */
    public final boolean f21117a;

    /* JADX INFO: renamed from: b */
    public final boolean f21118b;

    /* JADX INFO: renamed from: c */
    public final StringBuilder f21119c;

    /* JADX INFO: renamed from: d */
    public final int[] f21120d;

    public Code39Reader() {
        this(false);
    }

    public Code39Reader(boolean z9) {
        this(z9, false);
    }

    public Code39Reader(boolean z9, boolean z10) {
        this.f21117a = z9;
        this.f21118b = z10;
        this.f21119c = new StringBuilder(20);
        this.f21120d = new int[9];
    }
}
