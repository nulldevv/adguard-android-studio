package p570o2;

import android.os.Bundle;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.net.SyslogConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p020C.Extension;
import p020C.ExtensionsManager;
import p101K0.PlusManager;
import p121M0.PlusStateExtensions;
import p233X2.UserFilterType;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7994j;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p488t7.InterfaceC10177a;
import p528x3.CharSequenceExtensions3;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.s, reason: use source file name */
/* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lo2/s;", "Lo2/G0;", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LC/d;", "extensionsManager", "LK0/a;", "plusManager", "<init>", "(Lcom/adguard/android/management/filtering/a;LC/d;LK0/a;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "Lo2/F0;", "g", "()Lo2/F0;", "e", "Lcom/adguard/android/management/filtering/a;", IntegerTokenConverter.CONVERTER_KEY, "LC/d;", "j", "LK0/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FilteringSettingsCatalog implements SettingsCatalog {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ExtensionsManager extensionsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: o2.s$a */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        public a() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m36081a(boolean z9) {
            FilteringSettingsCatalog.this.filteringManager.mo16548j2(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m36081a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.s$b */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "state", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Boolean, ColorStrategy> {

        /* JADX INFO: renamed from: e */
        public static final b f38493e = new b();

        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m36082a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m36082a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.s$c */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<SettingText> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            boolean zM7806a = PlusStateExtensions.m7806a(FilteringSettingsCatalog.this.plusManager.mo7015cb());
            List<Extension> listMo1037U8 = FilteringSettingsCatalog.this.extensionsManager.mo1037U8();
            int i10 = 0;
            if (!(listMo1037U8 instanceof Collection) || !listMo1037U8.isEmpty()) {
                Iterator<T> it = listMo1037U8.iterator();
                while (it.hasNext()) {
                    if (((Extension) it.next()).getEnabled() && (i10 = i10 + 1) < 0) {
                        Collections4.m28633v();
                    }
                }
            }
            return (zM7806a && FilteringSettingsCatalog.this.extensionsManager.mo1038V0() && i10 != 0) ? new SettingText.Resource(C7996l.f30261ok, Collections4.m28627p(Integer.valueOf(i10), Integer.valueOf(FilteringSettingsCatalog.this.extensionsManager.mo1037U8().size()))) : new SettingText.Resource(C7996l.f30304pk, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: o2.s$d */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<SettingText> {
        public d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            if (PlusStateExtensions.m7806a(FilteringSettingsCatalog.this.plusManager.mo7015cb())) {
                return null;
            }
            return SettingText.e.f37728a;
        }
    }

    /* JADX INFO: renamed from: o2.s$e */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "<anonymous parameter 0>", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<Boolean, ColorStrategy> {
        public e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m36085a(boolean z9) {
            return (PlusStateExtensions.m7806a(FilteringSettingsCatalog.this.plusManager.mo7015cb()) && FilteringSettingsCatalog.this.extensionsManager.mo1038V0()) ? ColorStrategy.Normal : ColorStrategy.GrayedOut;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m36085a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.s$f */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class f extends Lambda implements InterfaceC10177a<Boolean> {
        public f() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(FilteringSettingsCatalog.this.filteringManager.mo16546j());
        }
    }

    /* JADX INFO: renamed from: o2.s$g */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function1<Boolean, Unit> {
        public g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m36086a(boolean z9) {
            FilteringSettingsCatalog.this.filteringManager.mo16479G5(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m36086a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.s$h */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements InterfaceC10177a<SettingText> {
        public h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return FilteringSettingsCatalog.this.m36080g();
        }
    }

    /* JADX INFO: renamed from: o2.s$i */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "state", "LX4/a;", "a", "(Z)LX4/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class i extends Lambda implements Function1<Boolean, ColorStrategy> {

        /* JADX INFO: renamed from: e */
        public static final i f38500e = new i();

        public i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final ColorStrategy m36088a(boolean z9) {
            return ViewColorStrategyExtensions.m13529j(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ ColorStrategy invoke(Boolean bool) {
            return m36088a(bool.booleanValue());
        }
    }

    /* JADX INFO: renamed from: o2.s$j */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class j extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public static final j f38501e = new j();

        public j() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m36089a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putSerializable("user_filter_mode", UserFilterType.HttpsFilter);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m36089a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.s$k */
    /* JADX INFO: compiled from: FilteringSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class k extends Lambda implements InterfaceC10177a<Boolean> {
        public k() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(FilteringSettingsCatalog.this.filteringManager.mo16530d());
        }
    }

    public FilteringSettingsCatalog(FilteringManager filteringManager, ExtensionsManager extensionsManager, PlusManager plusManager) {
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(extensionsManager, "extensionsManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        this.filteringManager = filteringManager;
        this.extensionsManager = extensionsManager;
        this.plusManager = plusManager;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.FilteringFilters);
        SettingCategories settingCategories = SettingCategories.f38571a;
        SettingCategory settingCategoryM36158e = settingCategories.m36158e();
        SettingText.Resource resource = new SettingText.Resource(C7996l.f30519uk, null, 2, null);
        SettingText.Resource resource2 = new SettingText.Resource(C7996l.f30347qk, null, 2, null);
        Integer numValueOf = Integer.valueOf(C7989e.f27487l1);
        SettingRoutes settingRoutes = SettingRoutes.f37676a;
        SettingDescriptor settingDescriptor = new SettingDescriptor(r10, settingCategoryM36158e, resource, resource2, null, numValueOf, null, new SettingBehavior.Navigation(settingRoutes.m35487f()), null, false, 848, null);
        SettingKey.Static r11 = new SettingKey.Static(StaticSettingId.FilteringExtensions);
        SettingCategory settingCategoryM36158e2 = settingCategories.m36158e();
        SettingText.Resource resource3 = new SettingText.Resource(C7996l.f30476tk, null, 2, null);
        int i10 = C7989e.f27498n2;
        RowDynamic rowDynamic = new RowDynamic(new c(), new d(), new e(), null, null, null, Sets2.m28326i(StorageKey2.ExtensionsEnabled, StorageKey2.ExtensionInfos), null, SyslogConstants.LOG_LOCAL7, null);
        return Collections4.m28627p(settingDescriptor, new SettingDescriptor(r11, settingCategoryM36158e2, resource3, null, null, Integer.valueOf(i10), null, new SettingBehavior.Navigation(new SettingRoute(C7990f.f27620F4, null, 2, null)), rowDynamic, false, TypedValues.Motion.TYPE_STAGGER, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.FilteringNetworkSettings), settingCategories.m36158e(), new SettingText.Resource(C7996l.f30562vk, null, 2, null), new SettingText.Resource(C7996l.f30390rk, null, 2, null), null, Integer.valueOf(C7989e.f27469h3), null, new SettingBehavior.Navigation(settingRoutes.m35493l()), null, false, 848, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.FilteringWebsiteAllowlist), settingCategories.m36158e(), new SettingText.Resource(C7996l.f30691yk, null, 2, null), null, null, Integer.valueOf(C7989e.f27469h3), null, Function0.m35598a(new SettingRoute(C7990f.f27919g4, null, 2, null), new f(), new g()), new RowDynamic(new h(), null, i.f38500e, null, null, null, Sets2.m28326i(StorageKey2.AllowListEnabled, StorageKey2.AllAllowListRules), null, 186, null), false, TypedValues.Motion.TYPE_STAGGER, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.FilteringUserRules), settingCategories.m36158e(), new SettingText.Resource(C7996l.f30648xk, null, 2, null), new SettingText.Resource(C7996l.f30605wk, null, 2, null), null, Integer.valueOf(C7989e.f27487l1), null, Function0.m35598a(new SettingRoute(C7990f.f27577B5, j.f38501e), new k(), new a()), new RowDynamic(null, null, b.f38493e, null, null, null, SetsJVM.m28320c(StorageKey2.UserFilterEnabled), null, 187, null), false, 592, null));
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }

    /* JADX INFO: renamed from: g */
    public final SettingText m36080g() {
        int size = CharSequenceExtensions3.m39811e(this.filteringManager.mo16471D8(), "\n", false, 2, null).size();
        return new SettingText.Plural(C7994j.f28512f, size, CollectionsJVM.m28616e(Integer.valueOf(size)), null, 8, null);
    }
}
