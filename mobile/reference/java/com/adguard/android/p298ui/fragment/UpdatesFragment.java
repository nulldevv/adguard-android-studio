package com.adguard.android.p298ui.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.text.HtmlCompat;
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
import androidx.transition.AutoTransition;
import androidx.transition.Transition;
import androidx.transition.TransitionManager;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.extension.CharSequenceExtensions;
import com.adguard.android.p298ui.fragment.UpdatesFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p032D1.Configurations;
import p032D1.Links;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p057F6.AbstractMarkwonPlugin;
import p057F6.Markwon;
import p067G6.MarkwonTheme;
import p096J5.StateBox;
import p096J5.StateBoxBuilder;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.VisibilityExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p266a5.Snack2;
import p281b5.DefaultSnackbarWrapper;
import p281b5.ProgressSnackbarWrapper;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p334f7._Sets;
import p337g.StringExtenstions;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p359i.ApkDownloadingProgress;
import p359i.AppBackendUpdateInfo;
import p359i.ApplicationUpdateManager;
import p376j5.CustomizableLinkMovementMethod;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p442p5.EndImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p495u3.DataHashable;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventName2;
import p544z.EventRefererPage;
import p547z2.SerialSnackBundle;
import p547z2.SerialSnackHandler;
import p554I2.UpdatesViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: UpdatesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ö\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u008e\u00012\u00020\u0001:\b\u008f\u0001\u0090\u0001\u0091\u0001\u0092\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\bJ\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\bJ\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\bJ\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0017\u0010\bJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\bJ\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\bJ\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001a\u0010\bJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J\u000f\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001d\u0010\u0003J\u000f\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010\u0003J\u001f\u0010\"\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J;\u0010,\u001a\u00020'2\b\b\u0001\u0010%\u001a\u00020$2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020'0&2\b\b\u0002\u0010*\u001a\u00020)2\b\b\u0003\u0010+\u001a\u00020$H\u0002¢\u0006\u0004\b,\u0010-J\u001f\u00101\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020\u0004H\u0002¢\u0006\u0004\b1\u00102J\u001f\u00104\u001a\u00020\u00062\u0006\u00103\u001a\u00020$2\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b4\u00105J-\u0010;\u001a\u0004\u0018\u00010\u00042\u0006\u00107\u001a\u0002062\b\u00108\u001a\u0004\u0018\u00010\u00112\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b;\u0010<J!\u0010=\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00042\b\u0010:\u001a\u0004\u0018\u000109H\u0016¢\u0006\u0004\b=\u0010>J\u000f\u0010@\u001a\u00020?H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0003R\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001b\u0010N\u001a\u00020J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bK\u0010F\u001a\u0004\bL\u0010MR\u001b\u0010S\u001a\u00020O8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bP\u0010F\u001a\u0004\bQ\u0010RR\u001b\u0010X\u001a\u00020T8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010F\u001a\u0004\bV\u0010WR\u0016\u0010\\\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bZ\u0010[R\u0016\u0010^\u001a\u00020Y8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b]\u0010[R\u0016\u0010b\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b`\u0010aR\u0016\u0010d\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bc\u0010aR\u0016\u0010f\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\be\u0010aR\u0016\u0010h\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bg\u0010aR\u0016\u0010j\u001a\u00020_8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bi\u0010aR$\u0010p\u001a\u0010\u0012\u0004\u0012\u00020l\u0012\u0004\u0012\u00020m\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010oR$\u0010s\u001a\u0010\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020q\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010oR$\u0010v\u001a\u0010\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020t\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010oR$\u0010x\u001a\u0010\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020q\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010oR$\u0010z\u001a\u0010\u0012\u0004\u0012\u00020_\u0012\u0004\u0012\u00020q\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010oR\u0016\u0010}\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u0016\u0010\u007f\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010|R\u0018\u0010\u0081\u0001\u001a\u00020)8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010|R\u001c\u0010\u0085\u0001\u001a\u0005\u0018\u00010\u0082\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001c\u0010\u0089\u0001\u001a\u0005\u0018\u00010\u0086\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001c\u0010\u008d\u0001\u001a\u0005\u0018\u00010\u008a\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008b\u0001\u0010\u008c\u0001¨\u0006\u0093\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/UpdatesFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/View;", "option", "Le7/E;", "B0", "(Landroid/view/View;)V", "view", "LC5/b;", "LI2/d0$h;", "configuration", "E0", "(Landroid/view/View;LC5/b;)V", "p0", "v0", "Landroid/view/ViewGroup;", "rootView", "g0", "(Landroid/view/ViewGroup;)V", "A0", "D0", "y0", "z0", "w0", "F0", "q0", "t0", "u0", "r0", "s0", "Li/a$b$a;", "cause", "H0", "(Landroid/view/View;Li/a$b$a;)V", "", "plural", "", "", "updatedEntities", "", "expandedMessage", "zeroSizeStringRes", "k0", "(ILjava/util/List;ZI)Ljava/lang/String;", "Li/c;", "updateResponse", "sourceView", "G0", "(Li/c;Landroid/view/View;)V", "initialPercent", "o0", "(ILandroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "j0", "()Lz/e;", "onDestroyView", "onResume", "LD1/a;", "m", "Le7/g;", "i0", "()LD1/a;", "configurations", "LI2/d0;", "n", "n0", "()LI2/d0;", "vm", "LD1/h;", "o", "m0", "()LD1/h;", "links", "Li/d;", "p", "h0", "()Li/d;", "applicationUpdateManager", "Landroid/widget/Button;", "q", "Landroid/widget/Button;", "updateAppButton", "r", "checkUpdatesButton", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "s", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "updateApplicationView", "t", "updateFiltersView", "u", "updateSafebrowsingView", "v", "updateDnsFiltersView", "w", "updateExtensionsView", "LJ5/a;", "", "Lcom/adguard/android/ui/fragment/UpdatesFragment$a;", "x", "LJ5/a;", "applicationStateBox", "Lcom/adguard/android/ui/fragment/UpdatesFragment$d;", "y", "filtersStateBox", "Lcom/adguard/android/ui/fragment/UpdatesFragment$c;", "z", "safebrowsingStateBox", "A", "dnsFiltersStateBox", "B", "extensionsStateBox", "C", "Z", "updateFiltersViewExpanded", "D", "updateDnsFiltersViewExpanded", "E", "updateExtensionsViewExpanded", "Lz2/b;", "F", "Lz2/b;", "serialSnackHandler", "Lb5/b;", "G", "Lb5/b;", "progressSnackWrapper", "Lb5/a;", "H", "Lb5/a;", "snackWrapper", "I", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdatesFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public StateBox<ConstructITI, EnumC4753d> dnsFiltersStateBox;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public StateBox<ConstructITI, EnumC4753d> extensionsStateBox;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public boolean updateFiltersViewExpanded;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public boolean updateDnsFiltersViewExpanded;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public boolean updateExtensionsViewExpanded;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public SerialSnackHandler serialSnackHandler;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public ProgressSnackbarWrapper progressSnackWrapper;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public DefaultSnackbarWrapper snackWrapper;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 configurations;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 applicationUpdateManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public Button updateAppButton;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public Button checkUpdatesButton;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ConstructITI updateApplicationView;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public ConstructITI updateFiltersView;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ConstructITI updateSafebrowsingView;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ConstructITI updateDnsFiltersView;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public ConstructITI updateExtensionsView;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public StateBox<Object, EnumC4747a> applicationStateBox;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public StateBox<ConstructITI, EnumC4753d> filtersStateBox;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public StateBox<ConstructITI, EnumC4751c> safebrowsingStateBox;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$A */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4721A extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16835e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16836i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$A$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16837e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesFragment updatesFragment) {
                super(0);
                this.f16837e = updatesFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16837e.m17949n0().m5584M();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$A$b */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "expanded", "Landroid/text/SpannableString;", "a", "(Z)Landroid/text/SpannableString;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, SpannableString> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16838e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Map<String, Boolean> f16839i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdatesFragment updatesFragment, Map<String, Boolean> map) {
                super(1);
                this.f16838e = updatesFragment;
                this.f16839i = map;
            }

            /* JADX INFO: renamed from: a */
            public final SpannableString m17964a(boolean z9) {
                UpdatesFragment updatesFragment = this.f16838e;
                int i10 = C7996l.f30464tE;
                Map<String, Boolean> map = this.f16839i;
                ArrayList arrayList = new ArrayList(map.size());
                Iterator<Map.Entry<String, Boolean>> it = map.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add(it.next().getKey());
                }
                return StringExtenstions.m28754c(updatesFragment.m17948k0(i10, arrayList, z9, C7996l.f28893IE), this.f16838e.getActivity(), C7986b.f27274H);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ SpannableString invoke(Boolean bool) {
                return m17964a(bool.booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4721A(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16835e = view;
            this.f16836i = updatesFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17962c(UpdatesFragment this$0, ViewGroup rootView, ConstructITI it, Function1 summary, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(rootView, "$rootView");
            Intrinsics3.m34267g(it, "$it");
            Intrinsics3.m34267g(summary, "$summary");
            this$0.m17944g0(rootView);
            this$0.updateExtensionsViewExpanded = !this$0.updateExtensionsViewExpanded;
            it.setMiddleSummary((CharSequence) summary.invoke(Boolean.valueOf(this$0.updateExtensionsViewExpanded)));
        }

        /* JADX INFO: renamed from: b */
        public final void m17963b(final ConstructITI it) {
            Map<String, Boolean> mapM5614a;
            Intrinsics3.m34267g(it, "it");
            View view = this.f16835e;
            final ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16836i.m17944g0(viewGroup);
            UpdatesViewModel.e value = this.f16836i.m17949n0().m5602u().getValue();
            UpdatesViewModel.e.a aVar = value instanceof UpdatesViewModel.e.a ? (UpdatesViewModel.e.a) value : null;
            if (aVar == null || (mapM5614a = aVar.m5614a()) == null) {
                return;
            }
            final b bVar = new b(this.f16836i, mapM5614a);
            it.setMiddleSummary(bVar.invoke(Boolean.valueOf(this.f16836i.updateExtensionsViewExpanded)));
            StartImage.a.m37260a(it, C7989e.f27442c1, false, 2, null);
            EndImage.a.m37252a(it, C7989e.f27439b3, false, 2, null);
            it.setEndIconClickListener(new a(this.f16836i));
            final UpdatesFragment updatesFragment = this.f16836i;
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.T0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4721A.m17962c(updatesFragment, viewGroup, it, bVar, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17963b(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$B */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4722B extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16840e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16841i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4722B(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16840e = view;
            this.f16841i = updatesFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17966c(UpdatesFragment this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m14047s(new int[]{C7990f.f27909f5, C7990f.f27642H4}, C7990f.f27620F4, BundleExtensions.m39802h(BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()), C7990f.f27566A5));
        }

        /* JADX INFO: renamed from: b */
        public final void m17967b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16840e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16841i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f30378rE);
            StartImage.a.m37260a(it, C7989e.f27447d1, false, 2, null);
            it.setEndIconVisibility(8);
            final UpdatesFragment updatesFragment = this.f16841i;
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.U0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4722B.m17966c(updatesFragment, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17967b(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$E */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4725E extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16846e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16847i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$E$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "expanded", "Landroid/text/SpannableStringBuilder;", "a", "(Z)Landroid/text/SpannableStringBuilder;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, SpannableStringBuilder> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f16848e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UpdatesFragment f16849i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<String> f16850j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, UpdatesFragment updatesFragment, List<String> list2) {
                super(1);
                this.f16848e = list;
                this.f16849i = updatesFragment;
                this.f16850j = list2;
            }

            /* JADX INFO: renamed from: a */
            public final SpannableStringBuilder m17977a(boolean z9) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (!this.f16848e.isEmpty()) {
                    spannableStringBuilder.append((CharSequence) UpdatesFragment.m17934l0(this.f16849i, C7996l.f30636xE, this.f16848e, z9, 0, 8, null));
                }
                if (!this.f16850j.isEmpty()) {
                    Intrinsics3.m34266f(spannableStringBuilder.append('\n'), "append(...)");
                    spannableStringBuilder.append((CharSequence) StringExtenstions.m28754c(this.f16849i.m17948k0(C7996l.f30679yE, this.f16850j, z9, C7996l.f28893IE), this.f16849i.getActivity(), C7986b.f27274H));
                }
                return spannableStringBuilder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ SpannableStringBuilder invoke(Boolean bool) {
                return m17977a(bool.booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4725E(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16846e = view;
            this.f16847i = updatesFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17975c(UpdatesFragment this$0, ViewGroup rootView, ConstructITI it, Function1 summary, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(rootView, "$rootView");
            Intrinsics3.m34267g(it, "$it");
            Intrinsics3.m34267g(summary, "$summary");
            this$0.m17944g0(rootView);
            this$0.updateFiltersViewExpanded = !this$0.updateFiltersViewExpanded;
            it.setMiddleSummary((CharSequence) summary.invoke(Boolean.valueOf(this$0.updateFiltersViewExpanded)));
        }

        /* JADX INFO: renamed from: b */
        public final void m17976b(final ConstructITI it) {
            List<Tuples<String, Boolean>> listM5617a;
            Intrinsics3.m34267g(it, "it");
            View view = this.f16846e;
            final ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16847i.m17944g0(viewGroup);
            UpdatesViewModel.f value = this.f16847i.m17949n0().m5605x().getValue();
            UpdatesViewModel.f.d dVar = value instanceof UpdatesViewModel.f.d ? (UpdatesViewModel.f.d) value : null;
            if (dVar == null || (listM5617a = dVar.m5617a()) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM5617a) {
                if (((Boolean) ((Tuples) obj).m27667d()).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Tuples) it2.next()).m27666c());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listM5617a) {
                if (!((Boolean) ((Tuples) obj2).m27667d()).booleanValue()) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add((String) ((Tuples) it3.next()).m27666c());
            }
            final a aVar = new a(arrayList2, this.f16847i, arrayList4);
            it.setMiddleSummary(aVar.invoke(Boolean.valueOf(this.f16847i.updateFiltersViewExpanded)));
            StartImage.a.m37260a(it, C7989e.f27363K0, false, 2, null);
            it.setEndIconVisibility(8);
            final UpdatesFragment updatesFragment = this.f16847i;
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.X0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4725E.m17975c(updatesFragment, viewGroup, it, aVar, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17976b(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$F */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4726F extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16851e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16852i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$F$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16853e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesFragment updatesFragment) {
                super(0);
                this.f16853e = updatesFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16853e.m17949n0().m5585N();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$F$b */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "expanded", "Landroid/text/SpannableString;", "a", "(Z)Landroid/text/SpannableString;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, SpannableString> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16854e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<Tuples<String, Boolean>> f16855i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdatesFragment updatesFragment, List<Tuples<String, Boolean>> list) {
                super(1);
                this.f16854e = updatesFragment;
                this.f16855i = list;
            }

            /* JADX INFO: renamed from: a */
            public final SpannableString m17981a(boolean z9) {
                UpdatesFragment updatesFragment = this.f16854e;
                int i10 = C7996l.f30679yE;
                List<Tuples<String, Boolean>> list = this.f16855i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Tuples) it.next()).m27666c());
                }
                return StringExtenstions.m28754c(updatesFragment.m17948k0(i10, arrayList, z9, C7996l.f28893IE), this.f16854e.getActivity(), C7986b.f27274H);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ SpannableString invoke(Boolean bool) {
                return m17981a(bool.booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4726F(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16851e = view;
            this.f16852i = updatesFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17979c(UpdatesFragment this$0, ViewGroup rootView, ConstructITI it, Function1 summary, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(rootView, "$rootView");
            Intrinsics3.m34267g(it, "$it");
            Intrinsics3.m34267g(summary, "$summary");
            this$0.m17944g0(rootView);
            this$0.updateFiltersViewExpanded = !this$0.updateFiltersViewExpanded;
            it.setMiddleSummary((CharSequence) summary.invoke(Boolean.valueOf(this$0.updateFiltersViewExpanded)));
        }

        /* JADX INFO: renamed from: b */
        public final void m17980b(final ConstructITI it) {
            List<Tuples<String, Boolean>> listM5616a;
            Intrinsics3.m34267g(it, "it");
            View view = this.f16851e;
            final ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16852i.m17944g0(viewGroup);
            UpdatesViewModel.f value = this.f16852i.m17949n0().m5605x().getValue();
            UpdatesViewModel.f.a aVar = value instanceof UpdatesViewModel.f.a ? (UpdatesViewModel.f.a) value : null;
            if (aVar == null || (listM5616a = aVar.m5616a()) == null) {
                return;
            }
            final b bVar = new b(this.f16852i, listM5616a);
            it.setMiddleSummary(bVar.invoke(Boolean.valueOf(this.f16852i.updateFiltersViewExpanded)));
            StartImage.a.m37260a(it, C7989e.f27442c1, false, 2, null);
            EndImage.a.m37252a(it, C7989e.f27439b3, false, 2, null);
            it.setEndIconClickListener(new a(this.f16852i));
            final UpdatesFragment updatesFragment = this.f16852i;
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.Y0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4726F.m17979c(updatesFragment, viewGroup, it, bVar, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17980b(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$G */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4727G extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16856e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16857i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4727G(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16856e = view;
            this.f16857i = updatesFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17983c(UpdatesFragment this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m14047s(new int[]{C7990f.f27909f5, C7990f.f27642H4}, C7990f.f27653I4, BundleExtensions.m39802h(BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()), C7990f.f27566A5));
        }

        /* JADX INFO: renamed from: b */
        public final void m17984b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16856e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16857i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f30593wE);
            StartImage.a.m37260a(it, C7989e.f27447d1, false, 2, null);
            it.setEndIconVisibility(8);
            final UpdatesFragment updatesFragment = this.f16857i;
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.Z0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4727G.m17983c(updatesFragment, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17984b(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$H */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4728H extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$H$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16859e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$H$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UpdatesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11141a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UpdatesFragment f16860e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11141a(UpdatesFragment updatesFragment) {
                    super(0);
                    this.f16860e = updatesFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f16860e.m17951p0();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesFragment updatesFragment) {
                super(1);
                this.f16859e = updatesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m17986a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11141a(this.f16859e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m17986a(popupItem);
                return Unit.f31232a;
            }
        }

        public C4728H() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17985a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f28043r7, new a(UpdatesFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m17985a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$K */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4731K extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16865e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16866i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4731K(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16865e = view;
            this.f16866i = updatesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m17993a(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16865e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16866i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f28851HE);
            StartImage.a.m37260a(it, C7989e.f27363K0, false, 2, null);
            it.setEndIconVisibility(8);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17993a(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$M */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4733M extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16870e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16871i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4733M(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16870e = view;
            this.f16871i = updatesFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17998c(UpdatesFragment this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m14047s(new int[]{C7990f.f27964k5}, C7990f.f28029q4, BundleExtensions.m39802h(BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()), C7990f.f27566A5));
        }

        /* JADX INFO: renamed from: b */
        public final void m17999b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16870e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16871i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f28808GE);
            StartImage.a.m37260a(it, C7989e.f27447d1, false, 2, null);
            it.setEndIconVisibility(8);
            final UpdatesFragment updatesFragment = this.f16871i;
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.d1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4733M.m17998c(updatesFragment, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17999b(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$N */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4734N extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16872e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16873i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4734N(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16872e = view;
            this.f16873i = updatesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m18000a(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View viewFindViewById = this.f16872e.findViewById(C7990f.f28066t8);
            Intrinsics3.m34264d(viewFindViewById);
            VisibilityExtensions.m13035b(viewFindViewById, false, 1, null);
            ConstructITI constructITI = this.f16873i.updateSafebrowsingView;
            if (constructITI == null) {
                Intrinsics3.m34284x("updateSafebrowsingView");
                constructITI = null;
            }
            VisibilityExtensions.m13035b(constructITI, false, 1, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m18000a(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$O */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4735O extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<UpdatesViewModel.h> f16874e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4735O(OptionalHolder<UpdatesViewModel.h> optionalHolder) {
            super(0);
            this.f16874e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            UpdatesViewModel.h hVarM1363a = this.f16874e.m1363a();
            boolean z9 = false;
            if (hVarM1363a != null && hVarM1363a.getIsNeedShowDisableShowFixAutoUpdatesSnack()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$P */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4736P extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C4736P(Object obj) {
            super(0, obj, UpdatesFragment.class, "navigateToPermissionAutoUpdateFilter", "navigateToPermissionAutoUpdateFilter()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((UpdatesFragment) this.receiver).m17951p0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$Q */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4737Q extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
        public C4737Q(Object obj) {
            super(0, obj, UpdatesFragment.class, "navigateToPermissionAutoUpdateFilter", "navigateToPermissionAutoUpdateFilter()V", 0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((UpdatesFragment) this.receiver).m17951p0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$R */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4738R extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C4738R f16875e = new C4738R();

        public C4738R() {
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

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$S */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4739S extends Lambda implements InterfaceC10177a<Unit> {
        public C4739S() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UpdatesFragment.this.m17949n0().m5589R(true);
            UpdatesFragment.this.m17949n0().m5579H();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$T */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4740T extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<UpdatesViewModel.h> f16877e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4740T(OptionalHolder<UpdatesViewModel.h> optionalHolder) {
            super(0);
            this.f16877e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            UpdatesViewModel.h hVarM1363a = this.f16877e.m1363a();
            boolean z9 = false;
            if (hVarM1363a != null && hVarM1363a.getIsNeedShowFixAutoUpdatesSnack()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$U */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4741U extends Lambda implements InterfaceC10177a<Unit> {
        public C4741U() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UpdatesFragment.this.m17949n0().m5590S(_Sets.m28330m(UpdatesFragment.this.m17949n0().m5572A(), "snack about updating filters"));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$V */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4742V extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C4742V f16879e = new C4742V();

        public C4742V() {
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

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$W */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4743W extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C4743W f16880e = new C4743W();

        public C4743W() {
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

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$X */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4744X extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C4744X f16881e = new C4744X();

        public C4744X() {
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

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$Y */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Li/a;", "it", "Le7/E;", "a", "(Li/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4745Y extends Lambda implements Function1<ApkDownloadingProgress, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f16883i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4745Y(View view) {
            super(1);
            this.f16883i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m18001a(ApkDownloadingProgress it) {
            Intrinsics3.m34267g(it, "it");
            Unit unit = null;
            if (it instanceof ApkDownloadingProgress.b) {
                ProgressSnackbarWrapper progressSnackbarWrapper = UpdatesFragment.this.progressSnackWrapper;
                if (progressSnackbarWrapper != null) {
                    progressSnackbarWrapper.m15549a();
                }
                UpdatesFragment.this.progressSnackWrapper = null;
                UpdatesFragment.this.m17943H0(this.f16883i, ((ApkDownloadingProgress.b) it).getCause());
                return;
            }
            if (it instanceof ApkDownloadingProgress.c) {
                ProgressSnackbarWrapper progressSnackbarWrapper2 = UpdatesFragment.this.progressSnackWrapper;
                if (progressSnackbarWrapper2 != null) {
                    progressSnackbarWrapper2.m15548f(((ApkDownloadingProgress.c) it).getProgress());
                    unit = Unit.f31232a;
                }
                if (unit == null) {
                    UpdatesFragment.this.m17950o0(((ApkDownloadingProgress.c) it).getProgress(), this.f16883i);
                    return;
                }
                return;
            }
            if ((it instanceof ApkDownloadingProgress.a) && this.f16883i.isAttachedToWindow()) {
                ProgressSnackbarWrapper progressSnackbarWrapper3 = UpdatesFragment.this.progressSnackWrapper;
                if (progressSnackbarWrapper3 != null) {
                    progressSnackbarWrapper3.m15549a();
                }
                UpdatesFragment.this.progressSnackWrapper = null;
                FragmentActivity activity = UpdatesFragment.this.getActivity();
                if (activity == null) {
                    return;
                }
                UpdatesFragment.this.m17949n0().m5576E(activity, ((ApkDownloadingProgress.a) it).getApkFileUri());
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ApkDownloadingProgress apkDownloadingProgress) {
            m18001a(apkDownloadingProgress);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$Z */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4746Z extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16884e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FragmentActivity f16885i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f16886j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$Z$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f16887e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f16887e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f28679DE;
                Object[] objArr = {this.f16887e};
                String string = null;
                if (i10 != 0) {
                    try {
                        string = context.getString(i10, Arrays.copyOf(objArr, 1));
                    } catch (Throwable unused) {
                    }
                }
                return string == null ? "" : string;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$Z$b */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FragmentActivity f16888e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f16889i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$Z$b$a */
            /* JADX INFO: compiled from: UpdatesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"com/adguard/android/ui/fragment/UpdatesFragment$Z$b$a", "LF6/a;", "LG6/c$a;", "builder", "Le7/E;", "c", "(LG6/c$a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class a extends AbstractMarkwonPlugin {
                @Override // p057F6.AbstractMarkwonPlugin, p057F6.MarkwonPlugin
                /* JADX INFO: renamed from: c */
                public void mo3200c(MarkwonTheme.a builder) {
                    Intrinsics3.m34267g(builder, "builder");
                    builder.m3885D(new float[]{1.5f, 1.17f, 1.0f, 0.83f, 0.67f, 0.5f});
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FragmentActivity fragmentActivity, String str) {
                super(1);
                this.f16888e = fragmentActivity;
                this.f16889i = str;
            }

            /* JADX INFO: renamed from: c */
            public static final void m18005c(FragmentActivity activity, String releaseNotes, View view, Dialog dialog) {
                Intrinsics3.m34267g(activity, "$activity");
                Intrinsics3.m34267g(releaseNotes, "$releaseNotes");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                TextView textView = (TextView) view.findViewById(C7990f.f28010o7);
                if (textView == null) {
                    return;
                }
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                Markwon markwonBuild = Markwon.m3211a(activity).mo3214a(new a()).build();
                textView.setText(markwonBuild.mo3213c(markwonBuild.mo3212b(releaseNotes)));
            }

            /* JADX INFO: renamed from: b */
            public final void m18006b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final FragmentActivity fragmentActivity = this.f16888e;
                final String str = this.f16889i;
                customView.m1806a(new ViewConfiguration() { // from class: P1.e1
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        UpdatesFragment.C4746Z.b.m18005c(fragmentActivity, str, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m18006b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$Z$c */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f16890e = new c();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$Z$c$a */
            /* JADX INFO: compiled from: UpdatesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "a", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f16891e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m18008a(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m18008a(buttons2);
                    return Unit.f31232a;
                }
            }

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m18007a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1773u(true);
                buttons.m1771q(a.f16891e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m18007a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4746Z(String str, FragmentActivity fragmentActivity, String str2) {
            super(1);
            this.f16884e = str;
            this.f16885i = fragmentActivity;
            this.f16886j = str2;
        }

        /* JADX INFO: renamed from: a */
        public final void m18002a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29806j(new a(this.f16884e));
            defaultDialog.m1298C(C7991g.f28186I, new b(this.f16885i, this.f16886j));
            defaultDialog.m1296A(c.f16890e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m18002a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$a */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/UpdatesFragment$a;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Latest", "Checking", "UpdateAvailable", "Error", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC4747a implements DataHashable {
        Latest,
        Checking,
        UpdateAvailable,
        Error;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC4747a> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$a0 */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4748a0 extends Lambda implements InterfaceC10177a<Configurations> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16892e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4748a0(String str) {
            super(0);
            this.f16892e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Configurations invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Configurations.class), this.f16892e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$b0 */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4750b0 extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16893e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4750b0(String str) {
            super(0);
            this.f16893e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f16893e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$c */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/UpdatesFragment$c;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Hidden", "Latest", "InProgress", "Updated", "Error", "NotAvailable", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC4751c implements DataHashable {
        Hidden,
        Latest,
        InProgress,
        Updated,
        Error,
        NotAvailable;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC4751c> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$c0 */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4752c0 extends Lambda implements InterfaceC10177a<ApplicationUpdateManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16894e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4752c0(String str) {
            super(0);
            this.f16894e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [i.d, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ApplicationUpdateManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ApplicationUpdateManager.class), this.f16894e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$d */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/UpdatesFragment$d;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Latest", "InProgress", "Updated", "Error", "NotAvailable", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC4753d implements DataHashable {
        Latest,
        InProgress,
        Updated,
        Error,
        NotAvailable;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC4753d> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$d0 */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4754d0 extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16895e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4754d0(String str) {
            super(0);
            this.f16895e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16895e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$e */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4755e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16896a;

        static {
            int[] iArr = new int[ApkDownloadingProgress.b.a.values().length];
            try {
                iArr[ApkDownloadingProgress.b.a.Canceled.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f16896a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$e0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4756e0 extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f16897e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4756e0(Fragment fragment) {
            super(0);
            this.f16897e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f16897e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$f */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4757f extends Lambda implements InterfaceC10177a<Unit> {
        public C4757f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UpdatesFragment.this.m17949n0().m5592U();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$f0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4758f0 extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16899e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4758f0(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f16899e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f16899e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$g */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/d0$a;", "it", "Le7/E;", "a", "(LI2/d0$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4759g extends Lambda implements Function1<UpdatesViewModel.a, Unit> {
        public C4759g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18009a(UpdatesViewModel.a it) {
            EnumC4747a enumC4747a;
            StateBox stateBox;
            Intrinsics3.m34267g(it, "it");
            if (Intrinsics3.m34262b(it, UpdatesViewModel.a.C10920a.f4558a)) {
                enumC4747a = EnumC4747a.Latest;
            } else if (Intrinsics3.m34262b(it, UpdatesViewModel.a.c.f4560a)) {
                enumC4747a = EnumC4747a.Checking;
            } else if (Intrinsics3.m34262b(it, UpdatesViewModel.a.b.f4559a)) {
                enumC4747a = EnumC4747a.Error;
            } else {
                if (!(it instanceof UpdatesViewModel.a.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                enumC4747a = EnumC4747a.UpdateAvailable;
            }
            StateBox stateBox2 = UpdatesFragment.this.applicationStateBox;
            if ((stateBox2 != null ? (EnumC4747a) stateBox2.m6854b() : null) == enumC4747a || (stateBox = UpdatesFragment.this.applicationStateBox) == null) {
                return;
            }
            stateBox.m6853a(enumC4747a);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdatesViewModel.a aVar) {
            m18009a(aVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$g0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4760g0 extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f16901e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4760g0(Lazy5 lazy5) {
            super(0);
            this.f16901e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f16901e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$h */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/d0$d;", "it", "Le7/E;", "a", "(LI2/d0$d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4761h extends Lambda implements Function1<UpdatesViewModel.d, Unit> {
        public C4761h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18010a(UpdatesViewModel.d it) {
            EnumC4753d enumC4753d;
            StateBox stateBox;
            Intrinsics3.m34267g(it, "it");
            if (Intrinsics3.m34262b(it, UpdatesViewModel.d.a.f4564a)) {
                enumC4753d = EnumC4753d.NotAvailable;
            } else if (Intrinsics3.m34262b(it, UpdatesViewModel.d.c.f4566a)) {
                enumC4753d = EnumC4753d.InProgress;
            } else if (it instanceof UpdatesViewModel.d.b) {
                enumC4753d = EnumC4753d.Error;
            } else {
                if (!(it instanceof UpdatesViewModel.d.C10921d)) {
                    throw new NoWhenBranchMatchedException();
                }
                enumC4753d = ((UpdatesViewModel.d.C10921d) it).m5613a().isEmpty() ? EnumC4753d.Latest : EnumC4753d.Updated;
            }
            StateBox stateBox2 = UpdatesFragment.this.dnsFiltersStateBox;
            if ((stateBox2 != null ? (EnumC4753d) stateBox2.m6854b() : null) == enumC4753d || (stateBox = UpdatesFragment.this.dnsFiltersStateBox) == null) {
                return;
            }
            stateBox.m6853a(enumC4753d);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdatesViewModel.d dVar) {
            m18010a(dVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$h0 */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4762h0 extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16903e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f16904i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4762h0(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f16903e = interfaceC10177a;
            this.f16904i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16903e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f16904i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$i */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/d0$e;", "it", "Le7/E;", "a", "(LI2/d0$e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4763i extends Lambda implements Function1<UpdatesViewModel.e, Unit> {
        public C4763i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18011a(UpdatesViewModel.e it) {
            EnumC4753d enumC4753d;
            StateBox stateBox;
            Intrinsics3.m34267g(it, "it");
            if (Intrinsics3.m34262b(it, UpdatesViewModel.e.b.f4569a)) {
                enumC4753d = EnumC4753d.NotAvailable;
            } else if (Intrinsics3.m34262b(it, UpdatesViewModel.e.c.f4570a)) {
                enumC4753d = EnumC4753d.InProgress;
            } else if (it instanceof UpdatesViewModel.e.a) {
                enumC4753d = EnumC4753d.Error;
            } else {
                if (!(it instanceof UpdatesViewModel.e.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                enumC4753d = ((UpdatesViewModel.e.d) it).m5615a().isEmpty() ? EnumC4753d.Latest : EnumC4753d.Updated;
            }
            StateBox stateBox2 = UpdatesFragment.this.extensionsStateBox;
            if ((stateBox2 != null ? (EnumC4753d) stateBox2.m6854b() : null) == enumC4753d || (stateBox = UpdatesFragment.this.extensionsStateBox) == null) {
                return;
            }
            stateBox.m6853a(enumC4753d);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdatesViewModel.e eVar) {
            m18011a(eVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$j */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/d0$f;", "it", "Le7/E;", "a", "(LI2/d0$f;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4764j extends Lambda implements Function1<UpdatesViewModel.f, Unit> {
        public C4764j() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18012a(UpdatesViewModel.f it) {
            EnumC4753d enumC4753d;
            StateBox stateBox;
            Intrinsics3.m34267g(it, "it");
            if (Intrinsics3.m34262b(it, UpdatesViewModel.f.b.f4573a)) {
                enumC4753d = EnumC4753d.NotAvailable;
            } else if (Intrinsics3.m34262b(it, UpdatesViewModel.f.c.f4574a)) {
                enumC4753d = EnumC4753d.InProgress;
            } else if (it instanceof UpdatesViewModel.f.a) {
                enumC4753d = EnumC4753d.Error;
            } else {
                if (!(it instanceof UpdatesViewModel.f.d)) {
                    throw new NoWhenBranchMatchedException();
                }
                enumC4753d = ((UpdatesViewModel.f.d) it).m5617a().isEmpty() ? EnumC4753d.Latest : EnumC4753d.Updated;
            }
            StateBox stateBox2 = UpdatesFragment.this.filtersStateBox;
            if ((stateBox2 != null ? (EnumC4753d) stateBox2.m6854b() : null) == enumC4753d || (stateBox = UpdatesFragment.this.filtersStateBox) == null) {
                return;
            }
            stateBox.m6853a(enumC4753d);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdatesViewModel.f fVar) {
            m18012a(fVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$k */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/d0$g;", "it", "Le7/E;", "a", "(LI2/d0$g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4765k extends Lambda implements Function1<UpdatesViewModel.g, Unit> {
        public C4765k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18013a(UpdatesViewModel.g it) {
            EnumC4751c enumC4751c;
            StateBox stateBox;
            Intrinsics3.m34267g(it, "it");
            if (Intrinsics3.m34262b(it, UpdatesViewModel.g.b.f4577a)) {
                enumC4751c = EnumC4751c.Hidden;
            } else if (Intrinsics3.m34262b(it, UpdatesViewModel.g.d.f4579a)) {
                enumC4751c = EnumC4751c.NotAvailable;
            } else if (Intrinsics3.m34262b(it, UpdatesViewModel.g.c.f4578a)) {
                enumC4751c = EnumC4751c.InProgress;
            } else if (Intrinsics3.m34262b(it, UpdatesViewModel.g.a.f4576a)) {
                enumC4751c = EnumC4751c.Error;
            } else if (Intrinsics3.m34262b(it, UpdatesViewModel.g.f.f4581a)) {
                enumC4751c = EnumC4751c.Latest;
            } else {
                if (!Intrinsics3.m34262b(it, UpdatesViewModel.g.e.f4580a)) {
                    throw new NoWhenBranchMatchedException();
                }
                enumC4751c = EnumC4751c.Updated;
            }
            StateBox stateBox2 = UpdatesFragment.this.safebrowsingStateBox;
            if ((stateBox2 != null ? (EnumC4751c) stateBox2.m6854b() : null) == enumC4751c || (stateBox = UpdatesFragment.this.safebrowsingStateBox) == null) {
                return;
            }
            stateBox.m6853a(enumC4751c);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdatesViewModel.g gVar) {
            m18013a(gVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$l */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/d0$h;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4766l extends Lambda implements Function1<OptionalHolder<UpdatesViewModel.h>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f16909i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4766l(View view) {
            super(1);
            this.f16909i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m18014a(OptionalHolder<UpdatesViewModel.h> it) {
            Intrinsics3.m34267g(it, "it");
            UpdatesFragment.this.m17940E0(this.f16909i, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<UpdatesViewModel.h> optionalHolder) {
            m18014a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$m */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/a;", "LI2/d0$b;", "holder", "Le7/E;", "a", "(LC5/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4767m extends Lambda implements Function1<Holder<UpdatesViewModel.ButtonsState>, Unit> {
        public C4767m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18015a(Holder<UpdatesViewModel.ButtonsState> holder) {
            Intrinsics3.m34267g(holder, "holder");
            UpdatesViewModel.ButtonsState buttonsStateM1361a = holder.m1361a();
            Button button = UpdatesFragment.this.checkUpdatesButton;
            Button button2 = null;
            if (button == null) {
                Intrinsics3.m34284x("checkUpdatesButton");
                button = null;
            }
            button.setEnabled(buttonsStateM1361a.getCheckUpdatesEnabled());
            Button button3 = UpdatesFragment.this.updateAppButton;
            if (button3 == null) {
                Intrinsics3.m34284x("updateAppButton");
            } else {
                button2 = button3;
            }
            button2.setEnabled(buttonsStateM1361a.getUpdateAppEnabled());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Holder<UpdatesViewModel.ButtonsState> holder) {
            m18015a(holder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$n */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4768n implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f16911a;

        public C4768n(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f16911a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f16911a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f16911a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$o */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4769o extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16912e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16913i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4769o(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16912e = view;
            this.f16913i = updatesFragment;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16912e;
            Button button = null;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16913i.m17944g0(viewGroup);
            ConstructITI constructITI = this.f16913i.updateApplicationView;
            if (constructITI == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI = null;
            }
            constructITI.setMiddleSummary(C7996l.f29906gE);
            ConstructITI constructITI2 = this.f16913i.updateApplicationView;
            if (constructITI2 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI2 = null;
            }
            StartImage.a.m37260a(constructITI2, C7989e.f27363K0, false, 2, null);
            ConstructITI constructITI3 = this.f16913i.updateApplicationView;
            if (constructITI3 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI3 = null;
            }
            constructITI3.setEndIconVisibility(8);
            Button button2 = this.f16913i.updateAppButton;
            if (button2 == null) {
                Intrinsics3.m34284x("updateAppButton");
            } else {
                button = button2;
            }
            button.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$p */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4770p extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16914e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16915i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4770p(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16914e = view;
            this.f16915i = updatesFragment;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16914e;
            Button button = null;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16915i.m17944g0(viewGroup);
            ConstructITI constructITI = this.f16915i.updateApplicationView;
            if (constructITI == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI = null;
            }
            constructITI.setMiddleSummary(C7996l.f29863fE);
            ConstructITI constructITI2 = this.f16915i.updateApplicationView;
            if (constructITI2 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI2 = null;
            }
            constructITI2.mo23412b(C7989e.f27554y3, true);
            ConstructITI constructITI3 = this.f16915i.updateApplicationView;
            if (constructITI3 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI3 = null;
            }
            constructITI3.setEndIconVisibility(8);
            Button button2 = this.f16915i.updateAppButton;
            if (button2 == null) {
                Intrinsics3.m34284x("updateAppButton");
            } else {
                button = button2;
            }
            button.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$q */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4771q extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16916e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16917i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$q$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16918e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppBackendUpdateInfo f16919i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesFragment updatesFragment, AppBackendUpdateInfo appBackendUpdateInfo) {
                super(0);
                this.f16918e = updatesFragment;
                this.f16919i = appBackendUpdateInfo;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                UpdatesFragment updatesFragment = this.f16918e;
                AppBackendUpdateInfo appBackendUpdateInfo = this.f16919i;
                ConstructITI constructITI = updatesFragment.updateApplicationView;
                if (constructITI == null) {
                    Intrinsics3.m34284x("updateApplicationView");
                    constructITI = null;
                }
                updatesFragment.m17942G0(appBackendUpdateInfo, constructITI);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$q$b */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<View, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16920e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdatesFragment updatesFragment) {
                super(1);
                this.f16920e = updatesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18018a(View it) {
                Intrinsics3.m34267g(it, "it");
                Navigation2 navigation2 = Navigation2.f32346a;
                Context context = it.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Navigation2.m29027F(navigation2, context, this.f16920e.m17935m0().mo1642c0(), null, false, 12, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(View view) {
                m18018a(view);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4771q(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16916e = view;
            this.f16917i = updatesFragment;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: b */
        public static final void m18017b(UpdatesFragment this$0, AppBackendUpdateInfo appBackendUpdateInfo, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m17949n0().m7880a(EventName2.UpdateAppClick, this$0.mo9433c());
            String updateUrl = appBackendUpdateInfo != null ? appBackendUpdateInfo.getUpdateUrl() : null;
            if (updateUrl != null && StringsJVM.m8995w(updateUrl, ".apk", false, 2, null)) {
                this$0.m17949n0().m5591T(updateUrl, appBackendUpdateInfo != null ? appBackendUpdateInfo.getVersion() : null);
                return;
            }
            if (updateUrl != null && updateUrl.length() != 0) {
                Navigation2 navigation2 = Navigation2.f32346a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Navigation2.m29027F(navigation2, context, updateUrl, null, false, 12, null);
                return;
            }
            DefaultSnackbarWrapper defaultSnackbarWrapper = this$0.snackWrapper;
            if (defaultSnackbarWrapper != null) {
                defaultSnackbarWrapper.m15549a();
            }
            Intrinsics3.m34264d(view);
            DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) ((Snack) new Snack(view).m14362r(C7996l.f28977KE)).m14378D(C7996l.f28935JE, new b(this$0)).m14356k(-2)).m14355j();
            if (defaultSnackbarWrapperM14355j != null) {
                defaultSnackbarWrapperM14355j.m15552d();
            }
            this$0.snackWrapper = defaultSnackbarWrapperM14355j;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16916e;
            Button button = null;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16917i.m17944g0(viewGroup);
            UpdatesViewModel.a value = this.f16917i.m17949n0().m5596o().getValue();
            UpdatesViewModel.a.d dVar = value instanceof UpdatesViewModel.a.d ? (UpdatesViewModel.a.d) value : null;
            final AppBackendUpdateInfo applicationUpdateResponse = dVar != null ? dVar.getApplicationUpdateResponse() : null;
            if (applicationUpdateResponse == null) {
                StateBox stateBox = this.f16917i.applicationStateBox;
                if (stateBox != null) {
                    stateBox.m6853a(EnumC4747a.Error);
                    return;
                }
                return;
            }
            ConstructITI constructITI = this.f16917i.updateApplicationView;
            if (constructITI == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI = null;
            }
            constructITI.setMiddleSummary(FragmentExtensions.m23996e(this.f16917i, C7996l.f29949hE, new Object[]{applicationUpdateResponse.getVersionTitle()}, null, 4, null));
            ConstructITI constructITI2 = this.f16917i.updateApplicationView;
            if (constructITI2 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI2 = null;
            }
            Context context = viewGroup.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int i10 = C7996l.f29992iE;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{"showDialog"}, 1)), 63);
            constructITI2.setMiddleNote(spannedFromHtml != null ? CharSequenceExtensions.m16438a(spannedFromHtml) : null);
            ConstructITI constructITI3 = this.f16917i.updateApplicationView;
            if (constructITI3 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI3 = null;
            }
            ConstructITI constructITI4 = this.f16917i.updateApplicationView;
            if (constructITI4 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI4 = null;
            }
            constructITI3.setMiddleNoteMovementMethod(new CustomizableLinkMovementMethod(constructITI4, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showDialog", new a(this.f16917i, applicationUpdateResponse))}));
            ConstructITI constructITI5 = this.f16917i.updateApplicationView;
            if (constructITI5 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI5 = null;
            }
            StartImage.a.m37260a(constructITI5, C7989e.f27447d1, false, 2, null);
            ConstructITI constructITI6 = this.f16917i.updateApplicationView;
            if (constructITI6 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI6 = null;
            }
            constructITI6.setEndIconVisibility(8);
            Button button2 = this.f16917i.updateAppButton;
            if (button2 == null) {
                Intrinsics3.m34284x("updateAppButton");
                button2 = null;
            }
            button2.setVisibility(0);
            Button button3 = this.f16917i.updateAppButton;
            if (button3 == null) {
                Intrinsics3.m34284x("updateAppButton");
            } else {
                button = button3;
            }
            final UpdatesFragment updatesFragment = this.f16917i;
            button.setOnClickListener(new View.OnClickListener() { // from class: P1.K0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4771q.m18017b(updatesFragment, applicationUpdateResponse, view2);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$r */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4772r extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16921e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16922i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$r$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16923e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesFragment updatesFragment) {
                super(0);
                this.f16923e = updatesFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16923e.m17949n0().m5581J();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4772r(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16921e = view;
            this.f16922i = updatesFragment;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16921e;
            Button button = null;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16922i.m17944g0(viewGroup);
            ConstructITI constructITI = this.f16922i.updateApplicationView;
            if (constructITI == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI = null;
            }
            constructITI.setMiddleSummary(StringExtenstions.m28754c(FragmentExtensions.m23996e(this.f16922i, C7996l.f28893IE, new Object[0], null, 4, null), this.f16922i.getActivity(), C7986b.f27274H));
            ConstructITI constructITI2 = this.f16922i.updateApplicationView;
            if (constructITI2 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI2 = null;
            }
            StartImage.a.m37260a(constructITI2, C7989e.f27442c1, false, 2, null);
            ConstructITI constructITI3 = this.f16922i.updateApplicationView;
            if (constructITI3 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI3 = null;
            }
            EndImage.a.m37252a(constructITI3, C7989e.f27439b3, false, 2, null);
            ConstructITI constructITI4 = this.f16922i.updateApplicationView;
            if (constructITI4 == null) {
                Intrinsics3.m34284x("updateApplicationView");
                constructITI4 = null;
            }
            constructITI4.setEndIconClickListener(new a(this.f16922i));
            Button button2 = this.f16922i.updateAppButton;
            if (button2 == null) {
                Intrinsics3.m34284x("updateAppButton");
            } else {
                button = button2;
            }
            button.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$u */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4775u extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16928e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16929i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$u$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "expanded", "Landroid/text/SpannableStringBuilder;", "a", "(Z)Landroid/text/SpannableStringBuilder;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, SpannableStringBuilder> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f16930e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UpdatesFragment f16931i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<String> f16932j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, UpdatesFragment updatesFragment, List<String> list2) {
                super(1);
                this.f16930e = list;
                this.f16931i = updatesFragment;
                this.f16932j = list2;
            }

            /* JADX INFO: renamed from: a */
            public final SpannableStringBuilder m18028a(boolean z9) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (!this.f16930e.isEmpty()) {
                    spannableStringBuilder.append((CharSequence) UpdatesFragment.m17934l0(this.f16931i, C7996l.f30206nE, this.f16930e, z9, 0, 8, null));
                }
                if (!this.f16932j.isEmpty()) {
                    Intrinsics3.m34266f(spannableStringBuilder.append('\n'), "append(...)");
                    spannableStringBuilder.append((CharSequence) StringExtenstions.m28754c(this.f16931i.m17948k0(C7996l.f30249oE, this.f16932j, z9, C7996l.f28893IE), this.f16931i.getActivity(), C7986b.f27274H));
                }
                return spannableStringBuilder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ SpannableStringBuilder invoke(Boolean bool) {
                return m18028a(bool.booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4775u(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16928e = view;
            this.f16929i = updatesFragment;
        }

        /* JADX INFO: renamed from: c */
        public static final void m18026c(UpdatesFragment this$0, ViewGroup rootView, ConstructITI it, Function1 summary, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(rootView, "$rootView");
            Intrinsics3.m34267g(it, "$it");
            Intrinsics3.m34267g(summary, "$summary");
            this$0.m17944g0(rootView);
            this$0.updateDnsFiltersViewExpanded = !this$0.updateDnsFiltersViewExpanded;
            it.setMiddleSummary((CharSequence) summary.invoke(Boolean.valueOf(this$0.updateDnsFiltersViewExpanded)));
        }

        /* JADX INFO: renamed from: b */
        public final void m18027b(final ConstructITI it) {
            List<Tuples<String, Boolean>> listM5613a;
            Intrinsics3.m34267g(it, "it");
            View view = this.f16928e;
            final ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16929i.m17944g0(viewGroup);
            UpdatesViewModel.d value = this.f16929i.m17949n0().m5601t().getValue();
            UpdatesViewModel.d.C10921d c10921d = value instanceof UpdatesViewModel.d.C10921d ? (UpdatesViewModel.d.C10921d) value : null;
            if (c10921d == null || (listM5613a = c10921d.m5613a()) == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM5613a) {
                if (((Boolean) ((Tuples) obj).m27667d()).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add((String) ((Tuples) it2.next()).m27666c());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listM5613a) {
                if (!((Boolean) ((Tuples) obj2).m27667d()).booleanValue()) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList4.add((String) ((Tuples) it3.next()).m27666c());
            }
            final a aVar = new a(arrayList2, this.f16929i, arrayList4);
            it.setMiddleSummary(aVar.invoke(Boolean.valueOf(this.f16929i.updateDnsFiltersViewExpanded)));
            StartImage.a.m37260a(it, C7989e.f27363K0, false, 2, null);
            it.setEndIconVisibility(8);
            final UpdatesFragment updatesFragment = this.f16929i;
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.N0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4775u.m18026c(updatesFragment, viewGroup, it, aVar, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m18027b(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$v */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4776v extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16933e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16934i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$v$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16935e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesFragment updatesFragment) {
                super(0);
                this.f16935e = updatesFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16935e.m17949n0().m5583L();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$v$b */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "expanded", "Landroid/text/SpannableString;", "a", "(Z)Landroid/text/SpannableString;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, SpannableString> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16936e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<Tuples<String, Boolean>> f16937i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdatesFragment updatesFragment, List<Tuples<String, Boolean>> list) {
                super(1);
                this.f16936e = updatesFragment;
                this.f16937i = list;
            }

            /* JADX INFO: renamed from: a */
            public final SpannableString m18032a(boolean z9) {
                UpdatesFragment updatesFragment = this.f16936e;
                int i10 = C7996l.f30249oE;
                List<Tuples<String, Boolean>> list = this.f16937i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add((String) ((Tuples) it.next()).m27666c());
                }
                return StringExtenstions.m28754c(updatesFragment.m17948k0(i10, arrayList, z9, C7996l.f28893IE), this.f16936e.getActivity(), C7986b.f27274H);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ SpannableString invoke(Boolean bool) {
                return m18032a(bool.booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4776v(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16933e = view;
            this.f16934i = updatesFragment;
        }

        /* JADX INFO: renamed from: c */
        public static final void m18030c(UpdatesFragment this$0, ViewGroup rootView, ConstructITI it, Function1 summary, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(rootView, "$rootView");
            Intrinsics3.m34267g(it, "$it");
            Intrinsics3.m34267g(summary, "$summary");
            this$0.m17944g0(rootView);
            this$0.updateDnsFiltersViewExpanded = !this$0.updateDnsFiltersViewExpanded;
            it.setMiddleSummary((CharSequence) summary.invoke(Boolean.valueOf(this$0.updateDnsFiltersViewExpanded)));
        }

        /* JADX INFO: renamed from: b */
        public final void m18031b(final ConstructITI it) {
            List<Tuples<String, Boolean>> listM5612a;
            Intrinsics3.m34267g(it, "it");
            View view = this.f16933e;
            final ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16934i.m17944g0(viewGroup);
            UpdatesViewModel.d value = this.f16934i.m17949n0().m5601t().getValue();
            UpdatesViewModel.d.b bVar = value instanceof UpdatesViewModel.d.b ? (UpdatesViewModel.d.b) value : null;
            if (bVar == null || (listM5612a = bVar.m5612a()) == null) {
                return;
            }
            final b bVar2 = new b(this.f16934i, listM5612a);
            it.setMiddleSummary(bVar2.invoke(Boolean.valueOf(this.f16934i.updateDnsFiltersViewExpanded)));
            StartImage.a.m37260a(it, C7989e.f27442c1, false, 2, null);
            EndImage.a.m37252a(it, C7989e.f27439b3, false, 2, null);
            it.setEndIconClickListener(new a(this.f16934i));
            final UpdatesFragment updatesFragment = this.f16934i;
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.O0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4776v.m18030c(updatesFragment, viewGroup, it, bVar2, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m18031b(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$w */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4777w extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16938e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16939i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4777w(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16938e = view;
            this.f16939i = updatesFragment;
        }

        /* JADX INFO: renamed from: c */
        public static final void m18034c(UpdatesFragment this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m14047s(new int[]{C7990f.f27964k5, C7990f.f28084v4}, C7990f.f28073u4, BundleExtensions.m39802h(BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()), C7990f.f27566A5));
        }

        /* JADX INFO: renamed from: b */
        public final void m18035b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16938e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16939i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f30163mE);
            StartImage.a.m37260a(it, C7989e.f27447d1, false, 2, null);
            it.setEndIconVisibility(8);
            final UpdatesFragment updatesFragment = this.f16939i;
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.P0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4777w.m18034c(updatesFragment, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m18035b(constructITI);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$z */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4780z extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16944e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16945i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$z$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "expanded", "Landroid/text/SpannableStringBuilder;", "a", "(Z)Landroid/text/SpannableStringBuilder;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, SpannableStringBuilder> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<String> f16946e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UpdatesFragment f16947i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<String> f16948j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<String> list, UpdatesFragment updatesFragment, List<String> list2) {
                super(1);
                this.f16946e = list;
                this.f16947i = updatesFragment;
                this.f16948j = list2;
            }

            /* JADX INFO: renamed from: a */
            public final SpannableStringBuilder m18045a(boolean z9) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                if (!this.f16946e.isEmpty()) {
                    spannableStringBuilder.append((CharSequence) UpdatesFragment.m17934l0(this.f16947i, C7996l.f30421sE, this.f16946e, z9, 0, 8, null));
                }
                if (!this.f16948j.isEmpty()) {
                    Intrinsics3.m34266f(spannableStringBuilder.append('\n'), "append(...)");
                    spannableStringBuilder.append((CharSequence) StringExtenstions.m28754c(this.f16947i.m17948k0(C7996l.f30464tE, this.f16948j, z9, C7996l.f28893IE), this.f16947i.getActivity(), C7986b.f27274H));
                }
                return spannableStringBuilder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ SpannableStringBuilder invoke(Boolean bool) {
                return m18045a(bool.booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4780z(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16944e = view;
            this.f16945i = updatesFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m18043c(UpdatesFragment this$0, ViewGroup rootView, ConstructITI it, Function1 summary, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(rootView, "$rootView");
            Intrinsics3.m34267g(it, "$it");
            Intrinsics3.m34267g(summary, "$summary");
            this$0.m17944g0(rootView);
            this$0.updateExtensionsViewExpanded = !this$0.updateExtensionsViewExpanded;
            it.setMiddleSummary((CharSequence) summary.invoke(Boolean.valueOf(this$0.updateExtensionsViewExpanded)));
        }

        /* JADX INFO: renamed from: b */
        public final void m18044b(final ConstructITI it) {
            Map<String, Boolean> mapM5615a;
            Intrinsics3.m34267g(it, "it");
            View view = this.f16944e;
            final ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16945i.m17944g0(viewGroup);
            UpdatesViewModel.e value = this.f16945i.m17949n0().m5602u().getValue();
            UpdatesViewModel.e.d dVar = value instanceof UpdatesViewModel.e.d ? (UpdatesViewModel.e.d) value : null;
            if (dVar == null || (mapM5615a = dVar.m5615a()) == null) {
                return;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Boolean> entry : mapM5615a.entrySet()) {
                if (entry.getValue().booleanValue()) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size());
            Iterator it2 = linkedHashMap.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList.add((String) ((Map.Entry) it2.next()).getKey());
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<String, Boolean> entry2 : mapM5615a.entrySet()) {
                if (!entry2.getValue().booleanValue()) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            ArrayList arrayList2 = new ArrayList(linkedHashMap2.size());
            Iterator it3 = linkedHashMap2.entrySet().iterator();
            while (it3.hasNext()) {
                arrayList2.add((String) ((Map.Entry) it3.next()).getKey());
            }
            final a aVar = new a(arrayList, this.f16945i, arrayList2);
            it.setMiddleSummary(aVar.invoke(Boolean.valueOf(this.f16945i.updateExtensionsViewExpanded)));
            StartImage.a.m37260a(it, C7989e.f27363K0, false, 2, null);
            it.setEndIconVisibility(8);
            final UpdatesFragment updatesFragment = this.f16945i;
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.S0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4780z.m18043c(updatesFragment, viewGroup, it, aVar, view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m18044b(constructITI);
            return Unit.f31232a;
        }
    }

    public UpdatesFragment() {
        DI di = DI.f41138a;
        this.configurations = LazyJVM.m27662b(new C4748a0(null));
        C4754d0 c4754d0 = new C4754d0(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C4758f0(new C4756e0(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(UpdatesViewModel.class), new C4760g0(lazy5M27661a), new C4762h0(null, lazy5M27661a), c4754d0);
        this.links = LazyJVM.m27662b(new C4750b0(null));
        this.applicationUpdateManager = LazyJVM.m27662b(new C4752c0(null));
    }

    /* JADX INFO: renamed from: C0 */
    public static final void m17904C0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: renamed from: l0 */
    public static /* synthetic */ String m17934l0(UpdatesFragment updatesFragment, int i10, List list, boolean z9, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            z9 = false;
        }
        if ((i12 & 8) != 0) {
            i11 = 0;
        }
        return updatesFragment.m17948k0(i10, list, z9, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public final Links m17935m0() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: x0 */
    public static final void m17936x0(UpdatesFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m17949n0().m7880a(EventName2.CheckForUpdatesClick, this$0.mo9433c());
        this$0.m17949n0().m5582K();
    }

    /* JADX INFO: renamed from: A0 */
    public final void m17937A0(View view) {
        View viewFindViewById = view.findViewById(C7990f.f27729P3);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        ConstructITI constructITI = (ConstructITI) viewFindViewById;
        this.updateFiltersView = constructITI;
        if (constructITI == null) {
            Intrinsics3.m34284x("updateFiltersView");
            constructITI = null;
        }
        this.filtersStateBox = new StateBoxBuilder(constructITI).m6856a(EnumC4753d.Latest, new C4723C(view, this)).m6856a(EnumC4753d.InProgress, new C4724D(view, this)).m6856a(EnumC4753d.Updated, new C4725E(view, this)).m6856a(EnumC4753d.Error, new C4726F(view, this)).m6856a(EnumC4753d.NotAvailable, new C4727G(view, this)).m6857b();
    }

    /* JADX INFO: renamed from: B0 */
    public final void m17938B0(View option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28498w, new C4728H());
        option.setOnClickListener(new View.OnClickListener() { // from class: P1.I0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UpdatesFragment.m17904C0(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: D0 */
    public final void m17939D0(View view) {
        View viewFindViewById = view.findViewById(C7990f.f28055s8);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        ConstructITI constructITI = (ConstructITI) viewFindViewById;
        this.updateSafebrowsingView = constructITI;
        if (constructITI == null) {
            Intrinsics3.m34284x("updateSafebrowsingView");
            constructITI = null;
        }
        this.safebrowsingStateBox = new StateBoxBuilder(constructITI).m6856a(EnumC4751c.Latest, new C4729I(view, this)).m6856a(EnumC4751c.InProgress, new C4730J(view, this)).m6856a(EnumC4751c.Updated, new C4731K(view, this)).m6856a(EnumC4751c.Error, new C4732L(view, this)).m6856a(EnumC4751c.NotAvailable, new C4733M(view, this)).m6856a(EnumC4751c.Hidden, new C4734N(view, this)).m6857b();
    }

    /* JADX INFO: renamed from: E0 */
    public final void m17940E0(View view, OptionalHolder<UpdatesViewModel.h> configuration) {
        List listM28627p = Collections4.m28627p(new SerialSnackBundle(view.getContext().getText(C7996l.f28550AE), view.getContext().getText(C7996l.f30722zE), new C4737Q(this), new C4736P(this), C4738R.f16875e, new C4739S(), null, new C4740T(configuration), 64, null), new SerialSnackBundle(view.getContext().getText(C7996l.f28636CE), view.getContext().getText(C7996l.f28593BE), new C4741U(), C4742V.f16879e, C4743W.f16880e, C4744X.f16881e, null, new C4735O(configuration), 64, null));
        if (this.serialSnackHandler == null) {
            this.serialSnackHandler = new SerialSnackHandler(view, listM28627p);
        }
        SerialSnackHandler serialSnackHandler = this.serialSnackHandler;
        if (serialSnackHandler != null) {
            serialSnackHandler.m40712d();
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m17941F0(View view) {
        View viewFindViewById = view.findViewById(C7990f.f27702M9);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.updateAppButton = (Button) viewFindViewById;
        RealTimeLiveData<ApkDownloadingProgress> realTimeLiveDataM5595n = m17949n0().m5595n();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5595n.observe(viewLifecycleOwner, new C4768n(new C4745Y(view)));
    }

    /* JADX INFO: renamed from: G0 */
    public final void m17942G0(AppBackendUpdateInfo updateResponse, View sourceView) {
        String releaseNotes;
        String versionTitle;
        FragmentActivity activity = getActivity();
        if (activity == null || (releaseNotes = updateResponse.getReleaseNotes()) == null || (versionTitle = updateResponse.getVersionTitle()) == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Release notes", null, sourceView, new C4746Z(versionTitle, activity, releaseNotes), 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: H0 */
    public final void m17943H0(View view, ApkDownloadingProgress.b.a cause) {
        String strM23996e = FragmentExtensions.m23996e(this, C4755e.f16896a[cause.ordinal()] == 1 ? C7996l.f29606ZD : C7996l.f29649aE, new Object[0], null, 4, null);
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snackWrapper;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15549a();
        }
        DefaultSnackbarWrapper defaultSnackbarWrapperM14355j = ((Snack) new Snack(view).m14366v(strM23996e)).m14355j();
        if (defaultSnackbarWrapperM14355j != null) {
            defaultSnackbarWrapperM14355j.m15552d();
        }
        this.snackWrapper = defaultSnackbarWrapperM14355j;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m17944g0(ViewGroup rootView) {
        Transition transitionExcludeTarget = new AutoTransition().excludeTarget(C7990f.f27702M9, true).excludeTarget(C7990f.f27849a2, true);
        Intrinsics3.m34266f(transitionExcludeTarget, "excludeTarget(...)");
        TransitionManager.beginDelayedTransition(rootView, transitionExcludeTarget);
    }

    /* JADX INFO: renamed from: h0 */
    public final ApplicationUpdateManager m17945h0() {
        return (ApplicationUpdateManager) this.applicationUpdateManager.getValue();
    }

    /* JADX INFO: renamed from: i0 */
    public final Configurations m17946i0() {
        return (Configurations) this.configurations.getValue();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: j0, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.UpdatesScreen;
    }

    /* JADX INFO: renamed from: k0 */
    public final String m17948k0(@StringRes int plural, List<String> updatedEntities, boolean expandedMessage, @StringRes int zeroSizeStringRes) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return "";
        }
        if (zeroSizeStringRes != 0 && updatedEntities.isEmpty()) {
            String string = activity.getString(zeroSizeStringRes);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
        if (expandedMessage) {
            String string2 = activity.getString(plural, _Collections.m28223u0(updatedEntities, "\n", "\n", null, 0, null, null, 60, null));
            Intrinsics3.m34264d(string2);
            return string2;
        }
        String string3 = activity.getString(plural, Integer.valueOf(updatedEntities.size()));
        Intrinsics3.m34264d(string3);
        return string3;
    }

    /* JADX INFO: renamed from: n0 */
    public final UpdatesViewModel m17949n0() {
        return (UpdatesViewModel) this.vm.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o0 */
    public final void m17950o0(int initialPercent, View view) {
        ProgressSnackbarWrapper progressSnackbarWrapperM14355j = ((Snack2) new Snack2(view).m14362r(C7996l.f29564YD)).m14388B(true, new C4757f()).m14355j();
        if (progressSnackbarWrapperM14355j != null) {
            progressSnackbarWrapperM14355j.m15547e(initialPercent);
        } else {
            progressSnackbarWrapperM14355j = null;
        }
        this.progressSnackWrapper = progressSnackbarWrapperM14355j;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28402p2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snackWrapper;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m15549a();
        }
        this.snackWrapper = null;
        ProgressSnackbarWrapper progressSnackbarWrapper = this.progressSnackWrapper;
        if (progressSnackbarWrapper != null) {
            progressSnackbarWrapper.m15549a();
        }
        this.progressSnackWrapper = null;
        SerialSnackHandler serialSnackHandler = this.serialSnackHandler;
        if (serialSnackHandler != null) {
            serialSnackHandler.m40710b();
        }
        this.serialSnackHandler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m17949n0().m5589R(false);
        m17949n0().m5579H();
        m17945h0().m29678Ab();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f27944i7);
        Intrinsics3.m34264d(viewFindViewById);
        m17938B0(viewFindViewById);
        m17958w0(view);
        m17941F0(view);
        m17957v0(view);
        m17952q0();
        m17937A0(view);
        m17955t0();
        m17939D0(view);
        m17956u0();
        m17959y0(view);
        m17953r0();
        m17960z0(view);
        m17954s0();
        RealTimeLiveData<OptionalHolder<UpdatesViewModel.h>> realTimeLiveDataM5574C = m17949n0().m5574C();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5574C.observe(viewLifecycleOwner, new C4768n(new C4766l(view)));
        RealTimeLiveData<Holder<UpdatesViewModel.ButtonsState>> realTimeLiveDataM5598q = m17949n0().m5598q();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5598q.observe(viewLifecycleOwner2, new C4768n(new C4767m()));
        m17949n0().m5582K();
        m17949n0().m5579H();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m17949n0(), null, 1, null);
    }

    /* JADX INFO: renamed from: p0 */
    public final void m17951p0() {
        NavigationFragment.m14040p(this, C7990f.f27594D0, null, 2, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m17952q0() {
        RealTimeLiveData<UpdatesViewModel.a> realTimeLiveDataM5596o = m17949n0().m5596o();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5596o.observe(viewLifecycleOwner, new C4768n(new C4759g()));
    }

    /* JADX INFO: renamed from: r0 */
    public final void m17953r0() {
        RealTimeLiveData<UpdatesViewModel.d> realTimeLiveDataM5601t = m17949n0().m5601t();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5601t.observe(viewLifecycleOwner, new C4768n(new C4761h()));
    }

    /* JADX INFO: renamed from: s0 */
    public final void m17954s0() {
        RealTimeLiveData<UpdatesViewModel.e> realTimeLiveDataM5602u = m17949n0().m5602u();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5602u.observe(viewLifecycleOwner, new C4768n(new C4763i()));
    }

    /* JADX INFO: renamed from: t0 */
    public final void m17955t0() {
        RealTimeLiveData<UpdatesViewModel.f> realTimeLiveDataM5605x = m17949n0().m5605x();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5605x.observe(viewLifecycleOwner, new C4768n(new C4764j()));
    }

    /* JADX INFO: renamed from: u0 */
    public final void m17956u0() {
        RealTimeLiveData<UpdatesViewModel.g> realTimeLiveDataM5573B = m17949n0().m5573B();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5573B.observe(viewLifecycleOwner, new C4768n(new C4765k()));
    }

    /* JADX INFO: renamed from: v0 */
    public final void m17957v0(View view) {
        View viewFindViewById = view.findViewById(C7990f.f27905f1);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        ConstructITI constructITI = (ConstructITI) viewFindViewById;
        this.updateApplicationView = constructITI;
        if (constructITI == null) {
            Intrinsics3.m34284x("updateApplicationView");
            constructITI = null;
        }
        constructITI.setMiddleTitle(FragmentExtensions.m23996e(this, C7996l.f30034jE, new Object[]{m17946i0().getVersionTitle()}, null, 4, null));
        this.applicationStateBox = new StateBoxBuilder(new Object()).m6856a(EnumC4747a.Latest, new C4769o(view, this)).m6856a(EnumC4747a.Checking, new C4770p(view, this)).m6856a(EnumC4747a.UpdateAvailable, new C4771q(view, this)).m6856a(EnumC4747a.Error, new C4772r(view, this)).m6857b();
    }

    /* JADX INFO: renamed from: w0 */
    public final void m17958w0(View view) {
        View viewFindViewById = view.findViewById(C7990f.f27849a2);
        Button button = (Button) viewFindViewById;
        button.setOnClickListener(new View.OnClickListener() { // from class: P1.J0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UpdatesFragment.m17936x0(this.f8016e, view2);
            }
        });
        Intrinsics3.m34266f(viewFindViewById, "apply(...)");
        this.checkUpdatesButton = button;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m17959y0(View view) {
        View viewFindViewById = view.findViewById(C7990f.f27885d3);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        ConstructITI constructITI = (ConstructITI) viewFindViewById;
        this.updateDnsFiltersView = constructITI;
        if (constructITI == null) {
            Intrinsics3.m34284x("updateDnsFiltersView");
            constructITI = null;
        }
        this.dnsFiltersStateBox = new StateBoxBuilder(constructITI).m6856a(EnumC4753d.Latest, new C4773s(view, this)).m6856a(EnumC4753d.InProgress, new C4774t(view, this)).m6856a(EnumC4753d.Updated, new C4775u(view, this)).m6856a(EnumC4753d.Error, new C4776v(view, this)).m6856a(EnumC4753d.NotAvailable, new C4777w(view, this)).m6857b();
    }

    /* JADX INFO: renamed from: z0 */
    public final void m17960z0(View view) {
        View viewFindViewById = view.findViewById(C7990f.f27597D3);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        ConstructITI constructITI = (ConstructITI) viewFindViewById;
        this.updateExtensionsView = constructITI;
        if (constructITI == null) {
            Intrinsics3.m34284x("updateExtensionsView");
            constructITI = null;
        }
        this.extensionsStateBox = new StateBoxBuilder(constructITI).m6856a(EnumC4753d.Latest, new C4778x(view, this)).m6856a(EnumC4753d.InProgress, new C4779y(view, this)).m6856a(EnumC4753d.Updated, new C4780z(view, this)).m6856a(EnumC4753d.Error, new C4721A(view, this)).m6856a(EnumC4753d.NotAvailable, new C4722B(view, this)).m6857b();
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$C */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4723C extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16842e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16843i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4723C(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16842e = view;
            this.f16843i = updatesFragment;
        }

        /* JADX INFO: renamed from: b */
        public final void m17970b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16842e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16843i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f30550vE);
            StartImage.a.m37260a(it, C7989e.f27363K0, false, 2, null);
            it.setEndIconVisibility(8);
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.V0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4723C.m17969c(view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17970b(constructITI);
            return Unit.f31232a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17969c(View view) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$D */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4724D extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16844e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16845i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4724D(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16844e = view;
            this.f16845i = updatesFragment;
        }

        /* JADX INFO: renamed from: b */
        public final void m17973b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16844e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16845i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f30507uE);
            it.mo23412b(C7989e.f27554y3, true);
            it.setEndIconVisibility(8);
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.W0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4724D.m17972c(view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17973b(constructITI);
            return Unit.f31232a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17972c(View view) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$I */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4729I extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16861e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16862i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4729I(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16861e = view;
            this.f16862i = updatesFragment;
        }

        /* JADX INFO: renamed from: b */
        public final void m17989b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16861e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16862i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f28765FE);
            StartImage.a.m37260a(it, C7989e.f27363K0, false, 2, null);
            it.setEndIconVisibility(8);
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.a1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4729I.m17988c(view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17989b(constructITI);
            return Unit.f31232a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17988c(View view) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$J */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4730J extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16863e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16864i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4730J(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16863e = view;
            this.f16864i = updatesFragment;
        }

        /* JADX INFO: renamed from: b */
        public final void m17992b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16863e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16864i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f28722EE);
            it.mo23412b(C7989e.f27554y3, true);
            it.setEndIconVisibility(8);
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.b1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4730J.m17991c(view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17992b(constructITI);
            return Unit.f31232a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17991c(View view) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$L */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4732L extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16867e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16868i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$L$a */
        /* JADX INFO: compiled from: UpdatesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdatesFragment f16869e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UpdatesFragment updatesFragment) {
                super(0);
                this.f16869e = updatesFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16869e.m17949n0().m5586O();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4732L(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16867e = view;
            this.f16868i = updatesFragment;
        }

        /* JADX INFO: renamed from: b */
        public final void m17996b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16867e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16868i.m17944g0(viewGroup);
            it.setMiddleSummary(StringExtenstions.m28754c(FragmentExtensions.m23996e(this.f16868i, C7996l.f28893IE, new Object[0], null, 4, null), this.f16868i.getActivity(), C7986b.f27274H));
            StartImage.a.m37260a(it, C7989e.f27442c1, false, 2, null);
            EndImage.a.m37252a(it, C7989e.f27439b3, false, 2, null);
            it.setEndIconClickListener(new a(this.f16868i));
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.c1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4732L.m17995c(view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m17996b(constructITI);
            return Unit.f31232a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m17995c(View view) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$s */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4773s extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16924e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16925i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4773s(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16924e = view;
            this.f16925i = updatesFragment;
        }

        /* JADX INFO: renamed from: b */
        public final void m18021b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16924e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16925i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f30120lE);
            StartImage.a.m37260a(it, C7989e.f27363K0, false, 2, null);
            it.setEndIconVisibility(8);
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.L0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4773s.m18020c(view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m18021b(constructITI);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: c */
        public static final void m18020c(View view) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$t */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4774t extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16926e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16927i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4774t(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16926e = view;
            this.f16927i = updatesFragment;
        }

        /* JADX INFO: renamed from: b */
        public final void m18024b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16926e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16927i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f30077kE);
            it.mo23412b(C7989e.f27554y3, true);
            it.setEndIconVisibility(8);
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.M0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4774t.m18023c(view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m18024b(constructITI);
            return Unit.f31232a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m18023c(View view) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$x */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4778x extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16940e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16941i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4778x(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16940e = view;
            this.f16941i = updatesFragment;
        }

        /* JADX INFO: renamed from: b */
        public final void m18038b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16940e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16941i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f30335qE);
            StartImage.a.m37260a(it, C7989e.f27363K0, false, 2, null);
            it.setEndIconVisibility(8);
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.Q0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4778x.m18037c(view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m18038b(constructITI);
            return Unit.f31232a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m18037c(View view) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.UpdatesFragment$y */
    /* JADX INFO: compiled from: UpdatesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "it", "Le7/E;", "b", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4779y extends Lambda implements Function1<ConstructITI, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16942e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdatesFragment f16943i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4779y(View view, UpdatesFragment updatesFragment) {
            super(1);
            this.f16942e = view;
            this.f16943i = updatesFragment;
        }

        /* JADX INFO: renamed from: b */
        public final void m18041b(ConstructITI it) {
            Intrinsics3.m34267g(it, "it");
            View view = this.f16942e;
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null) {
                return;
            }
            this.f16943i.m17944g0(viewGroup);
            it.setMiddleSummary(C7996l.f30292pE);
            it.mo23412b(C7989e.f27554y3, true);
            it.setEndIconVisibility(8);
            it.setOnClickListener(new View.OnClickListener() { // from class: P1.R0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    UpdatesFragment.C4779y.m18040c(view2);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ConstructITI constructITI) {
            m18041b(constructITI);
            return Unit.f31232a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m18040c(View view) {
        }
    }
}
