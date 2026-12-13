package p397l4;

import android.os.ParcelFileDescriptor;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: l4.b, reason: use source file name */
/* JADX INFO: compiled from: FileDescriptorImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u001a\u0010\u0010\u001a\u00020\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"Ll4/b;", "Ll4/a;", "Landroid/os/ParcelFileDescriptor;", "pfd", "<init>", "(Landroid/os/ParcelFileDescriptor;)V", "Le7/E;", "close", "()V", "e", "Landroid/os/ParcelFileDescriptor;", "", IntegerTokenConverter.CONVERTER_KEY, "I", "getValue", "()I", "value", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FileDescriptorImpl implements FileDescriptor {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final ParcelFileDescriptor pfd;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final int value;

    public FileDescriptorImpl(ParcelFileDescriptor pfd) {
        Intrinsics3.m34267g(pfd, "pfd");
        this.pfd = pfd;
        this.value = pfd.getFd();
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        this.pfd.close();
    }

    @Override // p397l4.FileDescriptor
    public int getValue() {
        return this.value;
    }
}
