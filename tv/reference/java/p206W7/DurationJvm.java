package p206W7;

import java.text.DecimalFormat;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: W7.c, reason: use source file name */
/* JADX INFO: compiled from: DurationJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001a\u0010\u0004\u001a\u00020\u00008\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0001\u0010\u0002\u001a\u0004\b\u0001\u0010\u0003\" \u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\u000b"}, m19802d2 = {"", "a", "Z", "()Z", "durationAssertionsEnabled", "", "Ljava/lang/ThreadLocal;", "Ljava/text/DecimalFormat;", "b", "[Ljava/lang/ThreadLocal;", "precisionFormats", "kotlin-stdlib"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class DurationJvm {

    /* JADX INFO: renamed from: a */
    public static final boolean f6152a = false;

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<DecimalFormat>[] f6153b;

    static {
        ThreadLocal<DecimalFormat>[] threadLocalArr = new ThreadLocal[4];
        for (int i9 = 0; i9 < 4; i9++) {
            threadLocalArr[i9] = new ThreadLocal<>();
        }
        f6153b = threadLocalArr;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m7422a() {
        return f6152a;
    }
}
