package p554I2;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.List;
import p020C.Extension;
import p020C.ExtensionsManager;
import p026C5.OptionalHolder;
import p056F5.Localization;
import p094J3.EventsManager;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p323e7.Unit;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor2;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p570o2.CatalogRow;
import p570o2.CatalogStore;
import p570o2.CatalogSupplyUpdated;
import p570o2.ExtensionsCatalog;

/* JADX INFO: renamed from: I2.w, reason: use source file name */
/* JADX INFO: compiled from: ExtensionsViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001UBG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010!\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u001d¢\u0006\u0004\b!\u0010\"J\u0015\u0010#\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u00020\u00142\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(J\u0015\u0010*\u001a\u00020\u00172\u0006\u0010)\u001a\u00020%¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001b¢\u0006\u0004\b,\u0010$J\r\u0010-\u001a\u00020\u0014¢\u0006\u0004\b-\u0010\u0016J\u0017\u00100\u001a\u00020\u00142\u0006\u0010/\u001a\u00020.H\u0014¢\u0006\u0004\b0\u00101J\u0017\u00104\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010:R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b;\u0010<R#\u0010D\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020?0>0=8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010CR\u001a\u0010G\u001a\b\u0012\u0004\u0012\u00020?0>8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR$\u0010M\u001a\u0012\u0012\u0004\u0012\u00020I0Hj\b\u0012\u0004\u0012\u00020I`J8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010P\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010OR\u0014\u0010T\u001a\u00020Q8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bR\u0010S¨\u0006V"}, m34209d2 = {"LI2/w;", "LI2/p;", "LK0/a;", "plusManager", "LC/d;", "extensionsManager", "LF5/f;", "localization", "Lo2/r;", "catalog", "Lm3/e;", "bus", "LJ3/t;", "eventsManager", "Lo2/l;", "store", "Lm3/N;", "threading", "<init>", "(LK0/a;LC/d;LF5/f;Lo2/r;Lm3/e;LJ3/t;Lo2/l;Lm3/N;)V", "Le7/E;", "onCleared", "()V", "", "state", "u", "(Z)V", "LC/a;", "extension", "", "r", "(LC/a;)I", "idx", "t", "(LC/a;I)V", "p", "(LC/a;)V", "", "url", "q", "(Ljava/lang/String;)V", Action.NAME_ATTRIBUTE, "l", "(Ljava/lang/String;)Z", "k", "s", "Lo2/n;", "updated", "e", "(Lo2/n;)V", "LC/d$b;", NotificationCompat.CATEGORY_EVENT, "o", "(LC/d$b;)V", "c", "LK0/a;", DateTokenConverter.CONVERTER_KEY, "LC/d;", "LF5/f;", "f", "Lm3/e;", "Lg5/l;", "LC5/b;", "LI2/w$b;", "g", "Lg5/l;", "m", "()Lg5/l;", "configurationLiveData", "h", "LC5/b;", "configurationHolder", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/ArrayList;", "subscriptions", "j", "Ljava/lang/Boolean;", "extensionReinstallFailed", "Lm3/L;", "n", "()Lm3/L;", "singleThread", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionsViewModel extends CatalogViewModel {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Localization localization;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final RealTimeLiveData<OptionalHolder<Configuration>> configurationLiveData;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final OptionalHolder<Configuration> configurationHolder;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public Boolean extensionReinstallFailed;

    /* JADX INFO: renamed from: I2.w$a */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<ExtensionsManager.b, Unit> {
        public a(Object obj) {
            super(1, obj, ExtensionsViewModel.class, "onInternetUnavailableEvent", "onInternetUnavailableEvent(Lcom/adguard/android/management/extensions/ExtensionsManager$ExtensionReinstallInternetUnavailableEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m6186b(ExtensionsManager.b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ExtensionsViewModel) this.receiver).m6179o(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ExtensionsManager.b bVar) {
            m6186b(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: I2.w$b, reason: from toString */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001BI\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00052\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u0017\u0010\u001aR\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001c\u001a\u0004\b\u001b\u0010\u001eR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0018\u001a\u0004\b \u0010\u001a¨\u0006!"}, m34209d2 = {"LI2/w$b;", "", "", "LC/a;", "extensions", "", "extensionsEnabled", "fullFunctionalityAvailable", "", "customExtensions", "extensionReinstallFailed", "Lo2/k;", "rows", "<init>", "(Ljava/util/List;ZZLjava/util/List;ZLjava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "c", "()Ljava/util/List;", "b", "Z", DateTokenConverter.CONVERTER_KEY, "()Z", "e", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Configuration {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Extension> extensions;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean extensionsEnabled;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
        public final boolean fullFunctionalityAvailable;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
        public final List<String> customExtensions;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata and from toString */
        public final boolean extensionReinstallFailed;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata and from toString */
        public final List<CatalogRow> rows;

        public Configuration(List<Extension> extensions, boolean z9, boolean z10, List<String> customExtensions, boolean z11, List<CatalogRow> rows) {
            Intrinsics3.m34267g(extensions, "extensions");
            Intrinsics3.m34267g(customExtensions, "customExtensions");
            Intrinsics3.m34267g(rows, "rows");
            this.extensions = extensions;
            this.extensionsEnabled = z9;
            this.fullFunctionalityAvailable = z10;
            this.customExtensions = customExtensions;
            this.extensionReinstallFailed = z11;
            this.rows = rows;
        }

        /* JADX INFO: renamed from: a */
        public final List<String> m6187a() {
            return this.customExtensions;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getExtensionReinstallFailed() {
            return this.extensionReinstallFailed;
        }

        /* JADX INFO: renamed from: c */
        public final List<Extension> m6189c() {
            return this.extensions;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final boolean getExtensionsEnabled() {
            return this.extensionsEnabled;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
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
            return Intrinsics3.m34262b(this.extensions, configuration.extensions) && this.extensionsEnabled == configuration.extensionsEnabled && this.fullFunctionalityAvailable == configuration.fullFunctionalityAvailable && Intrinsics3.m34262b(this.customExtensions, configuration.customExtensions) && this.extensionReinstallFailed == configuration.extensionReinstallFailed && Intrinsics3.m34262b(this.rows, configuration.rows);
        }

        /* JADX INFO: renamed from: f */
        public final List<CatalogRow> m6192f() {
            return this.rows;
        }

        public int hashCode() {
            return (((((((((this.extensions.hashCode() * 31) + Boolean.hashCode(this.extensionsEnabled)) * 31) + Boolean.hashCode(this.fullFunctionalityAvailable)) * 31) + this.customExtensions.hashCode()) * 31) + Boolean.hashCode(this.extensionReinstallFailed)) * 31) + this.rows.hashCode();
        }

        public String toString() {
            return "Configuration(extensions=" + this.extensions + ", extensionsEnabled=" + this.extensionsEnabled + ", fullFunctionalityAvailable=" + this.fullFunctionalityAvailable + ", customExtensions=" + this.customExtensions + ", extensionReinstallFailed=" + this.extensionReinstallFailed + ", rows=" + this.rows + ")";
        }
    }

    /* JADX INFO: renamed from: I2.w$c */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f5201i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Extension extension) {
            super(0);
            this.f5201i = extension;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionsViewModel.this.extensionsManager.mo1039X9(this.f5201i);
        }
    }

    /* JADX INFO: renamed from: I2.w$d */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5203i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(0);
            this.f5203i = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(ExtensionsViewModel.this.extensionsManager.mo1036R8(this.f5203i));
        }
    }

    /* JADX INFO: renamed from: I2.w$e */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionsManager.b f5205i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ExtensionsManager.b bVar) {
            super(0);
            this.f5205i = bVar;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionsViewModel.this.extensionReinstallFailed = Boolean.TRUE;
            ExtensionsViewModel.this.getSupply().m36033x();
            ExtensionsViewModel.this.bus.mo35004d(Reflection.m34216b(this.f5205i.getClass()));
        }
    }

    /* JADX INFO: renamed from: I2.w$f */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f5207i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(Extension extension) {
            super(0);
            this.f5207i = extension;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionsViewModel.this.extensionsManager.mo1041g0(this.f5207i);
            ExtensionsViewModel.this.extensionsManager.mo1039X9(this.f5207i);
        }
    }

    /* JADX INFO: renamed from: I2.w$g */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f5209i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.f5209i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionsViewModel.this.extensionsManager.mo1043m9(this.f5209i);
        }
    }

    /* JADX INFO: renamed from: I2.w$h */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<Integer> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f5211i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Extension extension) {
            super(0);
            this.f5211i = extension;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke() {
            return Integer.valueOf(ExtensionsViewModel.this.extensionsManager.mo1041g0(this.f5211i));
        }
    }

    /* JADX INFO: renamed from: I2.w$i */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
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
            ExtensionsViewModel.this.extensionsManager.mo1032Ka();
        }
    }

    /* JADX INFO: renamed from: I2.w$j */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Extension f5214i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f5215j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(Extension extension, int i10) {
            super(0);
            this.f5214i = extension;
            this.f5215j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionsViewModel.this.extensionsManager.mo1035O3(this.f5214i, this.f5215j);
        }
    }

    /* JADX INFO: renamed from: I2.w$k */
    /* JADX INFO: compiled from: ExtensionsViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ boolean f5217i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(boolean z9) {
            super(0);
            this.f5217i = z9;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionsViewModel.this.extensionsManager.mo1034M8(this.f5217i);
            ExtensionsViewModel.this.getSupply().m36033x();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExtensionsViewModel(PlusManager plusManager, ExtensionsManager extensionsManager, Localization localization, ExtensionsCatalog catalog, Bus bus, EventsManager eventsManager, CatalogStore store, Threading threading) {
        super(eventsManager, bus, store, "extensions-view-model", catalog, threading);
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(catalog, "catalog");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(store, "store");
        Intrinsics3.m34267g(threading, "threading");
        this.plusManager = plusManager;
        this.extensionsManager = extensionsManager;
        this.localization = localization;
        this.bus = bus;
        this.configurationLiveData = new RealTimeLiveData<>();
        this.configurationHolder = new OptionalHolder<>(null, 1, null);
        ArrayList<Subscription2> arrayList = new ArrayList<>();
        this.subscriptions = arrayList;
        arrayList.add(bus.mo35002b(Reflection.m34216b(ExtensionsManager.b.class), false, true, true, new a(this)));
    }

    @Override // p554I2.CatalogViewModel
    /* JADX INFO: renamed from: e */
    public void mo4650e(CatalogSupplyUpdated updated) {
        Intrinsics3.m34267g(updated, "updated");
        List<Extension> listMo1037U8 = this.extensionsManager.mo1037U8();
        List<Extension> listMo1031I7 = this.extensionsManager.mo1031I7();
        OptionalHolder<Configuration> optionalHolder = this.configurationHolder;
        boolean zMo1038V0 = this.extensionsManager.mo1038V0();
        boolean zM7806a = PlusStateExtensions.m7806a(PlusManager.b.m7019a(this.plusManager, null, null, 3, null));
        ArrayList arrayList = new ArrayList();
        for (Extension extension : listMo1037U8) {
            String strM1011g = extension.getMeta().m1011g(this.localization);
            if (strM1011g == null) {
                strM1011g = extension.getMeta().getName();
            }
            if (strM1011g != null) {
                arrayList.add(strM1011g);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Extension extension2 : listMo1031I7) {
            String strM1011g2 = extension2.getMeta().m1011g(this.localization);
            if (strM1011g2 == null) {
                strM1011g2 = extension2.getMeta().getName();
            }
            if (strM1011g2 != null) {
                arrayList2.add(strM1011g2);
            }
        }
        List listM28170D0 = _Collections.m28170D0(arrayList, _Collections.m28202d1(arrayList2));
        Boolean bool = this.extensionReinstallFailed;
        optionalHolder.m1367e(new Configuration(listMo1037U8, zMo1038V0, zM7806a, listM28170D0, bool != null ? bool.booleanValue() : false, updated.m36040b()));
        this.configurationLiveData.postValue(this.configurationHolder);
    }

    /* JADX INFO: renamed from: k */
    public final void m6175k(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        m6178n().mo34931d(new c(extension));
    }

    /* JADX INFO: renamed from: l */
    public final boolean m6176l(String name) {
        Intrinsics3.m34267g(name, "name");
        return ((Boolean) WorkExecutor2.m34992a(m6178n(), new d(name)).m35048c()).booleanValue();
    }

    /* JADX INFO: renamed from: m */
    public final RealTimeLiveData<OptionalHolder<Configuration>> m6177m() {
        return this.configurationLiveData;
    }

    /* JADX INFO: renamed from: n */
    public final SerialWorkExecutor m6178n() {
        return getSupply().getSingleThread();
    }

    /* JADX INFO: renamed from: o */
    public final void m6179o(ExtensionsManager.b event) {
        m6178n().mo34931d(new e(event));
    }

    @Override // p554I2.CatalogViewModel, p126M5.C1230c, androidx.p562lifecycle.ViewModel
    public void onCleared() {
        Bus.a.m35008c(this.bus, this.subscriptions, false, 2, null);
        super.onCleared();
    }

    /* JADX INFO: renamed from: p */
    public final void m6180p(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        m6178n().mo34931d(new f(extension));
    }

    /* JADX INFO: renamed from: q */
    public final void m6181q(String url) {
        Intrinsics3.m34267g(url, "url");
        m6178n().mo34931d(new g(url));
    }

    /* JADX INFO: renamed from: r */
    public final int m6182r(Extension extension) {
        Intrinsics3.m34267g(extension, "extension");
        return ((Number) WorkExecutor2.m34992a(m6178n(), new h(extension)).m35048c()).intValue();
    }

    /* JADX INFO: renamed from: s */
    public final void m6183s() {
        m6178n().mo34931d(new i());
    }

    /* JADX INFO: renamed from: t */
    public final void m6184t(Extension extension, int idx) {
        Intrinsics3.m34267g(extension, "extension");
        WorkExecutor2.m34992a(m6178n(), new j(extension, idx)).m35048c();
    }

    /* JADX INFO: renamed from: u */
    public final void m6185u(boolean state) {
        m6178n().mo34931d(new k(state));
    }
}
