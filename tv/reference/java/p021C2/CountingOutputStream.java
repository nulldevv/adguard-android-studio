package p021C2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.OutputStream;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: C2.b, reason: use source file name */
/* JADX INFO: compiled from: CountingOutputStream.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0012\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m19802d2 = {"LC2/b;", "LC2/e;", "Ljava/io/OutputStream;", "out", "<init>", "(Ljava/io/OutputStream;)V", "", "n", "Lm6/E;", IntegerTokenConverter.CONVERTER_KEY, "(I)V", "", "e", "J", "o", "()J", "setCount", "(J)V", "count", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CountingOutputStream extends ProxyOutputStream {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long count;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountingOutputStream(OutputStream out) {
        super(out);
        Intrinsics.m19859f(out, "out");
    }

    @Override // p021C2.ProxyOutputStream
    /* JADX INFO: renamed from: i */
    public synchronized void mo601i(int n9) {
        this.count += (long) n9;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final long getCount() {
        return this.count;
    }
}
