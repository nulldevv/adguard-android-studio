package p503z3;

import java.util.LinkedHashSet;
import java.util.Set;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p402p2.ReportedFailures;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: z3.d, reason: use source file name */
/* JADX INFO: compiled from: DialogLaunchGuard.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lz3/d;", "", "Lp2/K;", "serial", "<init>", "(Lp2/K;)V", "Lp2/M;", "threading", "(Lp2/M;)V", "", "viewHash", "", "c", "(Ljava/lang/Integer;)Z", "Lm6/E;", "b", "(Ljava/lang/Integer;)V", "a", "Lp2/K;", "", "Ljava/util/Set;", "active", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DialogLaunchGuard {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f21951d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(DialogLaunchGuard.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SerialWorkExecutor serial;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Set<Integer> active;

    /* JADX INFO: renamed from: z3.d$b */
    /* JADX INFO: compiled from: DialogLaunchGuard.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f21955i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Integer num) {
            super(0);
            this.f21955i = num;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogLaunchGuard.this.active.remove(this.f21955i);
        }
    }

    /* JADX INFO: renamed from: z3.d$c */
    /* JADX INFO: compiled from: DialogLaunchGuard.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f21957i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Integer num) {
            super(0);
            this.f21957i = num;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return Boolean.valueOf(DialogLaunchGuard.this.active.add(this.f21957i));
        }
    }

    public DialogLaunchGuard(SerialWorkExecutor serialWorkExecutor) {
        this.serial = serialWorkExecutor;
        this.active = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: b */
    public final void m26344b(Integer viewHash) {
        if (viewHash == null) {
            return;
        }
        this.serial.mo22949a(new b(viewHash));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m26345c(Integer viewHash) {
        if (viewHash == null) {
            return true;
        }
        boolean zBooleanValue = ((Boolean) ReportedFailures.m22956a(this.serial, new c(viewHash))).booleanValue();
        if (!zBooleanValue) {
            f21951d.warn("Dialog launch already active for view " + viewHash + ", skipping duplicate");
        }
        return zBooleanValue;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DialogLaunchGuard(Threading threading) {
        this(threading.mo22973b("dialog-guard"));
        Intrinsics.m19859f(threading, "threading");
    }
}
