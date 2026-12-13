package p463r4;

import p397l4.InterfaceC9494c;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: r4.c, reason: use source file name */
/* JADX INFO: compiled from: AndroidZipperFactoryImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lr4/c;", "Lr4/b;", "<init>", "()V", "Ll4/c;", "fsAdapter", "Lr4/g;", "b", "(Ll4/c;)Lr4/g;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AndroidZipperFactoryImpl implements AndroidZipperFactory {
    @Override // p463r4.AndroidZipperFactory
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public AndroidZipperImpl mo37738a(InterfaceC9494c fsAdapter) {
        Intrinsics3.m34267g(fsAdapter, "fsAdapter");
        return new AndroidZipperImpl(fsAdapter);
    }
}
