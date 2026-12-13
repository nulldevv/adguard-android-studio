package p131N0;

import p191T0.StateInfo;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p407m3.Bus;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: N0.b, reason: use source file name */
/* JADX INFO: compiled from: ActiveProtectionStateImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nR(\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"LN0/b;", "LN0/a;", "Lm3/e;", "bus", "<init>", "(Lm3/e;)V", "LT0/i;", "stateInfo", "Le7/E;", "b", "(LT0/i;)V", "", "<set-?>", "a", "Ljava/lang/Boolean;", "isEnabled", "()Ljava/lang/Boolean;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ActiveProtectionStateImpl implements ActiveProtectionState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public volatile Boolean isEnabled;

    /* JADX INFO: renamed from: N0.b$a */
    /* JADX INFO: compiled from: ActiveProtectionStateImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
        public a(Object obj) {
            super(1, obj, ActiveProtectionStateImpl.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m8268b(StateInfo p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ActiveProtectionStateImpl) this.receiver).m8267b(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
            m8268b(stateInfo);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: N0.b$b */
    /* JADX INFO: compiled from: ActiveProtectionStateImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f7121a;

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
            f7121a = iArr;
        }
    }

    public ActiveProtectionStateImpl(Bus bus) {
        Intrinsics3.m34267g(bus, "bus");
        bus.mo35002b(Reflection.m34216b(StateInfo.class), false, true, true, new a(this));
    }

    /* JADX INFO: renamed from: b */
    public final void m8267b(StateInfo stateInfo) {
        Boolean bool;
        int i10 = b.f7121a[stateInfo.getState().ordinal()];
        if (i10 == 1 || i10 == 2) {
            bool = Boolean.FALSE;
        } else {
            if (i10 != 3 && i10 != 4 && i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            bool = Boolean.TRUE;
        }
        this.isEnabled = bool;
    }

    @Override // p131N0.ActiveProtectionState
    /* JADX INFO: renamed from: isEnabled, reason: from getter */
    public Boolean getIsEnabled() {
        return this.isEnabled;
    }
}
