package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.AssistantActivity;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.preferences.DeveloperToolsFragment;
import com.adguard.android.p298ui.preferences.catalog.flows.FileExportFlow;
import com.adguard.android.storage.LogLevel;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.LifecycleOwnerExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p013B2.RelatedToUsageAccess;
import p013B2.RelatedToUsageAccessExtensions;
import p026C5.C0280c;
import p026C5.OptionalHolder;
import p133N2.ExportViewModel;
import p133N2.ImportViewModel;
import p143O2.DataForImport;
import p143O2.ImportState;
import p143O2.ImportUiState4;
import p143O2.ImportUiState5;
import p143O2.PendingImport;
import p152P1.BackButtonTelemetryTrackingFragment;
import p233X2.UserFilterType;
import p255Z4.NavigationFragment;
import p278b2.RelatedToImportExportSettings;
import p278b2.RelatedToImportExportSettingsExtensions8;
import p278b2.RelatedToLoggingLevel;
import p278b2.RelatedToLoggingLevelExtensions;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p397l4.InterfaceC9494c;
import p437p0.LocalizationManager;
import p438p1.FilterWithMeta;
import p439p2.Kind;
import p442p5.EndImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p494u2.RelatedToAnnoyanceFiltersConsent;
import p494u2.RelatedToAnnoyanceFiltersConsentExtensions4;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p544z.EventRefererPage;
import p554I2.DeveloperToolsViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1379q;
import p557N4.C1384v;
import p557N4.C1386x;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.AdaptedFunctionReference;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DeveloperToolsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ^2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\u0005_`abcB\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u001a0\u0019*\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 J-\u0010%\u001a\u0004\u0018\u00010\n2\u0006\u0010\"\u001a\u00020!2\b\u0010$\u001a\u0004\u0018\u00010#2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b%\u0010&J!\u0010'\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\bH\u0016¢\u0006\u0004\b)\u0010\u0007J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\u0007J\u0017\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u001dH\u0016¢\u0006\u0004\b,\u0010 J)\u00102\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b2\u00103J-\u00108\u001a\u00020\b2\u0006\u0010.\u001a\u00020-2\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u0012042\u0006\u00107\u001a\u000206H\u0016¢\u0006\u0004\b8\u00109R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R\u001b\u0010D\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010<\u001a\u0004\bB\u0010CR\u001b\u0010I\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bF\u0010<\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010<\u001a\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010V\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u0010Y\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010]\u001a\u0004\u0018\u00010Z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b[\u0010\\¨\u0006f²\u0006\f\u0010e\u001a\u00020d8\nX\u008a\u0084\u0002"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "LP1/j;", "Lb2/w;", "Lb2/k0;", "LB2/a;", "Lu2/f;", "<init>", "()V", "Le7/E;", "T", "Landroid/view/View;", "view", "LC5/b;", "LI2/s$b;", "holder", "LN4/Q;", "U", "(Landroid/view/View;LC5/b;)LN4/Q;", "", "privacyUrl", "sourceView", "V", "(Ljava/lang/String;Landroid/view/View;)V", "W", "(Landroid/view/View;)V", "", "LN4/S;", "N", "(LI2/s$b;)Ljava/util/List;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onResume", "outState", "onSaveInstanceState", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "LI2/s;", "m", "Le7/g;", "R", "()LI2/s;", "vm", "LN2/b;", "n", "P", "()LN2/b;", "importViewModel", "Lp0/a;", "o", "Q", "()Lp0/a;", "localizationManager", "Ll4/c;", "p", "O", "()Ll4/c;", "fsAdapter", "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;", "q", "Lcom/adguard/android/ui/preferences/catalog/flows/FileExportFlow;", "logsExport", "LO2/l;", "r", "LO2/l;", "savedPendingImport", "s", "LN4/Q;", "assistant", "Landroidx/recyclerview/widget/RecyclerView;", "t", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "u", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "LN2/a;", "expVm", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DeveloperToolsFragment extends BackButtonTelemetryTrackingFragment implements RelatedToImportExportSettings, RelatedToLoggingLevel, RelatedToUsageAccess, RelatedToAnnoyanceFiltersConsent {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 importViewModel;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 localizationManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 fsAdapter;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final FileExportFlow logsExport;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public PendingImport savedPendingImport;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$A */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5174A extends Lambda implements InterfaceC10177a<Unit> {
        public C5174A() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DeveloperToolsFragment.this, C7990f.f27653I4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$B */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5175B extends Lambda implements InterfaceC10177a<Unit> {
        public C5175B() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsFragment developerToolsFragment = DeveloperToolsFragment.this;
            int i10 = C7990f.f27577B5;
            Bundle bundle = new Bundle();
            bundle.putSerializable("user_filter_mode", UserFilterType.HttpsFilter);
            Unit unit = Unit.f31232a;
            developerToolsFragment.m14045o(i10, bundle);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$C */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "", "value", "Le7/E;", "a", "(Landroid/view/View;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5176C extends Lambda implements Function2<View, Boolean, Unit> {
        public C5176C() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m19146a(View view, boolean z9) {
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            DeveloperToolsFragment.this.m19142R().m6056x(z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Boolean bool) {
            m19146a(view, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$D */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5177D extends Lambda implements InterfaceC10177a<Unit> {
        public C5177D() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DeveloperToolsFragment.this, C7990f.f27863b4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$E */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "", "value", "Le7/E;", "a", "(Landroid/view/View;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5178E extends Lambda implements Function2<View, Boolean, Unit> {
        public C5178E() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m19147a(View view, boolean z9) {
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            DeveloperToolsFragment.this.m19142R().m6046n(z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Boolean bool) {
            m19147a(view, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$F */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5179F extends Lambda implements InterfaceC10177a<Unit> {
        public C5179F() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DeveloperToolsFragment.this, C7990f.f28107x5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$G */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "", "value", "Le7/E;", "a", "(Landroid/view/View;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5180G extends Lambda implements Function2<View, Boolean, Unit> {
        public C5180G() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m19148a(View view, boolean z9) {
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            DeveloperToolsFragment.this.m19142R().m6055w(z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Boolean bool) {
            m19148a(view, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$H */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5181H extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18379e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5181H(String str) {
            super(0);
            this.f18379e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18379e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$I */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5182I extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18380e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5182I(Fragment fragment) {
            super(0);
            this.f18380e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18380e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$J */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5183J extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18381e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5183J(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18381e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18381e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$K */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5184K extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18382e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5184K(Lazy5 lazy5) {
            super(0);
            this.f18382e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18382e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$L */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5185L extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18383e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18384i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5185L(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18383e = interfaceC10177a;
            this.f18384i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18383e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18384i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$M */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5186M extends AdaptedFunctionReference implements Function1<Integer, Unit> {
        public C5186M(Object obj) {
            super(1, obj, DeveloperToolsFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m19149a(int i10) {
            NavigationFragment.m14040p((DeveloperToolsFragment) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m19149a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$N */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5187N extends AdaptedFunctionReference implements Function1<Integer, Unit> {
        public C5187N(Object obj) {
            super(1, obj, DeveloperToolsFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m19150a(int i10) {
            NavigationFragment.m14040p((DeveloperToolsFragment) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m19150a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$O */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5188O extends FunctionReferenceImpl implements InterfaceC10177a<String> {
        public C5188O(Object obj) {
            super(0, obj, DeveloperToolsViewModel.class, "generateFileNameToExport", "generateFileNameToExport()Ljava/lang/String;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ((DeveloperToolsViewModel) this.receiver).m6043j();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$P */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/s$b;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5189P extends Lambda implements Function1<OptionalHolder<DeveloperToolsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f18386i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5189P(View view) {
            super(1);
            this.f18386i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m19152a(OptionalHolder<DeveloperToolsViewModel.Configuration> it) {
            Intrinsics3.m34267g(it, "it");
            RecyclerAssistant recyclerAssistant = DeveloperToolsFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            DeveloperToolsFragment developerToolsFragment = DeveloperToolsFragment.this;
            developerToolsFragment.assistant = developerToolsFragment.m19138U(this.f18386i, it);
            RecyclerView recyclerView = DeveloperToolsFragment.this.recyclerView;
            if (recyclerView != null) {
                View view = this.f18386i;
                Animation animation = Animation.f32811a;
                View viewFindViewById = view.findViewById(C7990f.f28109x7);
                Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
                Animation.m29563p(animation, viewFindViewById, recyclerView, null, 4, null);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<DeveloperToolsViewModel.Configuration> optionalHolder) {
            m19152a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Q */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LO2/j;", "state", "Le7/E;", "a", "(LO2/j;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5190Q extends Lambda implements Function1<ImportState, Unit> {
        public C5190Q() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19153a(ImportState state) {
            Intrinsics3.m34267g(state, "state");
            if (state.getNeedsDialogResume()) {
                DeveloperToolsFragment.this.m19143T();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImportState importState) {
            m19153a(importState);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$R */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5191R extends AdaptedFunctionReference implements Function1<Integer, Unit> {
        public C5191R(Object obj) {
            super(1, obj, DeveloperToolsFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m19154a(int i10) {
            NavigationFragment.m14040p((DeveloperToolsFragment) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m19154a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$S */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5192S extends AdaptedFunctionReference implements Function1<Integer, Unit> {
        public C5192S(Object obj) {
            super(1, obj, DeveloperToolsFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m19155a(int i10) {
            NavigationFragment.m14040p((DeveloperToolsFragment) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m19155a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$T */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5193T implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f18388a;

        public C5193T(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f18388a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f18388a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f18388a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$U */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5194U extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DeveloperToolsViewModel.Configuration> f18389e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DeveloperToolsFragment f18390i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$U$a */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<DeveloperToolsViewModel.Configuration> f18391e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeveloperToolsFragment f18392i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<DeveloperToolsViewModel.Configuration> optionalHolder, DeveloperToolsFragment developerToolsFragment) {
                super(1);
                this.f18391e = optionalHolder;
                this.f18392i = developerToolsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                DeveloperToolsViewModel.Configuration configurationM1363a = this.f18391e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                entities.addAll(this.f18392i.m19139N(configurationM1363a));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5194U(OptionalHolder<DeveloperToolsViewModel.Configuration> optionalHolder, DeveloperToolsFragment developerToolsFragment) {
            super(1);
            this.f18389e = optionalHolder;
            this.f18390i = developerToolsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19156a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f18389e, this.f18390i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m19156a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$V */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5195V extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f18394i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5195V(View view) {
            super(0);
            this.f18394i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsFragment.this.m19145W(this.f18394i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$W */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5196W extends Lambda implements InterfaceC10177a<Unit> {
        public C5196W() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsFragment.this.m19142R().m7881b(EventRefererPage.AllowAppUsageStatsAccessDialog, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$X */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5197X extends Lambda implements InterfaceC10177a<LocalizationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18396e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5197X(String str) {
            super(0);
            this.f18396e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p0.a] */
        @Override // p488t7.InterfaceC10177a
        public final LocalizationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(LocalizationManager.class), this.f18396e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Y */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5198Y extends Lambda implements InterfaceC10177a<InterfaceC9494c> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18397e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5198Y(String str) {
            super(0);
            this.f18397e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, l4.c] */
        @Override // p488t7.InterfaceC10177a
        public final InterfaceC9494c invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(InterfaceC9494c.class), this.f18397e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$Z */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5199Z extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18398e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18399i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5199Z(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18398e = interfaceC10177a;
            this.f18399i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18398e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18399i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$a0 */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5201a0 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18400e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5201a0(String str) {
            super(0);
            this.f18400e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18400e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B-\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "", "title", "Lcom/adguard/android/storage/LogLevel;", "logLevel", "Lkotlin/Function1;", "Landroid/view/View;", "Le7/E;", "payload", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILcom/adguard/android/storage/LogLevel;Lkotlin/jvm/functions/Function1;)V", "g", "I", "getTitle", "()I", "h", "Lcom/adguard/android/storage/LogLevel;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/storage/LogLevel;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5202b extends C1384v<C5202b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final LogLevel logLevel;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DeveloperToolsFragment f18403i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b$a */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f18404e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeveloperToolsFragment f18405i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ LogLevel f18406j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<View, Unit> f18407k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, DeveloperToolsFragment developerToolsFragment, LogLevel logLevel, Function1<? super View, Unit> function1) {
                super(3);
                this.f18404e = i10;
                this.f18405i = developerToolsFragment;
                this.f18406j = logLevel;
                this.f18407k = function1;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m19159c(Function1 payload, View view) {
                Intrinsics3.m34267g(payload, "$payload");
                Intrinsics3.m34264d(view);
                payload.invoke(view);
            }

            /* JADX INFO: renamed from: b */
            public final void m19160b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f18404e);
                view.setMiddleSummary(view.getContext().getString(C7996l.f30362qz, FragmentExtensions.m23996e(this.f18405i, RelatedToLoggingLevelExtensions.m15287a(this.f18406j).m27666c().intValue(), new Object[0], null, 4, null)));
                final Function1<View, Unit> function1 = this.f18407k;
                view.setOnClickListener(new View.OnClickListener() { // from class: W1.j0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DeveloperToolsFragment.C5202b.a.m19159c(function1, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19160b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b$b */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5202b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f18408e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5202b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b$c */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5202b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LogLevel f18409e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(LogLevel logLevel) {
                super(1);
                this.f18409e = logLevel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5202b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getLogLevel() == this.f18409e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5202b(@StringRes DeveloperToolsFragment developerToolsFragment, int i10, LogLevel logLevel, Function1<? super View, Unit> payload) {
            super(new a(i10, developerToolsFragment, logLevel, payload), null, b.f18408e, new c(logLevel), false, 18, null);
            Intrinsics3.m34267g(logLevel, "logLevel");
            Intrinsics3.m34267g(payload, "payload");
            this.f18403i = developerToolsFragment;
            this.title = i10;
            this.logLevel = logLevel;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final LogLevel getLogLevel() {
            return this.logLevel;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$b0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5203b0 extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18410e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5203b0(Fragment fragment) {
            super(0);
            this.f18410e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18410e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "", "title", "Lkotlin/Function0;", "Le7/E;", "payload", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ILt7/a;)V", "g", "I", IntegerTokenConverter.CONVERTER_KEY, "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5204c extends C1384v<C5204c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ DeveloperToolsFragment f18412h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c$a */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f18413e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC10177a<Unit> f18414i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, InterfaceC10177a<Unit> interfaceC10177a) {
                super(3);
                this.f18413e = i10;
                this.f18414i = interfaceC10177a;
            }

            /* JADX INFO: renamed from: c */
            public static final void m19165c(InterfaceC10177a payload, View view) {
                Intrinsics3.m34267g(payload, "$payload");
                payload.invoke();
            }

            /* JADX INFO: renamed from: b */
            public final void m19166b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f18413e);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final InterfaceC10177a<Unit> interfaceC10177a = this.f18414i;
                view.setOnClickListener(new View.OnClickListener() { // from class: W1.k0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DeveloperToolsFragment.C5204c.a.m19165c(interfaceC10177a, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19166b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c$b */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5204c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f18415e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5204c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c$c */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5204c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f18416e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f18416e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5204c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getTitle() == this.f18416e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5204c(@StringRes DeveloperToolsFragment developerToolsFragment, int i10, InterfaceC10177a<Unit> payload) {
            super(new a(i10, payload), null, b.f18415e, new c(i10), false, 18, null);
            Intrinsics3.m34267g(payload, "payload");
            this.f18412h = developerToolsFragment;
            this.title = i10;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$c0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5205c0 extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18417e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5205c0(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18417e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18417e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0018\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;", "LN4/q;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "", "value", "", "titleId", "Lkotlin/Function0;", "Le7/E;", "payload", "Lkotlin/Function2;", "Landroid/view/View;", "setter", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILt7/a;Lkotlin/jvm/functions/Function2;)V", "g", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5206d extends C1379q<C5206d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean value;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ DeveloperToolsFragment f18419h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d$a */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITDS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f18420e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f18421i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function2<View, Boolean, Unit> f18422j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ DeveloperToolsFragment f18423k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC10177a<Unit> f18424l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11210a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function2<View, Boolean, Unit> f18425e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructITDS f18426i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ DeveloperToolsFragment f18427j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11210a(Function2<? super View, ? super Boolean, Unit> function2, ConstructITDS constructITDS, DeveloperToolsFragment developerToolsFragment) {
                    super(1);
                    this.f18425e = function2;
                    this.f18426i = constructITDS;
                    this.f18427j = developerToolsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m19173a(boolean z9) {
                    this.f18425e.mo40893invoke(this.f18426i, Boolean.valueOf(z9));
                    RecyclerAssistant recyclerAssistant = this.f18427j.assistant;
                    if (recyclerAssistant != null) {
                        recyclerAssistant.m8658a();
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19173a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, boolean z9, Function2<? super View, ? super Boolean, Unit> function2, DeveloperToolsFragment developerToolsFragment, InterfaceC10177a<Unit> interfaceC10177a) {
                super(3);
                this.f18420e = i10;
                this.f18421i = z9;
                this.f18422j = function2;
                this.f18423k = developerToolsFragment;
                this.f18424l = interfaceC10177a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m19171c(InterfaceC10177a payload, View view) {
                Intrinsics3.m34267g(payload, "$payload");
                payload.invoke();
            }

            /* JADX INFO: renamed from: b */
            public final void m19172b(UniversalViewHolder.a aVar, ConstructITDS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f18420e);
                view.m24276u(this.f18421i, new C11210a(this.f18422j, view, this.f18423k));
                view.setSwitchTalkback(this.f18420e);
                final InterfaceC10177a<Unit> interfaceC10177a = this.f18424l;
                view.setOnClickListener(new View.OnClickListener() { // from class: W1.l0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DeveloperToolsFragment.C5206d.a.m19171c(interfaceC10177a, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITDS constructITDS, RecyclerAdapter.b bVar) {
                m19172b(aVar, constructITDS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d$b */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5206d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f18428e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5206d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d$c */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5206d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f18429e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9) {
                super(1);
                this.f18429e = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5206d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getValue() == this.f18429e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5206d(DeveloperToolsFragment developerToolsFragment, @StringRes boolean z9, int i10, InterfaceC10177a<Unit> payload, Function2<? super View, ? super Boolean, Unit> setter) {
            super(new a(i10, z9, setter, developerToolsFragment, payload), null, b.f18428e, new c(z9), false, 18, null);
            Intrinsics3.m34267g(payload, "payload");
            Intrinsics3.m34267g(setter, "setter");
            this.f18419h = developerToolsFragment;
            this.value = z9;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$d0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5207d0 extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18430e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5207d0(Lazy5 lazy5) {
            super(0);
            this.f18430e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18430e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$e;", "LN4/x;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "", "value", "", "titleId", "Lkotlin/Function1;", "Le7/E;", "setter", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;ZILkotlin/jvm/functions/Function1;)V", "g", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5208e extends C1386x<C5208e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean value;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ DeveloperToolsFragment f18432h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e$a */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f18433e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f18434i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<Boolean, Unit> f18435j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ DeveloperToolsFragment f18436k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11211a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function1<Boolean, Unit> f18437e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DeveloperToolsFragment f18438i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11211a(Function1<? super Boolean, Unit> function1, DeveloperToolsFragment developerToolsFragment) {
                    super(1);
                    this.f18437e = function1;
                    this.f18438i = developerToolsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m19178a(boolean z9) {
                    this.f18437e.invoke(Boolean.valueOf(z9));
                    RecyclerAssistant recyclerAssistant = this.f18438i.assistant;
                    if (recyclerAssistant != null) {
                        recyclerAssistant.m8658a();
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19178a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, boolean z9, Function1<? super Boolean, Unit> function1, DeveloperToolsFragment developerToolsFragment) {
                super(3);
                this.f18433e = i10;
                this.f18434i = z9;
                this.f18435j = function1;
                this.f18436k = developerToolsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19177a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f18433e);
                view.m24350w(this.f18434i, new C11211a(this.f18435j, this.f18436k));
                view.setSwitchTalkback(this.f18433e);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m19177a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e$b */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5208e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f18439e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5208e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e$c */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/DeveloperToolsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5208e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f18440e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9) {
                super(1);
                this.f18440e = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5208e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getValue() == this.f18440e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5208e(DeveloperToolsFragment developerToolsFragment, @StringRes boolean z9, int i10, Function1<? super Boolean, Unit> setter) {
            super(new a(i10, z9, setter, developerToolsFragment), null, b.f18439e, new c(z9), false, 18, null);
            Intrinsics3.m34267g(setter, "setter");
            this.f18432h = developerToolsFragment;
            this.value = z9;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$e0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5209e0 extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18441e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18442i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5209e0(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18441e = interfaceC10177a;
            this.f18442i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18441e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18442i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$f */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5210f extends Lambda implements InterfaceC10177a<Unit> {
        public C5210f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DeveloperToolsFragment.this, C7990f.f27930h4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$f0 */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5211f0 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18444e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5211f0(String str) {
            super(0);
            this.f18444e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18444e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroid/view/View;", "view", "", "isChecked", "Le7/E;", "a", "(Landroid/view/View;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5212g extends Lambda implements Function2<View, Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DeveloperToolsViewModel.Configuration f18445e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DeveloperToolsFragment f18446i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FragmentActivity f18447j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$a */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f18448e = new a();

            public a() {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g$b */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DeveloperToolsFragment f18449e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DeveloperToolsViewModel.Configuration f18450i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f18451j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DeveloperToolsFragment developerToolsFragment, DeveloperToolsViewModel.Configuration configuration, boolean z9) {
                super(0);
                this.f18449e = developerToolsFragment;
                this.f18450i = configuration;
                this.f18451j = z9;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                DeveloperToolsViewModel developerToolsViewModelM19142R = this.f18449e.m19142R();
                List<FilterWithMeta> listM6060b = this.f18450i.m6060b();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM6060b, 10));
                Iterator<T> it = listM6060b.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
                }
                developerToolsViewModelM19142R.m6047o(arrayList);
                this.f18449e.m19142R().m6048p(this.f18451j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5212g(DeveloperToolsViewModel.Configuration configuration, DeveloperToolsFragment developerToolsFragment, FragmentActivity fragmentActivity) {
            super(2);
            this.f18445e = configuration;
            this.f18446i = developerToolsFragment;
            this.f18447j = fragmentActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m19181a(View view, boolean z9) {
            Intrinsics3.m34267g(view, "view");
            if (!z9 || this.f18445e.m6060b().isEmpty()) {
                this.f18446i.m19142R().m6048p(z9);
                return;
            }
            RelatedToAnnoyanceFiltersConsentExtensions4.m38293e(this.f18446i, new C0280c(this.f18447j), this.f18445e.m6060b(), this.f18445e.getFilterPolicyUrl(), this.f18446i.m19136Q(), view, (64 & 32) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.a.f40148e : a.f18448e, (64 & 64) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.b.f40149e : null, new b(this.f18446i, this.f18445e, z9));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Boolean bool) {
            m19181a(view, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$g0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5213g0 extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18452e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5213g0(Fragment fragment) {
            super(0);
            this.f18452e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18452e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$h */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5214h extends Lambda implements InterfaceC10177a<Unit> {
        public C5214h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DeveloperToolsFragment.this, C7990f.f28084v4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$h0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5215h0 extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18454e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5215h0(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18454e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18454e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$i */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "", "value", "Le7/E;", "a", "(Landroid/view/View;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5216i extends Lambda implements Function2<View, Boolean, Unit> {
        public C5216i() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m19182a(View view, boolean z9) {
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            DeveloperToolsFragment.this.m19142R().m6050r(z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Boolean bool) {
            m19182a(view, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$i0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5217i0 extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18456e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5217i0(Lazy5 lazy5) {
            super(0);
            this.f18456e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18456e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$j */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5218j extends Lambda implements InterfaceC10177a<Unit> {
        public C5218j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DeveloperToolsFragment.this, C7990f.f28073u4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$k */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "", "value", "Le7/E;", "a", "(Landroid/view/View;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5219k extends Lambda implements Function2<View, Boolean, Unit> {
        public C5219k() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m19183a(View view, boolean z9) {
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            DeveloperToolsFragment.this.m19142R().m6049q(z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Boolean bool) {
            m19183a(view, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$l */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5220l extends Lambda implements InterfaceC10177a<Unit> {
        public C5220l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsFragment developerToolsFragment = DeveloperToolsFragment.this;
            int i10 = C7990f.f27577B5;
            Bundle bundle = new Bundle();
            bundle.putSerializable("user_filter_mode", UserFilterType.DnsFilter);
            Unit unit = Unit.f31232a;
            developerToolsFragment.m14045o(i10, bundle);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$m */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "", "value", "Le7/E;", "a", "(Landroid/view/View;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5221m extends Lambda implements Function2<View, Boolean, Unit> {
        public C5221m() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m19184a(View view, boolean z9) {
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            DeveloperToolsFragment.this.m19142R().m6051s(z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Boolean bool) {
            m19184a(view, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$n */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5222n extends Lambda implements InterfaceC10177a<Unit> {
        public C5222n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DeveloperToolsFragment.this, C7990f.f27686L4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$o */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroid/view/View;", "view", "", "value", "Le7/E;", "a", "(Landroid/view/View;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5223o extends Lambda implements Function2<View, Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DeveloperToolsViewModel.Configuration f18462e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DeveloperToolsFragment f18463i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5223o(DeveloperToolsViewModel.Configuration configuration, DeveloperToolsFragment developerToolsFragment) {
            super(2);
            this.f18462e = configuration;
            this.f18463i = developerToolsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19185a(View view, boolean z9) {
            Intrinsics3.m34267g(view, "view");
            if (this.f18462e.getUsagePermission()) {
                this.f18463i.m19142R().m6052t(z9);
            } else {
                this.f18463i.m19144V(this.f18462e.getPrivacyUrl(), view);
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Boolean bool) {
            m19185a(view, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$p */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5224p extends Lambda implements InterfaceC10177a<Unit> {
        public C5224p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DeveloperToolsFragment.this, C7990f.f28041r5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$q */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5225q extends Lambda implements InterfaceC10177a<Unit> {
        public C5225q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DeveloperToolsFragment.this, C7990f.f27620F4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$r */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "", "value", "Le7/E;", "a", "(Landroid/view/View;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5226r extends Lambda implements Function2<View, Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DeveloperToolsViewModel.Configuration f18466e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DeveloperToolsFragment f18467i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5226r(DeveloperToolsViewModel.Configuration configuration, DeveloperToolsFragment developerToolsFragment) {
            super(2);
            this.f18466e = configuration;
            this.f18467i = developerToolsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19186a(View view, boolean z9) {
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            if (this.f18466e.getFullFunctionalityAvailable()) {
                this.f18467i.m19142R().m6057y(z9);
            } else {
                Navigation2.m29032x(Navigation2.f32346a, this.f18467i.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Boolean bool) {
            m19186a(view, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$s */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5227s extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FragmentActivity f18469i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ DeveloperToolsViewModel.Configuration f18470j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$s$a */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<LogLevel, Unit> {
            public a(Object obj) {
                super(1, obj, DeveloperToolsViewModel.class, "setLogLevel", "setLogLevel(Lcom/adguard/android/storage/LogLevel;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m19188b(LogLevel p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((DeveloperToolsViewModel) this.receiver).m6053u(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(LogLevel logLevel) {
                m19188b(logLevel);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5227s(FragmentActivity fragmentActivity, DeveloperToolsViewModel.Configuration configuration) {
            super(1);
            this.f18469i = fragmentActivity;
            this.f18470j = configuration;
        }

        /* JADX INFO: renamed from: a */
        public final void m19187a(View it) {
            Intrinsics3.m34267g(it, "it");
            RelatedToLoggingLevelExtensions.m15288b(DeveloperToolsFragment.this, this.f18469i, this.f18470j.getLogLevel(), new a(DeveloperToolsFragment.this.m19142R()), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m19187a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$t */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5228t extends Lambda implements InterfaceC10177a<Unit> {
        public C5228t() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsFragment.this.logsExport.m23380u();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$u */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5229u extends Lambda implements Function1<Boolean, Unit> {
        public C5229u() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19189a(boolean z9) {
            DeveloperToolsFragment.this.m19142R().m6058z(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m19189a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$v */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5230v extends Lambda implements InterfaceC10177a<Unit> {
        public C5230v() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DeveloperToolsFragment.this, C7990f.f27975l5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$w */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Landroid/view/View;", "<anonymous parameter 0>", "", "value", "Le7/E;", "a", "(Landroid/view/View;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5231w extends Lambda implements Function2<View, Boolean, Unit> {
        public C5231w() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m19190a(View view, boolean z9) {
            Intrinsics3.m34267g(view, "<anonymous parameter 0>");
            DeveloperToolsFragment.this.m19142R().m6054v(z9);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Boolean bool) {
            m19190a(view, bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$x */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5232x extends Lambda implements InterfaceC10177a<Unit> {
        public C5232x() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsFragment developerToolsFragment = DeveloperToolsFragment.this;
            RelatedToImportExportSettingsExtensions8.m15342o(developerToolsFragment, developerToolsFragment, 2610);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$y */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5233y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$y$a */
        /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements InterfaceC10177a<String> {
            public a(Object obj) {
                super(0, obj, DeveloperToolsViewModel.class, "generateFileNameToExport", "generateFileNameToExport()Ljava/lang/String;", 0);
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return ((DeveloperToolsViewModel) this.receiver).m6043j();
            }
        }

        public C5233y() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DeveloperToolsFragment developerToolsFragment = DeveloperToolsFragment.this;
            RelatedToImportExportSettingsExtensions8.m15341n(developerToolsFragment, developerToolsFragment, 1910, new a(DeveloperToolsFragment.this.m19142R()));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.DeveloperToolsFragment$z */
    /* JADX INFO: compiled from: DeveloperToolsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5234z extends Lambda implements InterfaceC10177a<Unit> {
        public C5234z() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = DeveloperToolsFragment.this.getContext();
            Bundle bundle = new Bundle();
            bundle.putSerializable("navigate strategy", MainActivity.EnumC4569b.Direct);
            Unit unit = Unit.f31232a;
            Navigation2.m29032x(navigation2, context, AssistantActivity.class, bundle, null, null, 0, 56, null);
        }
    }

    public DeveloperToolsFragment() {
        C5201a0 c5201a0 = new C5201a0(null);
        C5203b0 c5203b0 = new C5203b0(this);
        Lazy7 lazy7 = Lazy7.NONE;
        Lazy5 lazy5M27661a = LazyJVM.m27661a(lazy7, new C5205c0(c5203b0));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(DeveloperToolsViewModel.class), new C5207d0(lazy5M27661a), new C5209e0(null, lazy5M27661a), c5201a0);
        C5211f0 c5211f0 = new C5211f0(null);
        Lazy5 lazy5M27661a2 = LazyJVM.m27661a(lazy7, new C5215h0(new C5213g0(this)));
        this.importViewModel = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ImportViewModel.class), new C5217i0(lazy5M27661a2), new C5199Z(null, lazy5M27661a2), c5211f0);
        DI di = DI.f41138a;
        this.localizationManager = LazyJVM.m27662b(new C5197X(null));
        this.fsAdapter = LazyJVM.m27662b(new C5198Y(null));
        this.logsExport = new FileExportFlow(this, Kind.b.f39122i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final LocalizationManager m19136Q() {
        return (LocalizationManager) this.localizationManager.getValue();
    }

    /* JADX INFO: renamed from: S */
    public static final ExportViewModel m19137S(Lazy5<ExportViewModel> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final RecyclerAssistant m19138U(View view, OptionalHolder<DeveloperToolsViewModel.Configuration> holder) {
        return LinearRecyclerPackager2.m8585c(view, C7990f.f27788U7, null, new C5194U(holder, this), 4, null);
    }

    /* JADX INFO: renamed from: N */
    public final List<AbstractC1350S<?>> m19139N(DeveloperToolsViewModel.Configuration configuration) {
        FragmentActivity activity = getActivity();
        return activity == null ? Collections4.m28624m() : Collections4.m28627p(new C5204c(this, C7996l.f30491tz, new C5224p()), new C5204c(this, C7996l.f29933gz, new C5234z()), new C5204c(this, C7996l.f30233nz, new C5174A()), new C5206d(this, configuration.getUserFiltersEnabled(), C7996l.f30577vz, new C5175B(), new C5176C()), new C5206d(this, configuration.getAdBlockingEnabled(), C7996l.f29847ez, new C5177D(), new C5178E()), new C5206d(this, configuration.getTrackingProtectionEnabled(), C7996l.f30534uz, new C5179F(), new C5180G()), new C5206d(this, configuration.getAnnoyancesEnabled(), C7996l.f29890fz, new C5210f(), new C5212g(configuration, this, activity)), new C5206d(this, configuration.getDnsProtectionEnabled(), C7996l.f30061jz, new C5214h(), new C5216i()), new C5206d(this, configuration.getDnsFilteringEnabled(), C7996l.f30018iz, new C5218j(), new C5219k()), new C5206d(this, configuration.getDnsUserFiltersEnabled(), C7996l.f30104kz, new C5220l(), new C5221m()), new C5206d(this, configuration.getFirewallEnabled(), C7996l.f30276oz, new C5222n(), new C5223o(configuration, this)), new C5206d(this, configuration.getExtensionsEnabled(), C7996l.f30620wz, new C5225q(), new C5226r(configuration, this)), new C5202b(this, C7996l.f30405rz, configuration.getLogLevel(), new C5227s(activity, configuration)), new C5204c(this, C7996l.f30147lz, new C5228t()), new C5208e(this, configuration.getWriteHar(), C7996l.f29976hz, new C5229u()), new C5206d(this, configuration.getProxyEnabled(), C7996l.f30448sz, new C5230v(), new C5231w()), new C5204c(this, C7996l.f30319pz, new C5232x()), new C5204c(this, C7996l.f30190mz, new C5233y()));
    }

    /* JADX INFO: renamed from: O */
    public final InterfaceC9494c m19140O() {
        return (InterfaceC9494c) this.fsAdapter.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final ImportViewModel m19141P() {
        return (ImportViewModel) this.importViewModel.getValue();
    }

    /* JADX INFO: renamed from: R */
    public final DeveloperToolsViewModel m19142R() {
        return (DeveloperToolsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: T */
    public final void m19143T() {
        FragmentActivity activity;
        if (m19141P().m8509j0() || (activity = getActivity()) == null) {
            return;
        }
        ImportState importStateM8485L = m19141P().m8485L();
        if (importStateM8485L.getNeedsDialogResume() && importStateM8485L.getDataForImport() != null) {
            ImportViewModel importViewModelM19141P = m19141P();
            DataForImport dataForImport = importStateM8485L.getDataForImport();
            Intrinsics3.m34264d(dataForImport);
            RelatedToImportExportSettingsExtensions8.m15339l(this, activity, importViewModelM19141P, dataForImport.getUri(), new C5191R(this), null);
            return;
        }
        PendingImport pendingImport = this.savedPendingImport;
        if (pendingImport == null) {
            return;
        }
        if ((importStateM8485L.getUi() instanceof ImportUiState4.l) && importStateM8485L.getDataForImport() == null) {
            RelatedToImportExportSettingsExtensions8.m15339l(this, activity, m19141P(), null, new C5192S(this), pendingImport);
        } else {
            this.savedPendingImport = null;
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m19144V(String privacyUrl, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m680d(this, activity, sourceView, privacyUrl, new C5195V(sourceView), new C5196W(), null, 32, null);
    }

    /* JADX INFO: renamed from: W */
    public final void m19145W(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m678b(this, activity, sourceView, 0, 0, 0, null, 60, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        super.onActivityResult(requestCode, resultCode, data);
        FragmentActivity activity = getActivity();
        if (activity == null || resultCode != -1 || data == null || (data2 = data.getData()) == null) {
            return;
        }
        if (requestCode != 1910) {
            if (requestCode != 2610) {
                return;
            }
            RelatedToImportExportSettingsExtensions8.m15339l(this, activity, m19141P(), data2, new C5187N(this), null);
            return;
        }
        C5181H c5181h = new C5181H(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5183J(new C5182I(this)));
        Lazy5 lazy5CreateViewModelLazy = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ExportViewModel.class), new C5184K(lazy5M27661a), new C5185L(null, lazy5M27661a), c5181h);
        String strMo9408e = m19140O().mo9408e(data2);
        if (strMo9408e == null) {
            return;
        }
        RelatedToImportExportSettingsExtensions8.m15338k(this, activity, m19137S(lazy5CreateViewModelLazy), data2, new C5186M(this), strMo9408e);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.savedPendingImport = savedInstanceState != null ? PendingImport.INSTANCE.m9181a(savedInstanceState) : null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28142B0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.assistant = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        View view;
        Intrinsics3.m34267g(permissions, "permissions");
        Intrinsics3.m34267g(grantResults, "grantResults");
        FragmentActivity activity = getActivity();
        if (activity == null || (view = getView()) == null) {
            return;
        }
        if (requestCode == 1910 || requestCode == 2610) {
            RelatedToImportExportSettingsExtensions8.m15335h(this, activity, this, view, 2610, 1910, requestCode, grantResults, new C5188O(m19142R()));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m19142R().m6045l();
        m19143T();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics3.m34267g(outState, "outState");
        super.onSaveInstanceState(outState);
        ImportState importStateM8485L = m19141P().m8485L();
        ImportUiState5 pendingSettingsCheck = importStateM8485L.getPendingSettingsCheck();
        DataForImport dataForImport = importStateM8485L.getDataForImport();
        PendingImport pendingImport = (!importStateM8485L.getNeedsDialogResume() || pendingSettingsCheck == null || dataForImport == null) ? this.savedPendingImport : new PendingImport(importStateM8485L.m9160d(), pendingSettingsCheck, dataForImport.getUri(), dataForImport.m9137d());
        if (pendingImport != null) {
            pendingImport.m9180e(outState);
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5)))));
        RealTimeLiveData<OptionalHolder<DeveloperToolsViewModel.Configuration>> realTimeLiveDataM6044k = m19142R().m6044k();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6044k.observe(viewLifecycleOwner, new C5193T(new C5189P(view)));
        ImportViewModel importViewModelM19141P = m19141P();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        importViewModelM19141P.m7886i(LifecycleOwnerExtensions2.m24001a(viewLifecycleOwner2), new C5190Q());
        if (m19141P().m8485L().getDataForImport() == null) {
            m19141P().m7887j();
        }
    }
}
