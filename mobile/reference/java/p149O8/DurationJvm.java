package p149O8;

import java.text.DecimalFormat;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: O8.c, reason: use source file name */
/* JADX INFO: compiled from: DurationJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\" \u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m34209d2 = {"", "a", "Z", "()Z", "durationAssertionsEnabled", "", "Ljava/lang/ThreadLocal;", "Ljava/text/DecimalFormat;", "b", "[Ljava/lang/ThreadLocal;", "precisionFormats", "kotlin-stdlib"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class DurationJvm {

    /* JADX INFO: renamed from: a */
    public static final boolean f7982a = false;

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<DecimalFormat>[] f7983b;

    static {
        ThreadLocal<DecimalFormat>[] threadLocalArr = new ThreadLocal[4];
        for (int i10 = 0; i10 < 4; i10++) {
            threadLocalArr[i10] = new ThreadLocal<>();
        }
        f7983b = threadLocalArr;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m9356a() {
        return f7982a;
    }
}
