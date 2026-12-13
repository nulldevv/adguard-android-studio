package p239X8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p159P8.CancellableContinuation2;
import p209U8.Symbol;
import p323e7.Unit;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: X8.c, reason: use source file name */
/* JADX INFO: compiled from: Select.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0006\u001a\u00020\u0005*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\f\"6\u0010\u0011\u001a$\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\rj\u0002`\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010\"\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014\"\u0014\u0010\u0017\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0014\"\u0014\u0010\u0019\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0014\"\u0014\u0010\u001b\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0014\"\u001a\u0010\u001f\u001a\u00020\u00128\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001d\u0010\u001e*d\b\u0007\u0010!\".\u0012\b\u0012\u0006\u0012\u0002\b\u00030 \u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00020\r2.\u0012\b\u0012\u0006\u0012\u0002\b\u00030 \u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00020\r*H\b\u0007\u0010\"\" \u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r2 \u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r*H\b\u0007\u0010#\" \u0012\u0004\u0012\u00020\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030 \u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00010\r2 \u0012\u0004\u0012\u00020\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030 \u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0004\u0012\u00020\u00010\r¨\u0006$"}, m34209d2 = {"LP8/l;", "Le7/E;", "Lkotlin/Function1;", "", "onCancellation", "", "h", "(LP8/l;Lkotlin/jvm/functions/Function1;)Z", "", "trySelectInternalResult", "LX8/d;", "a", "(I)LX8/d;", "Lkotlin/Function3;", "", "Lkotlinx/coroutines/selects/ProcessResultFunction;", "Lt7/o;", "DUMMY_PROCESS_RESULT_FUNCTION", "LU8/F;", "b", "LU8/F;", "STATE_REG", "c", "STATE_COMPLETED", DateTokenConverter.CONVERTER_KEY, "STATE_CANCELLED", "e", "NO_RESULT", "f", "getPARAM_CLAUSE_0", "()LU8/F;", "PARAM_CLAUSE_0", "LX8/b;", "OnCancellationConstructor", "ProcessResultFunction", "RegistrationFunction", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Select3 {

    /* JADX INFO: renamed from: a */
    public static final InterfaceC10191o<Object, Object, Object, Object> f12261a = a.f12267e;

    /* JADX INFO: renamed from: b */
    public static final Symbol f12262b = new Symbol("STATE_REG");

    /* JADX INFO: renamed from: c */
    public static final Symbol f12263c = new Symbol("STATE_COMPLETED");

    /* JADX INFO: renamed from: d */
    public static final Symbol f12264d = new Symbol("STATE_CANCELLED");

    /* JADX INFO: renamed from: e */
    public static final Symbol f12265e = new Symbol("NO_RESULT");

    /* JADX INFO: renamed from: f */
    public static final Symbol f12266f = new Symbol("PARAM_CLAUSE_0");

    /* JADX INFO: renamed from: X8.c$a */
    /* JADX INFO: compiled from: Select.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0001\n\u0002\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "<anonymous parameter 0>", "<anonymous parameter 1>", "<anonymous parameter 2>", "", "a", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Void;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements InterfaceC10191o {

        /* JADX INFO: renamed from: e */
        public static final a f12267e = new a();

        public a() {
            super(3);
        }

        @Override // p488t7.InterfaceC10191o
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Select4 m13624a(int i10) {
        if (i10 == 0) {
            return Select4.SUCCESSFUL;
        }
        if (i10 == 1) {
            return Select4.REREGISTER;
        }
        if (i10 == 2) {
            return Select4.CANCELLED;
        }
        if (i10 == 3) {
            return Select4.ALREADY_SELECTED;
        }
        throw new IllegalStateException(("Unexpected internal result: " + i10).toString());
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m13631h(CancellableContinuation2<? super Unit> cancellableContinuation2, Function1<? super Throwable, Unit> function1) {
        Object objMo9962e = cancellableContinuation2.mo9962e(Unit.f31232a, null, function1);
        if (objMo9962e == null) {
            return false;
        }
        cancellableContinuation2.mo9965o(objMo9962e);
        return true;
    }
}
