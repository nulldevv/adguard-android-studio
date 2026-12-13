package p548z3;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.OutputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: z3.b, reason: use source file name */
/* JADX INFO: compiled from: CountingOutputStream.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"Lz3/b;", "Lz3/e;", "Ljava/io/OutputStream;", "out", "<init>", "(Ljava/io/OutputStream;)V", "", "n", "Le7/E;", IntegerTokenConverter.CONVERTER_KEY, "(I)V", "", "e", "J", "p", "()J", "setCount", "(J)V", "count", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CountingOutputStream extends ProxyOutputStream {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long count;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountingOutputStream(OutputStream out) {
        super(out);
        Intrinsics3.m34267g(out, "out");
    }

    @Override // p548z3.ProxyOutputStream
    /* JADX INFO: renamed from: i */
    public synchronized void mo40717i(int n10) {
        this.count += (long) n10;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final long getCount() {
        return this.count;
    }
}
