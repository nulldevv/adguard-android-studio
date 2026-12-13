package com.adguard.android.p298ui.fragment.preferences;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.format.DateUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import androidx.core.os.Bundle2;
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
import androidx.work.WorkRequest;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.preferences.ExtensionsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIDI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p020C.Extension;
import p020C.ExtensionMeta;
import p020C.ExtensionsManager;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p026C5.OptionalHolder;
import p032D1.Links;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.DialogProgressAnimation3;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p045E4.ActViewConfiguration2;
import p045E4.ActViewConfiguration3;
import p055F4.DefaultActPackager;
import p056F5.Localization;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p222W1.AddExtensionEvent;
import p225W4.VisibilityExtensions;
import p266a5.Snack;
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
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7.SetsJVM;
import p334f7._Collections;
import p337g.DialogExtensions;
import p337g.StringExtenstions;
import p343g5.Clipboard;
import p343g5.FileManagerWrapper;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p440p3.Subscription2;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p528x3.CollectionExtensions;
import p528x3.SpannableStringBuilderExtensions;
import p528x3.StringExtensions3;
import p538y3.ColorExtensions;
import p538y3.StringExtensions4;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.RequestResult3;
import p539y4.SceneDialog;
import p544z.EventRefererPage;
import p554I2.ExtensionDetailsViewModel;
import p554I2.ExtensionEditorViewModel;
import p554I2.ExtensionsViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.C1387y;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SwipeHandlerGroups;
import p557N4.SwipeHandlers2;
import p557N4.SwipeHandlers5;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.jvm.internal.TypeIntrinsics;
import p568kotlin.reflect.KClass;
import p570o2.CatalogRow;
import p570o2.EntityAdapter;
import p570o2.FragmentSettingHost;
import p570o2.SettingKey;
import p570o2.SettingRow;

