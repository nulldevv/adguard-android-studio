package p164Q3;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.io.IOException;
import java.io.OutputStream;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Q3.s, reason: use source file name */
/* JADX INFO: compiled from: OutputStreamHttpResponseSink.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0016¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"LQ3/s;", "LQ3/n;", "Ljava/io/OutputStream;", "out", "<init>", "(Ljava/io/OutputStream;)V", "", "buffer", "", TypedValues.Cycle.S_WAVE_OFFSET, "length", "Le7/E;", "a", "([BII)V", "Ljava/io/OutputStream;", "http_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OutputStreamHttpResponseSink implements HttpResponseSink {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final OutputStream out;

    public OutputStreamHttpResponseSink(OutputStream out) {
        Intrinsics3.m34267g(out, "out");
        this.out = out;
    }

    @Override // p164Q3.HttpResponseSink
    /* JADX INFO: renamed from: a */
    public void mo10221a(byte[] buffer, int offset, int length) throws IOException {
        Intrinsics3.m34267g(buffer, "buffer");
        this.out.write(buffer, offset, length);
    }
}
