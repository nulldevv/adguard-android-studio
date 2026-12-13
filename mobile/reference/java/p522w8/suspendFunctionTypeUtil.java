package p522w8;

import p068G7.StandardNames;
import p368i8.CallableId;
import p368i8.FqName;
import p368i8.Name2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w8.D, reason: use source file name */
/* JADX INFO: compiled from: suspendFunctionTypeUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class suspendFunctionTypeUtil {

    /* JADX INFO: renamed from: a */
    public static final FqName f41557a = new FqName("kotlin.suspend");

    /* JADX INFO: renamed from: b */
    public static final CallableId f41558b;

    static {
        FqName fqName = StandardNames.f2752y;
        Name2 name2M29897j = Name2.m29897j("suspend");
        Intrinsics3.m34266f(name2M29897j, "identifier(...)");
        f41558b = new CallableId(fqName, name2M29897j);
    }
}
