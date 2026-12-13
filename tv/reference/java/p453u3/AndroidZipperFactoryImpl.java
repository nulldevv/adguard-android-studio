package p453u3;

import p393o3.InterfaceC6790a;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u3.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidZipperFactoryImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"Lu3/c;", "Lu3/b;", "<init>", "()V", "Lo3/a;", "fsAdapter", "Lu3/e;", "b", "(Lo3/a;)Lu3/e;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AndroidZipperFactoryImpl implements AndroidZipperFactory {
    @Override // p453u3.AndroidZipperFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AndroidZipperImpl mo25107a(InterfaceC6790a fsAdapter) {
        Intrinsics.m19859f(fsAdapter, "fsAdapter");
        return new AndroidZipperImpl(fsAdapter);
    }
}
