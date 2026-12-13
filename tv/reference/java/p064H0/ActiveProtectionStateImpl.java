package p064H0;

import p118N0.StateInfo;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.Bus;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: H0.b, reason: use source file name */
/* JADX INFO: compiled from: ActiveProtectionStateImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR(\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"LH0/b;", "LH0/a;", "Lp2/e;", "bus", "<init>", "(Lp2/e;)V", "LN0/i;", "stateInfo", "Lm6/E;", "b", "(LN0/i;)V", "", "<set-?>", "a", "Ljava/lang/Boolean;", "isEnabled", "()Ljava/lang/Boolean;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class ActiveProtectionStateImpl implements ActiveProtectionState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public volatile Boolean isEnabled;

    /* JADX INFO: renamed from: H0.b$a */
    /* JADX INFO: compiled from: ActiveProtectionStateImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public a(Object obj) {
            super(1, obj, ActiveProtectionStateImpl.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m2058t(stateInfo);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m2058t(StateInfo p9) {
            Intrinsics.m19859f(p9, "p0");
            ((ActiveProtectionStateImpl) this.receiver).m2057b(p9);
        }
    }

    /* JADX INFO: renamed from: H0.b$b */
    /* JADX INFO: compiled from: ActiveProtectionStateImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1705a;

        static {
            int[] iArr = new int[StateInfo.d.values().length];
            try {
                iArr[StateInfo.d.Stopped.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StateInfo.d.Paused.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StateInfo.d.Starting.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StateInfo.d.Started.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StateInfo.d.Restarting.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f1705a = iArr;
        }
    }

    public ActiveProtectionStateImpl(Bus bus) {
        Intrinsics.m19859f(bus, "bus");
        bus.mo23021c(Reflection.m19809b(StateInfo.class), false, true, true, new a(this));
    }

    /* JADX INFO: renamed from: b */
    public final void m2057b(StateInfo stateInfo) {
        Boolean bool;
        int i9 = b.f1705a[stateInfo.getState().ordinal()];
        if (i9 == 1 || i9 == 2) {
            bool = Boolean.FALSE;
        } else {
            if (i9 != 3 && i9 != 4 && i9 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            bool = Boolean.TRUE;
        }
        this.isEnabled = bool;
    }

    @Override // p064H0.ActiveProtectionState
    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public Boolean getIsEnabled() {
        return this.isEnabled;
    }
}
