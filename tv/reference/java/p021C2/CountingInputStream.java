package p021C2;

import java.io.InputStream;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C2.a, reason: use source file name */
/* JADX INFO: compiled from: CountingInputStream.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0015\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"LC2/a;", "LC2/d;", "Ljava/io/InputStream;", "ins", "<init>", "(Ljava/io/InputStream;)V", "", "length", "skip", "(J)J", "", "n", "Lm6/E;", "f", "(I)V", "e", "J", "o", "()J", "setCount", "(J)V", "count", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CountingInputStream extends ProxyInputStream {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long count;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountingInputStream(InputStream ins) {
        super(ins);
        Intrinsics.m19859f(ins, "ins");
    }

    @Override // p021C2.ProxyInputStream
    /* JADX INFO: renamed from: f */
    public synchronized void mo599f(int n9) {
        if (n9 != -1) {
            this.count += (long) n9;
        }
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getCount() {
        return this.count;
    }

    @Override // p021C2.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long length) {
        long jSkip;
        jSkip = super.skip(length);
        this.count += jSkip;
        return jSkip;
    }
}
