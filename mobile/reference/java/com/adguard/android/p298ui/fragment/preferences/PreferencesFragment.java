package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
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
import com.adguard.android.p298ui.activity.OnboardingActivity;
import com.adguard.android.p298ui.fragment.preferences.PreferencesFragment;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingDisplayStrategy;
import com.adguard.android.storage.Theme;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.LifecycleOwnerExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p023C2.LocaleSwitchAssistant3;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p033D2.MobileThemeChange;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p132N1.ChangeThemeSupportActivity2;
import p133N2.ExportViewModel;
import p133N2.ImportViewModel;
import p139N8.StringsJVM;
import p143O2.DataForImport;
import p143O2.ImportState;
import p143O2.ImportUiState4;
import p143O2.ImportUiState5;
import p143O2.PendingImport;
import p173R2.SettingsSearchViewModel;
import p225W4.VisibilityExtensions;
import p255Z4.NavigationFragment;
import p255Z4.NavigationTelemetryTrackingFragment;
import p262a1.SettingsManager;
import p266a5.Snack;
import p278b2.RelatedToHttpsFiltering;
import p278b2.RelatedToHttpsFilteringExtension;
import p278b2.RelatedToImportExportSettings;
import p278b2.RelatedToImportExportSettingsExtensions8;
import p278b2.RelatedToWatchdog;
import p315e.C7986b;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7.Sets2;
import p334f7._Collections;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p397l4.InterfaceC9494c;
import p407m3.Bus;
import p439p2.SettingFlowsImpl;
import p450q2.SearchableSetting;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p494u2.RelatedToAnnoyanceFiltersConsent;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventName2;
import p544z.EventRefererPage;
import p554I2.PreferencesViewModel;
import p557N4.AbstractC1350S;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RVFastScroller;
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
import p570o2.EntityAdapter;
import p570o2.FragmentSettingHost;
import p570o2.SettingCategories;

