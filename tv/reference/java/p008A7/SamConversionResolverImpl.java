package p008A7;

import p071H7.StorageManager;
import p071H7.storage2;
import p080I7.KotlinType4;
import p160R6.ClassDescriptor;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: A7.b, reason: use source file name */
/* JADX INFO: compiled from: SamConversionResolverImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class SamConversionResolverImpl implements SamConversionResolver {

    /* JADX INFO: renamed from: a */
    public final Iterable<Object> f137a;

    /* JADX INFO: renamed from: b */
    public final storage2<ClassDescriptor, KotlinType4> f138b;

    public SamConversionResolverImpl(StorageManager storageManager, Iterable<? extends Object> samWithReceiverResolvers) {
        Intrinsics.m19859f(storageManager, "storageManager");
        Intrinsics.m19859f(samWithReceiverResolvers, "samWithReceiverResolvers");
        this.f137a = samWithReceiverResolvers;
        this.f138b = storageManager.mo2303b();
    }
}
