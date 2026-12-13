package p242a7;

import p417q7.FqName;
import p417q7.FqNameUnsafe;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: a7.h, reason: use source file name */
/* JADX INFO: compiled from: BuiltinSpecialProperties.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class BuiltinSpecialProperties2 {
    /* JADX INFO: renamed from: c */
    public static final FqName m8835c(FqName fqName, String str) {
        FqName fqNameM23563c = fqName.m23563c(Name2.m23594j(str));
        Intrinsics.m19858e(fqNameM23563c, "child(...)");
        return fqNameM23563c;
    }

    /* JADX INFO: renamed from: d */
    public static final FqName m8836d(FqNameUnsafe fqNameUnsafe, String str) {
        FqName fqNameM23583l = fqNameUnsafe.m23574c(Name2.m23594j(str)).m23583l();
        Intrinsics.m19858e(fqNameM23583l, "toSafe(...)");
        return fqNameM23583l;
    }
}
