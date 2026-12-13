package com.adguard.android.p298ui.fragment.statistics;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.p561activity.result.ActivityResultCallback;
import androidx.p561activity.result.ActivityResultLauncher;
import androidx.p561activity.result.contract.ActivityResultContracts;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.SavedStateHandle;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.statistics.RecentActivityFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.LifecycleOwnerExtensions2;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p016B5.MimeType2;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.C0280c;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p046E5.Icon;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p213V2.RecentActivityViewModel;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p266a5.Snack2;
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
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.MapsJVM;
import p337g.ExportShareExtensions;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.CollectionExtensions;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p557N4.AbstractC1350S;
import p557N4.C1335C;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RVFastScroller;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: RecentActivityFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¿\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001f\u0018\u0000 r2\u00020\u0001:\u0003stuB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0015\u0010\u0014J%\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010#\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0011\u0010&\u001a\u0004\u0018\u00010%H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010)\u001a\u0004\u0018\u00010\u00062\u0006\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J\u0011\u0010,\u001a\u0004\u0018\u00010+H\u0002¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b.\u0010\u0010J\u001b\u00101\u001a\u00020\u0006*\u00020/2\u0006\u00100\u001a\u00020%H\u0002¢\u0006\u0004\b1\u00102J-\u00109\u001a\u0004\u0018\u00010\u000b2\u0006\u00104\u001a\u0002032\b\u00106\u001a\u0004\u0018\u0001052\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J!\u0010;\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\u0003J\u000f\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0003J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010\u0003J\u000f\u0010@\u001a\u00020!H\u0016¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0006H\u0014¢\u0006\u0004\bB\u0010\u0003J\u000f\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\u0003R\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR'\u0010O\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020K0J8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010F\u001a\u0004\bM\u0010NR\u0018\u0010R\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010U8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010]\u001a\u0004\u0018\u00010/8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010ZR\u0018\u0010`\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b^\u0010_R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00110\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010e\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010dR\u0014\u0010i\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\"\u0010n\u001a\u0010\u0012\f\u0012\n k*\u0004\u0018\u00010%0%0j8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010mR\u0014\u0010q\u001a\u00020o8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010p¨\u0006v"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;", "LP1/j;", "<init>", "()V", "Landroid/widget/ImageView;", "option", "Le7/E;", "h0", "(Landroid/widget/ImageView;)V", "Landroid/app/Activity;", "activity", "Landroid/view/View;", "sourceView", "l0", "(Landroid/app/Activity;Landroid/view/View;)V", "m0", "()Le7/E;", "LV2/l$g;", "configuration", "d0", "(LV2/l$g;)V", "c0", "LC5/c;", "configurationHolder", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LN4/Q;", "j0", "(LC5/c;Landroidx/recyclerview/widget/RecyclerView;)LN4/Q;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;", "view", "LV2/l$j;", "viewState", "", "highContrastTheme", "k0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LV2/l$j;Z)V", "", "b0", "()Ljava/lang/String;", "searchValue", "e0", "(Ljava/lang/String;)Le7/E;", "Landroid/os/Parcelable;", "a0", "()Landroid/os/Parcelable;", "f0", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "text", "g0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onResume", "onDestroyView", "v", "()Z", "y", "onPause", "LV2/l;", "m", "Le7/g;", "Y", "()LV2/l;", "vm", "Lx5/n;", "LE5/b;", "n", "X", "()Lx5/n;", "iconCache", "o", "LN4/Q;", "recyclerAssistant", "p", "Landroidx/recyclerview/widget/RecyclerView;", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "q", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "r", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "search", "s", "collapsedSearchView", "t", "Landroid/widget/ImageView;", "filterButton", "u", "LC5/c;", "Lb5/b;", "Lb5/b;", "exportProgress", "com/adguard/android/ui/fragment/statistics/RecentActivityFragment$h", "w", "Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$h;", "searchListener", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "x", "Landroidx/activity/result/ActivityResultLauncher;", "createDocumentLauncher", "Lg5/q;", "Lg5/q;", "softInputModeAssistant", "z", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RecentActivityFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public AnimationView progress;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ConstructLEIT search;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ConstructLEIT collapsedSearchView;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public ImageView filterButton;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public C0280c<RecentActivityViewModel.Configuration> configurationHolder;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ProgressSnackbarWrapper exportProgress;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final C6491h searchListener;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final ActivityResultLauncher<String> createDocumentLauncher;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: A */
    public static final SimpleDateFormat f24003A = new SimpleDateFormat("HH:mm:ss", Locale.US);

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b */
    /* JADX INFO: compiled from: RecentActivityFragment.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BM\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0016\u001a\u0004\b\u0019\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0016\u001a\u0004\b\u001b\u0010\u0018R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0012\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b\u001a\u0010!R\u0017\u0010\u000e\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0019\u0010 \u001a\u0004\b\"\u0010!¨\u0006#"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b;", "LN4/C;", "Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;", "", "eventId", "", "packageName", "title", "summary", "LV2/l$j;", "viewState", "startedTime", "", "highContrastTheme", "isFailed", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;LV2/l$j;JZZ)V", "g", "J", IntegerTokenConverter.CONVERTER_KEY, "()J", "h", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "n", "j", "m", "LV2/l$j;", "o", "()LV2/l$j;", "l", "Z", "()Z", "p", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6485b extends C1335C<C6485b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final long eventId;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String title;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final String summary;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final RecentActivityViewModel.j viewState;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final long startedTime;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final boolean highContrastTheme;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final boolean isFailed;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ RecentActivityFragment f24026o;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$a */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITT;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITT, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecentActivityFragment f24027e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f24028i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f24029j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ long f24030k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f24031l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ boolean f24032m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ RecentActivityViewModel.j f24033n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ boolean f24034o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ long f24035p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecentActivityFragment recentActivityFragment, String str, String str2, long j10, String str3, boolean z9, RecentActivityViewModel.j jVar, boolean z10, long j11) {
                super(3);
                this.f24027e = recentActivityFragment;
                this.f24028i = str;
                this.f24029j = str2;
                this.f24030k = j10;
                this.f24031l = str3;
                this.f24032m = z9;
                this.f24033n = jVar;
                this.f24034o = z10;
                this.f24035p = j11;
            }

            /* JADX INFO: renamed from: c */
            public static final void m22899c(RecentActivityFragment this$0, long j10, View view) {
                NavBackStackEntry previousBackStackEntry;
                SavedStateHandle savedStateHandle;
                RecyclerView.LayoutManager layoutManager;
                ConstructEditText editTextView;
                Editable text;
                Intrinsics3.m34267g(this$0, "this$0");
                int i10 = C7990f.f28091w0;
                Bundle bundle = new Bundle();
                bundle.putLong("event_id", j10);
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
                NavController navControllerM23994c = FragmentExtensions.m23994c(this$0);
                if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
                    return;
                }
                ConstructLEIT constructLEIT = this$0.search;
                Parcelable parcelableOnSaveInstanceState = null;
                savedStateHandle.set("search query", (constructLEIT == null || (editTextView = constructLEIT.getEditTextView()) == null || (text = editTextView.getText()) == null) ? null : text.toString());
                RecyclerView recyclerView = this$0.recyclerView;
                if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                    parcelableOnSaveInstanceState = layoutManager.onSaveInstanceState();
                }
                savedStateHandle.set("recent_list_state", parcelableOnSaveInstanceState);
            }

            /* JADX INFO: renamed from: b */
            public final void m22900b(UniversalViewHolder.a aVar, ConstructITT view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Icon icon = (Icon) this.f24027e.m22874X().m39907i(this.f24028i);
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                view.setMiddleSummary(this.f24029j);
                view.setMiddleTitleSingleLine(true);
                String str = RecentActivityFragment.f24003A.format(new Date(this.f24030k));
                view.setMiddleTitle(this.f24031l);
                view.setMiddleSummaryEllipsize(Ellipsize.Middle);
                view.setEndTitle(str);
                if (this.f24032m) {
                    view.setEndTitleColorByAttr(C7986b.f27273G);
                } else {
                    view.setEndTitleColorByAttr(C7986b.f27299t);
                }
                final RecentActivityFragment recentActivityFragment = this.f24027e;
                final long j10 = this.f24035p;
                view.setOnClickListener(new View.OnClickListener() { // from class: l2.b0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        RecentActivityFragment.C6485b.a.m22899c(recentActivityFragment, j10, view2);
                    }
                });
                if (this.f24033n.getBackgroundId() != 0) {
                    view.setBackgroundResource(this.f24033n.getBackgroundId());
                }
                this.f24027e.m22887k0(view, this.f24033n, this.f24034o);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITT constructITT, RecyclerAdapter.b bVar) {
                m22900b(aVar, constructITT, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$b */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6485b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ long f24036e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(long j10) {
                super(1);
                this.f24036e = j10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6485b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getEventId() == this.f24036e);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$b$c */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b;", "Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6485b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f24037e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f24038i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f24039j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ RecentActivityViewModel.j f24040k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ long f24041l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ boolean f24042m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ boolean f24043n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, String str2, String str3, RecentActivityViewModel.j jVar, long j10, boolean z9, boolean z10) {
                super(1);
                this.f24037e = str;
                this.f24038i = str2;
                this.f24039j = str3;
                this.f24040k = jVar;
                this.f24041l = j10;
                this.f24042m = z9;
                this.f24043n = z10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6485b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getPackageName(), this.f24037e) && Intrinsics3.m34262b(it.getTitle(), this.f24038i) && Intrinsics3.m34262b(it.getSummary(), this.f24039j) && it.getViewState() == this.f24040k && it.getStartedTime() == this.f24041l && it.getHighContrastTheme() == this.f24042m && it.getIsFailed() == this.f24043n);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6485b(RecentActivityFragment recentActivityFragment, long j10, String packageName, String str, String str2, RecentActivityViewModel.j viewState, long j11, boolean z9, boolean z10) {
            super(C7991g.f28299a4, new a(recentActivityFragment, packageName, str2, j11, str, z10, viewState, z9, j10), null, new b(j10), new c(packageName, str, str2, viewState, j11, z9, z10), false, 36, null);
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(viewState, "viewState");
            this.f24026o = recentActivityFragment;
            this.eventId = j10;
            this.packageName = packageName;
            this.title = str;
            this.summary = str2;
            this.viewState = viewState;
            this.startedTime = j11;
            this.highContrastTheme = z9;
            this.isFailed = z10;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final long getEventId() {
            return this.eventId;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getHighContrastTheme() {
            return this.highContrastTheme;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final long getStartedTime() {
            return this.startedTime;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final RecentActivityViewModel.j getViewState() {
            return this.viewState;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final boolean getIsFailed() {
            return this.isFailed;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$c */
    /* JADX INFO: compiled from: RecentActivityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6486c extends AbstractC1350S<C6486c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$c$a */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f24045e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22903a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22903a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$c$b */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$c;", "Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6486c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f24046e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6486c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$c$c */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$c;", "Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/statistics/RecentActivityFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6486c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f24047e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6486c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6486c() {
            super(C7991g.f28390n4, a.f24045e, null, b.f24046e, c.f24047e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$d */
    /* JADX INFO: compiled from: RecentActivityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6487d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CollapsingView f24048e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6487d(CollapsingView collapsingView) {
            super(0);
            this.f24048e = collapsingView;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            CollapsingView collapsingView = this.f24048e;
            if (collapsingView != null) {
                collapsingView.setExpanded(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$e */
    /* JADX INFO: compiled from: RecentActivityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LV2/l$g;", "configuration", "Le7/E;", "a", "(LV2/l$g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6488e extends Lambda implements Function1<RecentActivityViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f24050i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Parcelable f24051j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CollapsingView f24052k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$e$a */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConstructLEIT f24053e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Parcelable f24054i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ RecyclerView f24055j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ RecentActivityFragment f24056k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ CollapsingView f24057l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ConstructLEIT constructLEIT, Parcelable parcelable, RecyclerView recyclerView, RecentActivityFragment recentActivityFragment, CollapsingView collapsingView) {
                super(0);
                this.f24053e = constructLEIT;
                this.f24054i = parcelable;
                this.f24055j = recyclerView;
                this.f24056k = recentActivityFragment;
                this.f24057l = collapsingView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavBackStackEntry currentBackStackEntry;
                SavedStateHandle savedStateHandle;
                CollapsingView collapsingView;
                this.f24053e.setEnabled(true);
                if (this.f24054i != null) {
                    RecyclerView.LayoutManager layoutManager = this.f24055j.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.onRestoreInstanceState(this.f24054i);
                    }
                    NavController navControllerM23994c = FragmentExtensions.m23994c(this.f24056k);
                    if (navControllerM23994c == null || (currentBackStackEntry = navControllerM23994c.getCurrentBackStackEntry()) == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null || !Intrinsics3.m34262b(savedStateHandle.get("is_collapsing_view_collapsed"), Boolean.TRUE) || (collapsingView = this.f24057l) == null) {
                        return;
                    }
                    collapsingView.setExpanded(false);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6488e(String str, Parcelable parcelable, CollapsingView collapsingView) {
            super(1);
            this.f24050i = str;
            this.f24051j = parcelable;
            this.f24052k = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m22906a(RecentActivityViewModel.Configuration configuration) {
            RecyclerView recyclerView;
            ConstructLEIT constructLEIT;
            Intrinsics3.m34267g(configuration, "configuration");
            AnimationView animationView = RecentActivityFragment.this.progress;
            if (animationView == null || (recyclerView = RecentActivityFragment.this.recyclerView) == null || (constructLEIT = RecentActivityFragment.this.search) == null) {
                return;
            }
            RecentActivityFragment.this.configurationHolder.m1370b(configuration);
            RecentActivityFragment.this.m22881c0(configuration);
            RecentActivityFragment.this.m22882d0(configuration);
            RecyclerAssistant recyclerAssistant = RecentActivityFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            RecentActivityFragment recentActivityFragment = RecentActivityFragment.this;
            recentActivityFragment.recyclerAssistant = recentActivityFragment.m22886j0(recentActivityFragment.configurationHolder, recyclerView);
            String str = this.f24050i;
            if (str != null) {
                constructLEIT.setText(str);
            }
            Animation.f32811a.m29573n(animationView, new View[]{recyclerView, constructLEIT}, new a(constructLEIT, this.f24051j, recyclerView, RecentActivityFragment.this, this.f24052k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RecentActivityViewModel.Configuration configuration) {
            m22906a(configuration);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$f */
    /* JADX INFO: compiled from: RecentActivityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6489f extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecentActivityViewModel.h f24058e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecentActivityFragment f24059i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f24060j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6489f(RecentActivityViewModel.h hVar, RecentActivityFragment recentActivityFragment, View view) {
            super(1);
            this.f24058e = hVar;
            this.f24059i = recentActivityFragment;
            this.f24060j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m22907a(View it) {
            Intrinsics3.m34267g(it, "it");
            Uri uri = ((RecentActivityViewModel.h.Success) this.f24058e).getUri();
            if (uri != null) {
                RecentActivityFragment recentActivityFragment = this.f24059i;
                RecentActivityViewModel.h hVar = this.f24058e;
                View view = this.f24060j;
                String fileName = ((RecentActivityViewModel.h.Success) hVar).getFileName();
                Intrinsics3.m34264d(view);
                ExportShareExtensions.m28739b(recentActivityFragment, fileName, uri, "", view, C7996l.f30745zv);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m22907a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$g */
    /* JADX INFO: compiled from: RecentActivityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6490g extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ RecentActivityViewModel.h f24061e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecentActivityFragment f24062i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f24063j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6490g(RecentActivityViewModel.h hVar, RecentActivityFragment recentActivityFragment, View view) {
            super(1);
            this.f24061e = hVar;
            this.f24062i = recentActivityFragment;
            this.f24063j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m22908a(View it) {
            Intrinsics3.m34267g(it, "it");
            Uri uri = ((RecentActivityViewModel.h.Success) this.f24061e).getUri();
            if (uri != null) {
                RecentActivityFragment recentActivityFragment = this.f24062i;
                RecentActivityViewModel.h hVar = this.f24061e;
                View view = this.f24063j;
                String fileName = ((RecentActivityViewModel.h.Success) hVar).getFileName();
                Intrinsics3.m34264d(view);
                ExportShareExtensions.m28739b(recentActivityFragment, fileName, uri, "", view, C7996l.f30745zv);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m22908a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i */
    /* JADX INFO: compiled from: RecentActivityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6492i extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f24066i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i$a */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecentActivityFragment f24067e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RecentActivityFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11527a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RecentActivityFragment f24068e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11527a(RecentActivityFragment recentActivityFragment) {
                    super(0);
                    this.f24068e = recentActivityFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f24068e.m22889m0();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecentActivityFragment recentActivityFragment) {
                super(1);
                this.f24067e = recentActivityFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22910a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11527a(this.f24067e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m22910a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i$b */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImageView f24069e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RecentActivityFragment f24070i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FragmentActivity f24071j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$i$b$a */
            /* JADX INFO: compiled from: RecentActivityFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RecentActivityFragment f24072e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FragmentActivity f24073i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ImageView f24074j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(RecentActivityFragment recentActivityFragment, FragmentActivity fragmentActivity, ImageView imageView) {
                    super(0);
                    this.f24072e = recentActivityFragment;
                    this.f24073i = fragmentActivity;
                    this.f24074j = imageView;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f24072e.m22888l0(this.f24073i, this.f24074j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ImageView imageView, RecentActivityFragment recentActivityFragment, FragmentActivity fragmentActivity) {
                super(1);
                this.f24069e = imageView;
                this.f24070i = recentActivityFragment;
                this.f24071j = fragmentActivity;
            }

            /* JADX INFO: renamed from: a */
            public final void m22911a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f24069e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new a(this.f24070i, this.f24071j, this.f24069e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m22911a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6492i(ImageView imageView) {
            super(1);
            this.f24066i = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m22909a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            FragmentActivity activity = RecentActivityFragment.this.getActivity();
            if (activity == null) {
                return;
            }
            popup.m7708c(C7990f.f28127z3, new a(RecentActivityFragment.this));
            popup.m7708c(C7990f.f27873c2, new b(this.f24066i, RecentActivityFragment.this, activity));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m22909a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j */
    /* JADX INFO: compiled from: RecentActivityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6493j extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C0280c<RecentActivityViewModel.Configuration> f24075e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecentActivityFragment f24076i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$j$a */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C0280c<RecentActivityViewModel.Configuration> f24077e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RecentActivityFragment f24078i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C0280c<RecentActivityViewModel.Configuration> c0280c, RecentActivityFragment recentActivityFragment) {
                super(1);
                this.f24077e = c0280c;
                this.f24078i = recentActivityFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                RecentActivityViewModel.Configuration configurationM1369a = this.f24077e.m1369a();
                if (configurationM1369a == null) {
                    return;
                }
                List list = (List) CollectionExtensions.m39815b(configurationM1369a.m12492c());
                if (list == null) {
                    entities.add(this.f24078i.new C6486c());
                    return;
                }
                RecentActivityFragment recentActivityFragment = this.f24078i;
                for (Iterator it = list.iterator(); it.hasNext(); it = it) {
                    RecentActivityViewModel.FilteringLogToShow filteringLogToShow = (RecentActivityViewModel.FilteringLogToShow) it.next();
                    entities.add(new C6485b(recentActivityFragment, filteringLogToShow.getEventId(), filteringLogToShow.getPackageName(), filteringLogToShow.getTitle(), filteringLogToShow.getSummary(), filteringLogToShow.getViewState(), filteringLogToShow.getStartedTime(), filteringLogToShow.getHighContrastTheme(), filteringLogToShow.getIsFailed()));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6493j(C0280c<RecentActivityViewModel.Configuration> c0280c, RecentActivityFragment recentActivityFragment) {
            super(1);
            this.f24075e = c0280c;
            this.f24076i = recentActivityFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22912a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f24075e, this.f24076i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22912a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k */
    /* JADX INFO: compiled from: RecentActivityFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6494k extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k$a */
        /* JADX INFO: compiled from: RecentActivityFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ RecentActivityFragment f24080e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RecentActivityFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11528a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RecentActivityFragment f24081e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11528a(RecentActivityFragment recentActivityFragment) {
                    super(1);
                    this.f24081e = recentActivityFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m22916c(RecentActivityFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m22878Y().m12454M();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m22917b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f28616Bv);
                    final RecentActivityFragment recentActivityFragment = this.f24081e;
                    negative.m1757e(new DialogInterface.b() { // from class: l2.c0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RecentActivityFragment.C6494k.a.C11528a.m22916c(recentActivityFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m22917b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$k$a$b */
            /* JADX INFO: compiled from: RecentActivityFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f24082e = new b();

                public b() {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(RecentActivityFragment recentActivityFragment) {
                super(1);
                this.f24080e = recentActivityFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22914a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1774w(true);
                buttons.m1769m(new C11528a(this.f24080e));
                buttons.m1761c(b.f24082e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m22914a(buttons3);
                return Unit.f31232a;
            }
        }

        public C6494k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m22913a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28702Dv);
            defaultDialog.m1281o().m1315g(C7996l.f28659Cv);
            defaultDialog.m1296A(new a(RecentActivityFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m22913a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$l */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6495l extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24083e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6495l(String str) {
            super(0);
            this.f24083e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f24083e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$m */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6496m extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f24084e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6496m(String str) {
            super(0);
            this.f24084e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f24084e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6497n extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f24085e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6497n(Fragment fragment) {
            super(0);
            this.f24085e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f24085e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6498o extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24086e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6498o(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f24086e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f24086e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6499p extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f24087e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6499p(Lazy5 lazy5) {
            super(0);
            this.f24087e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f24087e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6500q extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f24088e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f24089i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6500q(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f24088e = interfaceC10177a;
            this.f24089i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f24088e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f24089i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public RecentActivityFragment() {
        C6496m c6496m = new C6496m(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6498o(new C6497n(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(RecentActivityViewModel.class), new C6499p(lazy5M27661a), new C6500q(null, lazy5M27661a), c6496m);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6495l(null));
        this.configurationHolder = new C0280c<>(null, 1, null);
        this.searchListener = new C6491h();
        ActivityResultLauncher<String> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ActivityResultContracts.CreateDocument(MimeType2.Application_Zip.getMime()), new ActivityResultCallback() { // from class: l2.Y
            @Override // androidx.p561activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                RecentActivityFragment.m22873W(this.f36842a, (Uri) obj);
            }
        });
        Intrinsics3.m34266f(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.createDocumentLauncher = activityResultLauncherRegisterForActivityResult;
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: W */
    public static final void m22873W(RecentActivityFragment this$0, Uri uri) {
        Intrinsics3.m34267g(this$0, "this$0");
        if (uri != null) {
            this$0.m22878Y().m12461T(uri);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public final MemCache<String, Icon> m22874X() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: renamed from: Z */
    public static final void m22875Z(RecentActivityFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        NavigationFragment.m14040p(this$0, C7990f.f28080v0, null, 2, null);
    }

    /* JADX INFO: renamed from: h0 */
    private final void m22876h0(ImageView option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28492q, new C6492i(option));
        option.setOnClickListener(new View.OnClickListener() { // from class: l2.a0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                RecentActivityFragment.m22877i0(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: i0 */
    public static final void m22877i0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: renamed from: Y */
    public final RecentActivityViewModel m22878Y() {
        return (RecentActivityViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: a0 */
    public final Parcelable m22879a0() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return null;
        }
        return (Parcelable) savedStateHandle.remove("recent_list_state");
    }

    /* JADX INFO: renamed from: b0 */
    public final String m22880b0() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return null;
        }
        return (String) savedStateHandle.remove("search query");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c0 */
    public final void m22881c0(RecentActivityViewModel.Configuration configuration) {
        Unit unit;
        View view;
        RecentActivityViewModel.h exportState = configuration.getExportState();
        ProgressSnackbarWrapper progressSnackbarWrapper = null;
        if (exportState instanceof RecentActivityViewModel.h.InProgress) {
            ProgressSnackbarWrapper progressSnackbarWrapper2 = this.exportProgress;
            if (progressSnackbarWrapper2 != null) {
                progressSnackbarWrapper2.m15548f(((RecentActivityViewModel.h.InProgress) exportState).getPercentage());
                unit = Unit.f31232a;
            } else {
                unit = null;
            }
            if (unit != null || (view = getView()) == null) {
                return;
            }
            Intrinsics3.m34264d(view);
            ProgressSnackbarWrapper progressSnackbarWrapperM14355j = ((Snack2) new Snack2(view).m14362r(C7996l.f30659xv)).m14355j();
            if (progressSnackbarWrapperM14355j != null) {
                progressSnackbarWrapperM14355j.m15547e(((RecentActivityViewModel.h.InProgress) exportState).getPercentage());
                progressSnackbarWrapper = progressSnackbarWrapperM14355j;
            }
            this.exportProgress = progressSnackbarWrapper;
            return;
        }
        if (exportState instanceof RecentActivityViewModel.h.Success) {
            ProgressSnackbarWrapper progressSnackbarWrapper3 = this.exportProgress;
            if (progressSnackbarWrapper3 != null) {
                progressSnackbarWrapper3.m15549a();
            }
            this.exportProgress = null;
            View view2 = getView();
            if (view2 != null) {
                ((Snack) ((Snack) new Snack(view2).m14378D(C7996l.f30702yv, new C6489f(exportState, this, view2)).m14365u(FragmentExtensions.m23996e(this, C7996l.f28573Av, new Object[]{((RecentActivityViewModel.h.Success) exportState).getFileName()}, null, 4, null), new C6490g(exportState, this, view2))).m14356k(Level.TRACE_INT)).m14369y();
            }
            m22878Y().m12455N();
            return;
        }
        if (!Intrinsics3.m34262b(exportState, RecentActivityViewModel.h.a.f11030a)) {
            if (Intrinsics3.m34262b(exportState, RecentActivityViewModel.h.b.f11031a)) {
                ProgressSnackbarWrapper progressSnackbarWrapper4 = this.exportProgress;
                if (progressSnackbarWrapper4 != null) {
                    progressSnackbarWrapper4.m15549a();
                }
                this.exportProgress = null;
                return;
            }
            return;
        }
        ProgressSnackbarWrapper progressSnackbarWrapper5 = this.exportProgress;
        if (progressSnackbarWrapper5 != null) {
            progressSnackbarWrapper5.m15549a();
        }
        this.exportProgress = null;
        View view3 = getView();
        if (view3 != null) {
            ((Snack) new Snack(view3).m14362r(C7996l.f30616wv)).m14369y();
        }
        m22878Y().m12455N();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m22882d0(RecentActivityViewModel.Configuration configuration) {
        ImageView imageView = this.filterButton;
        if (imageView != null) {
            imageView.setImageResource(configuration.getFiltersCustomized() ? C7989e.f27537v1 : C7989e.f27532u1);
        }
    }

    /* JADX INFO: renamed from: e0 */
    public final Unit m22883e0(String searchValue) {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return null;
        }
        savedStateHandle.set("search query", searchValue);
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: f0 */
    public final Unit m22884f0() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        CollapsingView collapsingView;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return null;
        }
        View view = getView();
        savedStateHandle.set("is_collapsing_view_collapsed", Boolean.valueOf((view == null || (collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2)) == null) ? false : collapsingView.m24229o()));
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: g0 */
    public final void m22885g0(ConstructLEIT constructLEIT, String str) {
        constructLEIT.m24365w(this.searchListener);
        constructLEIT.setText(str);
        constructLEIT.mo23417k(this.searchListener);
    }

    /* JADX INFO: renamed from: j0 */
    public final RecyclerAssistant m22886j0(C0280c<RecentActivityViewModel.Configuration> configurationHolder, RecyclerView recyclerView) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6493j(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m22887k0(ConstructITT view, RecentActivityViewModel.j viewState, boolean highContrastTheme) {
        if (highContrastTheme) {
            if (viewState != RecentActivityViewModel.j.Default) {
                view.setMiddleTitleColorByAttr(C7986b.f27268B);
                view.setMiddleSummaryColorByAttr(C7986b.f27268B);
                view.setEndTitleColorByAttr(C7986b.f27268B);
            } else {
                view.setMiddleTitleColorByAttr(C7986b.f27297r);
                view.setMiddleSummaryColorByAttr(C7986b.f27299t);
                view.setEndTitleColorByAttr(C7986b.f27299t);
            }
        }
    }

    /* JADX INFO: renamed from: l0 */
    public final void m22888l0(Activity activity, View sourceView) {
        DefaultDialogPackager2.m1302b(activity, "RecentActivity Clear all dialog", null, sourceView, new C6494k(), 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m0 */
    public final Unit m22889m0() {
        try {
            this.createDocumentLauncher.launch(m22878Y().m12464W());
            return Unit.f31232a;
        } catch (Exception unused) {
            View view = getView();
            if (view == null) {
                return null;
            }
            ((Snack) new Snack(view).m14362r(C7996l.f30616wv)).m14369y();
            return Unit.f31232a;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28297a2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        ProgressSnackbarWrapper progressSnackbarWrapper = this.exportProgress;
        if (progressSnackbarWrapper != null) {
            progressSnackbarWrapper.m15549a();
        }
        this.exportProgress = null;
        this.recyclerAssistant = null;
        this.filterButton = null;
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        m22884f0();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        ConstructEditText editTextView;
        Editable text;
        super.onResume();
        RecentActivityViewModel recentActivityViewModelM22878Y = m22878Y();
        ConstructLEIT constructLEIT = this.search;
        recentActivityViewModelM22878Y.m12480l0((constructLEIT == null || (editTextView = constructLEIT.getEditTextView()) == null || (text = editTextView.getText()) == null) ? null : text.toString());
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        String string;
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        super.onStart();
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        String str = (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) ? null : (String) savedStateHandle.get("search query");
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("search query")) != null) {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.remove("search query");
            }
            str = string;
        } else if (str == null) {
            return;
        }
        ConstructLEIT constructLEIT = this.search;
        if (constructLEIT != null) {
            m22885g0(constructLEIT, str);
        }
        ConstructLEIT constructLEIT2 = this.collapsedSearchView;
        if (constructLEIT2 != null) {
            m22885g0(constructLEIT2, str);
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String string;
        String string2;
        Bundle arguments;
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        NavBackStackEntry previousBackStackEntry2;
        SavedStateHandle savedStateHandle2;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        ImageView imageView = null;
        String str = (navControllerM23994c == null || (previousBackStackEntry2 = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle2 = previousBackStackEntry2.getSavedStateHandle()) == null) ? null : (String) savedStateHandle2.get("search query");
        NavController navControllerM23994c2 = FragmentExtensions.m23994c(this);
        Parcelable parcelable = (navControllerM23994c2 == null || (previousBackStackEntry = navControllerM23994c2.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) ? null : (Parcelable) savedStateHandle.get("recent_list_state");
        Bundle arguments2 = getArguments();
        if (arguments2 != null && (string2 = arguments2.getString("search query company")) != null && (arguments = getArguments()) != null) {
            arguments.putString("search query", "company:" + string2);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && (string = arguments3.getString("search query")) != null) {
            Bundle arguments4 = getArguments();
            if (arguments4 != null) {
                arguments4.remove("search query");
            }
            str = string;
        }
        this.recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        this.progress = (AnimationView) view.findViewById(C7990f.f28109x7);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
        constructLEIT.setEnabled(false);
        this.search = constructLEIT;
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        this.collapsedSearchView = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            Context context = view.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int iM40365a = ColorExtensions.m40365a(context, C7986b.f27305z);
            Context context2 = view.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            new RVFastScroller(recyclerView, iM40365a, ColorExtensions.m40365a(context2, C7986b.f27267A), new C6487d(collapsingView));
        }
        ImageView imageView2 = (ImageView) view.findViewById(C7990f.f27663J3);
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: l2.Z
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    RecentActivityFragment.m22875Z(this.f36843e, view2);
                }
            });
            imageView = imageView2;
        }
        this.filterButton = imageView;
        ImageView imageView3 = (ImageView) view.findViewById(C7990f.f27944i7);
        if (imageView3 != null) {
            m22876h0(imageView3);
        }
        ConstructLEIT constructLEIT2 = this.search;
        if (constructLEIT2 != null) {
            constructLEIT2.mo23417k(this.searchListener);
        }
        RecentActivityViewModel recentActivityViewModelM22878Y = m22878Y();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        recentActivityViewModelM22878Y.m7886i(LifecycleOwnerExtensions2.m24001a(viewLifecycleOwner), new C6488e(str, parcelable, collapsingView));
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        ConstructLEIT constructLEIT3 = this.search;
        ConstructLEIT constructLEIT4 = this.collapsedSearchView;
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT3, constructLEIT4, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28089v9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f27957j9), Integer.valueOf(C7990f.f28132z8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        m22878Y().m12480l0(str);
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        m22880b0();
        m22879a0();
        return super.mo14048v();
    }

    @Override // com.adguard.android.p298ui.fragment.BackButtonFragment
    /* JADX INFO: renamed from: y */
    public void mo18055y() {
        m22880b0();
        m22879a0();
        super.mo18055y();
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.statistics.RecentActivityFragment$h */
    /* JADX INFO: compiled from: RecentActivityFragment.kt */
    @Metadata(m34208d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/android/ui/fragment/statistics/RecentActivityFragment$h", "Landroid/text/TextWatcher;", "", "s", "", "start", "before", "count", "Le7/E;", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "after", "beforeTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6491h implements TextWatcher {
        public C6491h() {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s10, int start, int before, int count) {
            if (s10 == null || StringsJVM.m8997y(s10)) {
                RecentActivityFragment.this.m22880b0();
            } else {
                RecentActivityFragment.this.m22883e0(s10.toString());
            }
            RecentActivityFragment.this.m22878Y().m12481m0(s10 != null ? s10.toString() : null);
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
        }
    }
}
