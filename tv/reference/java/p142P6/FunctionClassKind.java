package p142P6;

import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: P6.c, reason: use source file name */
/* JADX INFO: compiled from: FunctionClassKind.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum FunctionClassKind {
    Function,
    SuspendFunction,
    KFunction,
    KSuspendFunction,
    UNKNOWN;

    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
    public static final a Companion = new a(null);

    /* JADX INFO: renamed from: P6.c$a */
    /* JADX INFO: compiled from: FunctionClassKind.kt */
    public static final class a {
        public a() {
        }

        /* JADX INFO: renamed from: a */
        public final FunctionClassKind m5243a(FunctionTypeKind functionTypeKind) {
            Intrinsics.m19859f(functionTypeKind, "functionTypeKind");
            if (Intrinsics.m19854a(functionTypeKind, FunctionTypeKind.a.f4467e)) {
                return FunctionClassKind.Function;
            }
            if (Intrinsics.m19854a(functionTypeKind, FunctionTypeKind.d.f4470e)) {
                return FunctionClassKind.SuspendFunction;
            }
            if (Intrinsics.m19854a(functionTypeKind, FunctionTypeKind.b.f4468e)) {
                return FunctionClassKind.KFunction;
            }
            return Intrinsics.m19854a(functionTypeKind, FunctionTypeKind.c.f4469e) ? FunctionClassKind.KSuspendFunction : FunctionClassKind.UNKNOWN;
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }
}
