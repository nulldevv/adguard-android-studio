package p415n0;

import android.content.Context;
import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import com.adguard.kit.integration.Megazord;
import com.adguard.kit.integration.WorkState;
import p026C5.OptionalHolder;
import p042E1.IntegrationSettingsStorage;
import p139N8.StringsJVM;
import p191T0.ProtectionManager;
import p250Z.IntegrationSettingsImpExData;
import p319e3.BundleKey;
import p319e3.Events;
import p319e3.Events2;
import p319e3.IntegrationEmbryo;
import p319e3.IntegrationExistence;
import p319e3.IntegrationInfo;
import p319e3.MegazordWrapper;
import p319e3.Utils3;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p493u1.PackageReceiver;
import p528x3.BundleExtensions;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: n0.c, reason: use source file name */
/* JADX INFO: compiled from: IntegrationManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0005\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\u0018\u0000 S2\u00020\u00012\u00020\u0002:\u0002TUB=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001f\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&J\u0013\u0010'\u001a\u00020\u001d*\u00020\u001dH\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010)\u001a\u00020\u001d*\u00020\u001dH\u0002¢\u0006\u0004\b)\u0010(J\u0015\u0010*\u001a\u0004\u0018\u00010$*\u00020\u001dH\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010.\u001a\u00020\u00142\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u0011\u00100\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b0\u0010&J\u000f\u00101\u001a\u00020,H\u0016¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0014H\u0014¢\u0006\u0004\b3\u0010#J\u0019\u00106\u001a\u00020\u001d2\b\b\u0001\u00105\u001a\u000204H\u0014¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u00020\u00142\b\b\u0001\u00105\u001a\u000204H\u0014¢\u0006\u0004\b8\u00109J\u001f\u0010:\u001a\u00020\u00142\u0006\u00105\u001a\u0002042\u0006\u0010\u001e\u001a\u00020\u001dH\u0014¢\u0006\u0004\b:\u0010;J\u000f\u0010=\u001a\u00020<H\u0016¢\u0006\u0004\b=\u0010>J\u0017\u0010@\u001a\u00020\u00142\u0006\u0010?\u001a\u00020<H\u0016¢\u0006\u0004\b@\u0010AR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010K\u001a\u00020H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR$\u0010R\u001a\u00020L2\u0006\u0010M\u001a\u00020L8B@BX\u0082\u000e¢\u0006\f\u001a\u0004\bN\u0010O\"\u0004\bP\u0010Q¨\u0006V"}, m34209d2 = {"Ln0/c;", "Le3/b;", "Ln0/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/e;", "bus", "LE1/D;", "storage", "Lkotlin/Function0;", "LT0/g;", "getProtectionManager", "Ln0/e;", "restartDecision", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;Lm3/e;LE1/D;Lt7/a;Ln0/e;Lm3/N;)V", "Lu1/d$b;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "Ob", "(Lu1/d$b;)V", "Le3/f;", "Nb", "(Le3/f;)V", "Le3/h;", "Pb", "(Le3/h;)V", "Landroid/os/Bundle;", "bundle", "Ib", "(Landroid/os/Bundle;)V", "Qb", "Rb", "()V", "Ln0/d;", "Sb", "()Ln0/d;", "Lb", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "Mb", "Tb", "(Landroid/os/Bundle;)Ln0/d;", "", "state", "p4", "(Z)V", "u8", "A8", "()Z", "o7", "", "query", "wb", "(B)Landroid/os/Bundle;", "fa", "(B)V", "C7", "(BLandroid/os/Bundle;)V", "LZ/a;", "Jb", "()LZ/a;", "params", "Hb", "(LZ/a;)V", "n", "LE1/D;", "o", "Lt7/a;", "p", "Ln0/e;", "Ln0/c$b;", "q", "Ln0/c$b;", "assistant", "", "value", "Kb", "()J", "setSynchronizationLastTime", "(J)V", "synchronizationLastTime", "r", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class IntegrationManagerImpl extends IntegrationEmbryo implements IntegrationManager {

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final IntegrationSettingsStorage storage;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final InterfaceC10177a<ProtectionManager> getProtectionManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final ProtectionRestartDecision restartDecision;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final b assistant;

    /* JADX INFO: renamed from: n0.c$a */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ IntegrationSettingsStorage f37519e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(IntegrationSettingsStorage integrationSettingsStorage) {
            super(0);
            this.f37519e = integrationSettingsStorage;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return this.f37519e.mo2280b();
        }
    }

    /* JADX INFO: renamed from: n0.c$b */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m34209d2 = {"Ln0/c$b;", "", "<init>", "()V", "", "a", "()J", "defaultSynchronizationLastTime", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {
        /* JADX INFO: renamed from: a */
        public final long m35348a() {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: n0.c$d */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class d extends FunctionReferenceImpl implements Function1<Events2, Unit> {
        public d(Object obj) {
            super(1, obj, IntegrationManagerImpl.class, "onSynchronizationIsNeeded", "onSynchronizationIsNeeded(Lcom/adguard/kit/integration/SynchronizationIsNeeded;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m35349b(Events2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((IntegrationManagerImpl) this.receiver).m35343Pb(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Events2 events2) {
            m35349b(events2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n0.c$e */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class e extends FunctionReferenceImpl implements Function1<PackageReceiver.b, Unit> {
        public e(Object obj) {
            super(1, obj, IntegrationManagerImpl.class, "onPackageEventReceived", "onPackageEventReceived(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m35350b(PackageReceiver.b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((IntegrationManagerImpl) this.receiver).m35342Ob(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PackageReceiver.b bVar) {
            m35350b(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n0.c$f */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function1<Events, Unit> {
        public f(Object obj) {
            super(1, obj, IntegrationManagerImpl.class, "onMegazordDisconnected", "onMegazordDisconnected(Lcom/adguard/kit/integration/MegazordDisconnected;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m35351b(Events p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((IntegrationManagerImpl) this.receiver).m35341Nb(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Events events) {
            m35351b(events);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n0.c$g */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {
        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionFunctionalityState protectionFunctionalityStateM11329r0;
            WorkState workState;
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m27579s6().info("Request 'react to Megazord disconnected' is starting to process...");
            if (IntegrationManagerImpl.this.m35346Sb() != null || (protectionFunctionalityStateM11329r0 = ((ProtectionManager) IntegrationManagerImpl.this.getProtectionManager.invoke()).m11329r0()) == null || (workState = protectionFunctionalityStateM11329r0.getWorkState()) == null) {
                return;
            }
            if (workState != WorkState.CollectiveWork) {
                workState = null;
            }
            if (workState != null) {
                IntegrationManagerImpl integrationManagerImpl = IntegrationManagerImpl.this;
                IntegrationEmbryo.m27579s6().info("Failed to synchronize functionality state, restarting the protection");
                ProtectionManager.m11242T0((ProtectionManager) integrationManagerImpl.getProtectionManager.invoke(), false, 1, null);
            }
        }
    }

    /* JADX INFO: renamed from: n0.c$h */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Unit> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m27579s6().info("Request 'react to synchronization is needed event' is starting to process...");
            Bus bus = IntegrationManagerImpl.this.getBus();
            boolean zM34262b = Intrinsics3.m34262b(IntegrationManagerImpl.this.m27595xb(), IntegrationInfo.d.f31186b);
            ProtectionFunctionalityState protectionFunctionalityStateM35346Sb = IntegrationManagerImpl.this.m35346Sb();
            bus.mo35001a(Reflection.m34216b(IntegrationManager.IntegrationWorkStateSynchronizedEvent.class), new IntegrationManager.IntegrationWorkStateSynchronizedEvent(zM34262b, (protectionFunctionalityStateM35346Sb != null ? protectionFunctionalityStateM35346Sb.getWorkState() : null) == WorkState.CollectiveWork));
        }
    }

    /* JADX INFO: renamed from: n0.c$i */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements InterfaceC10177a<Unit> {
        public i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m27579s6().info("Request 'resynchronize protection functionality state' is starting to process...");
            ProtectionFunctionalityState protectionFunctionalityStateM35346Sb = IntegrationManagerImpl.this.m35346Sb();
            if (protectionFunctionalityStateM35346Sb == null) {
                IntegrationEmbryo.m27579s6().warn("Protection functionality state is unavailable, won't react");
                return;
            }
            IntegrationEmbryo.m27579s6().info("Request 'resynchronize protection functionality state' is finished, state: " + protectionFunctionalityStateM35346Sb);
        }
    }

    /* JADX INFO: renamed from: n0.c$j */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f37524i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(boolean z9) {
            super(0);
            this.f37524i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m27579s6().info("Request 'set integration state' is starting to process...");
            IntegrationManagerImpl.this.storage.mo2279a(Boolean.valueOf(this.f37524i));
            IntegrationManagerImpl.this.storage.mo2282d(Long.valueOf(System.currentTimeMillis()));
            Bus bus = IntegrationManagerImpl.this.getBus();
            boolean zM34262b = Intrinsics3.m34262b(IntegrationManagerImpl.this.m27595xb(), IntegrationInfo.d.f31186b);
            ProtectionFunctionalityState protectionFunctionalityStateM35346Sb = IntegrationManagerImpl.this.m35346Sb();
            bus.mo35001a(Reflection.m34216b(IntegrationManager.IntegrationWorkStateSynchronizedEvent.class), new IntegrationManager.IntegrationWorkStateSynchronizedEvent(zM34262b, (protectionFunctionalityStateM35346Sb != null ? protectionFunctionalityStateM35346Sb.getWorkState() : null) == WorkState.CollectiveWork));
        }
    }

    /* JADX INFO: renamed from: n0.c$k */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC5/b;", "Ln0/d;", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<OptionalHolder<ProtectionFunctionalityState>> {
        public k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<ProtectionFunctionalityState> invoke() {
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m27579s6().info("Request 'synchronize protection functionality state' is starting to process...");
            return new OptionalHolder<>(IntegrationManagerImpl.this.m35346Sb());
        }
    }

    /* JADX INFO: renamed from: n0.c$l */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", Action.KEY_ATTRIBUTE, "typeName", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "error", "Le7/E;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/RuntimeException;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class l extends Lambda implements InterfaceC10191o<String, String, RuntimeException, Unit> {

        /* JADX INFO: renamed from: e */
        public static final l f37526e = new l();

        public l() {
            super(3);
        }

        /* JADX INFO: renamed from: a */
        public final void m35353a(String key, String typeName, RuntimeException error) {
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(typeName, "typeName");
            Intrinsics3.m34267g(error, "error");
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m27579s6().warn("Failed to read '" + key + "' as " + typeName + " from bundle", error);
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, RuntimeException runtimeException) {
            m35353a(str, str2, runtimeException);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: n0.c$m */
    /* JADX INFO: compiled from: IntegrationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\n\u0010\u0005\u001a\u00060\u0003j\u0002`\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", Action.KEY_ATTRIBUTE, "typeName", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "error", "Le7/E;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/RuntimeException;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class m extends Lambda implements InterfaceC10191o<String, String, RuntimeException, Unit> {

        /* JADX INFO: renamed from: e */
        public static final m f37527e = new m();

        public m() {
            super(3);
        }

        /* JADX INFO: renamed from: a */
        public final void m35354a(String key, String typeName, RuntimeException error) {
            Intrinsics3.m34267g(key, "key");
            Intrinsics3.m34267g(typeName, "typeName");
            Intrinsics3.m34267g(error, "error");
            IntegrationEmbryo.Companion companion = IntegrationEmbryo.INSTANCE;
            IntegrationEmbryo.m27579s6().warn("Failed to read '" + key + "' as " + typeName + " from bundle", error);
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, RuntimeException runtimeException) {
            m35354a(str, str2, runtimeException);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IntegrationManagerImpl(Context context, Bus bus, IntegrationSettingsStorage storage, InterfaceC10177a<ProtectionManager> getProtectionManager, ProtectionRestartDecision restartDecision, Threading threading) {
        super(context, bus, "com.adguard.vpn", "integration-manager", "Integration manager", new a(storage), threading);
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(getProtectionManager, "getProtectionManager");
        Intrinsics3.m34267g(restartDecision, "restartDecision");
        Intrinsics3.m34267g(threading, "threading");
        this.storage = storage;
        this.getProtectionManager = getProtectionManager;
        this.restartDecision = restartDecision;
        this.assistant = new b();
    }

    @Override // p415n0.IntegrationManager
    /* JADX INFO: renamed from: A8 */
    public boolean mo35322A8() {
        boolean z9 = m27586S2() instanceof IntegrationExistence.d;
        ProtectionFunctionalityState protectionFunctionalityStateM11329r0 = this.getProtectionManager.invoke().m11329r0();
        Boolean boolValueOf = protectionFunctionalityStateM11329r0 != null ? Boolean.valueOf(protectionFunctionalityStateM11329r0.getIntegrationEnabled()) : null;
        boolean zM34262b = Intrinsics3.m34262b(this.storage.mo2280b(), Boolean.TRUE);
        if (boolValueOf != null) {
            zM34262b = boolValueOf.booleanValue();
        }
        return zM34262b && z9;
    }

    @Override // p319e3.IntegrationEmbryo
    /* JADX INFO: renamed from: C7 */
    public void mo27582C7(byte query, Bundle bundle) {
        Intrinsics3.m34267g(bundle, "bundle");
        IntegrationEmbryo.m27579s6().info("Data by query " + ((int) query) + " (" + Utils3.m27607a(Byte.valueOf(query)) + ") received, let's handle on it");
        if (query == 1) {
            m35344Qb(bundle);
        } else if (query == 0) {
            m35336Ib(bundle);
        } else {
            IntegrationEmbryo.m27579s6().warn("The query is unknown, do nothing");
        }
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: Hb, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(IntegrationSettingsImpExData params) {
        Intrinsics3.m34267g(params, "params");
        Boolean integrationEnabled = params.getIntegrationEnabled();
        if (integrationEnabled != null) {
            boolean zBooleanValue = integrationEnabled.booleanValue();
            if (Intrinsics3.m34262b(this.storage.mo2280b(), integrationEnabled)) {
                return;
            }
            mo35324p4(zBooleanValue);
        }
    }

    /* JADX INFO: renamed from: Ib */
    public final void m35336Ib(Bundle bundle) {
        Boolean boolM39796b = BundleExtensions.m39796b(bundle, BundleKey.IntegrationEnabled.getKey());
        if (boolM39796b == null) {
            IntegrationEmbryo.m27579s6().warn("There is no integration state inside the bundle, do not apply integration info");
            return;
        }
        boolean zBooleanValue = boolM39796b.booleanValue();
        Long lM39799e = BundleExtensions.m39799e(bundle, BundleKey.IntegrationSyncLastTime.getKey());
        if (lM39799e == null) {
            IntegrationEmbryo.m27579s6().warn("There is no synchronization last time inside the bundle, do not apply integration info");
            return;
        }
        this.storage.mo2279a(boolM39796b);
        this.storage.mo2282d(lM39799e);
        getBus().mo35001a(Reflection.m34216b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent.class), new IntegrationManager.IntegrationEnabledStateSynchronizedEvent(zBooleanValue));
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: Jb, reason: merged with bridge method [inline-methods] */
    public IntegrationSettingsImpExData mo1066sb() {
        return new IntegrationSettingsImpExData(this.storage.mo2280b());
    }

    /* JADX INFO: renamed from: Kb */
    public final long m35338Kb() {
        Long lMo2281c = this.storage.mo2281c();
        return lMo2281c != null ? lMo2281c.longValue() : this.assistant.m35348a();
    }

    /* JADX INFO: renamed from: Lb */
    public final Bundle m35339Lb(Bundle bundle) {
        Boolean boolMo2280b = this.storage.mo2280b();
        if (boolMo2280b != null) {
            bundle.putBoolean(BundleKey.IntegrationEnabled.getKey(), boolMo2280b.booleanValue());
        }
        bundle.putLong(BundleKey.IntegrationSyncLastTime.getKey(), m35338Kb());
        return bundle;
    }

    /* JADX INFO: renamed from: Mb */
    public final Bundle m35340Mb(Bundle bundle) {
        m35339Lb(bundle);
        bundle.putBoolean(BundleKey.IsCoreFunctionalityWorking.getKey(), !this.getProtectionManager.invoke().m11337z0());
        return bundle;
    }

    /* JADX INFO: renamed from: Nb */
    public final void m35341Nb(Events event) {
        IntegrationEmbryo.m27579s6().info("Request 'react to Megazord disconnected' received");
        getSingleThread().mo34931d(new g());
    }

    /* JADX INFO: renamed from: Ob */
    public final void m35342Ob(PackageReceiver.b event) {
        if (Intrinsics3.m34262b(event.getPackageName(), "com.adguard.vpn")) {
            getBus().mo35001a(Reflection.m34216b(IntegrationManager.IntegrationEnabledStateSynchronizedEvent.class), new IntegrationManager.IntegrationEnabledStateSynchronizedEvent(mo35322A8()));
        }
        m27587T9(event.getPackageName(), event.getAppReplaced(), event.getAction());
    }

    /* JADX INFO: renamed from: Pb */
    public final void m35343Pb(Events2 event) {
        IntegrationEmbryo.m27579s6().info("Request 'react to synchronization is needed event' received");
        getSingleThread().mo34931d(new h());
    }

    /* JADX INFO: renamed from: Qb */
    public final void m35344Qb(Bundle bundle) {
        ProtectionFunctionalityState protectionFunctionalityStateM35347Tb = m35347Tb(bundle);
        if (protectionFunctionalityStateM35347Tb == null) {
            IntegrationEmbryo.m27579s6().warn("Protection functionality state won't be created from bundle, won't react");
            return;
        }
        ProtectionFunctionalityState protectionFunctionalityStateM11329r0 = this.getProtectionManager.invoke().m11329r0();
        boolean zM11335x0 = this.getProtectionManager.invoke().m11335x0();
        if (protectionFunctionalityStateM11329r0 == null && !zM11335x0) {
            IntegrationEmbryo.m27579s6().info("Protection manager doesn't contain functionality state (will be set a bit later), won't react");
            return;
        }
        if (protectionFunctionalityStateM11329r0 == null && zM11335x0) {
            IntegrationEmbryo.m27579s6().info("Protection manager doesn't contain functionality state but has been started");
        }
        if (!this.restartDecision.mo35321a(protectionFunctionalityStateM11329r0, protectionFunctionalityStateM35347Tb)) {
            IntegrationEmbryo.m27579s6().info("The new protection functionality state does not require a restart, won't react");
            return;
        }
        getBus().mo35001a(Reflection.m34216b(IntegrationManager.c.class), IntegrationManager.c.f37513a);
        IntegrationEmbryo.m27579s6().info("New protection functionality state is different, let's restart the Protection manager");
        ProtectionManager.m11242T0(this.getProtectionManager.invoke(), false, 1, null);
    }

    /* JADX INFO: renamed from: Rb */
    public final void m35345Rb() {
        IntegrationEmbryo.m27579s6().info("Request 'resynchronize protection functionality state' received");
        getSingleThread().mo34931d(new i());
    }

    /* JADX INFO: renamed from: Sb */
    public final ProtectionFunctionalityState m35346Sb() {
        MegazordWrapper megazordWrapperM27588U0;
        IntegrationExistence integrationExistenceM27586S2 = m27586S2();
        if (integrationExistenceM27586S2 instanceof IntegrationExistence.d) {
            Megazord megazordM23716m = getConnection().m23716m();
            if (megazordM23716m != null && (megazordWrapperM27588U0 = m27588U0(megazordM23716m)) != null) {
                return m35347Tb(megazordWrapperM27588U0.m27606a((byte) 1));
            }
            IntegrationEmbryo.m27579s6().warn("Megazord not found, returning nothing");
            return null;
        }
        IntegrationEmbryo.m27579s6().warn("'" + integrationExistenceM27586S2.getExplanation() + "', returning nothing");
        return null;
    }

    /* JADX INFO: renamed from: Tb */
    public final ProtectionFunctionalityState m35347Tb(Bundle bundle) {
        Boolean boolM39796b = BundleExtensions.m39796b(bundle, BundleKey.IntegrationEnabled.getKey());
        if (boolM39796b == null) {
            IntegrationEmbryo.m27579s6().warn("There is no integration state inside the bundle, won't create the protection functionality state");
            return null;
        }
        boolean zBooleanValue = boolM39796b.booleanValue();
        Integer numM39797c = BundleExtensions.m39797c(bundle, BundleKey.WorkState.getKey());
        if (numM39797c != null) {
            WorkState workState = (WorkState) Countable.a.ofOrNull$default(WorkState.INSTANCE, numM39797c.intValue(), null, 2, null);
            if (workState != null) {
                Integer numM39797c2 = BundleExtensions.m39797c(bundle, BundleKey.ProxyPort.getKey());
                if (numM39797c2 == null) {
                    IntegrationEmbryo.m27579s6().warn("There is no proxy port inside the bundle, won't create the protection functionality state");
                    return null;
                }
                int iIntValue = numM39797c2.intValue();
                String strM39801g = BundleExtensions.m39801g(bundle, BundleKey.ProxyUsername.getKey(), m.f37527e);
                String str = strM39801g == null ? "" : strM39801g;
                String strM39801g2 = BundleExtensions.m39801g(bundle, BundleKey.ProxyPassword.getKey(), l.f37526e);
                String str2 = strM39801g2 == null ? "" : strM39801g2;
                if (workState != WorkState.CollectiveWork || (!StringsJVM.m8997y(str) && !StringsJVM.m8997y(str2))) {
                    return new ProtectionFunctionalityState(zBooleanValue, workState, iIntValue, str, str2);
                }
                IntegrationEmbryo.m27579s6().warn("Collective work requires proxy credentials inside the bundle, won't create the protection functionality state");
                return null;
            }
        }
        IntegrationEmbryo.m27579s6().warn("There is no work state inside the bundle, won't create the protection functionality state");
        return null;
    }

    @Override // p319e3.IntegrationEmbryo
    /* JADX INFO: renamed from: fa */
    public void mo27592fa(byte query) {
        IntegrationEmbryo.m27579s6().info("Data by query " + ((int) query) + " (" + Utils3.m27607a(Byte.valueOf(query)) + ") has been changed, let's react to it");
        if (query == 1) {
            m35345Rb();
        } else if (query == 0) {
            IntegrationEmbryo.m27579s6().warn("That a strange behavior. Usually, we receive integration info after entire synchronization, not unilaterally. Do nothing");
        } else {
            IntegrationEmbryo.m27579s6().warn("The query is unknown, do nothing");
        }
    }

    @Override // p319e3.IntegrationEmbryo
    /* JADX INFO: renamed from: o7 */
    public void mo27593o7() {
        getBus().mo35002b(Reflection.m34216b(Events2.class), false, false, true, new d(this));
        getBus().mo35002b(Reflection.m34216b(PackageReceiver.b.class), false, false, true, new e(this));
        getBus().mo35002b(Reflection.m34216b(Events.class), false, false, true, new f(this));
    }

    @Override // p415n0.IntegrationManager
    /* JADX INFO: renamed from: p4 */
    public void mo35324p4(boolean state) {
        IntegrationEmbryo.m27579s6().info("Request 'set integration state' received, state: " + state);
        getSingleThread().mo34931d(new j(state));
    }

    @Override // p415n0.IntegrationManager
    /* JADX INFO: renamed from: u8 */
    public ProtectionFunctionalityState mo35325u8() {
        IntegrationEmbryo.m27579s6().info("Request 'synchronize protection functionality state' received");
        return (ProtectionFunctionalityState) ((OptionalHolder) getSingleThread().mo34949b(new k())).m1363a();
    }

    @Override // p319e3.IntegrationEmbryo
    /* JADX INFO: renamed from: wb */
    public Bundle mo27594wb(byte query) {
        IntegrationEmbryo.m27579s6().info("The passed query is " + ((int) query) + " (" + Utils3.m27607a(Byte.valueOf(query)) + "). Let's provide bundle for it");
        Bundle bundle = new Bundle();
        if (query == 1) {
            m35340Mb(bundle);
        } else if (query == 0) {
            m35339Lb(bundle);
        } else {
            IntegrationEmbryo.m27579s6().warn("The passed query is unknown, keep empty bundle");
        }
        return bundle;
    }
}
