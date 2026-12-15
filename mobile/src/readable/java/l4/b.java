package l4;

import android.os.ParcelFileDescriptor;
import kotlin.jvm.internal.p;

/** FileDescriptorImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0011"},
    d2 = {"Ll4/b;", "Ll4/a;", "Landroid/os/ParcelFileDescriptor;", "pfd", "<init>", "(Landroid/os/ParcelFileDescriptor;)V", "Le7/E;", "close", "()V", "pfd", "Landroid/os/ParcelFileDescriptor;", "", "value", "I", "getValue", "()I", "value", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class b implements a {
    public final ParcelFileDescriptor pfd;
    public final int value;

    public b(ParcelFileDescriptor pfd) {
        p.g(pfd, "pfd");
        this.pfd = pfd;
        this.value = pfd.getFd();
    }

    public void close() throws java.io.IOException {
        this.pfd.close();
    }

    public int getValue() {
        return this.value;
    }
}
