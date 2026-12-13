package p188S7;

import p368i8.FqName;
import p368i8.FqNameUnsafe;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: S7.h, reason: use source file name */
/* JADX INFO: compiled from: BuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltinSpecialProperties2 {
    /* JADX INFO: renamed from: c */
    public static final FqName m10964c(FqName fqName, String str) {
        FqName fqNameM29866c = fqName.m29866c(Name2.m29897j(str));
        Intrinsics3.m34266f(fqNameM29866c, "child(...)");
        return fqNameM29866c;
    }

    /* JADX INFO: renamed from: d */
    public static final FqName m10965d(FqNameUnsafe fqNameUnsafe, String str) {
        FqName fqNameM29886l = fqNameUnsafe.m29877c(Name2.m29897j(str)).m29886l();
        Intrinsics3.m34266f(fqNameM29886l, "toSafe(...)");
        return fqNameM29886l;
    }
}
