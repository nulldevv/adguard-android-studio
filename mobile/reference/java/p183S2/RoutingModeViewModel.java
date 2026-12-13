package p183S2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.storage.RoutingMode;
import java.util.Iterator;
import java.util.List;
import p026C5.OptionalHolder;
import p086I5.RootState;
import p086I5.Scp343;
import p241Y0.ProtectionSettingsManager;
import p323e7.Unit;
import p334f7.Collections4;
import p343g5.RealTimeLiveData;
import p385k3.AndroidVersion;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p552z7.PrimitiveRanges3;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: S2.h, reason: use source file name */
/* JADX INFO: compiled from: RoutingModeViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \t2\u00020\u0001:\u0003\u0016\u001b\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00132\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R#\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00188\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#¨\u0006%"}, m34209d2 = {"LS2/h;", "Landroidx/lifecycle/ViewModel;", "LY0/c;", "protectionSettingsManager", "Lm3/N;", "threading", "<init>", "(LY0/c;Lm3/N;)V", "Le7/E;", "e", "()V", "Lcom/adguard/android/storage/RoutingMode;", "routingMode", "g", "(Lcom/adguard/android/storage/RoutingMode;)V", "", "port", "f", "(I)V", "", "c", "(Ljava/lang/Integer;)Z", "a", "LY0/c;", "Lg5/l;", "LC5/b;", "LS2/h$b;", "b", "Lg5/l;", DateTokenConverter.CONVERTER_KEY, "()Lg5/l;", "liveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RoutingModeViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ProtectionSettingsManager protectionSettingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> liveData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: S2.h$b, reason: from toString */
    /* JADX INFO: compiled from: RoutingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0018\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010\b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010!\u001a\u0004\b\u001b\u0010\u0011\"\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001c\u001a\u0004\b\u0015\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b$\u0010\u001e¨\u0006%"}, m34209d2 = {"LS2/h$b;", "", "", "LS2/h$c;", "modes", "", "portEntityEnabled", "", "manualProxyPortValue", "androidPieAndLower", "isRooted", "<init>", "(Ljava/util/List;ZIZZ)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "setModes", "(Ljava/util/List;)V", "b", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "setPortEntityEnabled", "(Z)V", "I", "setManualProxyPortValue", "(I)V", "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public List<ModeToShow> modes;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public boolean portEntityEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public int manualProxyPortValue;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final boolean androidPieAndLower;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean isRooted;

        public Configuration(List<ModeToShow> modes, boolean z9, int i10, boolean z10, boolean z11) {
            Intrinsics3.m34267g(modes, "modes");
            this.modes = modes;
            this.portEntityEnabled = z9;
            this.manualProxyPortValue = i10;
            this.androidPieAndLower = z10;
            this.isRooted = z11;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getAndroidPieAndLower() {
            return this.androidPieAndLower;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getManualProxyPortValue() {
            return this.manualProxyPortValue;
        }

        /* JADX INFO: renamed from: c */
        public final List<ModeToShow> m10684c() {
            return this.modes;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getPortEntityEnabled() {
            return this.portEntityEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final boolean getIsRooted() {
            return this.isRooted;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.modes, configuration.modes) && this.portEntityEnabled == configuration.portEntityEnabled && this.manualProxyPortValue == configuration.manualProxyPortValue && this.androidPieAndLower == configuration.androidPieAndLower && this.isRooted == configuration.isRooted;
        }

        public int hashCode() {
            return (((((((this.modes.hashCode() * 31) + Boolean.hashCode(this.portEntityEnabled)) * 31) + Integer.hashCode(this.manualProxyPortValue)) * 31) + Boolean.hashCode(this.androidPieAndLower)) * 31) + Boolean.hashCode(this.isRooted);
        }

        public String toString() {
            return "Configuration(modes=" + this.modes + ", portEntityEnabled=" + this.portEntityEnabled + ", manualProxyPortValue=" + this.manualProxyPortValue + ", androidPieAndLower=" + this.androidPieAndLower + ", isRooted=" + this.isRooted + ")";
        }
    }

    /* JADX INFO: renamed from: S2.h$c, reason: from toString */
    /* JADX INFO: compiled from: RoutingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0012\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"LS2/h$c;", "", "Lcom/adguard/android/storage/RoutingMode;", "mode", "", "selected", "enabled", "<init>", "(Lcom/adguard/android/storage/RoutingMode;ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/adguard/android/storage/RoutingMode;", "b", "()Lcom/adguard/android/storage/RoutingMode;", "Z", "c", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ModeToShow {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final RoutingMode mode;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean selected;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean enabled;

        public ModeToShow(RoutingMode mode, boolean z9, boolean z10) {
            Intrinsics3.m34267g(mode, "mode");
            this.mode = mode;
            this.selected = z9;
            this.enabled = z10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final RoutingMode getMode() {
            return this.mode;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getSelected() {
            return this.selected;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ModeToShow)) {
                return false;
            }
            ModeToShow modeToShow = (ModeToShow) other;
            return this.mode == modeToShow.mode && this.selected == modeToShow.selected && this.enabled == modeToShow.enabled;
        }

        public int hashCode() {
            return (((this.mode.hashCode() * 31) + Boolean.hashCode(this.selected)) * 31) + Boolean.hashCode(this.enabled);
        }

        public String toString() {
            return "ModeToShow(mode=" + this.mode + ", selected=" + this.selected + ", enabled=" + this.enabled + ")";
        }
    }

    /* JADX INFO: renamed from: S2.h$d */
    /* JADX INFO: compiled from: RoutingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object next;
            boolean zM33747d = AndroidVersion.f36465a.m33747d();
            boolean z9 = true;
            boolean z10 = !Intrinsics3.m34262b(Scp343.f5406a.m6357f(), RootState.a.f5401a);
            RoutingMode routingModeMo13726w3 = RoutingModeViewModel.this.protectionSettingsManager.mo13726w3();
            RoutingMode routingMode = RoutingMode.LocalVpn;
            ModeToShow modeToShow = new ModeToShow(routingMode, routingMode == routingModeMo13726w3, true);
            RoutingMode routingMode2 = RoutingMode.AutoProxy;
            ModeToShow modeToShow2 = new ModeToShow(routingMode2, routingMode2 == routingModeMo13726w3, z10);
            RoutingMode routingMode3 = RoutingMode.ManualProxy;
            boolean z11 = routingMode3 == routingModeMo13726w3;
            if (!zM33747d && !z10) {
                z9 = false;
            }
            List listM28627p = Collections4.m28627p(modeToShow, modeToShow2, new ModeToShow(routingMode3, z11, z9));
            Iterator it = listM28627p.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (((ModeToShow) next).getMode() != RoutingMode.ManualProxy);
            ModeToShow modeToShow3 = (ModeToShow) next;
            RoutingModeViewModel.this.configurationHolder.m1367e(new Configuration(listM28627p, modeToShow3 != null ? modeToShow3.getEnabled() : false, RoutingModeViewModel.this.protectionSettingsManager.mo13730y0(), zM33747d, z10));
            RoutingModeViewModel.this.m10678d().postValue(RoutingModeViewModel.this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: S2.h$e */
    /* JADX INFO: compiled from: RoutingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f9144i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(int i10) {
            super(0);
            this.f9144i = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RoutingModeViewModel.this.protectionSettingsManager.mo13724v4(this.f9144i);
            RoutingModeViewModel.this.m10679e();
        }
    }

    /* JADX INFO: renamed from: S2.h$f */
    /* JADX INFO: compiled from: RoutingModeViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RoutingMode f9146i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(RoutingMode routingMode) {
            super(0);
            this.f9146i = routingMode;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            RoutingModeViewModel.this.protectionSettingsManager.mo13704b3(this.f9146i);
            RoutingModeViewModel.this.m10679e();
        }
    }

    public RoutingModeViewModel(ProtectionSettingsManager protectionSettingsManager, Threading threading) {
        Intrinsics3.m34267g(protectionSettingsManager, "protectionSettingsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.protectionSettingsManager = protectionSettingsManager;
        this.liveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("routing-mode-view-model");
    }

    /* JADX INFO: renamed from: c */
    public final boolean m10677c(Integer port) {
        if (port == null) {
            return false;
        }
        return _Ranges.m40831o(new PrimitiveRanges3(81L, 65535L), port.intValue());
    }

    /* JADX INFO: renamed from: d */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m10678d() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: e */
    public final void m10679e() {
        this.singleThread.mo34931d(new d());
    }

    /* JADX INFO: renamed from: f */
    public final void m10680f(int port) {
        this.singleThread.mo34931d(new e(port));
    }

    /* JADX INFO: renamed from: g */
    public final void m10681g(RoutingMode routingMode) {
        Intrinsics3.m34267g(routingMode, "routingMode");
        this.singleThread.mo34931d(new f(routingMode));
    }
}
