package p554I2;

import androidx.p562lifecycle.ViewModel;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import p020C.Extension;
import p020C.ExtensionsManager;
import p026C5.OptionalHolder;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p323e7.Unit;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: I2.u, reason: use source file name */
/* JADX INFO: compiled from: ExtensionDetailsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0002\u001d\u001fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0010J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0016\u0010\u0010J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\u000e*\u00020\fH\u0002¢\u0006\u0004\b\u001c\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R#\u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020%0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010+R\u0014\u0010/\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010.¨\u00060"}, m34209d2 = {"LI2/u;", "Landroidx/lifecycle/ViewModel;", "LC/d;", "extensionsManager", "LK0/a;", "plusManager", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(LC/d;LK0/a;Lm3/e;Lm3/N;)V", "LC/a;", "extension", "Le7/E;", "l", "(LC/a;)V", "", "enabled", "k", "(LC/a;Z)V", IntegerTokenConverter.CONVERTER_KEY, "j", "", Action.NAME_ATTRIBUTE, "g", "(Ljava/lang/String;)V", "h", "f", "a", "LC/d;", "b", "LK0/a;", "c", "Lm3/e;", "Lg5/l;", "LC5/b;", "LI2/u$a;", DateTokenConverter.CONVERTER_KEY, "Lg5/l;", "e", "()Lg5/l;", "configurationLiveData", "LC5/b;", "configurationHolder", "Lm3/L;", "Lm3/L;", "singleThread", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionDetailsViewModel extends ViewModel {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: I2.u$a, reason: from toString */
    /* JADX INFO: compiled from: ExtensionDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0018\u001a\u0004\b\u001b\u0010\u001aR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u0014\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"LI2/u$a;", "", "LC/a;", "extension", "", "fullFunctionalityAvailable", "extensionsEnabled", "LX4/a;", "colorStrategy", "<init>", "(LC/a;ZZLX4/a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "LC/a;", "b", "()LC/a;", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "c", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Extension extension;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean extensionsEnabled;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final ColorStrategy colorStrategy;

        public Configuration(Extension extension, boolean z9, boolean z10, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(extension, "extension");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.extension = extension;
            this.fullFunctionalityAvailable = z9;
            this.extensionsEnabled = z10;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Extension getExtension() {
            return this.extension;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final boolean getExtensionsEnabled() {
            return this.extensionsEnabled;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getFullFunctionalityAvailable() {
            return this.fullFunctionalityAvailable;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Configuration)) {
                return false;
            }
            Configuration configuration = (Configuration) other;
            return Intrinsics3.m34262b(this.extension, configuration.extension) && this.fullFunctionalityAvailable == configuration.fullFunctionalityAvailable && this.extensionsEnabled == configuration.extensionsEnabled && this.colorStrategy == configuration.colorStrategy;
        }

        public int hashCode() {
            return (((((this.extension.hashCode() * 31) + Boolean.hashCode(this.fullFunctionalityAvailable)) * 31) + Boolean.hashCode(this.extensionsEnabled)) * 31) + this.colorStrategy.hashCode();
        }

        public String toString() {
            return "Configuration(extension=" + this.extension + ", fullFunctionalityAvailable=" + this.fullFunctionalityAvailable + ", extensionsEnabled=" + this.extensionsEnabled + ", colorStrategy=" + this.colorStrategy + ")";
        }
    }

    /* JADX INFO: renamed from: I2.u$b, reason: from toString */
    /* JADX INFO: compiled from: ExtensionDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\f¨\u0006\u0016"}, m34209d2 = {"LI2/u$b;", "", "LC/a;", "extension", "", "position", "<init>", "(LC/a;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LC/a;", "()LC/a;", "b", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class ExtensionRemovedEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final Extension extension;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final int position;

        public ExtensionRemovedEvent(Extension extension, int i10) {
            Intrinsics3.m34267g(extension, "extension");
            this.extension = extension;
            this.position = i10;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Extension getExtension() {
            return this.extension;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExtensionRemovedEvent)) {
                return false;
            }
            ExtensionRemovedEvent extensionRemovedEvent = (ExtensionRemovedEvent) other;
            return Intrinsics3.m34262b(this.extension, extensionRemovedEvent.extension) && this.position == extensionRemovedEvent.position;
        }

        public int hashCode() {
            return (this.extension.hashCode() * 31) + Integer.hashCode(this.position);
        }

        public String toString() {
            return "ExtensionRemovedEvent(extension=" + this.extension + ", position=" + this.position + ")";
        }
    }

    /* JADX INFO: renamed from: I2.u$c */
    /* JADX INFO: compiled from: ExtensionDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5129i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str) {
            super(0);
            this.f5129i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionDetailsViewModel.this.m6114h(this.f5129i);
        }
    }

    /* JADX INFO: renamed from: I2.u$d */
    /* JADX INFO: compiled from: ExtensionDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f5131i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Extension extension) {
            super(0);
            this.f5131i = extension;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionDetailsViewModel.this.extensionsManager.mo1042i4(this.f5131i);
        }
    }

    /* JADX INFO: renamed from: I2.u$e */
    /* JADX INFO: compiled from: ExtensionDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f5133i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(Extension extension) {
            super(0);
            this.f5133i = extension;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int iMo1041g0 = ExtensionDetailsViewModel.this.extensionsManager.mo1041g0(this.f5133i);
            ExtensionDetailsViewModel.this.bus.mo35001a(Reflection.m34216b(ExtensionRemovedEvent.class), new ExtensionRemovedEvent(this.f5133i, iMo1041g0));
        }
    }

    /* JADX INFO: renamed from: I2.u$f */
    /* JADX INFO: compiled from: ExtensionDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f5135i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f5136j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Extension extension, boolean z9) {
            super(0);
            this.f5135i = extension;
            this.f5136j = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionDetailsViewModel.this.extensionsManager.mo1033M0(this.f5135i, this.f5136j);
            ExtensionDetailsViewModel.this.m6112f(this.f5135i);
        }
    }

    /* JADX INFO: renamed from: I2.u$g */
    /* JADX INFO: compiled from: ExtensionDetailsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f5138i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Extension extension) {
            super(0);
            this.f5138i = extension;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionDetailsViewModel.this.extensionsManager.mo1034M8(true);
            ExtensionDetailsViewModel.this.m6112f(this.f5138i);
        }
    }

    public ExtensionDetailsViewModel(ExtensionsManager extensionsManager, PlusManager plusManager, Bus bus, Threading threading) {
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.extensionsManager = extensionsManager;
        this.plusManager = plusManager;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        this.singleThread = threading.mo34954b("extension-details-view-model");
    }

    /* JADX INFO: renamed from: e */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m6111e() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: f */
    public final void m6112f(Extension extension) {
        String name = extension.getMeta().getName();
        if (name != null) {
            m6114h(name);
        } else {
            this.configurationHolder.m1366d();
            this.configurationLiveData.postValue(this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m6113g(String name) {
        Intrinsics3.m34267g(name, "name");
        this.singleThread.mo34931d(new c(name));
    }

    /* JADX INFO: renamed from: h */
    public final void m6114h(String name) {
        Object next;
        Iterator<T> it = this.extensionsManager.mo1037U8().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics3.m34262b(((Extension) next).getMeta().getName(), name));
        Extension extension = (Extension) next;
        if (extension == null) {
            this.configurationHolder.m1366d();
            this.configurationLiveData.postValue(this.configurationHolder);
        } else {
            boolean zMo1038V0 = this.extensionsManager.mo1038V0();
            this.configurationHolder.m1367e(new Configuration(extension, PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, null, null, 3, null)), zMo1038V0, ViewColorStrategyExtensions.m13529j(zMo1038V0)));
            this.configurationLiveData.postValue(this.configurationHolder);
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m6115i(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        this.singleThread.mo34931d(new d(extension));
    }

    /* JADX INFO: renamed from: j */
    public final void m6116j(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        this.singleThread.mo34931d(new e(extension));
    }

    /* JADX INFO: renamed from: k */
    public final void m6117k(Extension extension, boolean enabled) {
        Intrinsics3.m34267g(extension, "extension");
        this.singleThread.mo34931d(new f(extension, enabled));
    }

    /* JADX INFO: renamed from: l */
    public final void m6118l(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        this.singleThread.mo34931d(new g(extension));
    }
}
