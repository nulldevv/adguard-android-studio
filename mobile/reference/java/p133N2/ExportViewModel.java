package p133N2;

import android.net.Uri;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p020C.Extension;
import p094J3.EventsManager;
import p110L.Category;
import p110L.DataToImpEx;
import p110L.StorageImpExManager;
import p126M5.UiStateViewModel;
import p143O2.CategoryItem;
import p143O2.DataForExport;
import p143O2.ExportState;
import p143O2.ExportUiState2;
import p143O2.ExportUiState4;
import p143O2.ExportUiState5;
import p143O2.ExportUiState6;
import p200U.ExtensionImpExEntry;
import p230X.FirewallSettingsImpExData;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p371j0.CollectRequisiteExportResult;
import p371j0.RequisiteForExport;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p546z1.PersistentCustomFirewallRuleBundle;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N2.a, reason: use source file name */
/* JADX INFO: compiled from: ExportViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001b\u0010\u0016J+\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001e2\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002¢\u0006\u0004\b\"\u0010#R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006("}, m34209d2 = {"LN2/a;", "LM5/b;", "LO2/e;", "LL/q;", "storageImpExManager", "LJ3/t;", "eventsManager", "Lm3/N;", "threading", "<init>", "(LL/q;LJ3/t;Lm3/N;)V", "k", "()LO2/e;", "LO2/d;", "action", "Le7/E;", "z", "(LO2/d;)V", "LO2/d$d;", "x", "(LO2/d$d;)V", "w", "()V", "v", "LO2/d$e;", "y", "(LO2/d$e;)V", "u", "LL/d;", "dataToImpEx", "", "LL/a;", "categories", "LO2/a;", "t", "(LL/d;Ljava/util/List;)Ljava/util/List;", "e", "LL/q;", "f", "Lm3/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExportViewModel extends UiStateViewModel<ExportState> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final StorageImpExManager storageImpExManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: N2.a$a */
    /* JADX INFO: compiled from: ExportViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO2/e;", "state", "a", "(LO2/e;)LO2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<ExportState, ExportState> {

        /* JADX INFO: renamed from: e */
        public static final a f7325e = new a();

        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExportState invoke(ExportState state) {
            Intrinsics3.m34267g(state, "state");
            if (!(state.getUi() instanceof ExportUiState4.Categories) || ((ExportUiState4.Categories) state.getUi()).getBusy()) {
                return state;
            }
            List<CategoryItem> listM9150d = ((ExportUiState4.Categories) state.getUi()).m9150d();
            if ((listM9150d instanceof Collection) && listM9150d.isEmpty()) {
                return state;
            }
            Iterator<T> it = listM9150d.iterator();
            while (it.hasNext()) {
                if (((CategoryItem) it.next()).getChecked()) {
                    return ExportState.m9143b(state, null, ExportUiState4.Categories.m9147b((ExportUiState4.Categories) state.getUi(), null, true, 1, null), 1, null);
                }
            }
            return state;
        }
    }

    /* JADX INFO: renamed from: N2.a$b */
    /* JADX INFO: compiled from: ExportViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO2/e;", "<anonymous parameter 0>", "a", "(LO2/e;)LO2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<ExportState, ExportState> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ExportState f7326e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ExportState exportState) {
            super(1);
            this.f7326e = exportState;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExportState invoke(ExportState exportState) {
            Intrinsics3.m34267g(exportState, "<anonymous parameter 0>");
            ExportState exportState2 = this.f7326e;
            return ExportState.m9143b(exportState2, null, ExportUiState4.Categories.m9147b((ExportUiState4.Categories) exportState2.getUi(), null, false, 1, null), 1, null);
        }
    }

    /* JADX INFO: renamed from: N2.a$c */
    /* JADX INFO: compiled from: ExportViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DataForExport f7328i;

        /* JADX INFO: renamed from: N2.a$c$a */
        /* JADX INFO: compiled from: ExportViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO2/e;", "state", "a", "(LO2/e;)LO2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ExportState, ExportState> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ p371j0.ExportState f7329e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(p371j0.ExportState exportState) {
                super(1);
                this.f7329e = exportState;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ExportState invoke(ExportState state) {
                ExportUiState4 exportUiState4;
                Intrinsics3.m34267g(state, "state");
                p371j0.ExportState exportState = this.f7329e;
                if (Intrinsics3.m34262b(exportState, p371j0.ExportState.a.f35986b)) {
                    exportUiState4 = ExportUiState6.f7687a;
                } else if (exportState instanceof p371j0.ExportState.b) {
                    exportUiState4 = ExportUiState5.f7686a;
                } else {
                    if (!Intrinsics3.m34262b(exportState, p371j0.ExportState.c.f35987b)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    exportUiState4 = ExportUiState4.b.f7684a;
                }
                return ExportState.m9143b(state, null, exportUiState4, 1, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DataForExport dataForExport) {
            super(0);
            this.f7328i = dataForExport;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            p371j0.ExportState exportStateMo7337g = ExportViewModel.this.storageImpExManager.mo7337g(this.f7328i.getUri(), this.f7328i.getRequisite());
            if (!Intrinsics3.m34262b(exportStateMo7337g, p371j0.ExportState.c.f35987b)) {
                ExportViewModel.this.storageImpExManager.mo7335e(this.f7328i.getUri());
            }
            ExportViewModel.this.m7884g().m28164d(new a(exportStateMo7337g));
        }
    }

    /* JADX INFO: renamed from: N2.a$d */
    /* JADX INFO: compiled from: ExportViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO2/e;", "it", "a", "(LO2/e;)LO2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<ExportState, ExportState> {

        /* JADX INFO: renamed from: e */
        public static final d f7330e = new d();

        public d() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExportState invoke(ExportState it) {
            Intrinsics3.m34267g(it, "it");
            return it;
        }
    }

    /* JADX INFO: renamed from: N2.a$e */
    /* JADX INFO: compiled from: ExportViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO2/e;", "state", "a", "(LO2/e;)LO2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function1<ExportState, ExportState> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExportUiState2.Start f7332i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ExportUiState2.Start start) {
            super(1);
            this.f7332i = start;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExportState invoke(ExportState state) {
            Intrinsics3.m34267g(state, "state");
            if (!(state.getUi() instanceof ExportUiState4.c)) {
                return state;
            }
            CollectRequisiteExportResult collectRequisiteExportResultMo7333c = ExportViewModel.this.storageImpExManager.mo7333c(this.f7332i.getUri());
            if (collectRequisiteExportResultMo7333c instanceof CollectRequisiteExportResult.RequisiteIsCollected) {
                RequisiteForExport requisite = ((CollectRequisiteExportResult.RequisiteIsCollected) collectRequisiteExportResultMo7333c).getRequisite();
                if (requisite.m32948a().isEmpty()) {
                    ExportViewModel.this.storageImpExManager.mo7335e(this.f7332i.getUri());
                    return new ExportState(null, ExportUiState5.f7686a);
                }
                return new ExportState(new DataForExport(this.f7332i.getUri(), requisite), new ExportUiState4.Categories(ExportViewModel.this.m8450t(requisite.getDataToExport(), requisite.m32948a()), false));
            }
            if (Intrinsics3.m34262b(collectRequisiteExportResultMo7333c, CollectRequisiteExportResult.d.f35980b)) {
                return new ExportState(null, ExportUiState5.f7686a);
            }
            if (!(collectRequisiteExportResultMo7333c instanceof CollectRequisiteExportResult.c) && !(collectRequisiteExportResultMo7333c instanceof CollectRequisiteExportResult.b)) {
                throw new NoWhenBranchMatchedException();
            }
            ExportViewModel.this.storageImpExManager.mo7335e(this.f7332i.getUri());
            return new ExportState(null, ExportUiState5.f7686a);
        }
    }

    /* JADX INFO: renamed from: N2.a$f */
    /* JADX INFO: compiled from: ExportViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LO2/e;", "state", "a", "(LO2/e;)LO2/e;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements Function1<ExportState, ExportState> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ExportUiState2.ToggleCategory f7333e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(ExportUiState2.ToggleCategory toggleCategory) {
            super(1);
            this.f7333e = toggleCategory;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final ExportState invoke(ExportState state) {
            Intrinsics3.m34267g(state, "state");
            ExportUiState4 ui = state.getUi();
            ExportUiState4.Categories categories = ui instanceof ExportUiState4.Categories ? (ExportUiState4.Categories) ui : null;
            if (categories != null) {
                if (categories.getBusy()) {
                    categories = null;
                }
                if (categories != null) {
                    List<CategoryItem> listM9150d = categories.m9150d();
                    ExportUiState2.ToggleCategory toggleCategory = this.f7333e;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM9150d, 10));
                    for (CategoryItem categoryItemM9124b : listM9150d) {
                        if (categoryItemM9124b.getCategory() == toggleCategory.getCategory()) {
                            categoryItemM9124b = CategoryItem.m9124b(categoryItemM9124b, null, toggleCategory.getChecked(), false, null, null, false, 61, null);
                        }
                        arrayList.add(categoryItemM9124b);
                    }
                    return ExportState.m9143b(state, null, ExportUiState4.Categories.m9147b(categories, arrayList, false, 2, null), 1, null);
                }
            }
            return state;
        }
    }

    /* JADX INFO: renamed from: N2.a$g */
    /* JADX INFO: compiled from: ExportViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ExportUiState2 f7334e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExportViewModel f7335i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ExportUiState2 exportUiState2, ExportViewModel exportViewModel) {
            super(0);
            this.f7334e = exportUiState2;
            this.f7335i = exportViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExportUiState2 exportUiState2 = this.f7334e;
            if (exportUiState2 instanceof ExportUiState2.Start) {
                this.f7335i.m8454x((ExportUiState2.Start) exportUiState2);
                return;
            }
            if (exportUiState2 instanceof ExportUiState2.ToggleCategory) {
                this.f7335i.m8455y((ExportUiState2.ToggleCategory) exportUiState2);
                return;
            }
            if (Intrinsics3.m34262b(exportUiState2, ExportUiState2.a.f7674a)) {
                this.f7335i.m8451u();
            } else if (Intrinsics3.m34262b(exportUiState2, ExportUiState2.c.f7676a)) {
                this.f7335i.m8453w();
            } else if (Intrinsics3.m34262b(exportUiState2, ExportUiState2.b.f7675a)) {
                this.f7335i.m8452v();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExportViewModel(StorageImpExManager storageImpExManager, EventsManager eventsManager, Threading threading) {
        super(eventsManager, "export-dialog", threading);
        Intrinsics3.m34267g(storageImpExManager, "storageImpExManager");
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(threading, "threading");
        this.storageImpExManager = storageImpExManager;
        this.threading = threading;
    }

    @Override // p126M5.UiStateViewModel
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public ExportState mo5657d() {
        return new ExportState(null, ExportUiState4.c.f7685a);
    }

    /* JADX INFO: renamed from: t */
    public final List<CategoryItem> m8450t(DataToImpEx dataToImpEx, List<? extends Category> categories) {
        Integer numValueOf;
        List<Tuples<ExtensionImpExEntry, Extension>> listM11713b;
        List listM28627p = Collections4.m28627p(Category.AdBlocking, Category.Annoyances, Category.Dns, Category.Tracking);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(categories, 10));
        for (Category category : categories) {
            Integer numValueOf2 = (category != Category.Extensions || (listM11713b = dataToImpEx.getExtensionsSettings().m11713b()) == null) ? null : Integer.valueOf(listM11713b.size());
            if (category == Category.Firewall) {
                FirewallSettingsImpExData firewallSettings = dataToImpEx.getFirewallSettings();
                int size = firewallSettings.getGlobalRule() != null ? 1 : 0;
                List<PersistentCustomFirewallRuleBundle> listM13384b = firewallSettings.m13384b();
                if (listM13384b != null) {
                    size += listM13384b.size();
                }
                Unit unit = Unit.f31232a;
                numValueOf = Integer.valueOf(size);
            } else {
                numValueOf = null;
            }
            arrayList.add(new CategoryItem(category, true, true, numValueOf2, numValueOf, listM28627p.contains(category)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: u */
    public final void m8451u() {
        m7884g().m28164d(a.f7325e);
        ExportState exportStateM34994a = m7883f().m13805b().m34994a();
        if (exportStateM34994a != null && (exportStateM34994a.getUi() instanceof ExportUiState4.Categories)) {
            List<CategoryItem> listM9150d = ((ExportUiState4.Categories) exportStateM34994a.getUi()).m9150d();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM9150d) {
                if (((CategoryItem) obj).getChecked()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((CategoryItem) it.next()).getCategory());
            }
            if (arrayList2.isEmpty()) {
                m7884g().m28164d(new b(exportStateM34994a));
                return;
            }
            DataForExport dataForExport = exportStateM34994a.getDataForExport();
            if (dataForExport == null) {
                return;
            }
            List<Category> listM32948a = dataForExport.getRequisite().m32948a();
            listM32948a.clear();
            listM32948a.addAll(arrayList2);
            this.threading.getBackground().mo34931d(new c(dataForExport));
        }
    }

    /* JADX INFO: renamed from: v */
    public final void m8452v() {
        DataForExport dataForExport;
        Uri uri;
        ExportState exportStateM34994a = m7883f().m13805b().m34994a();
        if (exportStateM34994a == null || (exportStateM34994a.getUi() instanceof ExportUiState4.b)) {
            return;
        }
        if (((exportStateM34994a.getUi() instanceof ExportUiState4.Categories) && ((ExportUiState4.Categories) exportStateM34994a.getUi()).getBusy()) || (dataForExport = exportStateM34994a.getDataForExport()) == null || (uri = dataForExport.getUri()) == null) {
            return;
        }
        this.storageImpExManager.mo7335e(uri);
    }

    /* JADX INFO: renamed from: w */
    public final void m8453w() {
        m7884g().m28164d(d.f7330e);
    }

    /* JADX INFO: renamed from: x */
    public final void m8454x(ExportUiState2.Start action) {
        m7884g().m28164d(new e(action));
    }

    /* JADX INFO: renamed from: y */
    public final void m8455y(ExportUiState2.ToggleCategory action) {
        m7884g().m28164d(new f(action));
    }

    /* JADX INFO: renamed from: z */
    public final void m8456z(ExportUiState2 action) {
        Intrinsics3.m34267g(action, "action");
        getSerial().mo34931d(new g(action, this));
    }
}
