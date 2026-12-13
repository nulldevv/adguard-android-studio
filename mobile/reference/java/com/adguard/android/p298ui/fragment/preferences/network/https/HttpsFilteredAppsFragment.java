package com.adguard.android.p298ui.fragment.preferences.network.https;

import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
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
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.activity.HttpsCaActivationActivity;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.preferences.network.https.HttpsFilteredAppsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p045E4.ActViewConfiguration2;
import p045E4.ActViewConfiguration3;
import p046E5.Icon;
import p055F4.DefaultActPackager;
import p055F4.SceneStartPackager;
import p090J.CheckHttpsCaEvent;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.Strings2;
import p145O4.PrimaryTransformStrategy;
import p152P1.BackButtonTelemetryTrackingFragment;
import p183S2.HttpsFilteredAppsViewModel;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7994j;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p337g.AppExtensions;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p348h.AppsProvider;
import p354h5.Animation;
import p367i7.Comparisons;
import p407m3.Bus;
import p407m3.Threading;
import p442p5.EndImage;
import p442p5.MiddleImage;
import p442p5.StartImage;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p488t7.InterfaceC10192p;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p538y3.StringExtensions4;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.SceneDialog;
import p557N4.AbstractC1350S;
import p557N4.C1383u;
import p557N4.C1384v;
import p557N4.C1386x;
import p557N4.CustomSettingsHandler;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RVFastScroller;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0006cdefghB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\rJ\u001d\u0010\u0014\u001a\u00020\u00132\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001b\u001a\u00060\u001aR\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010\u001e\u001a\u00060\u001dR\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ-\u0010&\u001a\u0004\u0018\u00010\n2\u0006\u0010!\u001a\u00020 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J!\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0016¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0007H\u0016¢\u0006\u0004\b.\u0010\u0003J)\u00104\u001a\u00020\u00072\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105R\u001b\u0010;\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b9\u0010:R\u001b\u0010@\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00108\u001a\u0004\b>\u0010?R'\u0010G\u001a\u000e\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020C0A8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u00108\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u00108\u001a\u0004\bJ\u0010KR\u0016\u0010P\u001a\u00020M8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bN\u0010OR\u0016\u0010T\u001a\u00020Q8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bR\u0010SR\u0016\u0010X\u001a\u00020U8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010[\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bY\u0010ZR\u0018\u0010_\u001a\u0004\u0018\u00010\\8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010b\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010a¨\u0006i"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "LP1/j;", "<init>", "()V", "LC5/b;", "LS2/b$g;", "configurationHolder", "Le7/E;", "d0", "(LC5/b;)V", "Landroid/view/View;", "option", "a0", "(Landroid/view/View;)V", "sourceView", "e0", "Z", "f0", "holder", "LN4/Q;", "c0", "(LC5/b;)LN4/Q;", "LS2/b$d;", "groupToShow", "LX4/a;", "colorStrategy", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;", "T", "(LS2/b$d;LX4/a;)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f;", "U", "(LS2/b$d;)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "v", "()Z", "onDestroyView", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lm3/e;", "m", "Le7/g;", "A", "()Lm3/e;", "bus", "LS2/b;", "n", "X", "()LS2/b;", "vm", "Lx5/n;", "", "LE5/b;", "o", "V", "()Lx5/n;", "iconCache", "Lm3/N;", "p", "W", "()Lm3/N;", "threading", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "q", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "Landroidx/recyclerview/widget/RecyclerView;", "r", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "s", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "t", "LN4/Q;", "recyclerAssistant", "LA2/b;", "u", "LA2/b;", "transitiveWarningHandler", "Lg5/q;", "Lg5/q;", "softInputModeAssistant", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsFilteredAppsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u0017\u0010!R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u001c\u001a\u0004\b\u001f\u0010\u001eR\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\"\u001a\u0004\b\u001b\u0010#¨\u0006$"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;", "LN4/x;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "", Action.NAME_ATTRIBUTE, "packageName", "", "uid", "", "trafficRoutingEnabled", "LC5/a;", "checkedHolder", "functionalityAvailable", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Ljava/lang/String;Ljava/lang/String;IZLC5/a;ZLX4/a;)V", "g", "Ljava/lang/String;", "l", "()Ljava/lang/String;", "h", "m", IntegerTokenConverter.CONVERTER_KEY, "I", "n", "()I", "j", "Z", "getTrafficRoutingEnabled", "()Z", "k", "LC5/a;", "()LC5/a;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5516a extends C1386x<C5516a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Holder<Boolean> checkedHolder;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final boolean functionalityAvailable;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ HttpsFilteredAppsFragment f19651n;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19652e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f19653i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HttpsFilteredAppsFragment f19654j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f19655k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f19656l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f19657m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Holder<Boolean> f19658n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ int f19659o;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11268a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f19660e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Holder<Boolean> f19661i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ HttpsFilteredAppsFragment f19662j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f19663k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ ConstructITS f19664l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11268a(boolean z9, Holder<Boolean> holder, HttpsFilteredAppsFragment httpsFilteredAppsFragment, int i10, ConstructITS constructITS) {
                    super(1);
                    this.f19660e = z9;
                    this.f19661i = holder;
                    this.f19662j = httpsFilteredAppsFragment;
                    this.f19663k = i10;
                    this.f19664l = constructITS;
                }

                /* JADX INFO: renamed from: a */
                public final void m19990a(boolean z9) {
                    if (this.f19660e) {
                        this.f19661i.m1362b(Boolean.valueOf(z9));
                        this.f19662j.m19977X().m10609o(this.f19663k, z9);
                    } else {
                        this.f19664l.setCheckedQuietly(false);
                        Navigation2.m29032x(Navigation2.f32346a, this.f19662j.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19990a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z9, HttpsFilteredAppsFragment httpsFilteredAppsFragment, boolean z10, String str2, ColorStrategy colorStrategy, Holder<Boolean> holder, int i10) {
                super(3);
                this.f19652e = str;
                this.f19653i = z9;
                this.f19654j = httpsFilteredAppsFragment;
                this.f19655k = z10;
                this.f19656l = str2;
                this.f19657m = colorStrategy;
                this.f19658n = holder;
                this.f19659o = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m19989a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                String strM23996e;
                Drawable drawable;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f19652e);
                if (this.f19653i) {
                    strM23996e = !this.f19655k ? FragmentExtensions.m23996e(this.f19654j, C7996l.f29445Vf, new Object[0], null, 4, null) : null;
                } else {
                    strM23996e = FragmentExtensions.m23996e(this.f19654j, C7996l.f29554Y3, new Object[0], null, 4, null);
                }
                view.setMiddleNote(strM23996e);
                Icon icon = (Icon) this.f19654j.m19970V().m39907i(this.f19656l);
                StartImage.a.m37261b(view, (icon == null || (drawable = icon.getDrawable()) == null) ? null : ViewColorStrategyExtensions.m13525f(drawable, this.f19657m), false, 2, null);
                view.m24350w(this.f19653i ? this.f19658n.m1361a().booleanValue() : false, new C11268a(this.f19653i, this.f19658n, this.f19654j, this.f19659o, view));
                ViewColorStrategyExtensions.m13527h(view, this.f19657m);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m19989a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$b */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5516a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19665e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f19666i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f19667j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f19668k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f19669l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Holder<Boolean> f19670m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ boolean f19671n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ ColorStrategy f19672o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HttpsFilteredAppsFragment httpsFilteredAppsFragment, String str, String str2, int i10, boolean z9, Holder<Boolean> holder, boolean z10, ColorStrategy colorStrategy) {
                super(0);
                this.f19665e = httpsFilteredAppsFragment;
                this.f19666i = str;
                this.f19667j = str2;
                this.f19668k = i10;
                this.f19669l = z9;
                this.f19670m = holder;
                this.f19671n = z10;
                this.f19672o = colorStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5516a invoke() {
                return new C5516a(this.f19665e, this.f19666i, this.f19667j, this.f19668k, this.f19669l, new Holder(this.f19670m.m1361a()), this.f19671n, this.f19672o);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$c */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5516a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19673e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f19673e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5516a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f19673e, it.getPackageName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$a$d */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5516a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19674e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f19675i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f19676j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f19677k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f19678l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, int i10, Holder<Boolean> holder, boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f19674e = str;
                this.f19675i = i10;
                this.f19676j = holder;
                this.f19677k = z9;
                this.f19678l = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5516a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f19674e, it.getName()) && this.f19675i == it.getUid() && this.f19676j.m1361a().booleanValue() == it.m19983i().m1361a().booleanValue() && this.f19677k == it.getFunctionalityAvailable() && this.f19678l == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5516a(HttpsFilteredAppsFragment httpsFilteredAppsFragment, String name, String packageName, int i10, boolean z9, Holder<Boolean> checkedHolder, boolean z10, ColorStrategy colorStrategy) {
            super(new a(name, z10, httpsFilteredAppsFragment, z9, packageName, colorStrategy, checkedHolder, i10), new b(httpsFilteredAppsFragment, name, packageName, i10, z9, checkedHolder, z10, colorStrategy), new c(packageName), new d(name, i10, checkedHolder, z10, colorStrategy), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(checkedHolder, "checkedHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f19651n = httpsFilteredAppsFragment;
            this.name = name;
            this.packageName = packageName;
            this.uid = i10;
            this.trafficRoutingEnabled = z9;
            this.checkedHolder = checkedHolder;
            this.functionalityAvailable = z10;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i */
        public final Holder<Boolean> m19983i() {
            return this.checkedHolder;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getFunctionalityAvailable() {
            return this.functionalityAvailable;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001Be\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\f\u001a\u00020\b\u0012\u0010\u0010\u000f\u001a\f\u0012\b\u0012\u00060\u000eR\u00020\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001d\u0010%R\u0017\u0010\f\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010 \u001a\u0004\b#\u0010\"R!\u0010\u000f\u001a\f\u0012\b\u0012\u00060\u000eR\u00020\u00020\r8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010$\u001a\u0004\b)\u0010%R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b\u001f\u0010+¨\u0006,"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;", "LN4/u;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "", "id", "", Action.NAME_ATTRIBUTE, "summary", "", "trafficRoutingEnabled", "LC5/a;", "checkedHolder", "functionalityAvailable", "", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$c;", "inGroupApps", "openedHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;ILjava/lang/String;Ljava/lang/String;ZLC5/a;ZLjava/util/List;LC5/a;LX4/a;)V", "g", "I", "l", "()I", "h", "Ljava/lang/String;", "n", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "p", "j", "Z", "getTrafficRoutingEnabled", "()Z", "k", "LC5/a;", "()LC5/a;", "m", "Ljava/util/List;", "()Ljava/util/List;", "o", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5517b extends C1383u<C5517b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int id;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String summary;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Holder<Boolean> checkedHolder;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final boolean functionalityAvailable;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final List<C5518c> inGroupApps;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: o, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ HttpsFilteredAppsFragment f19688p;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITIDS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19689e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f19690i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f19691j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ HttpsFilteredAppsFragment f19692k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f19693l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ List<C5518c> f19694m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Holder<Boolean> f19695n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Holder<Boolean> f19696o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ ColorStrategy f19697p;

            /* JADX INFO: renamed from: q */
            public final /* synthetic */ int f19698q;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11269a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f19699e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Holder<Boolean> f19700i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ HttpsFilteredAppsFragment f19701j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f19702k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ ConstructITIDS f19703l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11269a(boolean z9, Holder<Boolean> holder, HttpsFilteredAppsFragment httpsFilteredAppsFragment, int i10, ConstructITIDS constructITIDS) {
                    super(1);
                    this.f19699e = z9;
                    this.f19700i = holder;
                    this.f19701j = httpsFilteredAppsFragment;
                    this.f19702k = i10;
                    this.f19703l = constructITIDS;
                }

                /* JADX INFO: renamed from: a */
                public final void m20005a(boolean z9) {
                    if (this.f19699e) {
                        this.f19700i.m1362b(Boolean.valueOf(z9));
                        this.f19701j.m19977X().m10609o(this.f19702k, z9);
                    } else {
                        this.f19703l.setCheckedQuietly(false);
                        Navigation2.m29032x(Navigation2.f32346a, this.f19701j.getContext(), PromoActivity.class, null, null, null, 0, 60, null);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20005a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$a$b */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "opened", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITIDS f19704e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ConstructITIDS constructITIDS) {
                    super(1);
                    this.f19704e = constructITIDS;
                }

                /* JADX INFO: renamed from: a */
                public final void m20006a(boolean z9) {
                    MiddleImage.a.m37258a(this.f19704e, z9 ? C7989e.f27481k0 : C7989e.f27466h0, false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20006a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, boolean z9, HttpsFilteredAppsFragment httpsFilteredAppsFragment, boolean z10, List<C5518c> list, Holder<Boolean> holder, Holder<Boolean> holder2, ColorStrategy colorStrategy, int i10) {
                super(3);
                this.f19689e = str;
                this.f19690i = str2;
                this.f19691j = z9;
                this.f19692k = httpsFilteredAppsFragment;
                this.f19693l = z10;
                this.f19694m = list;
                this.f19695n = holder;
                this.f19696o = holder2;
                this.f19697p = colorStrategy;
                this.f19698q = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m20003c(Holder openedHolder, Function1 setMiddleIcon, RecyclerAdapter.b assistant, UniversalViewHolder.a this_null, List inGroupApps, View view) {
                Intrinsics3.m34267g(openedHolder, "$openedHolder");
                Intrinsics3.m34267g(setMiddleIcon, "$setMiddleIcon");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this_null, "$this_null");
                Intrinsics3.m34267g(inGroupApps, "$inGroupApps");
                boolean zBooleanValue = ((Boolean) openedHolder.m1361a()).booleanValue();
                openedHolder.m1362b(Boolean.valueOf(!((Boolean) openedHolder.m1361a()).booleanValue()));
                setMiddleIcon.invoke(openedHolder.m1361a());
                if (zBooleanValue) {
                    assistant.m8640m(this_null, inGroupApps.size());
                } else {
                    assistant.m8631d(this_null, inGroupApps);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m20004b(final UniversalViewHolder.a aVar, ConstructITIDS view, final RecyclerAdapter.b assistant) {
                String strM23996e;
                Drawable drawable;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                view.m24326t(this.f19689e, this.f19690i);
                if (this.f19691j) {
                    strM23996e = !this.f19693l ? FragmentExtensions.m23996e(this.f19692k, C7996l.f29445Vf, new Object[0], null, 4, null) : null;
                } else {
                    strM23996e = FragmentExtensions.m23996e(this.f19692k, C7996l.f29554Y3, new Object[0], null, 4, null);
                }
                view.setMiddleNote(strM23996e);
                List<C5518c> list = this.f19694m;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C5518c) it.next()).getPackageName());
                }
                String str = (String) _Collections.m28216n0(_Collections.m28183Q0(arrayList));
                if (str != null) {
                    HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.f19692k;
                    ColorStrategy colorStrategy = this.f19697p;
                    Icon icon = (Icon) httpsFilteredAppsFragment.m19970V().m39907i(str);
                    StartImage.a.m37261b(view, (icon == null || (drawable = icon.getDrawable()) == null) ? null : ViewColorStrategyExtensions.m13525f(drawable, colorStrategy), false, 2, null);
                }
                final b bVar = new b(view);
                bVar.invoke(this.f19695n.m1361a());
                view.m24327u(this.f19691j ? this.f19696o.m1361a().booleanValue() : false, new C11269a(this.f19691j, this.f19696o, this.f19692k, this.f19698q, view));
                if (this.f19691j) {
                    view.m24325s();
                }
                final Holder<Boolean> holder = this.f19695n;
                final List<C5518c> list2 = this.f19694m;
                view.setOnClickListener(new View.OnClickListener() { // from class: Z1.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HttpsFilteredAppsFragment.C5517b.a.m20003c(holder, bVar, assistant, aVar, list2, view2);
                    }
                });
                ViewColorStrategyExtensions.m13527h(view, this.f19697p);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITIDS constructITIDS, RecyclerAdapter.b bVar) {
                m20004b(aVar, constructITIDS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$b */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5517b> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19705e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f19706i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f19707j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f19708k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f19709l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Holder<Boolean> f19710m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ boolean f19711n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ List<C5518c> f19712o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ ColorStrategy f19713p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HttpsFilteredAppsFragment httpsFilteredAppsFragment, int i10, String str, String str2, boolean z9, Holder<Boolean> holder, boolean z10, List<C5518c> list, ColorStrategy colorStrategy) {
                super(0);
                this.f19705e = httpsFilteredAppsFragment;
                this.f19706i = i10;
                this.f19707j = str;
                this.f19708k = str2;
                this.f19709l = z9;
                this.f19710m = holder;
                this.f19711n = z10;
                this.f19712o = list;
                this.f19713p = colorStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5517b invoke() {
                return new C5517b(this.f19705e, this.f19706i, this.f19707j, this.f19708k, this.f19709l, new Holder(this.f19710m.m1361a()), this.f19711n, this.f19712o, new Holder(Boolean.FALSE), this.f19713p);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$c */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5517b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f19714e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f19714e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5517b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19714e == it.getId());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$b$d */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5517b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19715e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f19716i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f19717j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f19718k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f19719l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f19720m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, String str2, Holder<Boolean> holder, boolean z9, Holder<Boolean> holder2, ColorStrategy colorStrategy) {
                super(1);
                this.f19715e = str;
                this.f19716i = str2;
                this.f19717j = holder;
                this.f19718k = z9;
                this.f19719l = holder2;
                this.f19720m = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5517b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f19715e, it.getName()) && Intrinsics3.m34262b(this.f19716i, it.getSummary()) && this.f19717j.m1361a().booleanValue() == it.m19994i().m1361a().booleanValue() && this.f19718k == it.getFunctionalityAvailable() && this.f19719l.m1361a().booleanValue() == it.m20000o().m1361a().booleanValue() && this.f19720m == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5517b(HttpsFilteredAppsFragment httpsFilteredAppsFragment, int i10, String name, String summary, boolean z9, Holder<Boolean> checkedHolder, boolean z10, List<C5518c> inGroupApps, Holder<Boolean> openedHolder, ColorStrategy colorStrategy) {
            super(new a(name, summary, z10, httpsFilteredAppsFragment, z9, inGroupApps, openedHolder, checkedHolder, colorStrategy, i10), new b(httpsFilteredAppsFragment, i10, name, summary, z9, checkedHolder, z10, inGroupApps, colorStrategy), new c(i10), new d(name, summary, checkedHolder, z10, openedHolder, colorStrategy), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(summary, "summary");
            Intrinsics3.m34267g(checkedHolder, "checkedHolder");
            Intrinsics3.m34267g(inGroupApps, "inGroupApps");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f19688p = httpsFilteredAppsFragment;
            this.id = i10;
            this.name = name;
            this.summary = summary;
            this.trafficRoutingEnabled = z9;
            this.checkedHolder = checkedHolder;
            this.functionalityAvailable = z10;
            this.inGroupApps = inGroupApps;
            this.openedHolder = openedHolder;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i */
        public final Holder<Boolean> m19994i() {
            return this.checkedHolder;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getFunctionalityAvailable() {
            return this.functionalityAvailable;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: m */
        public final List<C5518c> m19998m() {
            return this.inGroupApps;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: o */
        public final Holder<Boolean> m20000o() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: p, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R!\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$c;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "", Action.NAME_ATTRIBUTE, "packageName", "", "uid", "LC5/b;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;", "appGroupHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;LX4/a;)V", "g", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "h", "l", IntegerTokenConverter.CONVERTER_KEY, "I", "getUid", "()I", "j", "LC5/b;", "()LC5/b;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5518c extends C1384v<C5518c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final OptionalHolder<C5517b> appGroupHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ HttpsFilteredAppsFragment f19726l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19727e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsFilteredAppsFragment f19728i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f19729j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f19730k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, HttpsFilteredAppsFragment httpsFilteredAppsFragment, String str2, ColorStrategy colorStrategy) {
                super(3);
                this.f19727e = str;
                this.f19728i = httpsFilteredAppsFragment;
                this.f19729j = str2;
                this.f19730k = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m20014a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Drawable drawable;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f19727e);
                Icon icon = (Icon) this.f19728i.m19970V().m39907i(this.f19729j);
                StartImage.a.m37261b(view, (icon == null || (drawable = icon.getDrawable()) == null) ? null : ViewColorStrategyExtensions.m13525f(drawable, this.f19730k), false, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setBackgroundColor(ColorExtensions.m40365a(context, C7986b.f27286g));
                view.setClickable(false);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m20014a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c$b */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5518c> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19731e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f19732i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f19733j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f19734k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<C5517b> f19735l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f19736m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HttpsFilteredAppsFragment httpsFilteredAppsFragment, String str, String str2, int i10, OptionalHolder<C5517b> optionalHolder, ColorStrategy colorStrategy) {
                super(0);
                this.f19731e = httpsFilteredAppsFragment;
                this.f19732i = str;
                this.f19733j = str2;
                this.f19734k = i10;
                this.f19735l = optionalHolder;
                this.f19736m = colorStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5518c invoke() {
                return new C5518c(this.f19731e, this.f19732i, this.f19733j, this.f19734k, new OptionalHolder(this.f19735l.m1363a()), this.f19736m);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c$c */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5518c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19737e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f19737e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5518c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f19737e, it.getPackageName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$c$d */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5518c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f19738e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ColorStrategy colorStrategy) {
                super(1);
                this.f19738e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5518c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19738e == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5518c(HttpsFilteredAppsFragment httpsFilteredAppsFragment, String name, String packageName, int i10, OptionalHolder<C5517b> appGroupHolder, ColorStrategy colorStrategy) {
            super(new a(name, httpsFilteredAppsFragment, packageName, colorStrategy), new b(httpsFilteredAppsFragment, name, packageName, i10, appGroupHolder, colorStrategy), new c(packageName), new d(colorStrategy), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appGroupHolder, "appGroupHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f19726l = httpsFilteredAppsFragment;
            this.name = name;
            this.packageName = packageName;
            this.uid = i10;
            this.appGroupHolder = appGroupHolder;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i */
        public final OptionalHolder<C5517b> m20010i() {
            return this.appGroupHolder;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R!\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$d;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "", Action.NAME_ATTRIBUTE, "packageName", "", "uid", "LC5/b;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f;", "appGroupHolder", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;)V", "g", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "h", "j", "I", "k", "()I", "LC5/b;", "getAppGroupHolder", "()LC5/b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5519d extends C1384v<C5519d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final OptionalHolder<C5521f> appGroupHolder;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ HttpsFilteredAppsFragment f19743k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19744e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsFilteredAppsFragment f19745i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f19746j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, HttpsFilteredAppsFragment httpsFilteredAppsFragment, String str2) {
                super(3);
                this.f19744e = str;
                this.f19745i = httpsFilteredAppsFragment;
                this.f19746j = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m20021a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f19744e);
                Icon icon = (Icon) this.f19745i.m19970V().m39907i(this.f19746j);
                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setBackgroundColor(ColorExtensions.m40365a(context, C7986b.f27286g));
                view.setClickable(false);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m20021a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d$b */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5519d> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19747e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f19748i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f19749j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f19750k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<C5521f> f19751l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HttpsFilteredAppsFragment httpsFilteredAppsFragment, String str, String str2, int i10, OptionalHolder<C5521f> optionalHolder) {
                super(0);
                this.f19747e = httpsFilteredAppsFragment;
                this.f19748i = str;
                this.f19749j = str2;
                this.f19750k = i10;
                this.f19751l = optionalHolder;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5519d invoke() {
                return new C5519d(this.f19747e, this.f19748i, this.f19749j, this.f19750k, new OptionalHolder(this.f19751l.m1363a()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d$c */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5519d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19752e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f19752e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5519d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f19752e, it.getPackageName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$d$d */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5519d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19753e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f19754i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, int i10) {
                super(1);
                this.f19753e = str;
                this.f19754i = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5519d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f19753e, it.getName()) && it.getUid() == this.f19754i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5519d(HttpsFilteredAppsFragment httpsFilteredAppsFragment, String name, String packageName, int i10, OptionalHolder<C5521f> appGroupHolder) {
            super(new a(name, httpsFilteredAppsFragment, packageName), new b(httpsFilteredAppsFragment, name, packageName, i10, appGroupHolder), new c(packageName), new d(name, i10), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appGroupHolder, "appGroupHolder");
            this.f19743k = httpsFilteredAppsFragment;
            this.name = name;
            this.packageName = packageName;
            this.uid = i10;
            this.appGroupHolder = appGroupHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$e */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5520e extends AbstractC1350S<C5520e> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$e$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f19756e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m20025a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m20025a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$e$b */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5520e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19757e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5520e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$e$c */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5520e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f19758e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5520e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5520e() {
            super(C7991g.f28390n4, a.f19756e, null, b.f19757e, c.f19758e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017R!\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "", "id", "", Action.NAME_ATTRIBUTE, "summary", "", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$d;", "inGroupApps", "LC5/a;", "", "openedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;LC5/a;)V", "g", "I", IntegerTokenConverter.CONVERTER_KEY, "()I", "h", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "l", "Ljava/util/List;", "getInGroupApps", "()Ljava/util/List;", "k", "LC5/a;", "()LC5/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5521f extends C1384v<C5521f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int id;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String summary;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final List<C5519d> inGroupApps;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ HttpsFilteredAppsFragment f19764l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19765e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f19766i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<C5519d> f19767j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f19768k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ HttpsFilteredAppsFragment f19769l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "opened", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11270a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITI f19770e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11270a(ConstructITI constructITI) {
                    super(1);
                    this.f19770e = constructITI;
                }

                /* JADX INFO: renamed from: a */
                public final void m20035a(boolean z9) {
                    EndImage.a.m37252a(this.f19770e, z9 ? C7989e.f27481k0 : C7989e.f27466h0, false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20035a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, List<C5519d> list, Holder<Boolean> holder, HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                super(3);
                this.f19765e = str;
                this.f19766i = str2;
                this.f19767j = list;
                this.f19768k = holder;
                this.f19769l = httpsFilteredAppsFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m20033c(Holder openedHolder, Function1 setEndIcon, RecyclerAdapter.b assistant, UniversalViewHolder.a this_null, List inGroupApps, View view) {
                Intrinsics3.m34267g(openedHolder, "$openedHolder");
                Intrinsics3.m34267g(setEndIcon, "$setEndIcon");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this_null, "$this_null");
                Intrinsics3.m34267g(inGroupApps, "$inGroupApps");
                boolean zBooleanValue = ((Boolean) openedHolder.m1361a()).booleanValue();
                openedHolder.m1362b(Boolean.valueOf(!((Boolean) openedHolder.m1361a()).booleanValue()));
                setEndIcon.invoke(openedHolder.m1361a());
                if (zBooleanValue) {
                    assistant.m8640m(this_null, inGroupApps.size());
                } else {
                    assistant.m8631d(this_null, inGroupApps);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m20034b(final UniversalViewHolder.a aVar, ConstructITI view, final RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                view.m24298s(this.f19765e, this.f19766i);
                List<C5519d> list = this.f19767j;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C5519d) it.next()).getPackageName());
                }
                String str = (String) _Collections.m28216n0(_Collections.m28183Q0(arrayList));
                if (str != null) {
                    Icon icon = (Icon) this.f19769l.m19970V().m39907i(str);
                    StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                }
                final C11270a c11270a = new C11270a(view);
                c11270a.invoke(this.f19768k.m1361a());
                final Holder<Boolean> holder = this.f19768k;
                final List<C5519d> list2 = this.f19767j;
                view.setOnClickListener(new View.OnClickListener() { // from class: Z1.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HttpsFilteredAppsFragment.C5521f.a.m20033c(holder, c11270a, assistant, aVar, list2, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m20034b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f$b */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5521f> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19771e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f19772i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f19773j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f19774k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ List<C5519d> f19775l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HttpsFilteredAppsFragment httpsFilteredAppsFragment, int i10, String str, String str2, List<C5519d> list) {
                super(0);
                this.f19771e = httpsFilteredAppsFragment;
                this.f19772i = i10;
                this.f19773j = str;
                this.f19774k = str2;
                this.f19775l = list;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5521f invoke() {
                return new C5521f(this.f19771e, this.f19772i, this.f19773j, this.f19774k, this.f19775l, new Holder(Boolean.FALSE));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f$c */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5521f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f19776e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f19776e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5521f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19776e == it.getId());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$f$d */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5521f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19777e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f19778i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f19779j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, String str2, Holder<Boolean> holder) {
                super(1);
                this.f19777e = str;
                this.f19778i = str2;
                this.f19779j = holder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5521f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f19777e, it.getName()) && Intrinsics3.m34262b(this.f19778i, it.getSummary()) && this.f19779j.m1361a().booleanValue() == it.m20030k().m1361a().booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5521f(HttpsFilteredAppsFragment httpsFilteredAppsFragment, int i10, String name, String summary, List<C5519d> inGroupApps, Holder<Boolean> openedHolder) {
            super(new a(name, summary, inGroupApps, openedHolder, httpsFilteredAppsFragment), new b(httpsFilteredAppsFragment, i10, name, summary, inGroupApps), new c(i10), new d(name, summary, openedHolder), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(summary, "summary");
            Intrinsics3.m34267g(inGroupApps, "inGroupApps");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            this.f19764l = httpsFilteredAppsFragment;
            this.id = i10;
            this.name = name;
            this.summary = summary;
            this.inGroupApps = inGroupApps;
            this.openedHolder = openedHolder;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getId() {
            return this.id;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m20030k() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LS2/b$g;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5522g extends Lambda implements Function1<OptionalHolder<HttpsFilteredAppsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f19780e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteredAppsFragment f19781i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f19782j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ImageView f19783k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ CollapsingView f19784l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ViewGroup f19785m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ConstructLEIT f19786n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ View f19787o;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f19788e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImageView f19789i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, ImageView imageView) {
                super(0);
                this.f19788e = view;
                this.f19789i = imageView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f19788e.setEnabled(true);
                this.f19789i.setEnabled(true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$g$b */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CollapsingView f19790e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(CollapsingView collapsingView) {
                super(0);
                this.f19790e = collapsingView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CollapsingView collapsingView = this.f19790e;
                if (collapsingView != null) {
                    collapsingView.setExpanded(false);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5522g(ImageView imageView, HttpsFilteredAppsFragment httpsFilteredAppsFragment, View view, ImageView imageView2, CollapsingView collapsingView, ViewGroup viewGroup, ConstructLEIT constructLEIT, View view2) {
            super(1);
            this.f19780e = imageView;
            this.f19781i = httpsFilteredAppsFragment;
            this.f19782j = view;
            this.f19783k = imageView2;
            this.f19784l = collapsingView;
            this.f19785m = viewGroup;
            this.f19786n = constructLEIT;
            this.f19787o = view2;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$ArrayArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX INFO: renamed from: a */
        public final void m20039a(OptionalHolder<HttpsFilteredAppsViewModel.Configuration> configurationHolder) {
            ConstructLEIT constructLEIT;
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            HttpsFilteredAppsViewModel.Configuration configurationM1363a = configurationHolder.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            ImageView icon = this.f19780e;
            Intrinsics3.m34266f(icon, "$icon");
            ViewColorStrategyExtensions.m13526g(icon, configurationM1363a.getColorStrategy());
            this.f19781i.m19980d0(configurationHolder);
            RecyclerAssistant recyclerAssistant = this.f19781i.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.f19781i;
            httpsFilteredAppsFragment.recyclerAssistant = httpsFilteredAppsFragment.m19979c0(configurationHolder);
            Animation animation = Animation.f32811a;
            AnimationView animationView = this.f19781i.preloader;
            RecyclerView recyclerView = null;
            if (animationView == null) {
                Intrinsics3.m34284x("preloader");
                animationView = null;
            }
            RecyclerView recyclerView2 = this.f19781i.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics3.m34284x("recyclerView");
                recyclerView2 = null;
            }
            View view = this.f19782j;
            ImageView imageView = this.f19783k;
            animation.m29573n(animationView, new View[]{recyclerView2, view, imageView, this.f19784l, this.f19785m}, new a(view, imageView));
            CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
            CollapsingView collapsingView = this.f19784l;
            ConstructLEIT constructLEIT2 = this.f19781i.searchView;
            if (constructLEIT2 == null) {
                Intrinsics3.m34284x("searchView");
                constructLEIT = null;
            } else {
                constructLEIT = constructLEIT2;
            }
            ConstructLEIT constructLEIT3 = this.f19786n;
            CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
            collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT, constructLEIT3, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28099w8), Integer.valueOf(C7990f.f27990m9)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
            RecyclerView recyclerView3 = this.f19781i.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics3.m34284x("recyclerView");
            } else {
                recyclerView = recyclerView3;
            }
            Context context = this.f19787o.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int iM40365a = ColorExtensions.m40365a(context, C7986b.f27305z);
            Context context2 = this.f19787o.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            new RVFastScroller(recyclerView, iM40365a, ColorExtensions.m40365a(context2, C7986b.f27267A), new b(this.f19784l));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<HttpsFilteredAppsViewModel.Configuration> optionalHolder) {
            m20039a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$h */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5523h implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f19791a;

        public C5523h(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f19791a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f19791a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f19791a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "a", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5524i extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/d;", "Le7/E;", "a", "(LF4/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SceneStartPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19793e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsFilteredAppsFragment f19794i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f19795j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "", "a", "(Landroid/view/View;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11271a extends Lambda implements Function1<View, Integer> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19796e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsFilteredAppsFragment f19797i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f19798j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11271a(Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4, HttpsFilteredAppsFragment httpsFilteredAppsFragment, int i10) {
                    super(1);
                    this.f19796e = ref4;
                    this.f19797i = httpsFilteredAppsFragment;
                    this.f19798j = i10;
                }

                /* JADX WARN: Type inference failed for: r0v3, types: [S2.b$h, T] */
                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Integer invoke(View it) {
                    Intrinsics3.m34267g(it, "it");
                    this.f19796e.f36707e = this.f19797i.m19977X().m10617z();
                    return Integer.valueOf(this.f19798j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4, HttpsFilteredAppsFragment httpsFilteredAppsFragment, int i10) {
                super(1);
                this.f19793e = ref4;
                this.f19794i = httpsFilteredAppsFragment;
                this.f19795j = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m20041a(SceneStartPackager onStart) {
                Intrinsics3.m34267g(onStart, "$this$onStart");
                onStart.m3175b(new C11271a(this.f19793e, this.f19794i, this.f19795j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SceneStartPackager sceneStartPackager) {
                m20041a(sceneStartPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$b */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f19799e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19800i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f19801j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$b$a */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f19802e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19803i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f19804j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11272a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f19805e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19806i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11272a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4) {
                        super(1);
                        this.f19805e = interfaceC10192p;
                        this.f19806i = ref4;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m20046c(InterfaceC10192p applyFilterHttpsTrafficAllowedAndNotifySync, Ref4 bundle, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(applyFilterHttpsTrafficAllowedAndNotifySync, "$applyFilterHttpsTrafficAllowedAndNotifySync");
                        Intrinsics3.m34267g(bundle, "$bundle");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        applyFilterHttpsTrafficAllowedAndNotifySync.invoke(dialog, progress, ((HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic) bundle.f36707e).m10638b(), Integer.valueOf(C7996l.f28771Fe));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m20047b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30642xe);
                        final InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> interfaceC10192p = this.f19805e;
                        final Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4 = this.f19806i;
                        positive.m2910d(new DialogInterface.b() { // from class: Z1.o
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                HttpsFilteredAppsFragment.C5524i.b.a.C11272a.m20046c(interfaceC10192p, ref4, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20047b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11273b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19807e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f19808i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ int f19809j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11273b(Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4, InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, int i10) {
                        super(1);
                        this.f19807e = ref4;
                        this.f19808i = interfaceC10192p;
                        this.f19809j = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m20049c(Ref4 bundle, InterfaceC10192p applyFilterHttpsTrafficAllowedAndNotifySync, int i10, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(bundle, "$bundle");
                        Intrinsics3.m34267g(applyFilterHttpsTrafficAllowedAndNotifySync, "$applyFilterHttpsTrafficAllowedAndNotifySync");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        if (((HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic) bundle.f36707e).getUnsafeAppsExist()) {
                            dialog.mo23881e(i10);
                        } else {
                            applyFilterHttpsTrafficAllowedAndNotifySync.invoke(dialog, progress, ((HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic) bundle.f36707e).m10638b(), Integer.valueOf(C7996l.f28728Ee));
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m20050b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f30556ve);
                        final Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4 = this.f19807e;
                        final InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> interfaceC10192p = this.f19808i;
                        final int i10 = this.f19809j;
                        neutral.m2910d(new DialogInterface.b() { // from class: Z1.p
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                HttpsFilteredAppsFragment.C5524i.b.a.C11273b.m20049c(ref4, interfaceC10192p, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20050b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4, int i10) {
                    super(1);
                    this.f19802e = interfaceC10192p;
                    this.f19803i = ref4;
                    this.f19804j = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m20044a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11272a(this.f19802e, this.f19803i));
                    buttons.m2883o(new C11273b(this.f19803i, this.f19802e, this.f19804j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20044a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4, int i10) {
                super(1);
                this.f19799e = interfaceC10192p;
                this.f19800i = ref4;
                this.f19801j = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m20043a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f30728ze);
                defaultAct.m3169h().m1315g(C7996l.f30685ye);
                defaultAct.m3165d(new a(this.f19799e, this.f19800i, this.f19801j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20043a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19810e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsFilteredAppsFragment f19811i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f19812j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f19813k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19814e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsFilteredAppsFragment f19815i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11274a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19816e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ HttpsFilteredAppsFragment f19817i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11275a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19818e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ HttpsFilteredAppsFragment f19819i;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: Comparisons.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11276a<T> implements Comparator {
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t10, T t11) {
                                return Comparisons.m29845d(((C5521f) t10).getName(), ((C5521f) t11).getName());
                            }
                        }

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$a$b */
                        /* JADX INFO: compiled from: Comparisons.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class b<T> implements Comparator {
                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.util.Comparator
                            public final int compare(T t10, T t11) {
                                return Comparisons.m29845d(((b) t10).getName(), ((b) t11).getName());
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11275a(Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4, HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                            super(1);
                            this.f19818e = ref4;
                            this.f19819i = httpsFilteredAppsFragment;
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                            invoke2(list);
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(List<AbstractC1350S<?>> entities) {
                            Intrinsics3.m34267g(entities, "$this$entities");
                            List<HttpsFilteredAppsViewModel.AppGroupToShow> listM10639c = this.f19818e.f36707e.m10639c();
                            HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.f19819i;
                            ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM10639c, 10));
                            Iterator<T> it = listM10639c.iterator();
                            while (it.hasNext()) {
                                arrayList.add(httpsFilteredAppsFragment.m19976U((HttpsFilteredAppsViewModel.AppGroupToShow) it.next()));
                            }
                            entities.addAll(_Collections.m28185S0(arrayList, new C11276a()));
                            List<HttpsFilteredAppsViewModel.AppToShow> listM10641e = this.f19818e.f36707e.m10641e();
                            HttpsFilteredAppsFragment httpsFilteredAppsFragment2 = this.f19819i;
                            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM10641e, 10));
                            for (HttpsFilteredAppsViewModel.AppToShow appToShow : listM10641e) {
                                arrayList2.add(new b(httpsFilteredAppsFragment2, appToShow.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appToShow.getApp().getPackageName()));
                            }
                            entities.addAll(_Collections.m28185S0(arrayList2, new b()));
                        }
                    }

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$b */
                    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\t*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"com/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$i$c$a$a$b", "LN4/v;", "", Action.NAME_ATTRIBUTE, "packageName", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;Ljava/lang/String;Ljava/lang/String;)V", "g", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
                    public static final class b extends C1384v<b> {

                        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
                        public final String name;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$a$a$b$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
                        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11277a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ String f19821e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ HttpsFilteredAppsFragment f19822i;

                            /* JADX INFO: renamed from: j */
                            public final /* synthetic */ String f19823j;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11277a(String str, HttpsFilteredAppsFragment httpsFilteredAppsFragment, String str2) {
                                super(3);
                                this.f19821e = str;
                                this.f19822i = httpsFilteredAppsFragment;
                                this.f19823j = str2;
                            }

                            /* JADX INFO: renamed from: a */
                            public final void m20057a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                                Intrinsics3.m34267g(aVar, "$this$null");
                                Intrinsics3.m34267g(view, "view");
                                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                                view.setMiddleTitleSingleLine(true);
                                view.setMiddleTitle(this.f19821e);
                                Icon icon = (Icon) this.f19822i.m19970V().m39907i(this.f19823j);
                                StartImage.a.m37261b(view, icon != null ? icon.getDrawable() : null, false, 2, null);
                                view.setClickable(false);
                            }

                            @Override // p488t7.InterfaceC10191o
                            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                                m20057a(aVar, constructITI, bVar);
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public b(HttpsFilteredAppsFragment this$0, String name, String packageName) {
                            super(new C11277a(name, this$0, packageName), null, null, null, false, 30, null);
                            Intrinsics3.m34267g(this$0, "this$0");
                            Intrinsics3.m34267g(name, "name");
                            Intrinsics3.m34267g(packageName, "packageName");
                            this.name = name;
                        }

                        /* JADX INFO: renamed from: i, reason: from getter */
                        public final String getName() {
                            return this.name;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11274a(Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4, HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                        super(1);
                        this.f19816e = ref4;
                        this.f19817i = httpsFilteredAppsFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20055a(LinearRecyclerPackager linearRecycler) {
                        Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                        linearRecycler.m8719r(new C11275a(this.f19816e, this.f19817i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                        m20055a(linearRecyclerPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4, HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                    super(1);
                    this.f19814e = ref4;
                    this.f19815i = httpsFilteredAppsFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m20053c(Ref4 bundle, HttpsFilteredAppsFragment this$0, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(bundle, "$bundle");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                    if (recyclerView == null) {
                        return;
                    }
                    LinearRecyclerPackager2.m8586d(recyclerView, null, new C11274a(bundle, this$0), 2, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m20054b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    customView.m2896c(true);
                    final Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4 = this.f19814e;
                    final HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.f19815i;
                    customView.m2894a(new ActViewConfiguration3() { // from class: Z1.q
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            HttpsFilteredAppsFragment.C5524i.c.a.m20053c(ref4, httpsFilteredAppsFragment, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m20054b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f19824e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19825i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f19826j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b$a */
                /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> f19827e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> f19828i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public a(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4) {
                        super(1);
                        this.f19827e = interfaceC10192p;
                        this.f19828i = ref4;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m20060c(InterfaceC10192p applyFilterHttpsTrafficAllowedAndNotifySync, Ref4 bundle, SceneDialog dialog, DialogProgressAnimation progress) {
                        Intrinsics3.m34267g(applyFilterHttpsTrafficAllowedAndNotifySync, "$applyFilterHttpsTrafficAllowedAndNotifySync");
                        Intrinsics3.m34267g(bundle, "$bundle");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        applyFilterHttpsTrafficAllowedAndNotifySync.invoke(dialog, progress, ((HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic) bundle.f36707e).m10637a(), Integer.valueOf(C7996l.f28728Ee));
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m20061b(ActButtons3 negative) {
                        Intrinsics3.m34267g(negative, "$this$negative");
                        negative.getText().m29804h(C7996l.f28556Ae);
                        final InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<AppsProvider.d>, Integer, Unit> interfaceC10192p = this.f19827e;
                        final Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4 = this.f19828i;
                        negative.m2910d(new DialogInterface.b() { // from class: Z1.r
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                HttpsFilteredAppsFragment.C5524i.c.b.a.m20060c(interfaceC10192p, ref4, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20061b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$c$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11278b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ int f19829e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11278b(int i10) {
                        super(1);
                        this.f19829e = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m20063c(int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.mo23881e(i10);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m20064b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f28599Be);
                        final int i10 = this.f19829e;
                        neutral.m2910d(new DialogInterface.b() { // from class: Z1.s
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                HttpsFilteredAppsFragment.C5524i.c.b.C11278b.m20063c(i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20064b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4, int i10) {
                    super(1);
                    this.f19824e = interfaceC10192p;
                    this.f19825i = ref4;
                    this.f19826j = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m20058a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2886u(true);
                    buttons.m2887w(true);
                    buttons.m2882m(new a(this.f19824e, this.f19825i));
                    buttons.m2883o(new C11278b(this.f19826j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20058a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(Ref4<HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic> ref4, HttpsFilteredAppsFragment httpsFilteredAppsFragment, InterfaceC10192p<? super SceneDialog, ? super DialogProgressAnimation, ? super List<AppsProvider.d>, ? super Integer, Unit> interfaceC10192p, int i10) {
                super(1);
                this.f19810e = ref4;
                this.f19811i = httpsFilteredAppsFragment;
                this.f19812j = interfaceC10192p;
                this.f19813k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m20051a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f28685De);
                defaultAct.m3169h().m1315g(C7996l.f28642Ce);
                defaultAct.m3166e(C7991g.f28398o5, new a(this.f19810e, this.f19811i));
                defaultAct.m3165d(new b(this.f19812j, this.f19810e, this.f19813k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20051a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\n¢\u0006\u0004\b\n\u0010\u000b"}, m34209d2 = {"Ly4/p;", "dialog", "LD4/j;", "progress", "", "Lh/d$d;", "apps", "", "snackMessageId", "Le7/E;", "a", "(Ly4/p;LD4/j;Ljava/util/List;I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10192p<SceneDialog, DialogProgressAnimation, List<? extends AppsProvider.d>, Integer, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19830e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$i$d$a */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsFilteredAppsFragment f19831e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ List<AppsProvider.d> f19832i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ DialogProgressAnimation f19833j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ SceneDialog f19834k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f19835l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(HttpsFilteredAppsFragment httpsFilteredAppsFragment, List<AppsProvider.d> list, DialogProgressAnimation dialogProgressAnimation, SceneDialog sceneDialog, int i10) {
                    super(0);
                    this.f19831e = httpsFilteredAppsFragment;
                    this.f19832i = list;
                    this.f19833j = dialogProgressAnimation;
                    this.f19834k = sceneDialog;
                    this.f19835l = i10;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    HttpsFilteredAppsViewModel httpsFilteredAppsViewModelM19977X = this.f19831e.m19977X();
                    List<AppsProvider.d> list = this.f19832i;
                    ArrayList<Tuples> arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                    for (AppsProvider.d dVar : list) {
                        arrayList.add(Tuples3.m27680a(Integer.valueOf(dVar.getUid()), dVar.getPackageName()));
                    }
                    HashMap map = new HashMap();
                    for (Tuples tuples : arrayList) {
                        Object objM27666c = tuples.m27666c();
                        Object arrayList2 = map.get(objM27666c);
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                            map.put(objM27666c, arrayList2);
                        }
                        ((ArrayList) arrayList2).add(tuples.m27667d());
                    }
                    httpsFilteredAppsViewModelM19977X.m10608n(Maps2.m28291u(map), true);
                    this.f19833j.stop();
                    this.f19834k.dismiss();
                    RecyclerView recyclerView = this.f19831e.recyclerView;
                    if (recyclerView == null) {
                        Intrinsics3.m34284x("recyclerView");
                        recyclerView = null;
                    }
                    ((Snack) new Snack(recyclerView).m14362r(this.f19835l)).m14369y();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                super(4);
                this.f19830e = httpsFilteredAppsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20065a(SceneDialog dialog, DialogProgressAnimation progress, List<AppsProvider.d> apps, int i10) {
                Intrinsics3.m34267g(dialog, "dialog");
                Intrinsics3.m34267g(progress, "progress");
                Intrinsics3.m34267g(apps, "apps");
                progress.start();
                this.f19830e.m19971W().getBackground().mo34931d(new a(this.f19830e, apps, progress, dialog, i10));
            }

            @Override // p488t7.InterfaceC10192p
            public /* bridge */ /* synthetic */ Unit invoke(SceneDialog sceneDialog, DialogProgressAnimation dialogProgressAnimation, List<? extends AppsProvider.d> list, Integer num) {
                m20065a(sceneDialog, dialogProgressAnimation, list, num.intValue());
                return Unit.f31232a;
            }
        }

        public C5524i() {
            super(1);
        }

        /* JADX WARN: Type inference failed for: r9v0, types: [S2.b$h, T] */
        /* JADX INFO: renamed from: a */
        public final void m20040a(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            Ref4 ref4 = new Ref4();
            ref4.f36707e = new HttpsFilteredAppsViewModel.DisabledAppsToFilterHttpsTraffic(Collections4.m28624m(), Collections4.m28624m(), Collections4.m28624m(), Collections4.m28624m(), false);
            d dVar = new d(HttpsFilteredAppsFragment.this);
            sceneDialog.m1338j(new a(ref4, HttpsFilteredAppsFragment.this, iM1333e));
            sceneDialog.m1329a(iM1333e, "Https filtering: enable for all apps, act 1", new b(dVar, ref4, iM1333e2));
            sceneDialog.m1329a(iM1333e2, "Https filtering: enable for all apps, act 2", new c(ref4, HttpsFilteredAppsFragment.this, dVar, iM1333e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m20040a(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5525j extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f19837i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19838e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f19839i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11279a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsFilteredAppsFragment f19840e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f19841i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11279a(HttpsFilteredAppsFragment httpsFilteredAppsFragment, View view) {
                    super(0);
                    this.f19840e = httpsFilteredAppsFragment;
                    this.f19841i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f19840e.m19978Z(this.f19841i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpsFilteredAppsFragment httpsFilteredAppsFragment, View view) {
                super(1);
                this.f19838e = httpsFilteredAppsFragment;
                this.f19839i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m20067a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11279a(this.f19838e, this.f19839i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20067a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$b */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19842e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f19843i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$b$a */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsFilteredAppsFragment f19844e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f19845i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(HttpsFilteredAppsFragment httpsFilteredAppsFragment, View view) {
                    super(0);
                    this.f19844e = httpsFilteredAppsFragment;
                    this.f19845i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f19844e.m19981e0(this.f19845i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HttpsFilteredAppsFragment httpsFilteredAppsFragment, View view) {
                super(1);
                this.f19842e = httpsFilteredAppsFragment;
                this.f19843i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m20068a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f19842e, this.f19843i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20068a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$c */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19846e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$c$a */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsFilteredAppsFragment f19847e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                    super(0);
                    this.f19847e = httpsFilteredAppsFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    NavigationFragment.m14040p(this.f19847e, C7990f.f27747R, null, 2, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                super(1);
                this.f19846e = httpsFilteredAppsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20069a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f19846e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20069a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$d */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f19848e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsFilteredAppsFragment f19849i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$j$d$a */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsFilteredAppsFragment f19850e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f19851i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(HttpsFilteredAppsFragment httpsFilteredAppsFragment, View view) {
                    super(0);
                    this.f19850e = httpsFilteredAppsFragment;
                    this.f19851i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f19850e.m19982f0(this.f19851i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(View view, HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                super(1);
                this.f19848e = view;
                this.f19849i = httpsFilteredAppsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20070a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f19848e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new a(this.f19849i, this.f19848e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20070a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5525j(View view) {
            super(1);
            this.f19837i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m20066a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f28028q3, new a(HttpsFilteredAppsFragment.this, this.f19837i));
            popup.m7708c(C7990f.f27794V2, new b(HttpsFilteredAppsFragment.this, this.f19837i));
            popup.m7708c(C7990f.f27814X0, new c(HttpsFilteredAppsFragment.this));
            popup.m7708c(C7990f.f27901e8, new d(this.f19837i, HttpsFilteredAppsFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m20066a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5526k extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<HttpsFilteredAppsViewModel.Configuration> f19853i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f19854e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20072a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5518c.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m20072a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$b */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<HttpsFilteredAppsViewModel.Configuration> f19855e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsFilteredAppsFragment f19856i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$b$a */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C5517b) t10).getName(), ((C5517b) t11).getName());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11280b<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C5516a) t10).getName(), ((C5516a) t11).getName());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$b$c */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C5517b) t10).getName(), ((C5517b) t11).getName());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$b$d */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C5516a) t10).getName(), ((C5516a) t11).getName());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OptionalHolder<HttpsFilteredAppsViewModel.Configuration> optionalHolder, HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                super(1);
                this.f19855e = optionalHolder;
                this.f19856i = httpsFilteredAppsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                HttpsFilteredAppsViewModel.Configuration configurationM1363a = this.f19855e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                List<HttpsFilteredAppsViewModel.AppGroupToShow> listM10632a = configurationM1363a.m10632a();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM10632a) {
                    HttpsFilteredAppsViewModel.AppGroupToShow appGroupToShow = (HttpsFilteredAppsViewModel.AppGroupToShow) obj;
                    if (appGroupToShow.getHttpsAllowed() && appGroupToShow.getFunctionalityAvailable()) {
                        arrayList.add(obj);
                    }
                }
                HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.f19856i;
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(httpsFilteredAppsFragment.m19975T((HttpsFilteredAppsViewModel.AppGroupToShow) it.next(), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(_Collections.m28185S0(arrayList2, new a()));
                List<HttpsFilteredAppsViewModel.AppToShow> listM10633b = configurationM1363a.m10633b();
                ArrayList<HttpsFilteredAppsViewModel.AppToShow> arrayList3 = new ArrayList();
                for (Object obj2 : listM10633b) {
                    HttpsFilteredAppsViewModel.AppToShow appToShow = (HttpsFilteredAppsViewModel.AppToShow) obj2;
                    if (appToShow.getHttpsAllowed() && appToShow.getFunctionalityAvailable()) {
                        arrayList3.add(obj2);
                    }
                }
                HttpsFilteredAppsFragment httpsFilteredAppsFragment2 = this.f19856i;
                ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
                for (HttpsFilteredAppsViewModel.AppToShow appToShow2 : arrayList3) {
                    arrayList4.add(new C5516a(httpsFilteredAppsFragment2, appToShow2.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appToShow2.getApp().getPackageName(), appToShow2.getApp().getUid(), appToShow2.getTrafficRoutingEnabled(), new Holder(Boolean.valueOf(appToShow2.getHttpsAllowed())), appToShow2.getFunctionalityAvailable(), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(_Collections.m28185S0(arrayList4, new C11280b()));
                List<HttpsFilteredAppsViewModel.AppGroupToShow> listM10632a2 = configurationM1363a.m10632a();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : listM10632a2) {
                    HttpsFilteredAppsViewModel.AppGroupToShow appGroupToShow2 = (HttpsFilteredAppsViewModel.AppGroupToShow) obj3;
                    if (!appGroupToShow2.getHttpsAllowed() || !appGroupToShow2.getFunctionalityAvailable()) {
                        arrayList5.add(obj3);
                    }
                }
                HttpsFilteredAppsFragment httpsFilteredAppsFragment3 = this.f19856i;
                ArrayList arrayList6 = new ArrayList(Iterables2.m28635x(arrayList5, 10));
                Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    arrayList6.add(httpsFilteredAppsFragment3.m19975T((HttpsFilteredAppsViewModel.AppGroupToShow) it2.next(), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(_Collections.m28185S0(arrayList6, new c()));
                List<HttpsFilteredAppsViewModel.AppToShow> listM10633b2 = configurationM1363a.m10633b();
                ArrayList<HttpsFilteredAppsViewModel.AppToShow> arrayList7 = new ArrayList();
                for (Object obj4 : listM10633b2) {
                    HttpsFilteredAppsViewModel.AppToShow appToShow3 = (HttpsFilteredAppsViewModel.AppToShow) obj4;
                    if (!appToShow3.getHttpsAllowed() || !appToShow3.getFunctionalityAvailable()) {
                        arrayList7.add(obj4);
                    }
                }
                HttpsFilteredAppsFragment httpsFilteredAppsFragment4 = this.f19856i;
                ArrayList arrayList8 = new ArrayList(Iterables2.m28635x(arrayList7, 10));
                for (HttpsFilteredAppsViewModel.AppToShow appToShow4 : arrayList7) {
                    arrayList8.add(new C5516a(httpsFilteredAppsFragment4, appToShow4.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appToShow4.getApp().getPackageName(), appToShow4.getApp().getUid(), appToShow4.getTrafficRoutingEnabled(), new Holder(Boolean.valueOf(appToShow4.getHttpsAllowed())), appToShow4.getFunctionalityAvailable(), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(_Collections.m28185S0(arrayList8, new d()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$c */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19857e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$c$a */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function2<C5517b, String, Boolean> f19858e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function2<? super C5517b, ? super String, Boolean> function2) {
                    super(2);
                    this.f19858e = function2;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    C5517b c5517bM1363a;
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    boolean zBooleanValue = true;
                    if (filterWithNormalizedQuery instanceof C5516a) {
                        zBooleanValue = Strings2.m9014N(((C5516a) filterWithNormalizedQuery).getName(), query, true);
                    } else if (filterWithNormalizedQuery instanceof C5517b) {
                        zBooleanValue = this.f19858e.mo40893invoke(filterWithNormalizedQuery, query).booleanValue();
                    } else if (!(filterWithNormalizedQuery instanceof C5518c) || (c5517bM1363a = ((C5518c) filterWithNormalizedQuery).m20010i().m1363a()) == null || !this.f19858e.mo40893invoke(c5517bM1363a, query).booleanValue()) {
                        zBooleanValue = false;
                    }
                    return Boolean.valueOf(zBooleanValue);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$c$b */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f19859e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20075a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m20075a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment;", "", "query", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsFilteredAppsFragment$b;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11281c extends Lambda implements Function2<C5517b, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final C11281c f19860e = new C11281c();

                public C11281c() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(C5517b c5517b, String query) {
                    Object next;
                    Intrinsics3.m34267g(c5517b, "$this$null");
                    Intrinsics3.m34267g(query, "query");
                    boolean z9 = true;
                    if (!Strings2.m9014N(c5517b.getName(), query, true)) {
                        Iterator<T> it = c5517b.m19998m().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Strings2.m9014N(((C5518c) next).getName(), query, true));
                        if (next == null) {
                            z9 = false;
                        }
                    }
                    return Boolean.valueOf(z9);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                super(1);
                this.f19857e = httpsFilteredAppsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20073a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                SearchQueryNormalization.m37725a(search, new a(C11281c.f19860e));
                search.m8672h(this.f19857e.new C5520e(), b.f19859e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m20073a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$d */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f19861e = new d();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$k$d$a */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F$a;", "Le7/E;", "a", "(LN4/F$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<CustomSettingsHandler.a, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f19862e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20078a(CustomSettingsHandler.a search) {
                    Intrinsics3.m34267g(search, "$this$search");
                    search.m8572c(PrimaryTransformStrategy.GetPrimary);
                    search.m8573d(true);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler.a aVar) {
                    m20078a(aVar);
                    return Unit.f31232a;
                }
            }

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20077a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8568i(PrimaryTransformStrategy.GetPrimary);
                customSettings.m8569j(true);
                customSettings.m8566g(a.f19862e);
                customSettings.m8567h(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m20077a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5526k(OptionalHolder<HttpsFilteredAppsViewModel.Configuration> optionalHolder) {
            super(1);
            this.f19853i = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m20071a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8718q(a.f19854e);
            linearRecycler.m8719r(new b(this.f19853i, HttpsFilteredAppsFragment.this));
            ConstructLEIT constructLEIT = HttpsFilteredAppsFragment.this.searchView;
            if (constructLEIT == null) {
                Intrinsics3.m34284x("searchView");
                constructLEIT = null;
            }
            linearRecycler.m8727z(constructLEIT, new c(HttpsFilteredAppsFragment.this));
            linearRecycler.m8717p(d.f19861e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m20071a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$l */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5527l extends Lambda implements InterfaceC10177a<Unit> {
        public C5527l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TransitiveWarningHandler transitiveWarningHandler = HttpsFilteredAppsFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$m */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5528m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteredAppsViewModel.Configuration f19865i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5528m(HttpsFilteredAppsViewModel.Configuration configuration) {
            super(0);
            this.f19865i = configuration;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsFilteredAppsFragment.this.m19977X().m10607B(true);
            if (this.f19865i.getHttpsCertificateInstalled()) {
                return;
            }
            HttpsCaActivationActivity.Companion.m17219d(HttpsCaActivationActivity.INSTANCE, HttpsFilteredAppsFragment.this, false, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$n */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5529n extends Lambda implements InterfaceC10177a<Unit> {
        public C5529n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(HttpsFilteredAppsFragment.this, C7990f.f27796V4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$o */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5530o extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<HttpsFilteredAppsViewModel.Configuration> f19867e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5530o(OptionalHolder<HttpsFilteredAppsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f19867e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            HttpsFilteredAppsViewModel.Configuration configurationM1363a;
            HttpsFilteredAppsViewModel.Configuration configurationM1363a2 = this.f19867e.m1363a();
            return Boolean.valueOf(((configurationM1363a2 == null || configurationM1363a2.getHttpsFilteringEnabled()) && ((configurationM1363a = this.f19867e.m1363a()) == null || configurationM1363a.getHttpsCertificateInstalled())) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$p */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5531p extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$p$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19869e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$p$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11282a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsFilteredAppsFragment f19870e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$p$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11283a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ HttpsFilteredAppsFragment f19871e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ DialogProgressAnimation f19872i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Dialog f19873j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11283a(HttpsFilteredAppsFragment httpsFilteredAppsFragment, DialogProgressAnimation dialogProgressAnimation, Dialog dialog) {
                        super(0);
                        this.f19871e = httpsFilteredAppsFragment;
                        this.f19872i = dialogProgressAnimation;
                        this.f19873j = dialog;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f19871e.m19977X().m10610p();
                        this.f19872i.stop();
                        this.f19873j.dismiss();
                        RecyclerView recyclerView = this.f19871e.recyclerView;
                        if (recyclerView == null) {
                            Intrinsics3.m34284x("recyclerView");
                            recyclerView = null;
                        }
                        ((Snack) new Snack(recyclerView).m14362r(C7996l.f30513ue)).m14369y();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11282a(HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                    super(1);
                    this.f19870e = httpsFilteredAppsFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m20082c(HttpsFilteredAppsFragment this$0, Dialog dialog, DialogProgressAnimation progress) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(progress, "progress");
                    progress.start();
                    this$0.m19971W().getBackground().mo34931d(new C11283a(this$0, progress, dialog));
                }

                /* JADX INFO: renamed from: b */
                public final void m20083b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29935h0);
                    final HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.f19870e;
                    negative.m1757e(new DialogInterface.b() { // from class: Z1.t
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            HttpsFilteredAppsFragment.C5531p.a.C11282a.m20082c(httpsFilteredAppsFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20083b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                super(1);
                this.f19869e = httpsFilteredAppsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20080a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11282a(this.f19869e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20080a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5531p() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20079a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30020j0);
            defaultDialog.m1281o().m1315g(C7996l.f29978i0);
            defaultDialog.m1296A(new a(HttpsFilteredAppsFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20079a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q */
    /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5532q extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a */
        /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteredAppsFragment f19875e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11284a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsFilteredAppsFragment f19876e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$q$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsFilteredAppsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11285a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ HttpsFilteredAppsFragment f19877e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ DialogProgressAnimation f19878i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Dialog f19879j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11285a(HttpsFilteredAppsFragment httpsFilteredAppsFragment, DialogProgressAnimation dialogProgressAnimation, Dialog dialog) {
                        super(0);
                        this.f19877e = httpsFilteredAppsFragment;
                        this.f19878i = dialogProgressAnimation;
                        this.f19879j = dialog;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f19877e.m19977X().m10606A();
                        this.f19878i.stop();
                        this.f19879j.dismiss();
                        RecyclerView recyclerView = this.f19877e.recyclerView;
                        if (recyclerView == null) {
                            Intrinsics3.m34284x("recyclerView");
                            recyclerView = null;
                        }
                        ((Snack) new Snack(recyclerView).m14362r(C7996l.f30384re)).m14369y();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11284a(HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                    super(1);
                    this.f19876e = httpsFilteredAppsFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m20087c(HttpsFilteredAppsFragment this$0, Dialog dialog, DialogProgressAnimation progress) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(progress, "progress");
                    progress.start();
                    this$0.m19971W().getBackground().mo34931d(new C11285a(this$0, progress, dialog));
                }

                /* JADX INFO: renamed from: b */
                public final void m20088b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f30599we);
                    final HttpsFilteredAppsFragment httpsFilteredAppsFragment = this.f19876e;
                    negative.m1757e(new DialogInterface.b() { // from class: Z1.u
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            HttpsFilteredAppsFragment.C5532q.a.C11284a.m20087c(httpsFilteredAppsFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20088b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpsFilteredAppsFragment httpsFilteredAppsFragment) {
                super(1);
                this.f19875e = httpsFilteredAppsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20085a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11284a(this.f19875e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20085a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5532q() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20084a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30427se);
            defaultDialog.m1281o().m1315g(C7996l.f30470te);
            defaultDialog.m1296A(new a(HttpsFilteredAppsFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20084a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$r */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5533r extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19880e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5533r(String str) {
            super(0);
            this.f19880e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f19880e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$s */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5534s extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19881e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5534s(String str) {
            super(0);
            this.f19881e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f19881e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$t */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5535t extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19882e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5535t(String str) {
            super(0);
            this.f19882e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f19882e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$u */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5536u extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19883e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5536u(String str) {
            super(0);
            this.f19883e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f19883e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$v */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5537v extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f19884e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5537v(Fragment fragment) {
            super(0);
            this.f19884e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f19884e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$w */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5538w extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19885e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5538w(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f19885e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f19885e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5539x extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f19886e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5539x(Lazy5 lazy5) {
            super(0);
            this.f19886e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f19886e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsFilteredAppsFragment$y */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5540y extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19887e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f19888i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5540y(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f19887e = interfaceC10177a;
            this.f19888i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f19887e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f19888i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public HttpsFilteredAppsFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C5533r(null));
        C5536u c5536u = new C5536u(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5538w(new C5537v(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(HttpsFilteredAppsViewModel.class), new C5539x(lazy5M27661a), new C5540y(null, lazy5M27661a), c5536u);
        this.iconCache = LazyJVM.m27662b(new C5534s(null));
        this.threading = LazyJVM.m27662b(new C5535t(null));
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: A */
    private final Bus m19951A() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final MemCache<String, Icon> m19970V() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final Threading m19971W() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: Y */
    public static final void m19972Y(ImageView imageView, HttpsFilteredAppsFragment this$0, View view, View view2) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(view, "$view");
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = imageView.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Navigation2.m29027F(navigation2, context, this$0.m19977X().m10612r(), view, false, 8, null);
    }

    /* JADX INFO: renamed from: a0 */
    private final void m19973a0(View option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28486k, new C5525j(option));
        option.setOnClickListener(new View.OnClickListener() { // from class: Z1.l
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HttpsFilteredAppsFragment.m19974b0(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final void m19974b0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: renamed from: T */
    public final C5517b m19975T(HttpsFilteredAppsViewModel.AppGroupToShow groupToShow, ColorStrategy colorStrategy) {
        String strM40389c;
        String strM28726a = AppExtensions.m28726a(groupToShow.m10621a(), getContext());
        Context context = getContext();
        if (context == null || (strM40389c = StringExtensions4.m40389c(context, C7994j.f28509c, groupToShow.m10621a().size(), 0, Integer.valueOf(groupToShow.m10621a().size()))) == null) {
            strM40389c = "";
        }
        String str = strM40389c;
        OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
        List<AppsProvider.d> listM10621a = groupToShow.m10621a();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM10621a, 10));
        for (AppsProvider.d dVar : listM10621a) {
            arrayList.add(new C5518c(this, dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), dVar.getPackageName(), dVar.getUid(), optionalHolder, colorStrategy));
        }
        C5517b c5517b = new C5517b(this, groupToShow.getUid(), strM28726a, str, groupToShow.getTrafficRoutingEnabled(), new Holder(Boolean.valueOf(groupToShow.getHttpsAllowed())), groupToShow.getFunctionalityAvailable(), arrayList, new Holder(Boolean.FALSE), colorStrategy);
        optionalHolder.m1367e(c5517b);
        return c5517b;
    }

    /* JADX INFO: renamed from: U */
    public final C5521f m19976U(HttpsFilteredAppsViewModel.AppGroupToShow groupToShow) {
        String strM40389c;
        String strM28726a = AppExtensions.m28726a(groupToShow.m10621a(), getContext());
        Context context = getContext();
        if (context == null || (strM40389c = StringExtensions4.m40389c(context, C7994j.f28509c, groupToShow.m10621a().size(), 0, Integer.valueOf(groupToShow.m10621a().size()))) == null) {
            strM40389c = "";
        }
        String str = strM40389c;
        OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
        List<AppsProvider.d> listM10621a = groupToShow.m10621a();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM10621a, 10));
        for (AppsProvider.d dVar : listM10621a) {
            arrayList.add(new C5519d(this, dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), dVar.getPackageName(), dVar.getUid(), optionalHolder));
        }
        C5521f c5521f = new C5521f(this, groupToShow.getUid(), strM28726a, str, arrayList, new Holder(Boolean.FALSE));
        optionalHolder.m1367e(c5521f);
        return c5521f;
    }

    /* JADX INFO: renamed from: X */
    public final HttpsFilteredAppsViewModel m19977X() {
        return (HttpsFilteredAppsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: Z */
    public final void m19978Z(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SceneDialogPackager3.m1345b(activity, "Enable https filtering for all apps", null, sourceView, new C5524i(), 4, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final RecyclerAssistant m19979c0(OptionalHolder<HttpsFilteredAppsViewModel.Configuration> holder) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recyclerView");
            recyclerView = null;
        }
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5526k(holder), 2, null);
    }

    /* JADX INFO: renamed from: d0 */
    public final void m19980d0(OptionalHolder<HttpsFilteredAppsViewModel.Configuration> configurationHolder) {
        HttpsFilteredAppsViewModel.Configuration configurationM1363a;
        Context context = getContext();
        if (context == null || (configurationM1363a = configurationHolder.m1363a()) == null) {
            return;
        }
        C5527l c5527l = new C5527l();
        if (this.transitiveWarningHandler != null) {
            c5527l.invoke();
            return;
        }
        int i10 = C7996l.f28856He;
        RecyclerView recyclerView = null;
        Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
        if (spannedFromHtml == null) {
            c5527l.invoke();
            return;
        }
        List listM28616e = CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) spannedFromHtml, context.getText(C7996l.f28814Ge), (InterfaceC10177a) new C5528m(configurationM1363a), (InterfaceC10177a) new C5529n(), (InterfaceC10177a) new C5530o(configurationHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null));
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics3.m34284x("recyclerView");
        } else {
            recyclerView = recyclerView2;
        }
        this.transitiveWarningHandler = new TransitiveWarningHandler(recyclerView, listM28616e);
        c5527l.invoke();
    }

    /* JADX INFO: renamed from: e0 */
    public final void m19981e0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Disable https filtering for all apps", null, sourceView, new C5531p(), 4, null);
    }

    /* JADX INFO: renamed from: f0 */
    public final void m19982f0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Reset to default https filtering for all apps", null, sourceView, new C5532q(), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 123 && resultCode == -1) {
            m19951A().mo35001a(Reflection.m34216b(CheckHttpsCaEvent.class), CheckHttpsCaEvent.f5536a);
            m19977X().m10613s();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28471z1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.recyclerAssistant = null;
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        View viewFindViewById2 = view.findViewById(C7990f.f28132z8);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.searchView = (ConstructLEIT) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(C7990f.f28076u7);
        Intrinsics3.m34266f(viewFindViewById4, "findViewById(...)");
        this.preloader = (AnimationView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(C7990f.f27944i7);
        viewFindViewById5.setEnabled(false);
        final ImageView imageView = (ImageView) view.findViewById(C7990f.f27877c6);
        imageView.setOnClickListener(new View.OnClickListener() { // from class: Z1.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HttpsFilteredAppsFragment.m19972Y(imageView, this, view, view2);
            }
        });
        imageView.setEnabled(false);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C7990f.f28099w8);
        ImageView imageView2 = (ImageView) view.findViewById(C7990f.f27797V5);
        Intrinsics3.m34264d(viewFindViewById5);
        m19973a0(viewFindViewById5);
        RealTimeLiveData<OptionalHolder<HttpsFilteredAppsViewModel.Configuration>> realTimeLiveDataM10611q = m19977X().m10611q();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10611q.observe(viewLifecycleOwner, new C5523h(new C5522g(imageView2, this, viewFindViewById5, imageView, collapsingView, viewGroup, constructLEIT, view)));
        m19977X().m10613s();
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        ConstructLEIT constructLEIT = this.searchView;
        if (constructLEIT == null) {
            Intrinsics3.m34284x("searchView");
            constructLEIT = null;
        }
        if (Intrinsics3.m34262b(constructLEIT.m24362t(), Boolean.TRUE)) {
            return true;
        }
        return super.mo14048v();
    }
}
