package p044E7;

import p133O6.StandardNames;
import p417q7.CallableId;
import p417q7.FqName;
import p417q7.Name2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E7.D, reason: use source file name */
/* JADX INFO: compiled from: suspendFunctionTypeUtil.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class suspendFunctionTypeUtil {

    /* JADX INFO: renamed from: a */
    public static final FqName f1015a = new FqName("kotlin.suspend");

    /* JADX INFO: renamed from: b */
    public static final CallableId f1016b;

    static {
        FqName fqName = StandardNames.f4086y;
        Name2 name2M23594j = Name2.m23594j("suspend");
        Intrinsics.m19858e(name2M23594j, "identifier(...)");
        f1016b = new CallableId(fqName, name2M23594j);
    }
}
