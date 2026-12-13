package p330i0;

import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.adguard.kit.integration.Megazord;
import com.adguard.kit.integration.WorkState;
import p003A2.BundleExtensions;
import p016B6.InterfaceC0107a;
import p016B6.InterfaceC0121o;
import p118N0.ProtectionManager;
import p189V.IntegrationSettingsImpExData;
import p197V7.StringsJVM;
import p342j2.BundleKey;
import p342j2.Events;
import p342j2.Events2;
import p342j2.IntegrationEmbryo;
import p342j2.IntegrationExistence;
import p342j2.IntegrationInfo;
import p342j2.MegazordWrapper;
import p342j2.Utils3;
import p361l1.PackageReceiver;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.Threading;
import p441t1.IntegrationSettingsStorage;
import p444t4.Countable;
import p494y4.OptionalHolder;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: i0.d, reason: use source file name */
/* JADX INFO: compiled from: IntegrationManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0002RSB=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u001d*\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\u001d*\u00020\u001dH\u0002¢\u0006\u0004\b)\u0010(J\u0015\u0010*\u001a\u0004\u0018\u00010$*\u00020\u001dH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b0\u0010&J\u000f\u00101\u001a\u00020,H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020,H\u0016¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u0014H\u0014¢\u0006\u0004\b4\u0010#J\u0019\u00107\u001a\u00020\u001d2\b\b\u0001\u00106\u001a\u000205H\u0014¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020\u00142\b\b\u0001\u00106\u001a\u000205H\u0014¢\u0006\u0004\b9\u0010:J\u001f\u0010;\u001a\u00020\u00142\u0006\u00106\u001a\u0002052\u0006\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b;\u0010<J\u000f\u0010>\u001a\u00020=H\u0016¢\u0006\u0004\b>\u0010?R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010I\u001a\u00020F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bG\u0010HR$\u0010P\u001a\u00020J2\u0006\u0010K\u001a\u00020J8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bL\u0010M\"\u0004\bN\u0010O¨\u0006T"}, m19802d2 = {"Li0/d;", "Lj2/b;", "Li0/c;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/e;", "bus", "Lt1/D;", "storage", "Lkotlin/Function0;", "LN0/g;", "getProtectionManager", "Li0/f;", "restartDecision", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;Lp2/e;Lt1/D;LB6/a;Li0/f;Lp2/M;)V", "Ll1/d$b;", NotificationCompat.CATEGORY_EVENT, "Lm6/E;", "w2", "(Ll1/d$b;)V", "Lj2/f;", "v2", "(Lj2/f;)V", "Lj2/h;", "x2", "(Lj2/h;)V", "Landroid/os/Bundle;", "bundle", "q2", "(Landroid/os/Bundle;)V", "y2", "z2", "()V", "Li0/e;", "A2", "()Li0/e;", "t2", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "u2", "B2", "(Landroid/os/Bundle;)Li0/e;", "", "state", "y0", "(Z)V", "t1", "x1", "()Z", "u1", "b2", "", "query", "f2", "(B)Landroid/os/Bundle;", "e2", "(B)V", "c2", "(BLandroid/os/Bundle;)V", "LV/a;", "r2", "()LV/a;", "n", "Lt1/D;", "o", "LB6/a;", "p", "Li0/f;", "Li0/d$b;", "q", "Li0/d$b;", "assistant", "", "value", "s2", "()J", "setSynchronizationLastTime", "(J)V", "synchronizationLastTime", "r", "b", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IntegrationManagerImpl extends IntegrationEmbryo implements IntegrationManager {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final IntegrationSettingsStorage storage;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final InterfaceC0107a<ProtectionManager> getProtectionManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final ProtectionRestartDecision restartDecision;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final b assistant;

    /* JADX INFO: renamed from: i0.d$a */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class a extends Lambda implements InterfaceC0107a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ IntegrationSettingsStorage f13891e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(IntegrationSettingsStorage integrationSettingsStorage) {
            super(0);
            this.f13891e = integrationSettingsStorage;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Boolean invoke() {
            return this.f13891e.mo24322b();
        }
    }

    /* JADX INFO: renamed from: i0.d$b */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m19802d2 = {"Li0/d$b;", "", "<init>", "()V", "", "a", "()J", "defaultSynchronizationLastTime", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {
        /* JADX INFO: renamed from: a */
        public final long m15604a() {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: i0.d$d */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Events2, Unit> {
        public d(Object obj) {
            super(1, obj, IntegrationManagerImpl.class, "onSynchronizationIsNeeded", "onSynchronizationIsNeeded(Lcom/adguard/kit/integration/SynchronizationIsNeeded;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Events2 events2) {
            m15605t(events2);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m15605t(Events2 p9) {
            Intrinsics.m19859f(p9, "p0");
            ((IntegrationManagerImpl) this.receiver).m15601x2(p9);
        }
    }

    /* JADX INFO: renamed from: i0.d$e */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<PackageReceiver.b, Unit> {
        public e(Object obj) {
            super(1, obj, IntegrationManagerImpl.class, "onPackageEventReceived", "onPackageEventReceived(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PackageReceiver.b bVar) {
            m15606t(bVar);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m15606t(PackageReceiver.b p9) {
            Intrinsics.m19859f(p9, "p0");
            ((IntegrationManagerImpl) this.receiver).m15600w2(p9);
        }
    }

    /* JADX INFO: renamed from: i0.d$f */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<Events, Unit> {
        public f(Object obj) {
            super(1, obj, IntegrationManagerImpl.class, "onMegazordDisconnected", "onMegazordDisconnected(Lcom/adguard/kit/integration/MegazordDisconnected;)V", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Events events) {
            m15607t(events);
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: t */
        public final void m15607t(Events p9) {
            Intrinsics.m19859f(p9, "p0");
            ((IntegrationManagerImpl) this.receiver).m15599v2(p9);
        }
    }

    /* JADX INFO: renamed from: i0.d$g */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<Unit> {
        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionFunctionalityState protectionFunctionalityStateM4425r0;
            WorkState workState;
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m18752Z1().info("Request 'react to Megazord disconnected' is starting to process...");
            if (IntegrationManagerImpl.this.m15588A2() != null || (protectionFunctionalityStateM4425r0 = ((ProtectionManager) IntegrationManagerImpl.this.getProtectionManager.invoke()).m4425r0()) == null || (workState = protectionFunctionalityStateM4425r0.getWorkState()) == null) {
                return;
            }
            if (workState != WorkState.CollectiveWork) {
                workState = null;
            }
            if (workState != null) {
                IntegrationManagerImpl integrationManagerImpl = IntegrationManagerImpl.this;
                IntegrationEmbryo.m18752Z1().info("Failed to synchronize functionality state, restarting the protection");
                ProtectionManager.m4338T0((ProtectionManager) integrationManagerImpl.getProtectionManager.invoke(), false, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: i0.d$h */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC0107a<Unit> {
        public h() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m18752Z1().info("Request 'react to synchronization is needed event' is starting to process...");
            Bus bus = IntegrationManagerImpl.this.getBus();
            boolean zM19854a = Intrinsics.m19854a(IntegrationManagerImpl.this.m18764g2(), IntegrationInfo.d.f16162b);
            ProtectionFunctionalityState protectionFunctionalityStateM15588A2 = IntegrationManagerImpl.this.m15588A2();
            bus.mo23020b(Reflection.m19809b(IntegrationManager.IntegrationWorkStateSynchronizedEvent.class), new IntegrationManager.IntegrationWorkStateSynchronizedEvent(zM19854a, (protectionFunctionalityStateM15588A2 != null ? protectionFunctionalityStateM15588A2.getWorkState() : null) == WorkState.CollectiveWork));
        }
    }

    /* JADX INFO: renamed from: i0.d$i */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC0107a<Unit> {
        public i() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m18752Z1().info("Request 'resynchronize protection functionality state' is starting to process...");
            ProtectionFunctionalityState protectionFunctionalityStateM15588A2 = IntegrationManagerImpl.this.m15588A2();
            if (protectionFunctionalityStateM15588A2 == null) {
                IntegrationEmbryo.m18752Z1().warn("Protection functionality state is unavailable, won't react");
                return;
            }
            IntegrationEmbryo.m18752Z1().info("Request 'resynchronize protection functionality state' is finished, state: " + protectionFunctionalityStateM15588A2);
        }
    }

    /* JADX INFO: renamed from: i0.d$j */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f13896i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z9) {
            super(0);
            this.f13896i = z9;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m18752Z1().info("Request 'set integration state' is starting to process...");
            IntegrationManagerImpl.this.storage.mo24321a(Boolean.valueOf(this.f13896i));
            IntegrationManagerImpl.this.storage.mo24324d(Long.valueOf(System.currentTimeMillis()));
            Bus bus = IntegrationManagerImpl.this.getBus();
            boolean zM19854a = Intrinsics.m19854a(IntegrationManagerImpl.this.m18764g2(), IntegrationInfo.d.f16162b);
            ProtectionFunctionalityState protectionFunctionalityStateM15588A2 = IntegrationManagerImpl.this.m15588A2();
            bus.mo23020b(Reflection.m19809b(IntegrationManager.IntegrationWorkStateSynchronizedEvent.class), new IntegrationManager.IntegrationWorkStateSynchronizedEvent(zM19854a, (protectionFunctionalityStateM15588A2 != null ? protectionFunctionalityStateM15588A2.getWorkState() : null) == WorkState.CollectiveWork));
        }
    }

    /* JADX INFO: renamed from: i0.d$k */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Ly4/b;", "Li0/e;", "a", "()Ly4/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC0107a<OptionalHolder<ProtectionFunctionalityState>> {
        public k() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<ProtectionFunctionalityState> invoke() {
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m18752Z1().info("Request 'synchronize protection functionality state' is starting to process...");
            return new OptionalHolder<>(IntegrationManagerImpl.this.m15588A2());
        }
    }

    /* JADX INFO: renamed from: i0.d$l */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", Action.KEY_ATTRIBUTE, "typeName", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "error", "Lm6/E;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/RuntimeException;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC0121o<String, String, RuntimeException, Unit> {

        /* JADX INFO: renamed from: e */
        public static final l f13898e = new l();

        public l() {
            super(3);
        }

        /* JADX INFO: renamed from: a */
        public final void m15609a(String key, String typeName, RuntimeException error) {
            Intrinsics.m19859f(key, "key");
            Intrinsics.m19859f(typeName, "typeName");
            Intrinsics.m19859f(error, "error");
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m18752Z1().warn("Failed to read '" + key + "' as " + typeName + " from bundle", error);
        }

        @Override // p016B6.InterfaceC0121o
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, RuntimeException runtimeException) {
            m15609a(str, str2, runtimeException);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: i0.d$m */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m19802d2 = {"", Action.KEY_ATTRIBUTE, "typeName", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "error", "Lm6/E;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/RuntimeException;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC0121o<String, String, RuntimeException, Unit> {

        /* JADX INFO: renamed from: e */
        public static final m f13899e = new m();

        public m() {
            super(3);
        }

        /* JADX INFO: renamed from: a */
        public final void m15610a(String key, String typeName, RuntimeException error) {
            Intrinsics.m19859f(key, "key");
            Intrinsics.m19859f(typeName, "typeName");
            Intrinsics.m19859f(error, "error");
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m18752Z1().warn("Failed to read '" + key + "' as " + typeName + " from bundle", error);
        }

        @Override // p016B6.InterfaceC0121o
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, RuntimeException runtimeException) {
            m15610a(str, str2, runtimeException);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegrationManagerImpl(Context context, Bus bus, IntegrationSettingsStorage storage, InterfaceC0107a<ProtectionManager> getProtectionManager, ProtectionRestartDecision restartDecision, Threading threading) {
        super(context, bus, "com.adguard.vpn", "integration-manager", "Integration manager", new a(storage), threading);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(getProtectionManager, "getProtectionManager");
        Intrinsics.m19859f(restartDecision, "restartDecision");
        Intrinsics.m19859f(threading, "threading");
        this.storage = storage;
        this.getProtectionManager = getProtectionManager;
        this.restartDecision = restartDecision;
        this.assistant = new b();
    }

    /* JADX INFO: renamed from: A2 */
    public final ProtectionFunctionalityState m15588A2() {
        MegazordWrapper megazordWrapperM18755S1;
        IntegrationExistence integrationExistenceM18760X1 = m18760X1();
        if (integrationExistenceM18760X1 instanceof IntegrationExistence.d) {
            Megazord megazordM11793m = getConnection().m11793m();
            if (megazordM11793m != null && (megazordWrapperM18755S1 = m18755S1(megazordM11793m)) != null) {
                return m15589B2(megazordWrapperM18755S1.m18775a((byte) 1));
            }
            IntegrationEmbryo.m18752Z1().warn("Megazord not found, returning nothing");
            return null;
        }
        IntegrationEmbryo.m18752Z1().warn("'" + integrationExistenceM18760X1.getExplanation() + "', returning nothing");
        return null;
    }

    /* JADX INFO: renamed from: B2 */
    public final ProtectionFunctionalityState m15589B2(Bundle bundle) {
        Boolean boolM70b = BundleExtensions.m70b(bundle, BundleKey.IntegrationEnabled.getKey());
        if (boolM70b == null) {
            IntegrationEmbryo.m18752Z1().warn("There is no integration state inside the bundle, won't create the protection functionality state");
            return null;
        }
        boolean zBooleanValue = boolM70b.booleanValue();
        Integer numM71c = BundleExtensions.m71c(bundle, BundleKey.WorkState.getKey());
        if (numM71c != null) {
            WorkState workState = (WorkState) Countable.a.ofOrNull$default(WorkState.INSTANCE, numM71c.intValue(), null, 2, null);
            if (workState != null) {
                Integer numM71c2 = BundleExtensions.m71c(bundle, BundleKey.ProxyPort.getKey());
                if (numM71c2 == null) {
                    IntegrationEmbryo.m18752Z1().warn("There is no proxy port inside the bundle, won't create the protection functionality state");
                    return null;
                }
                int iIntValue = numM71c2.intValue();
                String strM74f = BundleExtensions.m74f(bundle, BundleKey.ProxyUsername.getKey(), m.f13899e);
                String str = strM74f == null ? "" : strM74f;
                String strM74f2 = BundleExtensions.m74f(bundle, BundleKey.ProxyPassword.getKey(), l.f13898e);
                String str2 = strM74f2 == null ? "" : strM74f2;
                if (workState != WorkState.CollectiveWork || (!StringsJVM.m7143y(str) && !StringsJVM.m7143y(str2))) {
                    return new ProtectionFunctionalityState(zBooleanValue, workState, iIntValue, str, str2);
                }
                IntegrationEmbryo.m18752Z1().warn("Collective work requires proxy credentials inside the bundle, won't create the protection functionality state");
                return null;
            }
        }
        IntegrationEmbryo.m18752Z1().warn("There is no work state inside the bundle, won't create the protection functionality state");
        return null;
    }

    @Override // p342j2.IntegrationEmbryo
    /* JADX INFO: renamed from: b2 */
    public void mo15590b2() {
        getBus().mo23021c(Reflection.m19809b(Events2.class), false, false, true, new d(this));
        getBus().mo23021c(Reflection.m19809b(PackageReceiver.b.class), false, false, true, new e(this));
        getBus().mo23021c(Reflection.m19809b(Events.class), false, false, true, new f(this));
    }

    @Override // p342j2.IntegrationEmbryo
    /* JADX INFO: renamed from: c2 */
    public void mo15591c2(byte query, Bundle bundle) {
        Intrinsics.m19859f(bundle, "bundle");
        IntegrationEmbryo.m18752Z1().info("Data by query " + ((int) query) + " (" + Utils3.m18776a(Byte.valueOf(query)) + ") received, let's handle on it");
        if (query == 1) {
            m15602y2(bundle);
        } else if (query == 0) {
            m15594q2(bundle);
        } else {
            IntegrationEmbryo.m18752Z1().warn("The query is unknown, do nothing");
        }
    }

    @Override // p342j2.IntegrationEmbryo
    /* JADX INFO: renamed from: e2 */
    public void mo15592e2(byte query) {
        IntegrationEmbryo.m18752Z1().info("Data by query " + ((int) query) + " (" + Utils3.m18776a(Byte.valueOf(query)) + ") has been changed, let's react to it");
        if (query == 1) {
            m15603z2();
        } else if (query == 0) {
            IntegrationEmbryo.m18752Z1().warn("That a strange behavior. Usually, we receive integration info after entire synchronization, not unilaterally. Do nothing");
        } else {
            IntegrationEmbryo.m18752Z1().warn("The query is unknown, do nothing");
        }
    }

    @Override // p342j2.IntegrationEmbryo
    /* JADX INFO: renamed from: f2 */
    public Bundle mo15593f2(byte query) {
        IntegrationEmbryo.m18752Z1().info("The passed query is " + ((int) query) + " (" + Utils3.m18776a(Byte.valueOf(query)) + "). Let's provide bundle for it");
        Bundle bundle = new Bundle();
        if (query == 1) {
            m15598u2(bundle);
        } else if (query == 0) {
            m15597t2(bundle);
        } else {
            IntegrationEmbryo.m18752Z1().warn("The passed query is unknown, keep empty bundle");
        }
        return bundle;
    }

    /* JADX INFO: renamed from: q2 */
    public final void m15594q2(Bundle bundle) {
        Boolean boolM70b = BundleExtensions.m70b(bundle, BundleKey.IntegrationEnabled.getKey());
        if (boolM70b == null) {
            IntegrationEmbryo.m18752Z1().warn("There is no integration state inside the bundle, do not apply integration info");
            return;
        }
        boolean zBooleanValue = boolM70b.booleanValue();
        Long lM73e = BundleExtensions.m73e(bundle, BundleKey.IntegrationSyncLastTime.getKey());
        if (lM73e == null) {
            IntegrationEmbryo.m18752Z1().warn("There is no synchronization last time inside the bundle, do not apply integration info");
            return;
        }
        this.storage.mo24321a(boolM70b);
        this.storage.mo24324d(lM73e);
        getBus().mo23020b(Reflection.m19809b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent.class), new IntegrationManager.IntegrationEnabledStateSynchronizedEvent(zBooleanValue));
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: r2, reason: merged with bridge method [inline-methods] */
    public IntegrationSettingsImpExData mo44P1() {
        return new IntegrationSettingsImpExData(this.storage.mo24322b());
    }

    /* JADX INFO: renamed from: s2 */
    public final long m15596s2() {
        Long lMo24323c = this.storage.mo24323c();
        return lMo24323c != null ? lMo24323c.longValue() : this.assistant.m15604a();
    }

    @Override // p330i0.IntegrationManager
    /* JADX INFO: renamed from: t1 */
    public ProtectionFunctionalityState mo15575t1() {
        IntegrationEmbryo.m18752Z1().info("Request 'synchronize protection functionality state' received");
        return (ProtectionFunctionalityState) ((OptionalHolder) getSingleThread().mo22968b(new k())).m26196a();
    }

    /* JADX INFO: renamed from: t2 */
    public final Bundle m15597t2(Bundle bundle) {
        Boolean boolMo24322b = this.storage.mo24322b();
        if (boolMo24322b != null) {
            bundle.putBoolean(BundleKey.IntegrationEnabled.getKey(), boolMo24322b.booleanValue());
        }
        bundle.putLong(BundleKey.IntegrationSyncLastTime.getKey(), m15596s2());
        return bundle;
    }

    @Override // p330i0.IntegrationManager
    /* JADX INFO: renamed from: u1 */
    public boolean mo15576u1() {
        boolean z9 = m18760X1() instanceof IntegrationExistence.d;
        ProtectionFunctionalityState protectionFunctionalityStateM4425r0 = this.getProtectionManager.invoke().m4425r0();
        Boolean boolValueOf = protectionFunctionalityStateM4425r0 != null ? Boolean.valueOf(protectionFunctionalityStateM4425r0.getIntegrationEnabled()) : null;
        boolean zM19854a = Intrinsics.m19854a(this.storage.mo24322b(), Boolean.TRUE);
        if (boolValueOf != null) {
            zM19854a = boolValueOf.booleanValue();
        }
        return zM19854a && z9;
    }

    /* JADX INFO: renamed from: u2 */
    public final Bundle m15598u2(Bundle bundle) {
        m15597t2(bundle);
        bundle.putBoolean(BundleKey.IsCoreFunctionalityWorking.getKey(), !this.getProtectionManager.invoke().m4433z0());
        return bundle;
    }

    /* JADX INFO: renamed from: v2 */
    public final void m15599v2(Events event) {
        IntegrationEmbryo.m18752Z1().info("Request 'react to Megazord disconnected' received");
        getSingleThread().mo22949a(new g());
    }

    /* JADX INFO: renamed from: w2 */
    public final void m15600w2(PackageReceiver.b event) {
        if (Intrinsics.m19854a(event.getPackageName(), "com.adguard.vpn")) {
            getBus().mo23020b(Reflection.m19809b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent.class), new IntegrationManager.IntegrationEnabledStateSynchronizedEvent(mo15576u1()));
        }
        m18763d2(event.getPackageName(), event.getAppReplaced(), event.getAction());
    }

    @Override // p330i0.IntegrationManager
    /* JADX INFO: renamed from: x1 */
    public boolean mo15577x1() {
        return Intrinsics.m19854a(this.storage.mo24322b(), Boolean.FALSE);
    }

    /* JADX INFO: renamed from: x2 */
    public final void m15601x2(Events2 event) {
        IntegrationEmbryo.m18752Z1().info("Request 'react to synchronization is needed event' received");
        getSingleThread().mo22949a(new h());
    }

    @Override // p330i0.IntegrationManager
    /* JADX INFO: renamed from: y0 */
    public void mo15578y0(boolean state) {
        IntegrationEmbryo.m18752Z1().info("Request 'set integration state' received, state: " + state);
        getSingleThread().mo22949a(new j(state));
    }

    /* JADX INFO: renamed from: y2 */
    public final void m15602y2(Bundle bundle) {
        ProtectionFunctionalityState protectionFunctionalityStateM15589B2 = m15589B2(bundle);
        if (protectionFunctionalityStateM15589B2 == null) {
            IntegrationEmbryo.m18752Z1().warn("Protection functionality state won't be created from bundle, won't react");
            return;
        }
        ProtectionFunctionalityState protectionFunctionalityStateM4425r0 = this.getProtectionManager.invoke().m4425r0();
        boolean zM4431x0 = this.getProtectionManager.invoke().m4431x0();
        if (protectionFunctionalityStateM4425r0 == null && !zM4431x0) {
            IntegrationEmbryo.m18752Z1().info("Protection manager doesn't contain functionality state (will be set a bit later), won't react");
            return;
        }
        if (protectionFunctionalityStateM4425r0 == null && zM4431x0) {
            IntegrationEmbryo.m18752Z1().info("Protection manager doesn't contain functionality state but has been started");
        }
        if (!this.restartDecision.mo15571a(protectionFunctionalityStateM4425r0, protectionFunctionalityStateM15589B2)) {
            IntegrationEmbryo.m18752Z1().info("The new protection functionality state does not require a restart, won't react");
            return;
        }
        getBus().mo23020b(Reflection.m19809b(IntegrationManager.c.class), IntegrationManager.c.f13885a);
        IntegrationEmbryo.m18752Z1().info("New protection functionality state is different, let's restart the Protection manager");
        ProtectionManager.m4338T0(this.getProtectionManager.invoke(), false, 1, null);
    }

    /* JADX INFO: renamed from: z2 */
    public final void m15603z2() {
        IntegrationEmbryo.m18752Z1().info("Request 'resynchronize protection functionality state' received");
        getSingleThread().mo22949a(new i());
    }
}
