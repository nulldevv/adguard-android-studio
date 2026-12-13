package p478s8;

import p009A8.KotlinType4;
import p098J7.ClassDescriptor;
import p553z8.StorageManager;
import p553z8.storage2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: s8.b, reason: use source file name */
/* JADX INFO: compiled from: SamConversionResolverImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SamConversionResolverImpl implements SamConversionResolver {

    /* JADX INFO: renamed from: a */
    public final Iterable<Object> f39802a;

    /* JADX INFO: renamed from: b */
    public final storage2<ClassDescriptor, KotlinType4> f39803b;

    public SamConversionResolverImpl(StorageManager storageManager, Iterable<? extends Object> samWithReceiverResolvers) {
        Intrinsics3.m34267g(storageManager, "storageManager");
        Intrinsics3.m34267g(samWithReceiverResolvers, "samWithReceiverResolvers");
        this.f39802a = samWithReceiverResolvers;
        this.f39803b = storageManager.mo40845b();
    }
}
