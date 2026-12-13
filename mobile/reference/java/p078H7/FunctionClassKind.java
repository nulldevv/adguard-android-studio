package p078H7;

import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H7.c, reason: use source file name */
/* JADX INFO: compiled from: FunctionClassKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum FunctionClassKind {
    Function,
    SuspendFunction,
    KFunction,
    KSuspendFunction,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: H7.c$a */
    /* JADX INFO: compiled from: FunctionClassKind.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final FunctionClassKind m4445a(FunctionTypeKind functionTypeKind) {
            Intrinsics3.m34267g(functionTypeKind, "functionTypeKind");
            if (Intrinsics3.m34262b(functionTypeKind, FunctionTypeKind.a.f3269e)) {
                return FunctionClassKind.Function;
            }
            if (Intrinsics3.m34262b(functionTypeKind, FunctionTypeKind.d.f3272e)) {
                return FunctionClassKind.SuspendFunction;
            }
            if (Intrinsics3.m34262b(functionTypeKind, FunctionTypeKind.b.f3270e)) {
                return FunctionClassKind.KFunction;
            }
            return Intrinsics3.m34262b(functionTypeKind, FunctionTypeKind.c.f3271e) ? FunctionClassKind.KSuspendFunction : FunctionClassKind.UNKNOWN;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
