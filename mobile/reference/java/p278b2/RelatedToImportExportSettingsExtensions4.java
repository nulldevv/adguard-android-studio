package p278b2;

import android.content.Context;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import p110L.Category;
import p143O2.CategoryItem;
import p225W4.ViewGroupExtensions;
import p315e.C7994j;
import p323e7.Unit;
import p337g.CategoryExtensions;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p538y3.StringExtensions4;
import p557N4.C1377o;
import p557N4.RecyclerAdapter;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.o, reason: use source file name */
/* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001BU\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR#\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006!"}, m34209d2 = {"Lb2/o;", "LN4/o;", "LO2/a;", "item", "Lkotlin/Function0;", "", "checked", "enabled", "filtersCategoryCheckedProvider", "", "warningNoteResId", "Lkotlin/Function1;", "Le7/E;", "onToggle", "<init>", "(LO2/a;Lt7/a;Lt7/a;Lt7/a;ILkotlin/jvm/functions/Function1;)V", "g", "LO2/a;", "k", "()LO2/a;", "h", "Lt7/a;", "getChecked", "()Lt7/a;", IntegerTokenConverter.CONVERTER_KEY, "j", "I", "getWarningNoteResId", "()I", "l", "Lkotlin/jvm/functions/Function1;", "getOnToggle", "()Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RelatedToImportExportSettingsExtensions4 extends C1377o<RelatedToImportExportSettingsExtensions4> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final CategoryItem item;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> checked;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> enabled;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final InterfaceC10177a<Boolean> filtersCategoryCheckedProvider;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int warningNoteResId;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Function1<Boolean, Unit> onToggle;

    /* JADX INFO: renamed from: b2.o$a */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructCTI, RecyclerAdapter.b, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CategoryItem f13825e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Boolean> f13826i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f13827j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC10177a<Boolean> f13828k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ InterfaceC10177a<Boolean> f13829l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Function1<Boolean, Unit> f13830m;

        /* JADX INFO: renamed from: b2.o$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "newChecked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11036a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Boolean> f13831e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<Boolean, Unit> f13832i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public C11036a(InterfaceC10177a<Boolean> interfaceC10177a, Function1<? super Boolean, Unit> function1) {
                super(1);
                this.f13831e = interfaceC10177a;
                this.f13832i = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m15302a(boolean z9) {
                if (this.f13831e.invoke().booleanValue()) {
                    this.f13832i.invoke(Boolean.valueOf(z9));
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m15302a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(CategoryItem categoryItem, InterfaceC10177a<Boolean> interfaceC10177a, int i10, InterfaceC10177a<Boolean> interfaceC10177a2, InterfaceC10177a<Boolean> interfaceC10177a3, Function1<? super Boolean, Unit> function1) {
            super(3);
            this.f13825e = categoryItem;
            this.f13826i = interfaceC10177a;
            this.f13827j = i10;
            this.f13828k = interfaceC10177a2;
            this.f13829l = interfaceC10177a3;
            this.f13830m = function1;
        }

        /* JADX INFO: renamed from: a */
        public final void m15301a(UniversalViewHolder.a aVar, ConstructCTI view, RecyclerAdapter.b bVar) {
            String strM40389c;
            Intrinsics3.m34267g(aVar, "$this$null");
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            Context context = view.getContext();
            Category category = this.f13825e.getCategory();
            Intrinsics3.m34264d(context);
            String strM28729a = CategoryExtensions.m28729a(category, context);
            view.setMiddleTitle(strM28729a);
            if (this.f13825e.getExtensionsCount() != null) {
                strM40389c = StringExtensions4.m40389c(context, C7994j.f28514h, this.f13825e.getExtensionsCount().intValue(), 0, this.f13825e.getExtensionsCount());
            } else {
                strM40389c = this.f13825e.getFirewallRulesCount() != null ? StringExtensions4.m40389c(context, C7994j.f28513g, this.f13825e.getFirewallRulesCount().intValue(), 0, this.f13825e.getFirewallRulesCount()) : CategoryExtensions.m28730b(this.f13825e.getCategory(), context);
            }
            view.setMiddleSummary(strM40389c);
            boolean zBooleanValue = this.f13826i.invoke().booleanValue();
            if (!this.f13825e.getDependsOnFiltersCategory() || zBooleanValue) {
                view.setMiddleNote((String) null);
            } else {
                view.setMiddleNote(context.getString(this.f13827j));
            }
            view.m24260t(this.f13828k.invoke().booleanValue(), new C11036a(this.f13829l, this.f13830m));
            view.setCompoundButtonTalkback(strM28729a);
            boolean zBooleanValue2 = this.f13829l.invoke().booleanValue();
            view.setEnabled(zBooleanValue2);
            ViewGroupExtensions.m13032a(view, zBooleanValue2);
        }

        @Override // p488t7.InterfaceC10191o
        public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructCTI constructCTI, RecyclerAdapter.b bVar) {
            m15301a(aVar, constructCTI, bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b2.o$b */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lb2/o;", "it", "", "a", "(Lb2/o;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<RelatedToImportExportSettingsExtensions4, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CategoryItem f13833e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(CategoryItem categoryItem) {
            super(1);
            this.f13833e = categoryItem;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(RelatedToImportExportSettingsExtensions4 it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(this.f13833e.getCategory() == it.getItem().getCategory());
        }
    }

    /* JADX INFO: renamed from: b2.o$c */
    /* JADX INFO: compiled from: RelatedToImportExportSettingsExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lb2/o;", "it", "", "a", "(Lb2/o;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<RelatedToImportExportSettingsExtensions4, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CategoryItem f13834e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Boolean> f13835i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(CategoryItem categoryItem, InterfaceC10177a<Boolean> interfaceC10177a) {
            super(1);
            this.f13834e = categoryItem;
            this.f13835i = interfaceC10177a;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(RelatedToImportExportSettingsExtensions4 it) {
            Intrinsics3.m34267g(it, "it");
            return Boolean.valueOf(this.f13834e.getEnabled() == it.m15298i().invoke().booleanValue() && this.f13835i.invoke().booleanValue() == it.m15299j().invoke().booleanValue());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public RelatedToImportExportSettingsExtensions4(CategoryItem item, InterfaceC10177a<Boolean> checked, InterfaceC10177a<Boolean> enabled, InterfaceC10177a<Boolean> filtersCategoryCheckedProvider, int i10, Function1<? super Boolean, Unit> onToggle) {
        super(new a(item, filtersCategoryCheckedProvider, i10, checked, enabled, onToggle), null, new b(item), new c(item, filtersCategoryCheckedProvider), false, 18, null);
        Intrinsics3.m34267g(item, "item");
        Intrinsics3.m34267g(checked, "checked");
        Intrinsics3.m34267g(enabled, "enabled");
        Intrinsics3.m34267g(filtersCategoryCheckedProvider, "filtersCategoryCheckedProvider");
        Intrinsics3.m34267g(onToggle, "onToggle");
        this.item = item;
        this.checked = checked;
        this.enabled = enabled;
        this.filtersCategoryCheckedProvider = filtersCategoryCheckedProvider;
        this.warningNoteResId = i10;
        this.onToggle = onToggle;
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC10177a<Boolean> m15298i() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC10177a<Boolean> m15299j() {
        return this.filtersCategoryCheckedProvider;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final CategoryItem getItem() {
        return this.item;
    }
}
