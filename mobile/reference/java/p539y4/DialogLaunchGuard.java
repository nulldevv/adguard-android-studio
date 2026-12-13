package p539y4;

import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p407m3.ReportedFailures;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: y4.e, reason: use source file name */
/* JADX INFO: compiled from: DialogLaunchGuard.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\b\u0003\u0018\u0000 \f2\u00020\u0001:\u0001\u0011B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Ly4/e;", "", "Lm3/L;", "serial", "<init>", "(Lm3/L;)V", "Lm3/N;", "threading", "(Lm3/N;)V", "", "viewHash", "", "c", "(Ljava/lang/Integer;)Z", "Le7/E;", "b", "(Ljava/lang/Integer;)V", "a", "Lm3/L;", "", "Ljava/util/Set;", "active", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DialogLaunchGuard {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f42054d = LoggerFactory.f756a.m1215b(Reflection.m34216b(DialogLaunchGuard.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SerialWorkExecutor serial;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Set<Integer> active;

    /* JADX INFO: renamed from: y4.e$b */
    /* JADX INFO: compiled from: DialogLaunchGuard.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f42058i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Integer num) {
            super(0);
            this.f42058i = num;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DialogLaunchGuard.this.active.remove(this.f42058i);
        }
    }

    /* JADX INFO: renamed from: y4.e$c */
    /* JADX INFO: compiled from: DialogLaunchGuard.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Integer f42060i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Integer num) {
            super(0);
            this.f42060i = num;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(DialogLaunchGuard.this.active.add(this.f42060i));
        }
    }

    public DialogLaunchGuard(SerialWorkExecutor serialWorkExecutor) {
        this.serial = serialWorkExecutor;
        this.active = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: b */
    public final void m40398b(Integer viewHash) {
        if (viewHash == null) {
            return;
        }
        this.serial.mo34931d(new b(viewHash));
    }

    /* JADX INFO: renamed from: c */
    public final boolean m40399c(Integer viewHash) {
        if (viewHash == null) {
            return true;
        }
        boolean zBooleanValue = ((Boolean) ReportedFailures.m34937a(this.serial, new c(viewHash))).booleanValue();
        if (!zBooleanValue) {
            f42054d.warn("Dialog launch already active for view " + viewHash + ", skipping duplicate");
        }
        return zBooleanValue;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DialogLaunchGuard(Threading threading) {
        this(threading.mo34954b("dialog-guard"));
        Intrinsics3.m34267g(threading, "threading");
    }
}