/* JADX INFO: compiled from: ExtensionsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u008a\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 \u0089\u00012\u00020\u0001:\n\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001\u008e\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ%\u0010 \u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00190\u001eH\u0002¢\u0006\u0004\b \u0010!J/\u0010&\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00190\u001e2\b\u0010%\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020(2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b)\u0010*J%\u0010,\u001a\u00020\u00062\n\b\u0002\u0010+\u001a\u0004\u0018\u00010\u00192\b\u0010%\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020(2\u0006\u0010#\u001a\u00020\"2\u0006\u00103\u001a\u000202H\u0002¢\u0006\u0004\b4\u00105J\u001f\u0010:\u001a\u00020\u00062\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J/\u0010@\u001a\u00020<*\u00020<2\u0006\u0010#\u001a\u00020\"2\b\b\u0001\u0010>\u001a\u00020=2\b\u0010?\u001a\u0004\u0018\u00010(H\u0002¢\u0006\u0004\b@\u0010AJ1\u0010D\u001a\u00020\u0006*\u00020B2\b\b\u0001\u0010>\u001a\u00020=2\b\b\u0001\u0010C\u001a\u00020=2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0002¢\u0006\u0004\bD\u0010EJ\u0015\u0010F\u001a\u0004\u0018\u00010\u0019*\u00020\u001bH\u0002¢\u0006\u0004\bF\u0010GJ\u0013\u0010H\u001a\u00020\u0019*\u00020.H\u0002¢\u0006\u0004\bH\u0010IJ-\u0010P\u001a\u0004\u0018\u00010\r2\u0006\u0010K\u001a\u00020J2\b\u0010M\u001a\u0004\u0018\u00010L2\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bP\u0010QJ!\u0010R\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bR\u0010SJ\u000f\u0010U\u001a\u00020TH\u0016¢\u0006\u0004\bU\u0010VJ\u000f\u0010W\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010\u0003J\u000f\u0010X\u001a\u00020\u0006H\u0016¢\u0006\u0004\bX\u0010\u0003R\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u001b\u0010b\u001a\u00020]8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010_\u001a\u0004\b`\u0010aR\u001b\u0010g\u001a\u00020c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bd\u0010_\u001a\u0004\be\u0010fR\u001b\u0010l\u001a\u00020h8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bi\u0010_\u001a\u0004\bj\u0010kR\u001b\u0010q\u001a\u00020m8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010_\u001a\u0004\bo\u0010pR\u001b\u0010v\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010_\u001a\u0004\bt\u0010uR\u0018\u0010y\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010xR\u0018\u0010}\u001a\u0004\u0018\u00010z8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R(\u0010\u0083\u0001\u001a\u0013\u0012\u0004\u0012\u00020\u007f0~j\t\u0012\u0004\u0012\u00020\u007f`\u0080\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0081\u0001\u0010\u0082\u0001R5\u0010\u0088\u0001\u001a \u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u0002020\u0084\u0001j\u000f\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u000202`\u0085\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001¨\u0006\u008f\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;", "LP1/j;", "<init>", "()V", "LW1/q;", "addExtensionEvent", "Le7/E;", "k0", "(LW1/q;)V", "LI2/u$b;", NotificationCompat.CATEGORY_EVENT, "l0", "(LI2/u$b;)V", "Landroid/view/View;", "view", "LC5/b;", "LI2/w$b;", "configurationHolder", "r0", "(Landroid/view/View;LC5/b;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LN4/Q;", "q0", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "", "url", "LC/d$a;", "d0", "(Ljava/lang/String;)LC/d$a;", "", "customUserscripts", "o0", "(Landroid/view/View;Ljava/util/List;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "customExtensions", "sourceView", "w0", "(Landroid/content/Context;Ljava/util/List;Landroid/view/View;)V", "", "b0", "(Landroid/content/Context;)Ljava/lang/CharSequence;", "uri", "u0", "(Ljava/lang/String;Landroid/view/View;)V", "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;", "type", "j0", "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)V", "LC/a;", "extension", "g0", "(Landroid/content/Context;LC/a;)Ljava/lang/CharSequence;", "Landroid/widget/ImageView;", "iconImageView", "", "state", "n0", "(Landroid/widget/ImageView;Z)V", "Landroid/text/SpannableStringBuilder;", "", "titleId", "text", "a0", "(Landroid/text/SpannableStringBuilder;Landroid/content/Context;ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;", "copiedId", "s0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;IILjava/lang/String;)V", "y0", "(LC/d$a;)Ljava/lang/String;", "x0", "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)Ljava/lang/String;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "c0", "()Lz/e;", "onResume", "onDestroyView", "Lo2/u;", "m", "Lo2/u;", "catalogHost", "Lm3/e;", "n", "Le7/g;", "A", "()Lm3/e;", "bus", "Lm3/N;", "o", "h0", "()Lm3/N;", "threading", "LD1/h;", "p", "e0", "()LD1/h;", "links", "LF5/f;", "q", "f0", "()LF5/f;", "localization", "LI2/w;", "r", "i0", "()LI2/w;", "vm", "s", "LN4/Q;", "assistant", "LA2/b;", "t", "LA2/b;", "transitiveWarningHandler", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "u", "Ljava/util/ArrayList;", "subscriptions", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "v", "Ljava/util/HashMap;", "removedExtensions", "w", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ExtensionsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final FragmentSettingHost catalogHost = new FragmentSettingHost(this, null, null, new C5281g(this), 6, null);

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final HashMap<String, Extension> removedExtensions;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$A */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5268A extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18583e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5268A(String str) {
            super(0);
            this.f18583e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f18583e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$B */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5269B extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18584e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5269B(String str) {
            super(0);
            this.f18584e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f18584e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$C */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5270C extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18585e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5270C(String str) {
            super(0);
            this.f18585e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f18585e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$D */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5271D extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f18586e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5271D(Fragment fragment) {
            super(0);
            this.f18586e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f18586e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$E */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5272E extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18587e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5272E(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f18587e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f18587e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$F */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5273F extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f18588e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5273F(Lazy5 lazy5) {
            super(0);
            this.f18588e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f18588e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$G */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5274G extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f18589e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f18590i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5274G(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f18589e = interfaceC10177a;
            this.f18590i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f18589e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f18590i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$a */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$a;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5275a extends C1384v<C5275a> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$a$a */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionsFragment f18592e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionsFragment extensionsFragment) {
                super(3);
                this.f18592e = extensionsFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m19327c(ExtensionsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                ExtensionsFragment.m19310v0(this$0, null, view, 1, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m19328b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                view.setMiddleTitle(C7996l.f29111Nh);
                view.setMiddleTitleColorByAttr(C7986b.f27275I);
                final ExtensionsFragment extensionsFragment = this.f18592e;
                view.setOnClickListener(new View.OnClickListener() { // from class: W1.B0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ExtensionsFragment.C5275a.a.m19327c(extensionsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19328b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$a$b */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5275a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f18593e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5275a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$a$c */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5275a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f18594e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5275a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5275a() {
            super(new a(ExtensionsFragment.this), null, b.f18593e, c.f18594e, false, 18, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$b */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u0007\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$b;", "LN4/y;", "", "title", "Lkotlin/Function1;", "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;", "", "isSelected", "type", "Le7/E;", "onSelection", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;Lkotlin/jvm/functions/Function1;)V", "g", "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "h", "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;", "getType", "()Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5276b extends C1387y<C5276b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Function1<EnumC5278d, Boolean> isSelected;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final EnumC5278d type;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$b$a */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f18597e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function1<EnumC5278d, Boolean> f18598i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ EnumC5278d f18599j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<EnumC5278d, Unit> f18600k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11215a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function1<EnumC5278d, Unit> f18601e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EnumC5278d f18602i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11215a(Function1<? super EnumC5278d, Unit> function1, EnumC5278d enumC5278d) {
                    super(1);
                    this.f18601e = function1;
                    this.f18602i = enumC5278d;
                }

                /* JADX INFO: renamed from: a */
                public final void m19332a(boolean z9) {
                    this.f18601e.invoke(this.f18602i);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19332a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, Function1<? super EnumC5278d, Boolean> function1, EnumC5278d enumC5278d, Function1<? super EnumC5278d, Unit> function2) {
                super(3);
                this.f18597e = str;
                this.f18598i = function1;
                this.f18599j = enumC5278d;
                this.f18600k = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m19331a(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f18597e);
                view.m24380v(this.f18598i.invoke(this.f18599j).booleanValue(), new C11215a(this.f18600k, this.f18599j));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m19331a(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5276b(String title, Function1<? super EnumC5278d, Boolean> isSelected, EnumC5278d type, Function1<? super EnumC5278d, Unit> onSelection) {
            super(new a(title, isSelected, type, onSelection), null, null, null, false, 30, null);
            Intrinsics3.m34267g(title, "title");
            Intrinsics3.m34267g(isSelected, "isSelected");
            Intrinsics3.m34267g(type, "type");
            Intrinsics3.m34267g(onSelection, "onSelection");
            this.isSelected = isSelected;
            this.type = type;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;", "", "<init>", "(Ljava/lang/String;I)V", "Import", "Userscript", "Userstyle", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC5278d {
        Import,
        Userscript,
        Userstyle;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC5278d> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$e */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5279e extends AbstractC1350S<C5279e> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$e$a */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f18604e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m19333a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19333a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$e$b */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5279e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f18605e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5279e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$e$c */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5279e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f18606e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5279e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5279e() {
            super(C7991g.f28410q3, a.f18604e, null, b.f18605e, c.f18606e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$f */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5280f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18607a;

        static {
            int[] iArr = new int[EnumC5278d.values().length];
            try {
                iArr[EnumC5278d.Import.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5278d.Userscript.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5278d.Userstyle.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f18607a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$g */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5281g extends FunctionReferenceImpl implements Function2<Integer, Bundle, Unit> {
        public C5281g(Object obj) {
            super(2, obj, ExtensionsFragment.class, "navigate", "navigate(ILandroid/os/Bundle;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m19336b(int i10, Bundle bundle) {
            ((ExtensionsFragment) this.receiver).m14045o(i10, bundle);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
            m19336b(num.intValue(), bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$h */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5282h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f18609i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5282h(String str) {
            super(0);
            this.f18609i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ExtensionsFragment.this.m19315i0().m6181q(this.f18609i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$i */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5283i extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionDetailsViewModel.ExtensionRemovedEvent f18611i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5283i(ExtensionDetailsViewModel.ExtensionRemovedEvent extensionRemovedEvent) {
            super(1);
            this.f18611i = extensionRemovedEvent;
        }

        /* JADX INFO: renamed from: a */
        public final void m19337a(View it) {
            Intrinsics3.m34267g(it, "it");
            ExtensionsFragment.this.m19315i0().m6184t(this.f18611i.getExtension(), this.f18611i.getPosition());
            ExtensionsFragment.this.m19315i0().m6017f();
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m19337a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$j */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5284j extends FunctionReferenceImpl implements Function1<AddExtensionEvent, Unit> {
        public C5284j(Object obj) {
            super(1, obj, ExtensionsFragment.class, "onAddExtensionEvent", "onAddExtensionEvent(Lcom/adguard/android/ui/fragment/preferences/AddExtensionEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m19338b(AddExtensionEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ExtensionsFragment) this.receiver).m19317k0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AddExtensionEvent addExtensionEvent) {
            m19338b(addExtensionEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$k */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5285k extends FunctionReferenceImpl implements Function1<ExtensionDetailsViewModel.ExtensionRemovedEvent, Unit> {
        public C5285k(Object obj) {
            super(1, obj, ExtensionsFragment.class, "onExtensionRemovedEvent", "onExtensionRemovedEvent(Lcom/adguard/android/ui/viewmodel/ExtensionDetailsViewModel$ExtensionRemovedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m19339b(ExtensionDetailsViewModel.ExtensionRemovedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((ExtensionsFragment) this.receiver).m19318l0(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ExtensionDetailsViewModel.ExtensionRemovedEvent extensionRemovedEvent) {
            m19339b(extensionRemovedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/w$b;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5286l extends Lambda implements Function1<OptionalHolder<ExtensionsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f18613i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ImageView f18614j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstructITS f18615k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ImageView f18616l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ RecyclerView f18617m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ AnimationView f18618n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ CollapsingView f18619o;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$a */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionsFragment f18620e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImageView f18621i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionsFragment extensionsFragment, ImageView imageView) {
                super(1);
                this.f18620e = extensionsFragment;
                this.f18621i = imageView;
            }

            /* JADX INFO: renamed from: a */
            public final void m19341a(boolean z9) {
                this.f18620e.m19315i0().m6185u(z9);
                ImageView imageView = this.f18621i;
                if (imageView != null) {
                    this.f18620e.m19319n0(imageView, z9);
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m19341a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$b */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f18622e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImageView f18623i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ExtensionsFragment f18624j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC10177a<Unit> interfaceC10177a, ImageView imageView, ExtensionsFragment extensionsFragment) {
                super(1);
                this.f18622e = interfaceC10177a;
                this.f18623i = imageView;
                this.f18624j = extensionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19342a(boolean z9) {
                this.f18622e.invoke();
                ImageView imageView = this.f18623i;
                if (imageView != null) {
                    this.f18624j.m19319n0(imageView, z9);
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m19342a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$c */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f18625e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AnimationView animationView) {
                super(0);
                this.f18625e = animationView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f18625e.m24171e();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$l$d */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionsFragment f18626e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ExtensionsFragment extensionsFragment) {
                super(0);
                this.f18626e = extensionsFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Navigation2.m29032x(Navigation2.f32346a, this.f18626e.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f18626e.mo9433c()), null, null, 0, 56, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5286l(View view, ImageView imageView, ConstructITS constructITS, ImageView imageView2, RecyclerView recyclerView, AnimationView animationView, CollapsingView collapsingView) {
            super(1);
            this.f18613i = view;
            this.f18614j = imageView;
            this.f18615k = constructITS;
            this.f18616l = imageView2;
            this.f18617m = recyclerView;
            this.f18618n = animationView;
            this.f18619o = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m19340a(OptionalHolder<ExtensionsViewModel.Configuration> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            ExtensionsFragment.this.m19307r0(this.f18613i, configurationHolder);
            ExtensionsViewModel.Configuration configurationM1363a = configurationHolder.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            ImageView imageView = this.f18614j;
            if (imageView != null) {
                ExtensionsFragment.this.m19320o0(imageView, configurationM1363a.m6187a());
            }
            if (configurationM1363a.getFullFunctionalityAvailable()) {
                ConstructITS constructITS = this.f18615k;
                if (constructITS != null) {
                    constructITS.m24350w(configurationM1363a.getExtensionsEnabled(), new a(ExtensionsFragment.this, this.f18616l));
                }
            } else {
                d dVar = new d(ExtensionsFragment.this);
                ConstructITS constructITS2 = this.f18615k;
                if (constructITS2 != null) {
                    constructITS2.m24350w(false, new b(dVar, this.f18616l, ExtensionsFragment.this));
                }
            }
            ImageView imageView2 = this.f18616l;
            if (imageView2 != null) {
                ExtensionsFragment.this.m19319n0(imageView2, configurationM1363a.getExtensionsEnabled() && configurationM1363a.getFullFunctionalityAvailable());
            }
            RecyclerAssistant recyclerAssistant = ExtensionsFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            ExtensionsFragment extensionsFragment = ExtensionsFragment.this;
            RecyclerView recyclerView = this.f18617m;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            extensionsFragment.assistant = extensionsFragment.m19321q0(recyclerView, configurationHolder);
            Animation animation = Animation.f32811a;
            AnimationView progress = this.f18618n;
            Intrinsics3.m34266f(progress, "$progress");
            animation.m29573n(progress, new View[]{this.f18617m, this.f18619o}, new c(this.f18618n));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<ExtensionsViewModel.Configuration> optionalHolder) {
            m19340a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$m */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5287m implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f18627a;

        public C5287m(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f18627a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f18627a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f18627a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$n */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5288n extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f18628e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionsFragment f18629i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ List<String> f18630j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$n$a */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f18631e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionsFragment f18632i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ List<String> f18633j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11216a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ExtensionsFragment f18634e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f18635i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ List<String> f18636j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11216a(ExtensionsFragment extensionsFragment, View view, List<String> list) {
                    super(0);
                    this.f18634e = extensionsFragment;
                    this.f18635i = view;
                    this.f18636j = list;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ExtensionsFragment extensionsFragment = this.f18634e;
                    Context context = this.f18635i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    extensionsFragment.m19323w0(context, this.f18636j, this.f18635i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, ExtensionsFragment extensionsFragment, List<String> list) {
                super(1);
                this.f18631e = view;
                this.f18632i = extensionsFragment;
                this.f18633j = list;
            }

            /* JADX INFO: renamed from: a */
            public final void m19344a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f18631e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new C11216a(this.f18632i, this.f18631e, this.f18633j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19344a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5288n(View view, ExtensionsFragment extensionsFragment, List<String> list) {
            super(1);
            this.f18628e = view;
            this.f18629i = extensionsFragment;
            this.f18630j = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m19343a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f27901e8, new a(this.f18628e, this.f18629i, this.f18630j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m19343a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5289o extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<ExtensionsViewModel.Configuration> f18637e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionsFragment f18638i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$a */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<ExtensionsViewModel.Configuration> f18639e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionsFragment f18640i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<ExtensionsViewModel.Configuration> optionalHolder, ExtensionsFragment extensionsFragment) {
                super(1);
                this.f18639e = optionalHolder;
                this.f18640i = extensionsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                ExtensionsViewModel.Configuration configurationM1363a = this.f18639e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                entities.add(this.f18640i.new C5275a());
                List<CatalogRow> listM6192f = configurationM1363a.m6192f();
                ExtensionsFragment extensionsFragment = this.f18640i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM6192f, 10));
                for (CatalogRow catalogRow : listM6192f) {
                    arrayList.add(EntityAdapter.m36059a(catalogRow.getDescriptor(), extensionsFragment.catalogHost, catalogRow.getSnapshot()));
                }
                Collection<? extends AbstractC1350S<?>> collectionM28320c = (List) CollectionExtensions.m39815b(arrayList);
                if (collectionM28320c == null) {
                    collectionM28320c = SetsJVM.m28320c(this.f18640i.new C5279e());
                }
                entities.addAll(collectionM28320c);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/b0;", "Le7/E;", "a", "(LN4/b0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SwipeHandlerGroups, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<ExtensionsViewModel.Configuration> f18641e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionsFragment f18642i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/d0;", "Le7/E;", "a", "(LN4/d0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SwipeHandlers5, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OptionalHolder<ExtensionsViewModel.Configuration> f18643e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ExtensionsFragment f18644i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11217a extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C11217a f18645e = new C11217a();

                    public C11217a() {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                        Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                        return Boolean.valueOf((swipeIf instanceof SettingRow) && (((SettingRow) swipeIf).getDescriptor().getKey() instanceof SettingKey.Extension));
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11218b extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ OptionalHolder<ExtensionsViewModel.Configuration> f18646e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ExtensionsFragment f18647i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Ref2 f18648j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11218b(OptionalHolder<ExtensionsViewModel.Configuration> optionalHolder, ExtensionsFragment extensionsFragment, Ref2 ref2) {
                        super(1);
                        this.f18646e = optionalHolder;
                        this.f18647i = extensionsFragment;
                        this.f18648j = ref2;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a */
                    public final void m19349a(AbstractC1350S<?> action) {
                        List<Extension> listM6189c;
                        Intrinsics3.m34267g(action, "$this$action");
                        Extension extension = null;
                        Object obj = null;
                        extension = null;
                        SettingRow settingRow = action instanceof SettingRow ? (SettingRow) action : null;
                        if (settingRow != null) {
                            OptionalHolder<ExtensionsViewModel.Configuration> optionalHolder = this.f18646e;
                            ExtensionsFragment extensionsFragment = this.f18647i;
                            Ref2 ref2 = this.f18648j;
                            SettingKey key = settingRow.getDescriptor().getKey();
                            SettingKey.Extension extension2 = key instanceof SettingKey.Extension ? (SettingKey.Extension) key : null;
                            String name = extension2 != null ? extension2.getName() : null;
                            ExtensionsViewModel.Configuration configurationM1363a = optionalHolder.m1363a();
                            if (configurationM1363a != null && (listM6189c = configurationM1363a.m6189c()) != null) {
                                for (Object obj2 : listM6189c) {
                                    if (Intrinsics3.m34262b(((Extension) obj2).getMeta().getName(), name)) {
                                        obj = obj2;
                                        break;
                                    }
                                }
                                extension = (Extension) obj;
                            }
                            if (extension != null) {
                                HashMap map = extensionsFragment.removedExtensions;
                                if (name == null) {
                                    name = "";
                                }
                                map.put(name, extension);
                                ref2.f36705e = extensionsFragment.m19315i0().m6182r(extension);
                                extensionsFragment.m19315i0().m6017f();
                            }
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m19349a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$o$b$a$c */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class c extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ExtensionsFragment f18649e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref2 f18650i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(ExtensionsFragment extensionsFragment, Ref2 ref2) {
                        super(1);
                        this.f18649e = extensionsFragment;
                        this.f18650i = ref2;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a */
                    public final void m19350a(AbstractC1350S<?> undo) {
                        Intrinsics3.m34267g(undo, "$this$undo");
                        SettingRow settingRow = undo instanceof SettingRow ? (SettingRow) undo : null;
                        if (settingRow != null) {
                            ExtensionsFragment extensionsFragment = this.f18649e;
                            Ref2 ref2 = this.f18650i;
                            SettingKey key = settingRow.getDescriptor().getKey();
                            SettingKey.Extension extension = key instanceof SettingKey.Extension ? (SettingKey.Extension) key : null;
                            Extension extension2 = (Extension) TypeIntrinsics.m34232d(extensionsFragment.removedExtensions).remove(extension != null ? extension.getName() : null);
                            if (extension2 != null) {
                                extensionsFragment.m19315i0().m6184t(extension2, ref2.f36705e);
                                extensionsFragment.m19315i0().m6017f();
                            }
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m19350a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(OptionalHolder<ExtensionsViewModel.Configuration> optionalHolder, ExtensionsFragment extensionsFragment) {
                    super(1);
                    this.f18643e = optionalHolder;
                    this.f18644i = extensionsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m19347a(SwipeHandlers5 remove) {
                    Intrinsics3.m34267g(remove, "$this$remove");
                    Ref2 ref2 = new Ref2();
                    ref2.f36705e = -1;
                    remove.m8751i(C11217a.f18645e);
                    remove.m8743a(new C11218b(this.f18643e, this.f18644i, ref2));
                    remove.m8752j(new c(this.f18644i, ref2));
                    remove.getSnackMessageText().m29804h(C7996l.f30560vi);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers5 swipeHandlers5) {
                    m19347a(swipeHandlers5);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OptionalHolder<ExtensionsViewModel.Configuration> optionalHolder, ExtensionsFragment extensionsFragment) {
                super(1);
                this.f18641e = optionalHolder;
                this.f18642i = extensionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19346a(SwipeHandlerGroups onSwipe) {
                Intrinsics3.m34267g(onSwipe, "$this$onSwipe");
                onSwipe.m8758c(SwipeHandlers2.Both, new a(this.f18641e, this.f18642i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlerGroups swipeHandlerGroups) {
                m19346a(swipeHandlerGroups);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5289o(OptionalHolder<ExtensionsViewModel.Configuration> optionalHolder, ExtensionsFragment extensionsFragment) {
            super(1);
            this.f18637e = optionalHolder;
            this.f18638i = extensionsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19345a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f18637e, this.f18638i));
            linearRecycler.m8723v(new b(this.f18637e, this.f18638i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m19345a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$p */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5290p extends Lambda implements InterfaceC10177a<Unit> {
        public C5290p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TransitiveWarningHandler transitiveWarningHandler = ExtensionsFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$q */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5291q extends Lambda implements InterfaceC10177a<Unit> {
        public C5291q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.m29032x(Navigation2.f32346a, ExtensionsFragment.this.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), ExtensionsFragment.this.mo9433c()), null, null, 0, 56, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$r */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5292r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C5292r f18653e = new C5292r();

        public C5292r() {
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

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$s */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5293s extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ExtensionsViewModel.Configuration f18654e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5293s(ExtensionsViewModel.Configuration configuration) {
            super(0);
            this.f18654e = configuration;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(this.f18654e.getExtensionReinstallFailed());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$t */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5294t extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ExtensionsViewModel.Configuration f18655e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5294t(ExtensionsViewModel.Configuration configuration) {
            super(0);
            this.f18655e = configuration;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(!this.f18655e.getFullFunctionalityAvailable());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$u */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5295u extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITIDI f18656e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f18657i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f18658j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5295u(ConstructITIDI constructITIDI, String str, int i10) {
            super(0);
            this.f18656e = constructITIDI;
            this.f18657i = str;
            this.f18658j = i10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Clipboard clipboard = Clipboard.f32337a;
            Context context = this.f18656e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            clipboard.m29000a(context, this.f18656e, this.f18657i, this.f18658j);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$v */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5296v extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITIDI f18659e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f18660i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5296v(ConstructITIDI constructITIDI, String str) {
            super(0);
            this.f18659e = constructITIDI;
            this.f18660i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f18659e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29051r(context, this.f18660i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "c", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5297w extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18661e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ExtensionsFragment f18662i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FragmentActivity f18663j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionsFragment f18664e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f18665i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11219a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ExtensionsFragment f18666e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<EnumC5278d> f18667i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11220a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Set<EnumC5278d> f18668e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ExtensionsFragment f18669i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Ref4<EnumC5278d> f18670j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ RecyclerView f18671k;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: ExtensionsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11221a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Set<EnumC5278d> f18672e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ ExtensionsFragment f18673i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ Ref4<EnumC5278d> f18674j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ RecyclerView f18675k;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: ExtensionsFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11222a extends Lambda implements Function1<EnumC5278d, Boolean> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ Ref4<EnumC5278d> f18676e;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11222a(Ref4<EnumC5278d> ref4) {
                                super(1);
                                this.f18676e = ref4;
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(EnumC5278d it) {
                                Intrinsics3.m34267g(it, "it");
                                return Boolean.valueOf(this.f18676e.f36707e == it);
                            }
                        }

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$a$a$a$b */
                        /* JADX INFO: compiled from: ExtensionsFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;", "it", "Le7/E;", "a", "(Lcom/adguard/android/ui/fragment/preferences/ExtensionsFragment$d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class b extends Lambda implements Function1<EnumC5278d, Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ Ref4<EnumC5278d> f18677e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ RecyclerView f18678i;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public b(Ref4<EnumC5278d> ref4, RecyclerView recyclerView) {
                                super(1);
                                this.f18677e = ref4;
                                this.f18678i = recyclerView;
                            }

                            /* JADX WARN: Multi-variable type inference failed */
                            /* JADX INFO: renamed from: a */
                            public final void m19362a(EnumC5278d it) {
                                Intrinsics3.m34267g(it, "it");
                                this.f18677e.f36707e = it;
                                RecyclerView.Adapter adapter = this.f18678i.getAdapter();
                                if (adapter != null) {
                                    adapter.notifyDataSetChanged();
                                }
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(EnumC5278d enumC5278d) {
                                m19362a(enumC5278d);
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C11221a(Set<? extends EnumC5278d> set, ExtensionsFragment extensionsFragment, Ref4<EnumC5278d> ref4, RecyclerView recyclerView) {
                            super(1);
                            this.f18672e = set;
                            this.f18673i = extensionsFragment;
                            this.f18674j = ref4;
                            this.f18675k = recyclerView;
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                            invoke2(list);
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(List<AbstractC1350S<?>> entities) {
                            Intrinsics3.m34267g(entities, "$this$entities");
                            Set<EnumC5278d> set = this.f18672e;
                            ExtensionsFragment extensionsFragment = this.f18673i;
                            Ref4<EnumC5278d> ref4 = this.f18674j;
                            RecyclerView recyclerView = this.f18675k;
                            for (EnumC5278d enumC5278d : set) {
                                entities.add(new C5276b(extensionsFragment.m19324x0(enumC5278d), new C11222a(ref4), enumC5278d, new b(ref4, recyclerView)));
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11220a(Set<? extends EnumC5278d> set, ExtensionsFragment extensionsFragment, Ref4<EnumC5278d> ref4, RecyclerView recyclerView) {
                        super(1);
                        this.f18668e = set;
                        this.f18669i = extensionsFragment;
                        this.f18670j = ref4;
                        this.f18671k = recyclerView;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m19360a(LinearRecyclerPackager linearRecycler) {
                        Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                        linearRecycler.m8719r(new C11221a(this.f18668e, this.f18669i, this.f18670j, this.f18671k));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                        m19360a(linearRecyclerPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11219a(ExtensionsFragment extensionsFragment, Ref4<EnumC5278d> ref4) {
                    super(1);
                    this.f18666e = extensionsFragment;
                    this.f18667i = ref4;
                }

                /* JADX INFO: renamed from: c */
                public static final void m19358c(ExtensionsFragment this$0, Ref4 selectedType, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(selectedType, "$selectedType");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    RecyclerView recyclerView = view instanceof RecyclerView ? (RecyclerView) view : null;
                    if (recyclerView == null) {
                        return;
                    }
                    LinearRecyclerPackager2.m8586d(recyclerView, null, new C11220a(_Collections.m28202d1(EnumC5278d.getEntries()), this$0, selectedType, recyclerView), 2, null);
                }

                /* JADX INFO: renamed from: b */
                public final void m19359b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    customView.m2896c(false);
                    final ExtensionsFragment extensionsFragment = this.f18666e;
                    final Ref4<EnumC5278d> ref4 = this.f18667i;
                    customView.m2894a(new ActViewConfiguration3() { // from class: W1.E0
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            ExtensionsFragment.C5297w.a.C11219a.m19358c(extensionsFragment, ref4, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m19359b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$b */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<EnumC5278d> f18679e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f18680i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ExtensionsFragment f18681j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11223a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<EnumC5278d> f18682e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ int f18683i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ ExtensionsFragment f18684j;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$a$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: ExtensionsFragment.kt */
                    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                    public /* synthetic */ class C11224a {

                        /* JADX INFO: renamed from: a */
                        public static final /* synthetic */ int[] f18685a;

                        static {
                            int[] iArr = new int[EnumC5278d.values().length];
                            try {
                                iArr[EnumC5278d.Import.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[EnumC5278d.Userscript.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[EnumC5278d.Userstyle.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            f18685a = iArr;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11223a(Ref4<EnumC5278d> ref4, int i10, ExtensionsFragment extensionsFragment) {
                        super(1);
                        this.f18682e = ref4;
                        this.f18683i = i10;
                        this.f18684j = extensionsFragment;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m19365c(Ref4 selectedType, int i10, ExtensionsFragment this$0, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(selectedType, "$selectedType");
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        int i11 = C11224a.f18685a[((EnumC5278d) selectedType.f36707e).ordinal()];
                        if (i11 == 1) {
                            dialog.mo23881e(i10);
                            return;
                        }
                        if (i11 == 2) {
                            this$0.m19316j0(EnumC5278d.Userscript);
                            dialog.dismiss();
                        } else {
                            if (i11 != 3) {
                                return;
                            }
                            this$0.m19316j0(EnumC5278d.Userstyle);
                            dialog.dismiss();
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19366b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29333St);
                        final Ref4<EnumC5278d> ref4 = this.f18682e;
                        final int i10 = this.f18683i;
                        final ExtensionsFragment extensionsFragment = this.f18684j;
                        positive.m2910d(new DialogInterface.b() { // from class: W1.F0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                ExtensionsFragment.C5297w.a.b.C11223a.m19365c(ref4, i10, extensionsFragment, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19366b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(Ref4<EnumC5278d> ref4, int i10, ExtensionsFragment extensionsFragment) {
                    super(1);
                    this.f18679e = ref4;
                    this.f18680i = i10;
                    this.f18681j = extensionsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m19363a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11223a(this.f18679e, this.f18680i, this.f18681j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m19363a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionsFragment extensionsFragment, int i10) {
                super(1);
                this.f18664e = extensionsFragment;
                this.f18665i = i10;
            }

            /* JADX WARN: Type inference failed for: r1v1, types: [T, com.adguard.android.ui.fragment.preferences.ExtensionsFragment$d] */
            /* JADX INFO: renamed from: a */
            public final void m19356a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f30216ni);
                Ref4 ref4 = new Ref4();
                ref4.f36707e = EnumC5278d.Import;
                defaultAct.m3166e(C7991g.f28398o5, new C11219a(this.f18664e, ref4));
                defaultAct.m3165d(new b(ref4, this.f18665i, this.f18664e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m19356a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionsFragment f18686e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<Function1<Uri, Unit>> f18687i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f18688j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref4<Extension> f18689k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f18690l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$a */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ExtensionsFragment f18691e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ExtensionsFragment extensionsFragment) {
                    super(1);
                    this.f18691e = extensionsFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    return this.f18691e.m19312b0(context);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11225b extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f18692e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<Function1<Uri, Unit>> f18693i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f18694j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$b$a */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/net/Uri;", "it", "Le7/E;", "a", "(Landroid/net/Uri;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<Uri, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ConstructLEIT f18695e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(ConstructLEIT constructLEIT) {
                        super(1);
                        this.f18695e = constructLEIT;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m19372a(Uri uri) {
                        String string;
                        ConstructLEIT constructLEIT = this.f18695e;
                        if (uri == null || (string = uri.toString()) == null) {
                            string = "";
                        }
                        constructLEIT.setText(string);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Uri uri) {
                        m19372a(uri);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11225b(Ref4<ConstructLEIT> ref4, Ref4<Function1<Uri, Unit>> ref5, String str) {
                    super(1);
                    this.f18692e = ref4;
                    this.f18693i = ref5;
                    this.f18694j = str;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r5v2, types: [T, com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$b$a] */
                /* JADX INFO: renamed from: c */
                public static final void m19370c(Ref4 input, Ref4 textSetter, String str, View view, SceneDialog sceneDialog) {
                    T t10;
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(textSetter, "$textSetter");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                    if (constructLEIT != null) {
                        textSetter.f36707e = new a(constructLEIT);
                        t10 = constructLEIT;
                        if (str != null) {
                            constructLEIT.setText(str);
                            t10 = constructLEIT;
                        }
                    } else {
                        t10 = 0;
                    }
                    input.f36707e = t10;
                }

                /* JADX INFO: renamed from: b */
                public final void m19371b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<ConstructLEIT> ref4 = this.f18692e;
                    final Ref4<Function1<Uri, Unit>> ref5 = this.f18693i;
                    final String str = this.f18694j;
                    customView.m2894a(new ActViewConfiguration3() { // from class: W1.G0
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            ExtensionsFragment.C5297w.b.C11225b.m19370c(ref4, ref5, str, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m19371b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f18696e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ExtensionsFragment f18697i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<Extension> f18698j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f18699k;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ConstructLEIT> f18700e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ExtensionsFragment f18701i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Ref4<Extension> f18702j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ int f18703k;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: ExtensionsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11226a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ ExtensionsFragment f18704e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ Ref4<ConstructLEIT> f18705i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ DialogProgressAnimation f18706j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ Ref4<Extension> f18707k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ SceneDialog f18708l;

                        /* JADX INFO: renamed from: m */
                        public final /* synthetic */ int f18709m;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11226a(ExtensionsFragment extensionsFragment, Ref4<ConstructLEIT> ref4, DialogProgressAnimation dialogProgressAnimation, Ref4<Extension> ref5, SceneDialog sceneDialog, int i10) {
                            super(0);
                            this.f18704e = extensionsFragment;
                            this.f18705i = ref4;
                            this.f18706j = dialogProgressAnimation;
                            this.f18707k = ref5;
                            this.f18708l = sceneDialog;
                            this.f18709m = i10;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: renamed from: b */
                        public static final void m19378b(ExtensionsFragment this$0, ExtensionsManager.a result, Ref4 input) {
                            ConstructLEIT constructLEIT;
                            Intrinsics3.m34267g(this$0, "this$0");
                            Intrinsics3.m34267g(result, "$result");
                            Intrinsics3.m34267g(input, "$input");
                            String strM19325y0 = this$0.m19325y0(result);
                            if (strM19325y0 == null || (constructLEIT = (ConstructLEIT) input.f36707e) == null) {
                                return;
                            }
                            constructLEIT.m24368z(strM19325y0, 1);
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX WARN: Type inference failed for: r0v3, types: [C.a, T] */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            String trimmedText;
                            ExtensionsFragment extensionsFragment = this.f18704e;
                            ConstructLEIT constructLEIT = this.f18705i.f36707e;
                            if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
                                trimmedText = "";
                            }
                            final ExtensionsManager.a aVarM19314d0 = extensionsFragment.m19314d0(trimmedText);
                            this.f18706j.stop();
                            if (aVarM19314d0 instanceof ExtensionsManager.a.c) {
                                this.f18707k.f36707e = ((ExtensionsManager.a.c) aVarM19314d0).getExtension();
                                this.f18708l.mo23881e(this.f18709m);
                                return;
                            }
                            View view = this.f18704e.getView();
                            if (view != null) {
                                final ExtensionsFragment extensionsFragment2 = this.f18704e;
                                final Ref4<ConstructLEIT> ref4 = this.f18705i;
                                view.post(new Runnable() { // from class: W1.I0
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ExtensionsFragment.C5297w.b.c.a.C11226a.m19378b(extensionsFragment2, aVarM19314d0, ref4);
                                    }
                                });
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(Ref4<ConstructLEIT> ref4, ExtensionsFragment extensionsFragment, Ref4<Extension> ref5, int i10) {
                        super(1);
                        this.f18700e = ref4;
                        this.f18701i = extensionsFragment;
                        this.f18702j = ref5;
                        this.f18703k = i10;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m19375c(Ref4 input, ExtensionsFragment this$0, Ref4 extension, int i10, SceneDialog dialog, DialogProgressAnimation progress) {
                        String trimmedText;
                        Intrinsics3.m34267g(input, "$input");
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(extension, "$extension");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                        if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
                            trimmedText = "";
                        }
                        if (StringsJVM.m8997y(trimmedText)) {
                            ConstructLEIT constructLEIT2 = (ConstructLEIT) input.f36707e;
                            if (constructLEIT2 != null) {
                                constructLEIT2.m24367y(C7996l.f29702bi, 1);
                                return;
                            }
                            return;
                        }
                        if (URLUtil.isValidUrl(trimmedText)) {
                            progress.start();
                            this$0.m19304h0().getBackground().mo34931d(new C11226a(this$0, input, progress, extension, dialog, i10));
                        } else {
                            ConstructLEIT constructLEIT3 = (ConstructLEIT) input.f36707e;
                            if (constructLEIT3 != null) {
                                constructLEIT3.m24367y(C7996l.f29659ai, 1);
                            }
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19376b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29153Oh);
                        positive.m2911f(DialogProgressAnimation3.b.f1092a);
                        final Ref4<ConstructLEIT> ref4 = this.f18700e;
                        final ExtensionsFragment extensionsFragment = this.f18701i;
                        final Ref4<Extension> ref5 = this.f18702j;
                        final int i10 = this.f18703k;
                        positive.m2910d(new DialogInterface.b() { // from class: W1.H0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                ExtensionsFragment.C5297w.b.c.a.m19375c(ref4, extensionsFragment, ref5, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19376b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$b$c$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11227b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11227b f18710e = new C11227b();

                    public C11227b() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m19380c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.mo23882h(26);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19381b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29600Z7);
                        neutral.m2910d(new DialogInterface.b() { // from class: W1.J0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                ExtensionsFragment.C5297w.b.c.C11227b.m19380c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19381b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Ref4<ConstructLEIT> ref4, ExtensionsFragment extensionsFragment, Ref4<Extension> ref5, int i10) {
                    super(1);
                    this.f18696e = ref4;
                    this.f18697i = extensionsFragment;
                    this.f18698j = ref5;
                    this.f18699k = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m19373a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2887w(true);
                    buttons.m2884q(new a(this.f18696e, this.f18697i, this.f18698j, this.f18699k));
                    buttons.m2883o(C11227b.f18710e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m19373a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ExtensionsFragment extensionsFragment, Ref4<Function1<Uri, Unit>> ref4, String str, Ref4<Extension> ref5, int i10) {
                super(1);
                this.f18686e = extensionsFragment;
                this.f18687i = ref4;
                this.f18688j = str;
                this.f18689k = ref5;
                this.f18690l = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m19367a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29615Zh);
                defaultAct.m3169h().m1317i(new a(this.f18686e));
                Ref4 ref4 = new Ref4();
                defaultAct.m3166e(C7991g.f28392o, new C11225b(ref4, this.f18687i, this.f18688j));
                defaultAct.m3165d(new c(ref4, this.f18686e, this.f18689k, this.f18690l));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m19367a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<Extension> f18711e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionsFragment f18712i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FragmentActivity f18713j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f18714k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$a */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<Extension> f18715e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ExtensionsFragment f18716i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<Extension> ref4, ExtensionsFragment extensionsFragment) {
                    super(1);
                    this.f18715e = ref4;
                    this.f18716i = extensionsFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context set) {
                    ExtensionMeta meta;
                    String name;
                    Intrinsics3.m34267g(set, "$this$set");
                    Extension extension = this.f18715e.f36707e;
                    return (extension == null || (meta = extension.getMeta()) == null || (name = meta.getName()) == null) ? FragmentExtensions.m23996e(this.f18716i, C7996l.f30216ni, new Object[0], null, 4, null) : name;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$b */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<Extension> f18717e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ExtensionsFragment f18718i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FragmentActivity f18719j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(Ref4<Extension> ref4, ExtensionsFragment extensionsFragment, FragmentActivity fragmentActivity) {
                    super(1);
                    this.f18717e = ref4;
                    this.f18718i = extensionsFragment;
                    this.f18719j = fragmentActivity;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m19385c(Ref4 extension, ExtensionsFragment this$0, FragmentActivity activity, View view, SceneDialog dialog) {
                    Intrinsics3.m34267g(extension, "$extension");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Extension extension2 = (Extension) extension.f36707e;
                    if (extension2 == null) {
                        dialog.dismiss();
                        return;
                    }
                    View viewFindViewById = view.findViewById(C7990f.f27709N5);
                    Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
                    this$0.m19308s0((ConstructITIDI) viewFindViewById, C7996l.f29531Xh, C7996l.f29573Yh, extension2.getMeta().getHomepageUrl());
                    View viewFindViewById2 = view.findViewById(C7990f.f27951j3);
                    Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
                    ConstructITIDI constructITIDI = (ConstructITIDI) viewFindViewById2;
                    int i10 = C7996l.f29447Vh;
                    int i11 = C7996l.f29489Wh;
                    String downloadUrl = extension2.getMeta().getDownloadUrl();
                    if (!URLUtil.isNetworkUrl(downloadUrl)) {
                        downloadUrl = null;
                    }
                    this$0.m19308s0(constructITIDI, i10, i11, downloadUrl);
                    View viewFindViewById3 = view.findViewById(C7990f.f27713N9);
                    Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
                    this$0.m19308s0((ConstructITIDI) viewFindViewById3, C7996l.f30388ri, C7996l.f30431si, extension2.getMeta().getUpdateUrl());
                    ((TextView) view.findViewById(C7990f.f27728P2)).setText(this$0.m19303g0(activity, extension2));
                }

                /* JADX INFO: renamed from: b */
                public final void m19386b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<Extension> ref4 = this.f18717e;
                    final ExtensionsFragment extensionsFragment = this.f18718i;
                    final FragmentActivity fragmentActivity = this.f18719j;
                    customView.m2894a(new ActViewConfiguration3() { // from class: W1.K0
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            ExtensionsFragment.C5297w.c.b.m19385c(ref4, extensionsFragment, fragmentActivity, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m19386b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11228c extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<Extension> f18720e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ExtensionsFragment f18721i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f18722j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$c$a */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<Extension> f18723e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ExtensionsFragment f18724i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ int f18725j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(Ref4<Extension> ref4, ExtensionsFragment extensionsFragment, int i10) {
                        super(1);
                        this.f18723e = ref4;
                        this.f18724i = extensionsFragment;
                        this.f18725j = i10;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m19389c(Ref4 extension, ExtensionsFragment this$0, int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(extension, "$extension");
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        Extension extension2 = (Extension) extension.f36707e;
                        if (extension2 != null) {
                            if (extension2.getMeta().getName() == null) {
                                dialog.dismiss();
                            }
                            ExtensionsViewModel extensionsViewModelM19315i0 = this$0.m19315i0();
                            String name = extension2.getMeta().getName();
                            Intrinsics3.m34264d(name);
                            if (extensionsViewModelM19315i0.m6176l(name)) {
                                dialog.mo23881e(i10);
                                return;
                            }
                            Extension extension3 = (Extension) extension.f36707e;
                            if (extension3 != null) {
                                this$0.m19315i0().m6175k(extension3);
                                View view = this$0.getView();
                                if (view != null) {
                                    Intrinsics3.m34264d(view);
                                    Snack snack = new Snack(view);
                                    String string = this$0.getString(C7996l.f30689yi);
                                    Intrinsics3.m34266f(string, "getString(...)");
                                    ((Snack) snack.m14366v(string)).m14369y();
                                }
                            }
                            dialog.dismiss();
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19390b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29195Ph);
                        final Ref4<Extension> ref4 = this.f18723e;
                        final ExtensionsFragment extensionsFragment = this.f18724i;
                        final int i10 = this.f18725j;
                        positive.m2910d(new DialogInterface.b() { // from class: W1.L0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                ExtensionsFragment.C5297w.c.C11228c.a.m19389c(ref4, extensionsFragment, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19390b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$c$c$b */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final b f18726e = new b();

                    public b() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m19392c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.mo23880a();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19393b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29363Th);
                        neutral.m2910d(new DialogInterface.b() { // from class: W1.M0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                ExtensionsFragment.C5297w.c.C11228c.b.m19392c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19393b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11228c(Ref4<Extension> ref4, ExtensionsFragment extensionsFragment, int i10) {
                    super(1);
                    this.f18720e = ref4;
                    this.f18721i = extensionsFragment;
                    this.f18722j = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m19387a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2886u(true);
                    buttons.m2884q(new a(this.f18720e, this.f18721i, this.f18722j));
                    buttons.m2883o(b.f18726e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m19387a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Ref4<Extension> ref4, ExtensionsFragment extensionsFragment, FragmentActivity fragmentActivity, int i10) {
                super(1);
                this.f18711e = ref4;
                this.f18712i = extensionsFragment;
                this.f18713j = fragmentActivity;
                this.f18714k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m19382a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m1367e(new a(this.f18711e, this.f18712i));
                defaultAct.m3166e(C7991g.f28440u5, new b(this.f18711e, this.f18712i, this.f18713j));
                defaultAct.m3165d(new C11228c(this.f18711e, this.f18712i, this.f18714k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m19382a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<Extension> f18727e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ExtensionsFragment f18728i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d$a */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<Extension> f18729e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ExtensionsFragment f18730i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$d$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: ExtensionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11229a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<Extension> f18731e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ExtensionsFragment f18732i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11229a(Ref4<Extension> ref4, ExtensionsFragment extensionsFragment) {
                        super(1);
                        this.f18731e = ref4;
                        this.f18732i = extensionsFragment;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m19397c(Ref4 extension, ExtensionsFragment this$0, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(extension, "$extension");
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        Extension extension2 = (Extension) extension.f36707e;
                        if (extension2 != null) {
                            this$0.m19315i0().m6180p(extension2);
                        }
                        View view = this$0.getView();
                        if (view != null) {
                            Snack snack = new Snack(view);
                            String string = this$0.getString(C7996l.f30732zi);
                            Intrinsics3.m34266f(string, "getString(...)");
                            ((Snack) snack.m14366v(string)).m14369y();
                        }
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m19398b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29830ei);
                        final Ref4<Extension> ref4 = this.f18731e;
                        final ExtensionsFragment extensionsFragment = this.f18732i;
                        positive.m2910d(new DialogInterface.b() { // from class: W1.N0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                ExtensionsFragment.C5297w.d.a.C11229a.m19397c(ref4, extensionsFragment, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m19398b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<Extension> ref4, ExtensionsFragment extensionsFragment) {
                    super(1);
                    this.f18729e = ref4;
                    this.f18730i = extensionsFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m19395a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new C11229a(this.f18729e, this.f18730i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m19395a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Ref4<Extension> ref4, ExtensionsFragment extensionsFragment) {
                super(1);
                this.f18727e = ref4;
                this.f18728i = extensionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19394a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29873fi);
                defaultAct.m3169h().m1315g(C7996l.f29787di);
                defaultAct.m3165d(new a(this.f18727e, this.f18728i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m19394a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$w$e */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class e {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f18733a;

            static {
                int[] iArr = new int[RequestResult3.values().length];
                try {
                    iArr[RequestResult3.Granted.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RequestResult3.DeniedForever.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RequestResult3.Denied.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f18733a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5297w(String str, ExtensionsFragment extensionsFragment, FragmentActivity fragmentActivity) {
            super(1);
            this.f18661e = str;
            this.f18662i = extensionsFragment;
            this.f18663j = fragmentActivity;
        }

        /* JADX INFO: renamed from: d */
        public static final void m19353d(Ref4 textSetter, int i10, int i11, Intent intent, Context context, SceneDialog sceneDialog) {
            Function1 function1;
            Intrinsics3.m34267g(textSetter, "$textSetter");
            Intrinsics3.m34267g(context, "<anonymous parameter 3>");
            Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 4>");
            if (i11 == -1) {
                if ((intent != null ? intent.getData() : null) == null || i10 != 26 || (function1 = (Function1) textSetter.f36707e) == null) {
                    return;
                }
                function1.invoke(intent.getData());
            }
        }

        /* JADX INFO: renamed from: e */
        public static final void m19354e(SceneDialog dialog, FileManagerWrapper.a aVar, RequestResult3 requestResult) {
            Intrinsics3.m34267g(dialog, "dialog");
            Intrinsics3.m34267g(aVar, "<anonymous parameter 1>");
            Intrinsics3.m34267g(requestResult, "requestResult");
            int i10 = e.f18733a[requestResult.ordinal()];
            if (i10 == 1) {
                dialog.mo23882h(26);
            } else {
                if (i10 != 2) {
                    return;
                }
                DialogExtensions.m28735a(dialog, C7996l.f29916gi, C7996l.f29466W, C7996l.f29304S5);
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m19355c(SceneDialogPackager2 sceneDialog) {
            int iM1333e;
            int iM1333e2;
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            String str = this.f18661e;
            if (str == null || StringsJVM.m8997y(str)) {
                iM1333e = sceneDialog.m1333e();
                iM1333e2 = sceneDialog.m1333e();
            } else {
                iM1333e2 = sceneDialog.m1333e();
                iM1333e = sceneDialog.m1333e();
            }
            int iM1333e3 = sceneDialog.m1333e();
            int iM1333e4 = sceneDialog.m1333e();
            Ref4 ref4 = new Ref4();
            final Ref4 ref5 = new Ref4();
            sceneDialog.m1334f(new DialogInterface.a() { // from class: W1.C0
                @Override // p539y4.DialogInterface.a
                /* JADX INFO: renamed from: a */
                public final void mo12847a(int i10, int i11, Intent intent, Context context, DialogInterface dialogInterface) {
                    ExtensionsFragment.C5297w.m19353d(ref5, i10, i11, intent, context, (SceneDialog) dialogInterface);
                }
            });
            sceneDialog.m1336h(new DialogInterface.e() { // from class: W1.D0
                @Override // p539y4.DialogInterface.e
                /* JADX INFO: renamed from: a */
                public final void mo12848a(DialogInterface dialogInterface, FileManagerWrapper.a aVar, RequestResult3 requestResult3) {
                    ExtensionsFragment.C5297w.m19354e((SceneDialog) dialogInterface, aVar, requestResult3);
                }
            });
            sceneDialog.m1329a(iM1333e, "Choose a method to import an extension", new a(this.f18662i, iM1333e2));
            sceneDialog.m1329a(iM1333e2, "Import an extension", new b(this.f18662i, ref5, this.f18661e, ref4, iM1333e3));
            sceneDialog.m1329a(iM1333e3, "New extension", new c(ref4, this.f18662i, this.f18663j, iM1333e4));
            sceneDialog.m1329a(iM1333e4, "Duplicate an extension", new d(ref4, this.f18662i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m19355c(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x */
    /* JADX INFO: compiled from: ExtensionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5298x extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<String> f18734e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FragmentActivity f18735i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f18736j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ExtensionsFragment f18737k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x$a */
        /* JADX INFO: compiled from: ExtensionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ExtensionsFragment f18738e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$x$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ExtensionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11230a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ExtensionsFragment f18739e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11230a(ExtensionsFragment extensionsFragment) {
                    super(1);
                    this.f18739e = extensionsFragment;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m19402c(ExtensionsFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m19315i0().m6183s();
                    dialog.dismiss();
                    View view = this$0.getView();
                    if (view != null) {
                        ((Snack) new Snack(view).m14362r(C7996l.f30646xi)).m14369y();
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m19403b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29959hi);
                    final ExtensionsFragment extensionsFragment = this.f18739e;
                    negative.m1757e(new DialogInterface.b() { // from class: W1.O0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ExtensionsFragment.C5298x.a.C11230a.m19402c(extensionsFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19403b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ExtensionsFragment extensionsFragment) {
                super(1);
                this.f18738e = extensionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19400a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11230a(this.f18738e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19400a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5298x(List<String> list, FragmentActivity fragmentActivity, Context context, ExtensionsFragment extensionsFragment) {
            super(1);
            this.f18734e = list;
            this.f18735i = fragmentActivity;
            this.f18736j = context;
            this.f18737k = extensionsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19399a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30087ki);
            if (this.f18734e.isEmpty()) {
                defaultDialog.m1281o().m1315g(C7996l.f30002ii);
            } else {
                FragmentActivity fragmentActivity = this.f18735i;
                int i10 = C7996l.f30044ji;
                String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(fragmentActivity, C7986b.f27273G), false);
                List<String> list = this.f18734e;
                String string = this.f18736j.getString(C7996l.f29067Mf);
                Intrinsics3.m34266f(string, "getString(...)");
                CharSequence charSequenceM40387a = StringExtensions4.m40387a(fragmentActivity, i10, strM40367c, _Collections.m28223u0(list, string, null, null, 0, null, null, 62, null));
                if (charSequenceM40387a != null) {
                    defaultDialog.m1281o().m1316h(charSequenceM40387a);
                }
            }
            defaultDialog.m1296A(new a(this.f18737k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19399a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$y */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5299y extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18740e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5299y(String str) {
            super(0);
            this.f18740e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f18740e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.ExtensionsFragment$z */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5300z extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18741e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5300z(String str) {
            super(0);
            this.f18741e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f18741e);
        }
    }

    public ExtensionsFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C5299y(null));
        this.threading = LazyJVM.m27662b(new C5300z(null));
        this.links = LazyJVM.m27662b(new C5268A(null));
        this.localization = LazyJVM.m27662b(new C5269B(null));
        C5270C c5270c = new C5270C(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5272E(new C5271D(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ExtensionsViewModel.class), new C5273F(lazy5M27661a), new C5274G(null, lazy5M27661a), c5270c);
        this.subscriptions = new ArrayList<>();
        this.removedExtensions = new HashMap<>();
    }

    /* JADX INFO: renamed from: A */
    private final Bus m19275A() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: e0 */
    private final Links m19301e0() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: f0 */
    private final Localization m19302f0() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final CharSequence m19303g0(Context context, Extension extension) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int i10 = C7996l.f30259oi;
        Boolean isStyle = extension.getMeta().getIsStyle();
        Boolean bool = Boolean.TRUE;
        m19311a0(spannableStringBuilder, context, i10, getString(Intrinsics3.m34262b(isStyle, bool) ? C7996l.f30345qi : C7996l.f30302pi));
        if (Intrinsics3.m34262b(extension.getMeta().getUnsafeCspRequired(), bool)) {
            SpannableStringBuilderExtensions.m39836a(spannableStringBuilder);
            String string = context.getString(C7996l.f28603Bi);
            Intrinsics3.m34266f(string, "getString(...)");
            spannableStringBuilder.append((CharSequence) StringExtenstions.m28754c(string, context, C7986b.f27298s));
        }
        m19311a0(spannableStringBuilder, context, C7996l.f29405Uh, extension.getMeta().m1010f(m19302f0()));
        m19311a0(spannableStringBuilder, context, C7996l.f30517ui, extension.getMeta().getVersion());
        m19311a0(spannableStringBuilder, context, C7996l.f30474ti, DateUtils.formatDateTime(context, extension.getLastTimeDownloaded(), 4));
        int i11 = C7996l.f29153Oh;
        List<String> listM1009e = extension.getMeta().m1009e();
        m19311a0(spannableStringBuilder, context, i11, listM1009e != null ? _Collections.m28223u0(listM1009e, ", ", null, null, 0, null, null, 62, null) : null);
        int i12 = C7996l.f29744ci;
        List<String> listM1013i = extension.getMeta().m1013i();
        return SpannableString.valueOf(m19311a0(spannableStringBuilder, context, i12, listM1013i != null ? _Collections.m28223u0(listM1013i, ", ", null, null, 0, null, null, 62, null) : null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final Threading m19304h0() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: m0 */
    public static final void m19305m0(View view, ExtensionsFragment this$0, View view2) {
        Intrinsics3.m34267g(view, "$view");
        Intrinsics3.m34267g(this$0, "this$0");
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Navigation2.m29027F(navigation2, context, this$0.m19301e0().mo1624N(), null, false, 12, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public static final void m19306p0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public final void m19307r0(View view, OptionalHolder<ExtensionsViewModel.Configuration> configurationHolder) {
        ExtensionsViewModel.Configuration configurationM1363a = configurationHolder.m1363a();
        if (configurationM1363a == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        C5290p c5290p = new C5290p();
        if (this.transitiveWarningHandler != null) {
            c5290p.invoke();
            return;
        }
        C5291q c5291q = new C5291q();
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f29598Z5;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : context.getString(i10)), (CharSequence) null, (InterfaceC10177a) null, (InterfaceC10177a) C5292r.f18653e, (InterfaceC10177a) new C5293s(configurationM1363a), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, -1, 480, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i11 = C7996l.f29347T6;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, new TransitiveWarningBundle((CharSequence) (i11 != 0 ? HtmlCompat.fromHtml(context2.getString(i11, Arrays.copyOf(new Object[0], 0)), 63) : null), (CharSequence) FragmentExtensions.m23996e(this, C7996l.f29221Q6, new Object[0], null, 4, null), (InterfaceC10177a) c5291q, (InterfaceC10177a) c5291q, (InterfaceC10177a) new C5294t(configurationM1363a), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
        c5290p.invoke();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public final void m19308s0(final ConstructITIDI constructITIDI, @StringRes int i10, @StringRes final int i11, String str) {
        final String str2;
        if (str == null || (str2 = (String) StringExtensions3.m39841e(str)) == null) {
            VisibilityExtensions.m13035b(constructITIDI, false, 1, null);
            return;
        }
        String string = constructITIDI.getContext().getString(i10);
        Intrinsics3.m34266f(string, "getString(...)");
        constructITIDI.setMiddleTitle(StringExtenstions.m28752a(string));
        constructITIDI.setMiddleSummary(str2);
        constructITIDI.setOnClickListener(new View.OnClickListener() { // from class: W1.A0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ExtensionsFragment.m19309t0(constructITIDI, str2, i11, view);
            }
        });
        constructITIDI.setMiddleIconClickListener(new C5295u(constructITIDI, str2, i11));
        constructITIDI.setEndIconClickListener(new C5296v(constructITIDI, str2));
    }

    /* JADX INFO: renamed from: t0 */
    public static final void m19309t0(ConstructITIDI this_setUpUrlViewOrHide, String url, int i10, View view) {
        Intrinsics3.m34267g(this_setUpUrlViewOrHide, "$this_setUpUrlViewOrHide");
        Intrinsics3.m34267g(url, "$url");
        Clipboard clipboard = Clipboard.f32337a;
        Context context = this_setUpUrlViewOrHide.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        clipboard.m29000a(context, this_setUpUrlViewOrHide, url, i10);
    }

    /* JADX INFO: renamed from: v0 */
    public static /* synthetic */ void m19310v0(ExtensionsFragment extensionsFragment, String str, View view, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        extensionsFragment.m19322u0(str, view);
    }

    /* JADX INFO: renamed from: a0 */
    public final SpannableStringBuilder m19311a0(SpannableStringBuilder spannableStringBuilder, Context context, @StringRes int i10, CharSequence charSequence) {
        if (charSequence != null && !StringsJVM.m8997y(charSequence)) {
            if (!StringsJVM.m8997y(spannableStringBuilder)) {
                SpannableStringBuilderExtensions.m39836a(SpannableStringBuilderExtensions.m39836a(spannableStringBuilder));
            }
            String string = context.getString(i10);
            Intrinsics3.m34266f(string, "getString(...)");
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) StringExtenstions.m28753b(string, context, C7986b.f27297r));
            Intrinsics3.m34266f(spannableStringBuilderAppend, "append(...)");
            SpannableStringBuilderExtensions.m39836a(spannableStringBuilderAppend).append(charSequence);
        }
        return spannableStringBuilder;
    }

    /* JADX INFO: renamed from: b0 */
    public final CharSequence m19312b0(Context context) {
        CharSequence charSequenceM40387a = StringExtensions4.m40387a(context, C7996l.f30130li, ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27271E), false));
        if (charSequenceM40387a != null) {
            return charSequenceM40387a;
        }
        String string = context.getString(C7996l.f30173mi);
        Intrinsics3.m34266f(string, "getString(...)");
        return string;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.ExtensionsScreen;
    }

    /* JADX INFO: renamed from: d0 */
    public final ExtensionsManager.a m19314d0(String url) {
        ExtensionsManager.a aVar = (ExtensionsManager.a) ChannelExtensions.m35016a(m19275A(), m19304h0().getBackground(), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new KClass[]{Reflection.m34216b(ExtensionsManager.a.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C5282h(url));
        return aVar == null ? ExtensionsManager.a.C10842a.f637a : aVar;
    }

    /* JADX INFO: renamed from: i0 */
    public final ExtensionsViewModel m19315i0() {
        return (ExtensionsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: j0 */
    public final void m19316j0(EnumC5278d type) {
        ExtensionEditorViewModel.e eVar;
        int i10 = C5280f.f18607a[type.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                eVar = ExtensionEditorViewModel.e.Userscript;
            } else {
                if (i10 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                eVar = ExtensionEditorViewModel.e.Userstyle;
            }
            m14045o(C7990f.f28035r, Bundle2.bundleOf(Tuples3.m27680a("extension_type", eVar)));
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final void m19317k0(AddExtensionEvent addExtensionEvent) {
        m19322u0(addExtensionEvent.getUri(), null);
        m19275A().mo35004d(Reflection.m34216b(AddExtensionEvent.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: l0 */
    public final void m19318l0(ExtensionDetailsViewModel.ExtensionRemovedEvent event) {
        View view = getView();
        if (view != null) {
            ((Snack) new Snack(view).m14362r(C7996l.f30560vi)).m14378D(C7996l.f28557Af, new C5283i(event)).m14369y();
        }
        m19275A().mo35004d(Reflection.m34216b(event.getClass()));
    }

    /* JADX INFO: renamed from: n0 */
    public final void m19319n0(ImageView iconImageView, boolean state) {
        if (state) {
            iconImageView.setImageResource(C7989e.f27503o2);
        } else {
            iconImageView.setImageResource(C7989e.f27508p2);
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m19320o0(View view, List<String> customUserscripts) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(view, C7992h.f28479d, new C5288n(view, this, customUserscripts));
        view.setOnClickListener(new View.OnClickListener() { // from class: W1.z0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ExtensionsFragment.m19306p0(popupInterface2M7711a, view2);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28450w1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.assistant = null;
        super.onDestroyView();
        Bus.a.m35008c(m19275A(), this.subscriptions, false, 2, null);
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m19315i0().m6017f();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.subscriptions.add(m19275A().mo35002b(Reflection.m34216b(AddExtensionEvent.class), true, true, true, new C5284j(this)));
        this.subscriptions.add(m19275A().mo35002b(Reflection.m34216b(ExtensionDetailsViewModel.ExtensionRemovedEvent.class), true, true, true, new C5285k(this)));
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ImageView imageView = (ImageView) collapsingView.findViewById(C7990f.f27797V5);
        ConstructITS constructITS = (ConstructITS) collapsingView.findViewById(C7990f.f27567A6);
        ImageView imageView2 = (ImageView) collapsingView.findViewById(C7990f.f27944i7);
        ImageView imageView3 = (ImageView) collapsingView.findViewById(C7990f.f27608E3);
        if (imageView3 != null) {
            imageView3.setOnClickListener(new View.OnClickListener() { // from class: W1.y0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ExtensionsFragment.m19305m0(view, this, view2);
                }
            });
        }
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27990m9), Integer.valueOf(C7990f.f27567A6)))));
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        RealTimeLiveData<OptionalHolder<ExtensionsViewModel.Configuration>> realTimeLiveDataM6177m = m19315i0().m6177m();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6177m.observe(viewLifecycleOwner, new C5287m(new C5286l(view, imageView2, constructITS, imageView, recyclerView, animationView, collapsingView)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m19315i0(), null, 1, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final RecyclerAssistant m19321q0(RecyclerView recyclerView, OptionalHolder<ExtensionsViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5289o(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m19322u0(String uri, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SceneDialogPackager3.m1345b(activity, "Import an extension dialog", null, sourceView, new C5297w(uri, this, activity), 4, null);
    }

    /* JADX INFO: renamed from: w0 */
    public final void m19323w0(Context context, List<String> customExtensions, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Reset extensions to defaults", null, sourceView, new C5298x(customExtensions, activity, context, this), 4, null);
    }

    /* JADX INFO: renamed from: x0 */
    public final String m19324x0(EnumC5278d enumC5278d) {
        int i10 = C5280f.f18607a[enumC5278d.ordinal()];
        if (i10 == 1) {
            String string = getString(C7996l.f29321Sh);
            Intrinsics3.m34266f(string, "getString(...)");
            return string;
        }
        if (i10 == 2) {
            String string2 = getString(C7996l.f29237Qh);
            Intrinsics3.m34266f(string2, "getString(...)");
            return string2;
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        String string3 = getString(C7996l.f29279Rh);
        Intrinsics3.m34266f(string3, "getString(...)");
        return string3;
    }

    /* JADX INFO: renamed from: y0 */
    public final String m19325y0(ExtensionsManager.a aVar) {
        if (aVar instanceof ExtensionsManager.a.c) {
            return null;
        }
        if (Intrinsics3.m34262b(aVar, ExtensionsManager.a.C10842a.f637a)) {
            return getString(C7996l.f29659ai);
        }
        if (Intrinsics3.m34262b(aVar, ExtensionsManager.a.d.f640a)) {
            return getString(C7996l.f28560Ai);
        }
        if (Intrinsics3.m34262b(aVar, ExtensionsManager.a.b.f638a)) {
            return getString(C7996l.f30603wi);
        }
        throw new NoWhenBranchMatchedException();
    }
}