/* JADX INFO: compiled from: PreferencesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0080\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u0089\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005:\b\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001B\u0007¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u0013*\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u0014*\u00020\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u0007J!\u0010#\u001a\u00020\u001d2\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010&\u001a\u00020\u001d2\u0006\u0010\"\u001a\u00020!2\u0006\u0010%\u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010*\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b*\u0010+J-\u00100\u001a\u0004\u0018\u00010\u001f2\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b0\u00101J!\u00103\u001a\u00020\u001d2\u0006\u00102\u001a\u00020\u001f2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u0019\u00108\u001a\u00020\u001d2\b\u0010)\u001a\u0004\u0018\u00010(H\u0016¢\u0006\u0004\b8\u0010+J\u000f\u00109\u001a\u00020\u001dH\u0016¢\u0006\u0004\b9\u0010\u0007J\u000f\u0010:\u001a\u00020\u0018H\u0016¢\u0006\u0004\b:\u0010;J\u000f\u0010<\u001a\u00020\u001dH\u0016¢\u0006\u0004\b<\u0010\u0007J\u0017\u0010>\u001a\u00020\u001d2\u0006\u0010=\u001a\u00020(H\u0016¢\u0006\u0004\b>\u0010+J)\u0010C\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\b2\u0006\u0010@\u001a\u00020\b2\b\u0010B\u001a\u0004\u0018\u00010AH\u0016¢\u0006\u0004\bC\u0010DJ-\u0010J\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\b2\f\u0010G\u001a\b\u0012\u0004\u0012\u00020F0E2\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KR\u0014\u0010O\u001a\u00020L8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001b\u0010U\u001a\u00020P8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010TR\u001b\u0010Z\u001a\u00020V8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010R\u001a\u0004\bX\u0010YR\u001b\u0010_\u001a\u00020[8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010R\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010R\u001a\u0004\bb\u0010cR\u001b\u0010i\u001a\u00020e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bf\u0010R\u001a\u0004\bg\u0010hR\u001b\u0010n\u001a\u00020j8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010R\u001a\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020o8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bp\u0010R\u001a\u0004\bq\u0010rR\u0018\u0010w\u001a\u0004\u0018\u00010t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010vR\u0018\u0010z\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010yR\u0018\u0010~\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010}R\u0018\u0010\u007f\u001a\u0004\u0018\u00010{8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010}R\u0018\u0010\u0081\u0001\u001a\u00020F8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bS\u0010\u0080\u0001R\u0019\u0010\u0084\u0001\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0018\u0010\u0088\u0001\u001a\u00030\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u0090\u0001²\u0006\u000e\u0010\u008f\u0001\u001a\u00030\u008e\u00018\nX\u008a\u0084\u0002"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment;", "LZ4/m;", "Lb2/w;", "Lu2/f;", "Lb2/s;", "Lb2/m0;", "<init>", "()V", "", "N", "()I", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LR2/c$b;", "holder", "LN4/Q;", "a0", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "", "LN4/S;", "d0", "(LR2/c$b;)Ljava/util/List;", "Lq2/c;", "", "V", "(Lq2/c;)Z", "c0", "(Lq2/c;)LN4/S;", "Le7/E;", "X", "Landroid/view/View;", "option", "LI2/P$a;", "configuration", "Y", "(Landroid/view/View;LI2/P$a;)V", "sourceView", "b0", "(LI2/P$a;Landroid/view/View;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "O", "()Lz/e;", "onViewStateRestored", "onResume", "v", "()Z", "onDestroyView", "outState", "onSaveInstanceState", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "Lo2/u;", "k", "Lo2/u;", "catalogHost", "Lm3/e;", "l", "Le7/g;", "w", "()Lm3/e;", "bus", "La1/a;", "m", "T", "()La1/a;", "settingsManager", "Ll4/c;", "n", "P", "()Ll4/c;", "fsAdapter", "LC2/c;", "o", "R", "()LC2/c;", "localeSwitchAssistant", "LI2/P;", "p", "U", "()LI2/P;", "vm", "LR2/c;", "q", "S", "()LR2/c;", "searchVm", "LN2/b;", "r", "Q", "()LN2/b;", "importViewModel", "LO2/l;", "s", "LO2/l;", "savedPendingImport", "t", "LN4/Q;", "recyclerAssistant", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "u", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "collapsedSearchView", "Ljava/lang/String;", "searchQuery", "x", "I", "searchSelection", "Lg5/q;", "y", "Lg5/q;", "softInputModeAssistant", "z", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "LN2/a;", "expVm", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PreferencesFragment extends NavigationTelemetryTrackingFragment implements RelatedToImportExportSettings, RelatedToAnnoyanceFiltersConsent, RelatedToHttpsFiltering, RelatedToWatchdog {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final FragmentSettingHost catalogHost = new FragmentSettingHost(this, new SettingFlowsImpl(this), mo9433c(), new C5351e());

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 fsAdapter;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 localeSwitchAssistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 searchVm;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 importViewModel;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public PendingImport savedPendingImport;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ConstructLEIT collapsedSearchView;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public String searchQuery;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public int searchSelection;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$A */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5328A extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18818e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5328A(String str) {
            super(0);
            this.f18818e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f18818e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$B */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5329B extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18819e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5329B(String str) {
            super(0);
            this.f18819e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f18819e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$C */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5330C extends Lambda implements InterfaceC10177a<InterfaceC9494c> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18820e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5330C(String str) {
            super(0);
            this.f18820e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, l4.c] */
        @Override // p488t7.InterfaceC10177a
        public final InterfaceC9494c invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(InterfaceC9494c.class), this.f18820e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$D */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5331D extends Lambda implements InterfaceC10177a<LocaleSwitchAssistant3> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18821e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5331D(String str) {
            super(0);
            this.f18821e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [C2.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final LocaleSwitchAssistant3 invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(LocaleSwitchAssistant3.class), this.f18821e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$E */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5332E extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18822e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18823i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5332E(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18822e = interfaceC10177a;
            this.f18823i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18822e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18823i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$F */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5333F extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18824e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5333F(String str) {
            super(0);
            this.f18824e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18824e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$G */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5334G extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18825e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5334G(Fragment fragment) {
            super(0);
            this.f18825e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18825e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$H */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5335H extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18826e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5335H(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18826e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18826e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$I */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5336I extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18827e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5336I(Lazy5 lazy5) {
            super(0);
            this.f18827e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18827e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$J */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5337J extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18828e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18829i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5337J(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18828e = interfaceC10177a;
            this.f18829i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18828e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18829i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$K */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5338K extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18830e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5338K(String str) {
            super(0);
            this.f18830e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18830e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$L */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5339L extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18831e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5339L(Fragment fragment) {
            super(0);
            this.f18831e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18831e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$M */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5340M extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18832e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5340M(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18832e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18832e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$N */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5341N extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18833e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5341N(Lazy5 lazy5) {
            super(0);
            this.f18833e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18833e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$O */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5342O extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18834e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18835i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5342O(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18834e = interfaceC10177a;
            this.f18835i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18834e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18835i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$P */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5343P extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18836e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5343P(String str) {
            super(0);
            this.f18836e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18836e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$Q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5344Q extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18837e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5344Q(Fragment fragment) {
            super(0);
            this.f18837e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18837e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$R */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5345R extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18838e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5345R(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18838e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18838e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$S */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5346S extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18839e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5346S(Lazy5 lazy5) {
            super(0);
            this.f18839e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18839e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$b */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000f\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0017R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001e\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$b;", "", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "collapsingView", "Lkotlin/Function0;", "", "listIsEmpty", "<init>", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;Lt7/a;)V", "", "height", "Le7/E;", "b", "(I)V", "", "percentage", "a", "(D)V", "c", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "Lt7/a;", DateTokenConverter.CONVERTER_KEY, "I", "keyboardHeight", "e", "D", "appBarPercentage", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5348b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final RecyclerView recyclerView;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final CollapsingView collapsingView;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final InterfaceC10177a<Boolean> listIsEmpty;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public int keyboardHeight;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public double appBarPercentage;

        public C5348b(RecyclerView recyclerView, CollapsingView collapsingView, InterfaceC10177a<Boolean> listIsEmpty) {
            Intrinsics3.m34267g(recyclerView, "recyclerView");
            Intrinsics3.m34267g(collapsingView, "collapsingView");
            Intrinsics3.m34267g(listIsEmpty, "listIsEmpty");
            this.recyclerView = recyclerView;
            this.collapsingView = collapsingView;
            this.listIsEmpty = listIsEmpty;
            this.appBarPercentage = 1.0d;
        }

        /* JADX INFO: renamed from: a */
        public final void m19476a(double percentage) {
            this.appBarPercentage = percentage;
            m19478c();
        }

        /* JADX INFO: renamed from: b */
        public final void m19477b(int height) {
            this.keyboardHeight = height;
            m19478c();
        }

        /* JADX INFO: renamed from: c */
        public final void m19478c() {
            int height;
            if (this.listIsEmpty.invoke().booleanValue()) {
                height = this.collapsingView.getHeight() > 0 ? this.keyboardHeight + ((int) (((double) this.collapsingView.getHeight()) * (1.0d - this.appBarPercentage))) : this.recyclerView.getPaddingBottom();
            } else {
                height = this.keyboardHeight;
            }
            if (this.recyclerView.getPaddingBottom() != height) {
                this.recyclerView.setPadding(0, 0, 0, height);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$c */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$c;", "LN4/S;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5349c extends AbstractC1350S<C5349c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$c$a */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f18845e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m19479a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19479a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$c$b */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$c;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5349c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f18846e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5349c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$c$c */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$c;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5349c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f18847e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5349c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5349c() {
            super(C7991g.f28397o4, a.f18845e, null, b.f18846e, c.f18847e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$d */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\r\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$d;", "LN4/S;", "", "categoryId", "title", "summary", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "g", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "h", "k", "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5350d extends AbstractC1350S<C5350d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String categoryId;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String title;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String summary;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$a */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18851e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f18852i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2) {
                super(3);
                this.f18851e = str;
                this.f18852i = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m19485a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ((TextView) view.findViewById(C7990f.f28133z9)).setText(this.f18851e);
                View viewFindViewById = view.findViewById(C7990f.f27990m9);
                String str = this.f18852i;
                TextView textView = (TextView) viewFindViewById;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                textView.setTextColor(ColorExtensions.m40365a(context, C7986b.f27271E));
                textView.setText(str);
                Intrinsics3.m34264d(textView);
                if (str == null) {
                    VisibilityExtensions.m13035b(textView, false, 1, null);
                } else {
                    VisibilityExtensions.m13036c(textView);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19485a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$b */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$d;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5350d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18853e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f18853e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5350d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f18853e, it.getCategoryId()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$d$c */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$d;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/PreferencesFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5350d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18854e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f18855i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, String str2) {
                super(1);
                this.f18854e = str;
                this.f18855i = str2;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5350d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f18854e, it.getTitle()) && Intrinsics3.m34262b(this.f18855i, it.getSummary()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5350d(String categoryId, String title, String str) {
            super(C7991g.f28411q4, new a(title, str), null, new b(categoryId), new c(title, str), false, 36, null);
            Intrinsics3.m34267g(categoryId, "categoryId");
            Intrinsics3.m34267g(title, "title");
            this.categoryId = categoryId;
            this.title = title;
            this.summary = str;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getCategoryId() {
            return this.categoryId;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$e */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "destination", "Landroid/os/Bundle;", "arguments", "Le7/E;", "a", "(ILandroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5351e extends Lambda implements Function2<Integer, Bundle, Unit> {
        public C5351e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m19488a(int i10, Bundle bundle) {
            NavDestination currentDestination;
            NavController navControllerM23994c = FragmentExtensions.m23994c(PreferencesFragment.this);
            if (navControllerM23994c == null || (currentDestination = navControllerM23994c.getCurrentDestination()) == null || currentDestination.getId() != i10) {
                PreferencesFragment.this.m14045o(i10, bundle);
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
            m19488a(num.intValue(), bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$f */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5352f extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18857e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5352f(String str) {
            super(0);
            this.f18857e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18857e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5353g extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18858e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5353g(Fragment fragment) {
            super(0);
            this.f18858e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18858e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5354h extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18859e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5354h(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18859e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18859e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5355i extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18860e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5355i(Lazy5 lazy5) {
            super(0);
            this.f18860e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18860e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5356j extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18861e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18862i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5356j(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18861e = interfaceC10177a;
            this.f18862i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18861e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18862i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$k */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5357k extends AdaptedFunctionReference implements Function1<Integer, Unit> {
        public C5357k(Object obj) {
            super(1, obj, PreferencesFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m19489a(int i10) {
            NavigationFragment.m14040p((PreferencesFragment) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m19489a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$l */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5358l extends AdaptedFunctionReference implements Function1<Integer, Unit> {
        public C5358l(Object obj) {
            super(1, obj, PreferencesFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m19490a(int i10) {
            NavigationFragment.m14040p((PreferencesFragment) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m19490a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$m */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5359m extends FunctionReferenceImpl implements InterfaceC10177a<String> {
        public C5359m(Object obj) {
            super(0, obj, PreferencesViewModel.class, "generateFileNameToExport", "generateFileNameToExport()Ljava/lang/String;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final String invoke() {
            return ((PreferencesViewModel) this.receiver).m5161F();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$o */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/P$a;", "configuration", "Le7/E;", "a", "(LI2/P$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5361o extends Lambda implements Function1<PreferencesViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f18865i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5361o(View view) {
            super(1);
            this.f18865i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m19492a(PreferencesViewModel.Configuration configuration) {
            Intrinsics3.m34267g(configuration, "configuration");
            PreferencesFragment.this.m19472Y(this.f18865i.findViewById(C7990f.f27944i7), configuration);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PreferencesViewModel.Configuration configuration) {
            m19492a(configuration);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$p */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5362p extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public C5362p(Object obj) {
            super(1, obj, C5348b.class, "onKeyboardHeightChanged", "onKeyboardHeightChanged(I)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m19493b(int i10) {
            ((C5348b) this.receiver).m19477b(i10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m19493b(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$q */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "percentage", "", "<anonymous parameter 1>", "Le7/E;", "a", "(DI)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5363q extends Lambda implements Function2<Double, Integer, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C5348b f18866e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5363q(C5348b c5348b) {
            super(2);
            this.f18866e = c5348b;
        }

        /* JADX INFO: renamed from: a */
        public final void m19494a(double d10, int i10) {
            this.f18866e.m19476a(d10);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Double d10, Integer num) {
            m19494a(d10.doubleValue(), num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$r */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LR2/c$b;", "holder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5364r extends Lambda implements Function1<OptionalHolder<SettingsSearchViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f18868i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ C5348b f18869j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f18870k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AnimationView f18871l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ CollapsingView f18872m;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$r$a */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CollapsingView f18873e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(CollapsingView collapsingView) {
                super(0);
                this.f18873e = collapsingView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f18873e.setExpanded(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5364r(RecyclerView recyclerView, C5348b c5348b, View view, AnimationView animationView, CollapsingView collapsingView) {
            super(1);
            this.f18868i = recyclerView;
            this.f18869j = c5348b;
            this.f18870k = view;
            this.f18871l = animationView;
            this.f18872m = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m19495a(OptionalHolder<SettingsSearchViewModel.Configuration> holder) {
            Intrinsics3.m34267g(holder, "holder");
            RecyclerAssistant recyclerAssistant = PreferencesFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                C5348b c5348b = this.f18869j;
                recyclerAssistant.m8658a();
                c5348b.m19478c();
                return;
            }
            PreferencesFragment preferencesFragment = PreferencesFragment.this;
            RecyclerView recyclerView = this.f18868i;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            preferencesFragment.recyclerAssistant = preferencesFragment.m19462a0(recyclerView, holder);
            this.f18869j.m19478c();
            RecyclerView recyclerView2 = this.f18868i;
            Intrinsics3.m34266f(recyclerView2, "$recyclerView");
            Context context = this.f18870k.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int iM40365a = ColorExtensions.m40365a(context, C7986b.f27305z);
            Context context2 = this.f18870k.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            new RVFastScroller(recyclerView2, iM40365a, ColorExtensions.m40365a(context2, C7986b.f27267A), new a(this.f18872m));
            Animation animation = Animation.f32811a;
            AnimationView preloader = this.f18871l;
            Intrinsics3.m34266f(preloader, "$preloader");
            Animation.m29564q(animation, preloader, new View[]{this.f18868i, this.f18872m}, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<SettingsSearchViewModel.Configuration> optionalHolder) {
            m19495a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$s */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LO2/j;", "state", "Le7/E;", "a", "(LO2/j;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5365s extends Lambda implements Function1<ImportState, Unit> {
        public C5365s() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m19496a(ImportState state) {
            Intrinsics3.m34267g(state, "state");
            if (state.getNeedsDialogResume()) {
                PreferencesFragment.this.m19460X();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ImportState importState) {
            m19496a(importState);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$t */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5366t extends Lambda implements InterfaceC10177a<Boolean> {
        public C5366t() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            SettingsSearchViewModel.Configuration configurationM1363a;
            OptionalHolder<SettingsSearchViewModel.Configuration> value = PreferencesFragment.this.m19469S().m10284m().getValue();
            List<SettingsSearchViewModel.c> listM10288a = (value == null || (configurationM1363a = value.m1363a()) == null) ? null : configurationM1363a.m10288a();
            return Boolean.valueOf(listM10288a == null || listM10288a.isEmpty());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$u */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5367u extends AdaptedFunctionReference implements Function1<Integer, Unit> {
        public C5367u(Object obj) {
            super(1, obj, PreferencesFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m19497a(int i10) {
            NavigationFragment.m14040p((PreferencesFragment) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m19497a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$v */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5368v extends AdaptedFunctionReference implements Function1<Integer, Unit> {
        public C5368v(Object obj) {
            super(1, obj, PreferencesFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: a */
        public final void m19498a(int i10) {
            NavigationFragment.m14040p((PreferencesFragment) this.f36714e, i10, null, 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m19498a(num.intValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$w */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5369w implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f18876a;

        public C5369w(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f18876a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f18876a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f18876a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5370x extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f18878i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ PreferencesViewModel.Configuration f18879j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$a */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PreferencesFragment f18880e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PreferencesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11233a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ PreferencesFragment f18881e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: PreferencesFragment.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public /* synthetic */ class C11234a extends FunctionReferenceImpl implements InterfaceC10177a<String> {
                    public C11234a(Object obj) {
                        super(0, obj, PreferencesViewModel.class, "generateFileNameToExport", "generateFileNameToExport()Ljava/lang/String;", 0);
                    }

                    @Override // p488t7.InterfaceC10177a
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final String invoke() {
                        return ((PreferencesViewModel) this.receiver).m5161F();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11233a(PreferencesFragment preferencesFragment) {
                    super(0);
                    this.f18881e = preferencesFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    PreferencesFragment preferencesFragment = this.f18881e;
                    RelatedToImportExportSettingsExtensions8.m15341n(preferencesFragment, preferencesFragment, 1910, new C11234a(this.f18881e.m19470U()));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PreferencesFragment preferencesFragment) {
                super(1);
                this.f18880e = preferencesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19500a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11233a(this.f18880e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19500a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$b */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PreferencesFragment f18882e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$b$a */
            /* JADX INFO: compiled from: PreferencesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ PreferencesFragment f18883e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PreferencesFragment preferencesFragment) {
                    super(0);
                    this.f18883e = preferencesFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    PreferencesFragment preferencesFragment = this.f18883e;
                    RelatedToImportExportSettingsExtensions8.m15342o(preferencesFragment, preferencesFragment, 2610);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(PreferencesFragment preferencesFragment) {
                super(1);
                this.f18882e = preferencesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19502a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f18882e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19502a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$c */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PreferencesFragment f18884e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$c$a */
            /* JADX INFO: compiled from: PreferencesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ PreferencesFragment f18885e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PreferencesFragment preferencesFragment) {
                    super(0);
                    this.f18885e = preferencesFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    String strM5169N = this.f18885e.m19470U().m5169N();
                    Navigation2 navigation2 = Navigation2.f32346a;
                    FragmentActivity fragmentActivityRequireActivity = this.f18885e.requireActivity();
                    Intrinsics3.m34266f(fragmentActivityRequireActivity, "requireActivity(...)");
                    navigation2.m29051r(fragmentActivityRequireActivity, strM5169N);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(PreferencesFragment preferencesFragment) {
                super(1);
                this.f18884e = preferencesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19503a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f18884e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19503a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$d */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PreferencesFragment f18886e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$d$a */
            /* JADX INFO: compiled from: PreferencesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ PreferencesFragment f18887e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PreferencesFragment preferencesFragment) {
                    super(0);
                    this.f18887e = preferencesFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f18887e.m19470U().m7880a(EventName2.OpenWizard, EventRefererPage.SettingsScreen);
                    Navigation2 navigation2 = Navigation2.f32346a;
                    FragmentActivity activity = this.f18887e.getActivity();
                    Bundle bundle = new Bundle();
                    bundle.putInt("display_strategy_code", OnboardingDisplayStrategy.Full.getCode());
                    bundle.putBoolean("navigated_from_preferences", true);
                    Unit unit = Unit.f31232a;
                    Navigation2.m29032x(navigation2, activity, OnboardingActivity.class, bundle, null, null, 0, 56, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(PreferencesFragment preferencesFragment) {
                super(1);
                this.f18886e = preferencesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19504a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f18886e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19504a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$e */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f18888e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PreferencesFragment f18889i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ PreferencesViewModel.Configuration f18890j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$x$e$a */
            /* JADX INFO: compiled from: PreferencesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ PreferencesFragment f18891e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ PreferencesViewModel.Configuration f18892i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ View f18893j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PreferencesFragment preferencesFragment, PreferencesViewModel.Configuration configuration, View view) {
                    super(0);
                    this.f18891e = preferencesFragment;
                    this.f18892i = configuration;
                    this.f18893j = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f18891e.m19473b0(this.f18892i, this.f18893j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(View view, PreferencesFragment preferencesFragment, PreferencesViewModel.Configuration configuration) {
                super(1);
                this.f18888e = view;
                this.f18889i = preferencesFragment;
                this.f18890j = configuration;
            }

            /* JADX INFO: renamed from: a */
            public final void m19505a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f18888e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new a(this.f18889i, this.f18890j, this.f18888e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19505a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5370x(View view, PreferencesViewModel.Configuration configuration) {
            super(1);
            this.f18878i = view;
            this.f18879j = configuration;
        }

        /* JADX INFO: renamed from: a */
        public final void m19499a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f27564A3, new a(PreferencesFragment.this));
            popup.m7708c(C7990f.f27841Z5, new b(PreferencesFragment.this));
            popup.m7708c(C7990f.f27701M8, new c(PreferencesFragment.this));
            popup.m7708c(C7990f.f28016p2, new d(PreferencesFragment.this));
            popup.m7708c(C7990f.f27989m8, new e(this.f18878i, PreferencesFragment.this, this.f18879j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m19499a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$y */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5371y extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<SettingsSearchViewModel.Configuration> f18894e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PreferencesFragment f18895i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$y$a */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<SettingsSearchViewModel.Configuration> f18896e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PreferencesFragment f18897i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<SettingsSearchViewModel.Configuration> optionalHolder, PreferencesFragment preferencesFragment) {
                super(1);
                this.f18896e = optionalHolder;
                this.f18897i = preferencesFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                SettingsSearchViewModel.Configuration configurationM1363a = this.f18896e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                List listM19475d0 = this.f18897i.m19475d0(configurationM1363a);
                if (listM19475d0.isEmpty()) {
                    listM19475d0 = CollectionsJVM.m28616e(new C5349c());
                }
                entities.addAll(listM19475d0);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$y$b */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f18898e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m19507a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(Collections4.m28627p(Reflection.m34216b(C5350d.class), Reflection.m34216b(C5349c.class)));
                divider.m8577d().m8766g(Collections4.m28627p(Reflection.m34216b(C5350d.class), Reflection.m34216b(C5349c.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m19507a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5371y(OptionalHolder<SettingsSearchViewModel.Configuration> optionalHolder, PreferencesFragment preferencesFragment) {
            super(1);
            this.f18894e = optionalHolder;
            this.f18895i = preferencesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19506a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f18894e, this.f18895i));
            linearRecycler.m8718q(b.f18898e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m19506a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$z */
    /* JADX INFO: compiled from: PreferencesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5372z extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PreferencesViewModel.Configuration f18900i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FragmentActivity f18901j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$z$a */
        /* JADX INFO: compiled from: PreferencesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PreferencesFragment f18902e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ PreferencesViewModel.Configuration f18903i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FragmentActivity f18904j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$z$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PreferencesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "c", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11235a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ PreferencesFragment f18905e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ PreferencesViewModel.Configuration f18906i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FragmentActivity f18907j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11235a(PreferencesFragment preferencesFragment, PreferencesViewModel.Configuration configuration, FragmentActivity fragmentActivity) {
                    super(1);
                    this.f18905e = preferencesFragment;
                    this.f18906i = configuration;
                    this.f18907j = fragmentActivity;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: d */
                public static final void m19512d(final PreferencesFragment this$0, final PreferencesViewModel.Configuration configuration, final FragmentActivity activity, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(configuration, "$configuration");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m19457R().m1090f(null);
                    this$0.m19470U().m5168M();
                    View view = this$0.getView();
                    if (view != null) {
                        view.postDelayed(new Runnable() { // from class: W1.S0
                            @Override // java.lang.Runnable
                            public final void run() {
                                PreferencesFragment.C5372z.a.C11235a.m19513e(this$0, configuration, activity);
                            }
                        }, 300L);
                    }
                    dialog.dismiss();
                    View view2 = this$0.getView();
                    if (view2 != null) {
                        ((Snack) new Snack(view2).m14362r(C7996l.f30440sr)).m14369y();
                    }
                }

                /* JADX INFO: renamed from: e */
                public static final void m19513e(PreferencesFragment this$0, PreferencesViewModel.Configuration configuration, FragmentActivity activity) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(configuration, "$configuration");
                    Intrinsics3.m34267g(activity, "$activity");
                    if (this$0.isAdded()) {
                        Theme themeMo14271e = this$0.m19458T().mo14271e();
                        boolean zMo14249J3 = this$0.m19458T().mo14249J3();
                        if (configuration.getCurrentTheme() == themeMo14271e && configuration.getCurrentHighContrastTheme() == zMo14249J3) {
                            return;
                        }
                        MobileThemeChange.m1678b(activity, this$0.m19458T().mo14271e(), zMo14249J3, configuration.getCurrentTheme(), configuration.getCurrentHighContrastTheme(), this$0.m19463w(), (96 & 32) != 0 ? null : Sets2.m28322e(ChangeThemeSupportActivity2.SlideWithLine), (96 & 64) != 0 ? null : null);
                    }
                }

                /* JADX INFO: renamed from: c */
                public final void m19514c(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f30354qr);
                    final PreferencesFragment preferencesFragment = this.f18905e;
                    final PreferencesViewModel.Configuration configuration = this.f18906i;
                    final FragmentActivity fragmentActivity = this.f18907j;
                    negative.m1757e(new DialogInterface.b() { // from class: W1.R0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            PreferencesFragment.C5372z.a.C11235a.m19512d(preferencesFragment, configuration, fragmentActivity, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19514c(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PreferencesFragment preferencesFragment, PreferencesViewModel.Configuration configuration, FragmentActivity fragmentActivity) {
                super(1);
                this.f18902e = preferencesFragment;
                this.f18903i = configuration;
                this.f18904j = fragmentActivity;
            }

            /* JADX INFO: renamed from: a */
            public final void m19509a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11235a(this.f18902e, this.f18903i, this.f18904j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19509a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5372z(PreferencesViewModel.Configuration configuration, FragmentActivity fragmentActivity) {
            super(1);
            this.f18900i = configuration;
            this.f18901j = fragmentActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m19508a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30397rr);
            defaultDialog.m1281o().m1315g(C7996l.f30311pr);
            defaultDialog.m1296A(new a(PreferencesFragment.this, this.f18900i, this.f18901j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19508a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    public PreferencesFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C5328A(null));
        this.settingsManager = LazyJVM.m27662b(new C5329B(null));
        this.fsAdapter = LazyJVM.m27662b(new C5330C(null));
        this.localeSwitchAssistant = LazyJVM.m27662b(new C5331D(null));
        C5338K c5338k = new C5338K(null);
        C5339L c5339l = new C5339L(this);
        Lazy7 lazy7 = Lazy7.NONE;
        Lazy5 lazy5M27661a = LazyJVM.m27661a(lazy7, new C5340M(c5339l));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(PreferencesViewModel.class), new C5341N(lazy5M27661a), new C5342O(null, lazy5M27661a), c5338k);
        C5343P c5343p = new C5343P(null);
        Lazy5 lazy5M27661a2 = LazyJVM.m27661a(lazy7, new C5345R(new C5344Q(this)));
        this.searchVm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(SettingsSearchViewModel.class), new C5346S(lazy5M27661a2), new C5332E(null, lazy5M27661a2), c5343p);
        C5333F c5333f = new C5333F(null);
        Lazy5 lazy5M27661a3 = LazyJVM.m27661a(lazy7, new C5335H(new C5334G(this)));
        this.importViewModel = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ImportViewModel.class), new C5336I(lazy5M27661a3), new C5337J(null, lazy5M27661a3), c5333f);
        this.searchQuery = "";
        this.searchSelection = -1;
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: P */
    private final InterfaceC9494c m19455P() {
        return (InterfaceC9494c) this.fsAdapter.getValue();
    }

    /* JADX INFO: renamed from: Q */
    private final ImportViewModel m19456Q() {
        return (ImportViewModel) this.importViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public final LocaleSwitchAssistant3 m19457R() {
        return (LocaleSwitchAssistant3) this.localeSwitchAssistant.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final SettingsManager m19458T() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: W */
    public static final ExportViewModel m19459W(Lazy5<ExportViewModel> lazy5) {
        return lazy5.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final void m19460X() {
        FragmentActivity activity;
        if (m19456Q().m8509j0() || (activity = getActivity()) == null) {
            return;
        }
        ImportState importStateM8485L = m19456Q().m8485L();
        if (importStateM8485L.getNeedsDialogResume() && importStateM8485L.getDataForImport() != null) {
            ImportViewModel importViewModelM19456Q = m19456Q();
            DataForImport dataForImport = importStateM8485L.getDataForImport();
            Intrinsics3.m34264d(dataForImport);
            RelatedToImportExportSettingsExtensions8.m15339l(this, activity, importViewModelM19456Q, dataForImport.getUri(), new C5367u(this), null);
            return;
        }
        PendingImport pendingImport = this.savedPendingImport;
        if (pendingImport == null) {
            return;
        }
        if ((importStateM8485L.getUi() instanceof ImportUiState4.l) && importStateM8485L.getDataForImport() == null) {
            RelatedToImportExportSettingsExtensions8.m15339l(this, activity, m19456Q(), null, new C5368v(this), pendingImport);
        } else {
            this.savedPendingImport = null;
        }
    }

    /* JADX INFO: renamed from: Z */
    public static final void m19461Z(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final RecyclerAssistant m19462a0(RecyclerView recyclerView, OptionalHolder<SettingsSearchViewModel.Configuration> holder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5371y(holder, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public final Bus m19463w() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: N */
    public final int m19467N() {
        Object next;
        ConstructLEIT constructLEIT = this.searchView;
        ConstructEditText editTextView = constructLEIT != null ? constructLEIT.getEditTextView() : null;
        ConstructLEIT constructLEIT2 = this.collapsedSearchView;
        List listM28629r = Collections4.m28629r(editTextView, constructLEIT2 != null ? constructLEIT2.getEditTextView() : null);
        Iterator it = listM28629r.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((ConstructEditText) next).hasFocus());
        ConstructEditText constructEditText = (ConstructEditText) next;
        if (constructEditText == null) {
            constructEditText = (ConstructEditText) _Collections.m28216n0(listM28629r);
        }
        if (constructEditText != null) {
            Integer numValueOf = Integer.valueOf(constructEditText.getSelectionEnd());
            Integer num = numValueOf.intValue() >= 0 ? numValueOf : null;
            if (num != null) {
                return num.intValue();
            }
        }
        return this.searchQuery.length();
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.SettingsScreen;
    }

    /* JADX INFO: renamed from: S */
    public final SettingsSearchViewModel m19469S() {
        return (SettingsSearchViewModel) this.searchVm.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final PreferencesViewModel m19470U() {
        return (PreferencesViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: V */
    public final boolean m19471V(SearchableSetting searchableSetting) {
        return Intrinsics3.m34262b(searchableSetting.getRow().getDescriptor().getCategory().getId(), SettingCategories.f38571a.m36172s().getId());
    }

    /* JADX INFO: renamed from: Y */
    public final void m19472Y(View option, PreferencesViewModel.Configuration configuration) {
        if (option == null) {
            return;
        }
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28490o, new C5370x(option, configuration));
        option.setOnClickListener(new View.OnClickListener() { // from class: W1.Q0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PreferencesFragment.m19461Z(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    public final void m19473b0(PreferencesViewModel.Configuration configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Reset to default dialog", null, sourceView, new C5372z(configuration, activity), 4, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final AbstractC1350S<?> m19474c0(SearchableSetting searchableSetting) {
        return EntityAdapter.m36059a(searchableSetting.getRow().getDescriptor(), this.catalogHost, searchableSetting.getRow().getSnapshot());
    }

    /* JADX INFO: renamed from: d0 */
    public final List<AbstractC1350S<?>> m19475d0(SettingsSearchViewModel.Configuration configuration) {
        AbstractC1350S<?> abstractC1350SM19474c0;
        if (!StringsJVM.m8997y(this.searchQuery)) {
            List<SettingsSearchViewModel.c> listM10288a = configuration.m10288a();
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM10288a, 10));
            for (SettingsSearchViewModel.c cVar : listM10288a) {
                if (cVar instanceof SettingsSearchViewModel.c.Category) {
                    SettingsSearchViewModel.c.Category category = (SettingsSearchViewModel.c.Category) cVar;
                    abstractC1350SM19474c0 = new C5350d(category.getId(), category.getTitle(), category.getSummary());
                } else {
                    if (!(cVar instanceof SettingsSearchViewModel.c.Row)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    abstractC1350SM19474c0 = m19474c0(((SettingsSearchViewModel.c.Row) cVar).getSetting());
                }
                arrayList.add(abstractC1350SM19474c0);
            }
            return arrayList;
        }
        List<SettingsSearchViewModel.c> listM10288a2 = configuration.m10288a();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listM10288a2) {
            if (obj instanceof SettingsSearchViewModel.c.Row) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj2 : arrayList2) {
            if (m19471V(((SettingsSearchViewModel.c.Row) obj2).getSetting())) {
                arrayList3.add(obj2);
            }
        }
        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(m19474c0(((SettingsSearchViewModel.c.Row) it.next()).getSetting()));
        }
        return arrayList4;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        String strMo9408e;
        super.onActivityResult(requestCode, resultCode, data);
        FragmentActivity activity = getActivity();
        if (activity == null || RelatedToHttpsFilteringExtension.m15318a(this, requestCode, resultCode) || data == null || (data2 = data.getData()) == null || (strMo9408e = m19455P().mo9408e(data2)) == null) {
            return;
        }
        if (requestCode != 1910) {
            if (requestCode != 2610) {
                return;
            }
            RelatedToImportExportSettingsExtensions8.m15339l(this, activity, m19456Q(), data2, new C5358l(this), null);
        } else {
            C5352f c5352f = new C5352f(null);
            Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5354h(new C5353g(this)));
            RelatedToImportExportSettingsExtensions8.m15338k(this, activity, m19459W(FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ExportViewModel.class), new C5355i(lazy5M27661a), new C5356j(null, lazy5M27661a), c5352f)), data2, new C5357k(this), strMo9408e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.savedPendingImport = savedInstanceState != null ? PendingImport.INSTANCE.m9181a(savedInstanceState) : null;
        String string = savedInstanceState != null ? savedInstanceState.getString("search_query") : null;
        if (string == null) {
            string = "";
        }
        if (!StringsJVM.m8997y(string)) {
            m19469S().m10285n(string);
        }
        this.searchQuery = string;
        this.searchSelection = savedInstanceState != null ? savedInstanceState.getInt("search_selection", -1) : -1;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28401p1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.recyclerAssistant = null;
        this.searchView = null;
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
        RelatedToImportExportSettingsExtensions8.m15335h(this, activity, this, view, 2610, 1910, requestCode, grantResults, new C5359m(m19470U()));
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m19460X();
        m19469S().m6017f();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle outState) {
        Intrinsics3.m34267g(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putString("search_query", this.searchQuery);
        outState.putInt("search_selection", m19467N());
        ImportState importStateM8485L = m19456Q().m8485L();
        ImportUiState5 pendingSettingsCheck = importStateM8485L.getPendingSettingsCheck();
        DataForImport dataForImport = importStateM8485L.getDataForImport();
        PendingImport pendingImport = (!importStateM8485L.getNeedsDialogResume() || pendingSettingsCheck == null || dataForImport == null) ? this.savedPendingImport : new PendingImport(importStateM8485L.m9160d(), pendingSettingsCheck, dataForImport.getUri(), dataForImport.m9137d());
        if (pendingImport != null) {
            pendingImport.m9180e(outState);
        }
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        ConstructLEIT constructLEIT;
        ConstructEditText editTextView;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        collapsingView.setExpanded(true);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        ConstructLEIT constructLEIT2 = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
        if (constructLEIT2 == null) {
            constructLEIT2 = null;
        } else if (!StringsJVM.m8997y(this.searchQuery)) {
            constructLEIT2.setText(this.searchQuery);
        }
        this.searchView = constructLEIT2;
        ConstructLEIT constructLEIT3 = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        if (constructLEIT3 != null) {
            VisibilityExtensions.m13035b(constructLEIT3, false, 1, null);
            constructLEIT = constructLEIT3;
        } else {
            constructLEIT = null;
        }
        this.collapsedSearchView = constructLEIT;
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        ConstructLEIT constructLEIT4 = this.searchView;
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT4, constructLEIT, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28132z8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        ConstructLEIT constructLEIT5 = this.searchView;
        if (constructLEIT5 != null && (editTextView = constructLEIT5.getEditTextView()) != null) {
            editTextView.addTextChangedListener(new C5360n());
        }
        RealTimeLiveData<PreferencesViewModel.Configuration> realTimeLiveDataM5162G = m19470U().m5162G();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5162G.observe(viewLifecycleOwner, new C5369w(new C5361o(view)));
        Intrinsics3.m34264d(recyclerView);
        Intrinsics3.m34264d(collapsingView);
        C5348b c5348b = new C5348b(recyclerView, collapsingView, new C5366t());
        this.softInputModeAssistant.m29084y(new C5362p(c5348b));
        collapsingView.m24224j(new C5363q(c5348b));
        RealTimeLiveData<OptionalHolder<SettingsSearchViewModel.Configuration>> realTimeLiveDataM10284m = m19469S().m10284m();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10284m.observe(viewLifecycleOwner2, new C5369w(new C5364r(recyclerView, c5348b, view, animationView, collapsingView)));
        ImportViewModel importViewModelM19456Q = m19456Q();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        importViewModelM19456Q.m7886i(LifecycleOwnerExtensions2.m24001a(viewLifecycleOwner3), new C5365s());
        if (m19456Q().m8485L().getDataForImport() == null) {
            m19456Q().m7887j();
        }
        m19470U().m5167L();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m19470U(), null, 1, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewStateRestored(Bundle savedInstanceState) {
        ConstructEditText editTextView;
        super.onViewStateRestored(savedInstanceState);
        if (StringsJVM.m8997y(this.searchQuery)) {
            return;
        }
        Integer numValueOf = Integer.valueOf(this.searchSelection);
        int iIntValue = numValueOf.intValue();
        if (iIntValue < 0 || iIntValue > this.searchQuery.length()) {
            numValueOf = null;
        }
        int iIntValue2 = numValueOf != null ? numValueOf.intValue() : this.searchQuery.length();
        ConstructLEIT constructLEIT = this.searchView;
        if (constructLEIT == null || (editTextView = constructLEIT.getEditTextView()) == null) {
            return;
        }
        editTextView.setSelection(iIntValue2);
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        ConstructLEIT constructLEIT = this.collapsedSearchView;
        boolean zM34262b = constructLEIT != null ? Intrinsics3.m34262b(constructLEIT.m24362t(), Boolean.TRUE) : false;
        ConstructLEIT constructLEIT2 = this.searchView;
        boolean zM34262b2 = constructLEIT2 != null ? Intrinsics3.m34262b(constructLEIT2.m24362t(), Boolean.TRUE) : false;
        if (zM34262b || zM34262b2) {
            return true;
        }
        return super.mo14048v();
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.PreferencesFragment$n */
    /* JADX INFO: compiled from: TextView.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011¸\u0006\u0000"}, m34209d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5360n implements TextWatcher {
        public C5360n() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
            PreferencesFragment preferencesFragment = PreferencesFragment.this;
            String string = text != null ? text.toString() : null;
            if (string == null) {
                string = "";
            }
            preferencesFragment.searchQuery = string;
            PreferencesFragment.this.m19469S().m10285n(PreferencesFragment.this.searchQuery);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }
    }
}
