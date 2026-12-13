package com.adguard.android.p298ui.fragment.protection;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.text.HtmlCompat;
import androidx.core.view.PointerIconCompat;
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
import com.adguard.android.extension.CharSequenceExtensions;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.android.p298ui.fragment.protection.UserRulesFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.ActivityExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.MessageViewPackager;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p045E4.ActViewConfiguration2;
import p045E4.ActViewConfiguration3;
import p055F4.DefaultActPackager;
import p081I0.OutboundProxy;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.Strings2;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.ConstructLEITExtensions;
import p225W4.RequestFocusExtensions;
import p233X2.UserFilterType;
import p233X2.UserRulesViewModel;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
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
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p343g5.FileManagerWrapper;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p376j5.CustomizableLinkMovementMethod;
import p407m3.Threading;
import p442p5.StartImage;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.FragmentExtensions3;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.RequestResult3;
import p539y4.SceneDialog;
import p544z.EventRefererPage;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
import p557N4.C1388z;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.SearchTransformHandlers;
import p557N4.SwipeHandlerGroups;
import p557N4.SwipeHandlers2;
import p557N4.SwipeHandlers4;
import p557N4.SwipeHandlers5;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: UserRulesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u0097\u00012\u00020\u0001:\b\u0098\u0001\u0099\u0001\u009a\u0001\u009b\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\u0003J3\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ3\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u00162\u0012\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ[\u0010%\u001a\u00020\b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u00162\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010 \u001a\u00020\u00162\b\b\u0001\u0010\"\u001a\u00020!2\b\b\u0001\u0010#\u001a\u00020!2\u0006\u0010$\u001a\u00020\u00162\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b%\u0010&J5\u0010,\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010*\u001a\u00020)2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\b2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\bH\u0002¢\u0006\u0004\b2\u0010\u0003J'\u00107\u001a\u00020\b2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b7\u00108J'\u00109\u001a\u00020\b2\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b9\u00108J\u0019\u0010;\u001a\u00020\b2\b\b\u0001\u0010:\u001a\u00020!H\u0002¢\u0006\u0004\b;\u0010<J+\u0010@\u001a\u00020\b*\b\u0012\u0004\u0012\u00020>0=2\u0006\u00104\u001a\u0002032\b\b\u0001\u0010?\u001a\u00020!H\u0002¢\u0006\u0004\b@\u0010AJ!\u0010D\u001a\u00020\b*\u00020\u000b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060BH\u0002¢\u0006\u0004\bD\u0010EJ'\u0010H\u001a\b\u0012\u0004\u0012\u00020G0F*\u00020\u000b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060BH\u0002¢\u0006\u0004\bH\u0010IJ!\u0010K\u001a\u00020J*\u00020\u000b2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020\u00060BH\u0002¢\u0006\u0004\bK\u0010LJ\u0013\u0010M\u001a\u00020!*\u00020\u0006H\u0002¢\u0006\u0004\bM\u0010NJ\u0013\u0010O\u001a\u00020!*\u00020\u0006H\u0002¢\u0006\u0004\bO\u0010NJ\u0013\u0010P\u001a\u00020!*\u00020\u0006H\u0002¢\u0006\u0004\bP\u0010NJ\u0013\u0010Q\u001a\u00020!*\u00020\u0006H\u0002¢\u0006\u0004\bQ\u0010NJ\u0013\u0010R\u001a\u00020!*\u00020\u0006H\u0002¢\u0006\u0004\bR\u0010NJ\u0013\u0010S\u001a\u00020!*\u00020\u0006H\u0002¢\u0006\u0004\bS\u0010NJ\u001b\u0010U\u001a\u00020\b*\u00020T2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bU\u0010VJ\u001b\u0010X\u001a\u00020\b*\u00020W2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\bX\u0010YJ\u001b\u0010[\u001a\u00020\b*\u00020Z2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b[\u0010\\J-\u0010c\u001a\u0004\u0018\u00010\u000b2\u0006\u0010^\u001a\u00020]2\b\u0010`\u001a\u0004\u0018\u00010_2\b\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\bc\u0010dJ!\u0010e\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000b2\b\u0010b\u001a\u0004\u0018\u00010aH\u0016¢\u0006\u0004\be\u0010fJ\u000f\u0010h\u001a\u00020gH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\bH\u0016¢\u0006\u0004\bj\u0010\u0003J\u000f\u0010k\u001a\u00020\bH\u0016¢\u0006\u0004\bk\u0010\u0003J)\u0010p\u001a\u00020\b2\u0006\u0010l\u001a\u00020!2\u0006\u0010m\u001a\u00020!2\b\u0010o\u001a\u0004\u0018\u00010nH\u0016¢\u0006\u0004\bp\u0010qJ/\u0010v\u001a\u00020\b2\u0006\u0010l\u001a\u00020!2\u000e\u0010s\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00160r2\u0006\u0010u\u001a\u00020tH\u0016¢\u0006\u0004\bv\u0010wJ\u000f\u0010y\u001a\u00020xH\u0016¢\u0006\u0004\by\u0010zR\u001c\u0010\u0080\u0001\u001a\u00020{8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007fR \u0010\u0085\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010}\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R\u001b\u0010\u0088\u0001\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0089\u0001\u0010\u008a\u0001R\u001b\u0010\u008e\u0001\u001a\u0004\u0018\u00010J8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u008d\u0001R\u001c\u0010\u0092\u0001\u001a\u0005\u0018\u00010\u008f\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u0018\u0010\u0096\u0001\u001a\u00030\u0093\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001¨\u0006\u009c\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;", "LP1/j;", "<init>", "()V", "Landroid/widget/ImageView;", "option", "LX2/c$d;", "configuration", "Le7/E;", "x0", "(Landroid/widget/ImageView;LX2/c$d;)V", "Landroid/view/View;", "sourceView", "H0", "(LX2/c$d;Landroid/view/View;)V", "F0", "E0", "view", "K0", "(Landroid/view/View;)V", "L0", "Lkotlin/Function1;", "", "LX2/c$c;", "addRule", "D0", "(LX2/c$d;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "rule", "editRule", "G0", "(LX2/c$d;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "lambda", Action.NAME_ATTRIBUTE, "", "titleId", "buttonId", "redirectToKbLink", "N0", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;IILjava/lang/String;Landroid/view/View;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "input", "Ly4/b;", "dialog", "addOrEditResult", "j0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Ly4/b;Lkotlin/jvm/functions/Function1;)V", "LX2/a;", "userRuleType", "O0", "(LX2/a;)V", "P0", "Landroid/app/Activity;", "activity", "Landroid/net/Uri;", "uri", "J0", "(Landroid/app/Activity;Landroid/net/Uri;LX2/a;)V", "I0", "dialogMessage", "M0", "(I)V", "LC4/e;", "Ly4/p;", "messageText", "v0", "(LC4/e;Landroid/app/Activity;I)V", "LC5/b;", "configurationHolder", "C0", "(Landroid/view/View;LC5/b;)V", "", "LA2/a;", "n0", "(Landroid/view/View;LC5/b;)Ljava/util/List;", "LN4/Q;", "z0", "(Landroid/view/View;LC5/b;)LN4/Q;", "l0", "(LX2/c$d;)I", "s0", "q0", "o0", "k0", "p0", "LN4/d0;", "A0", "(LN4/d0;LX2/c$d;)V", "LN4/c0;", "u0", "(LN4/c0;LX2/c$d;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "B0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LX2/c$d;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "m0", "()Lz/e;", "onResume", "onDestroyView", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "", "v", "()Z", "Lm3/N;", "m", "Le7/g;", "r0", "()Lm3/N;", "threading", "LX2/c;", "n", "t0", "()LX2/c;", "vm", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "p", "Landroid/widget/ImageView;", "headerIcon", "q", "LN4/Q;", "recyclerAssistant", "LA2/b;", "r", "LA2/b;", "transitiveWarningHandler", "Lg5/q;", "s", "Lg5/q;", "softInputModeAssistant", "t", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UserRulesFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: u */
    public static final AsyncLoggerDecorator f20913u = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(UserRulesFragment.class)));

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ImageView headerIcon;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5822A extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20921e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesFragment f20922i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ImageView f20923j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20924e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserRulesFragment f20925i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ImageView f20926j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11329a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20927e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f20928i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ImageView f20929j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public /* synthetic */ class C11330a {

                    /* JADX INFO: renamed from: a */
                    public static final /* synthetic */ int[] f20930a;

                    static {
                        int[] iArr = new int[UserRulesViewModel.EnumC11871h.values().length];
                        try {
                            iArr[UserRulesViewModel.EnumC11871h.NoRules.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[UserRulesViewModel.EnumC11871h.AllEnabled.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[UserRulesViewModel.EnumC11871h.AllDisabled.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[UserRulesViewModel.EnumC11871h.Mixed.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        f20930a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11329a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, ImageView imageView) {
                    super(0);
                    this.f20927e = abstractC11867d;
                    this.f20928i = userRulesFragment;
                    this.f20929j = imageView;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    UserRulesViewModel.EnumC11871h enumC11871hM13450H;
                    UserRulesViewModel.AbstractC11867d abstractC11867d = this.f20927e;
                    if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
                        enumC11871hM13450H = this.f20928i.m20869t0().m13451I();
                    } else {
                        if (!(abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        enumC11871hM13450H = this.f20928i.m20869t0().m13450H();
                    }
                    int i10 = C11330a.f20930a[enumC11871hM13450H.ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        View view = this.f20928i.getView();
                        if (view != null) {
                            this.f20928i.m20854K0(view);
                            return;
                        }
                        return;
                    }
                    if (i10 == 3 || i10 == 4) {
                        this.f20928i.m20851H0(this.f20927e, this.f20929j);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, ImageView imageView) {
                super(1);
                this.f20924e = abstractC11867d;
                this.f20925i = userRulesFragment;
                this.f20926j = imageView;
            }

            /* JADX INFO: renamed from: a */
            public final void m20874a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11329a(this.f20924e, this.f20925i, this.f20926j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20874a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$b */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20931e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserRulesFragment f20932i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ImageView f20933j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$b$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20934e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f20935i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ImageView f20936j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public /* synthetic */ class C11331a {

                    /* JADX INFO: renamed from: a */
                    public static final /* synthetic */ int[] f20937a;

                    static {
                        int[] iArr = new int[UserRulesViewModel.EnumC11871h.values().length];
                        try {
                            iArr[UserRulesViewModel.EnumC11871h.NoRules.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[UserRulesViewModel.EnumC11871h.AllDisabled.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[UserRulesViewModel.EnumC11871h.AllEnabled.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        try {
                            iArr[UserRulesViewModel.EnumC11871h.Mixed.ordinal()] = 4;
                        } catch (NoSuchFieldError unused4) {
                        }
                        f20937a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, ImageView imageView) {
                    super(0);
                    this.f20934e = abstractC11867d;
                    this.f20935i = userRulesFragment;
                    this.f20936j = imageView;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    UserRulesViewModel.EnumC11871h enumC11871hM13450H;
                    UserRulesViewModel.AbstractC11867d abstractC11867d = this.f20934e;
                    if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
                        enumC11871hM13450H = this.f20935i.m20869t0().m13451I();
                    } else {
                        if (!(abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        enumC11871hM13450H = this.f20935i.m20869t0().m13450H();
                    }
                    int i10 = C11331a.f20937a[enumC11871hM13450H.ordinal()];
                    if (i10 == 1 || i10 == 2) {
                        View view = this.f20935i.getView();
                        if (view != null) {
                            this.f20935i.m20854K0(view);
                            return;
                        }
                        return;
                    }
                    if (i10 == 3 || i10 == 4) {
                        this.f20935i.m20849F0(this.f20934e, this.f20936j);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, ImageView imageView) {
                super(1);
                this.f20931e = abstractC11867d;
                this.f20932i = userRulesFragment;
                this.f20933j = imageView;
            }

            /* JADX INFO: renamed from: a */
            public final void m20875a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f20931e, this.f20932i, this.f20933j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20875a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$c */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesFragment f20938e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserFilterType f20939i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$c$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesFragment f20940e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserFilterType f20941i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(UserRulesFragment userRulesFragment, UserFilterType userFilterType) {
                    super(0);
                    this.f20940e = userRulesFragment;
                    this.f20941i = userFilterType;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    UserRulesFragment userRulesFragment = this.f20940e;
                    int i10 = C7990f.f27605E0;
                    Bundle bundle = new Bundle();
                    bundle.putSerializable("user_filter_mode", this.f20941i);
                    Unit unit = Unit.f31232a;
                    userRulesFragment.m14045o(i10, bundle);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(UserRulesFragment userRulesFragment, UserFilterType userFilterType) {
                super(1);
                this.f20938e = userRulesFragment;
                this.f20939i = userFilterType;
            }

            /* JADX INFO: renamed from: a */
            public final void m20876a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f20938e, this.f20939i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20876a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$d */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesFragment f20942e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$d$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesFragment f20943e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(UserRulesFragment userRulesFragment) {
                    super(0);
                    this.f20943e = userRulesFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20943e.m20859P0();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(UserRulesFragment userRulesFragment) {
                super(1);
                this.f20942e = userRulesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20877a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f20942e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20877a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$e */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20944e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserRulesFragment f20945i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ UserFilterType f20946j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$e$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20947e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f20948i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ UserFilterType f20949j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, UserFilterType userFilterType) {
                    super(0);
                    this.f20947e = abstractC11867d;
                    this.f20948i = userRulesFragment;
                    this.f20949j = userFilterType;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (this.f20947e.m13488a().isEmpty()) {
                        this.f20948i.m20855L0();
                    } else {
                        this.f20948i.m20858O0(this.f20949j);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, UserFilterType userFilterType) {
                super(1);
                this.f20944e = abstractC11867d;
                this.f20945i = userRulesFragment;
                this.f20946j = userFilterType;
            }

            /* JADX INFO: renamed from: a */
            public final void m20878a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f20944e, this.f20945i, this.f20946j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20878a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$f */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImageView f20950e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20951i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ UserRulesFragment f20952j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$A$f$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20953e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f20954i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ImageView f20955j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, ImageView imageView) {
                    super(0);
                    this.f20953e = abstractC11867d;
                    this.f20954i = userRulesFragment;
                    this.f20955j = imageView;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    if (!this.f20953e.m13488a().isEmpty()) {
                        this.f20954i.m20848E0(this.f20953e, this.f20955j);
                        return;
                    }
                    View view = this.f20954i.getView();
                    if (view != null) {
                        this.f20954i.m20854K0(view);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ImageView imageView, UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
                super(1);
                this.f20950e = imageView;
                this.f20951i = abstractC11867d;
                this.f20952j = userRulesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20879a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f20950e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new a(this.f20951i, this.f20952j, this.f20950e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20879a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5822A(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, ImageView imageView) {
            super(1);
            this.f20921e = abstractC11867d;
            this.f20922i = userRulesFragment;
            this.f20923j = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m20873a(PopupPackager popup) {
            UserFilterType userFilterType;
            Intrinsics3.m34267g(popup, "$this$popup");
            UserRulesViewModel.AbstractC11867d abstractC11867d = this.f20921e;
            if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
                userFilterType = UserFilterType.HttpsFilter;
            } else {
                if (!(abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a)) {
                    throw new NoWhenBranchMatchedException();
                }
                userFilterType = UserFilterType.DnsFilter;
            }
            popup.m7708c(C7990f.f28006o3, new a(abstractC11867d, this.f20922i, this.f20923j));
            popup.m7708c(C7990f.f27772T2, new b(this.f20921e, this.f20922i, this.f20923j));
            popup.m7708c(C7990f.f27922g7, new c(this.f20922i, userFilterType));
            popup.m7708c(C7990f.f27853a6, new d(this.f20922i));
            popup.m7708c(C7990f.f27575B3, new e(this.f20921e, this.f20922i, userFilterType));
            popup.m7708c(C7990f.f27884d2, new f(this.f20923j, this.f20921e, this.f20922i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m20873a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5823B extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<UserRulesViewModel.AbstractC11867d> f20956e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f20957i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ UserRulesFragment f20958j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<UserRulesViewModel.AbstractC11867d> f20959e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f20960i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ UserRulesFragment f20961j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ LinearRecyclerPackager f20962k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11332a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20963e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f20964i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11332a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
                    super(1);
                    this.f20963e = abstractC11867d;
                    this.f20964i = userRulesFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m20881a(boolean z9) {
                    UserRulesViewModel.AbstractC11867d abstractC11867d = this.f20963e;
                    if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
                        this.f20964i.m20869t0().m13471f0(z9);
                    } else if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
                        this.f20964i.m20869t0().m13469d0(z9);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20881a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$b */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f20965e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20882a(DividerHandlers divider) {
                    Intrinsics3.m34267g(divider, "$this$divider");
                    divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5841a.class)));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                    m20882a(dividerHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$c */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/b0;", "Le7/E;", "a", "(LN4/b0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<SwipeHandlerGroups, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesFragment f20966e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20967i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/d0;", "Le7/E;", "a", "(LN4/d0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11333a extends Lambda implements Function1<SwipeHandlers5, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ UserRulesFragment f20968e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20969i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11333a(UserRulesFragment userRulesFragment, UserRulesViewModel.AbstractC11867d abstractC11867d) {
                        super(1);
                        this.f20968e = userRulesFragment;
                        this.f20969i = abstractC11867d;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20884a(SwipeHandlers5 remove) {
                        Intrinsics3.m34267g(remove, "$this$remove");
                        this.f20968e.m20845A0(remove, this.f20969i);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers5 swipeHandlers5) {
                        m20884a(swipeHandlers5);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$c$b */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/c0;", "Le7/E;", "a", "(LN4/c0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<SwipeHandlers4, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ UserRulesFragment f20970e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20971i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(UserRulesFragment userRulesFragment, UserRulesViewModel.AbstractC11867d abstractC11867d) {
                        super(1);
                        this.f20970e = userRulesFragment;
                        this.f20971i = abstractC11867d;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20885a(SwipeHandlers4 edit) {
                        Intrinsics3.m34267g(edit, "$this$edit");
                        this.f20970e.m20870u0(edit, this.f20971i);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers4 swipeHandlers4) {
                        m20885a(swipeHandlers4);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(UserRulesFragment userRulesFragment, UserRulesViewModel.AbstractC11867d abstractC11867d) {
                    super(1);
                    this.f20966e = userRulesFragment;
                    this.f20967i = abstractC11867d;
                }

                /* JADX INFO: renamed from: a */
                public final void m20883a(SwipeHandlerGroups onSwipe) {
                    Intrinsics3.m34267g(onSwipe, "$this$onSwipe");
                    onSwipe.m8758c(SwipeHandlers2.Left, new C11333a(this.f20966e, this.f20967i));
                    onSwipe.m8756a(SwipeHandlers2.Right, new b(this.f20966e, this.f20967i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlerGroups swipeHandlerGroups) {
                    m20883a(swipeHandlerGroups);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$d */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<SearchHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesFragment f20972e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$d$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/V;", "Le7/E;", "a", "(LN4/V;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11334a extends Lambda implements Function1<SearchTransformHandlers, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11334a f20973e = new C11334a();

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$d$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: UserRulesFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u00002\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "it", "a", "(Ljava/util/List;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11335a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, List<? extends AbstractC1350S<?>>> {

                        /* JADX INFO: renamed from: e */
                        public static final C11335a f20974e = new C11335a();

                        public C11335a() {
                            super(1);
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final List<AbstractC1350S<?>> invoke(List<? extends AbstractC1350S<?>> it) {
                            Intrinsics3.m34267g(it, "it");
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : it) {
                                if (obj instanceof C5844d) {
                                    arrayList.add(obj);
                                }
                            }
                            return arrayList;
                        }
                    }

                    public C11334a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20887a(SearchTransformHandlers entitiesToFilter) {
                        Intrinsics3.m34267g(entitiesToFilter, "$this$entitiesToFilter");
                        entitiesToFilter.m8678d(C11335a.f20974e);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SearchTransformHandlers searchTransformHandlers) {
                        m20887a(searchTransformHandlers);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$d$b */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final b f20975e = new b();

                    public b() {
                        super(2);
                    }

                    @Override // p568kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String it) {
                        String rule;
                        Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                        Intrinsics3.m34267g(it, "it");
                        C5844d c5844d = filterWithNormalizedQuery instanceof C5844d ? (C5844d) filterWithNormalizedQuery : null;
                        return Boolean.valueOf((c5844d == null || (rule = c5844d.getRule()) == null) ? false : Strings2.m9014N(rule, it, true));
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$B$a$d$c */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class c extends Lambda implements Function1<PlaceholderHandler, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final c f20976e = new c();

                    public c() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20890a(PlaceholderHandler placeholder) {
                        Intrinsics3.m34267g(placeholder, "$this$placeholder");
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                        m20890a(placeholderHandler);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(UserRulesFragment userRulesFragment) {
                    super(1);
                    this.f20972e = userRulesFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m20886a(SearchHandlers search) {
                    Intrinsics3.m34267g(search, "$this$search");
                    search.m8665a(C11334a.f20973e);
                    SearchQueryNormalization.m37725a(search, b.f20975e);
                    search.m8672h(this.f20972e.new C5843c(), c.f20976e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                    m20886a(searchHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder, View view, UserRulesFragment userRulesFragment, LinearRecyclerPackager linearRecyclerPackager) {
                super(1);
                this.f20959e = optionalHolder;
                this.f20960i = view;
                this.f20961j = userRulesFragment;
                this.f20962k = linearRecyclerPackager;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                UserRulesViewModel.AbstractC11867d abstractC11867dM1363a = this.f20959e.m1363a();
                if (abstractC11867dM1363a == null) {
                    return;
                }
                TextView textView = (TextView) this.f20960i.findViewById(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(this.f20961j.m20868s0(abstractC11867dM1363a));
                }
                TextView textView2 = (TextView) this.f20960i.findViewById(C7990f.f27990m9);
                if (textView2 != null) {
                    textView2.setText(this.f20961j.m20867q0(abstractC11867dM1363a));
                }
                ImageView imageView = (ImageView) this.f20960i.findViewById(C7990f.f27944i7);
                if (imageView != null) {
                    this.f20961j.m20872x0(imageView, abstractC11867dM1363a);
                }
                ConstructITS constructITS = (ConstructITS) this.f20960i.findViewById(C7990f.f27567A6);
                if (constructITS != null) {
                    UserRulesFragment userRulesFragment = this.f20961j;
                    OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder = this.f20959e;
                    userRulesFragment.m20846B0(constructITS, abstractC11867dM1363a);
                    ViewColorStrategyExtensions.m13527h(constructITS, abstractC11867dM1363a.getColorStrategy());
                    constructITS.m24350w(abstractC11867dM1363a.getUserFiltersEnabled(), new C11332a(abstractC11867dM1363a, userRulesFragment));
                    UserRulesViewModel.AbstractC11867d abstractC11867dM1363a2 = optionalHolder.m1363a();
                    if (abstractC11867dM1363a2 instanceof UserRulesViewModel.AbstractC11867d.a) {
                        ViewColorStrategyExtensions.m13527h(constructITS, ((UserRulesViewModel.AbstractC11867d.a) abstractC11867dM1363a2).getColorStrategy());
                    }
                }
                entities.add(new C5841a(this.f20961j, abstractC11867dM1363a));
                List<String> listM13488a = abstractC11867dM1363a.m13488a();
                UserRulesFragment userRulesFragment2 = this.f20961j;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM13488a, 10));
                for (String str : listM13488a) {
                    arrayList.add(new C5844d(userRulesFragment2, abstractC11867dM1363a, str, !abstractC11867dM1363a.m13490c().contains(str)));
                }
                entities.addAll(arrayList);
                this.f20962k.m8718q(b.f20965e);
                this.f20962k.m8723v(new c(this.f20961j, abstractC11867dM1363a));
                ConstructLEIT constructLEIT = this.f20961j.searchView;
                if (constructLEIT != null) {
                    this.f20962k.m8727z(constructLEIT, new d(this.f20961j));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5823B(OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder, View view, UserRulesFragment userRulesFragment) {
            super(1);
            this.f20956e = optionalHolder;
            this.f20957i = view;
            this.f20958j = userRulesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20880a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f20956e, this.f20957i, this.f20958j, linearRecycler));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m20880a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$C */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5824C extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final C5824C f20977e = new C5824C();

        public C5824C() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AbstractC1350S<?> swipeIf) {
            Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
            return Boolean.valueOf(swipeIf instanceof C5844d);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$D */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5825D extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Ref2 f20978e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20979i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ UserRulesFragment f20980j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5825D(Ref2 ref2, UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
            super(1);
            this.f20978e = ref2;
            this.f20979i = abstractC11867d;
            this.f20980j = userRulesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20892a(AbstractC1350S<?> action) {
            int iM13460U;
            Intrinsics3.m34267g(action, "$this$action");
            C5844d c5844d = action instanceof C5844d ? (C5844d) action : null;
            if (c5844d != null) {
                Ref2 ref2 = this.f20978e;
                UserRulesViewModel.AbstractC11867d abstractC11867d = this.f20979i;
                UserRulesFragment userRulesFragment = this.f20980j;
                if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
                    iM13460U = userRulesFragment.m20869t0().m13461V(c5844d.getRule());
                } else {
                    if (!(abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    iM13460U = userRulesFragment.m20869t0().m13460U(c5844d.getRule());
                }
                ref2.f36705e = iM13460U;
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
            m20892a(abstractC1350S);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$E */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5826E extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20981e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesFragment f20982i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref2 f20983j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5826E(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, Ref2 ref2) {
            super(1);
            this.f20981e = abstractC11867d;
            this.f20982i = userRulesFragment;
            this.f20983j = ref2;
        }

        /* JADX INFO: renamed from: a */
        public final void m20893a(AbstractC1350S<?> undo) {
            Intrinsics3.m34267g(undo, "$this$undo");
            C5844d c5844d = undo instanceof C5844d ? (C5844d) undo : null;
            if (c5844d != null) {
                UserRulesViewModel.AbstractC11867d abstractC11867d = this.f20981e;
                UserRulesFragment userRulesFragment = this.f20982i;
                Ref2 ref2 = this.f20983j;
                if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
                    userRulesFragment.m20869t0().m13464Y(ref2.f36705e, c5844d.getRule(), c5844d.getEnabled());
                } else if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
                    userRulesFragment.m20869t0().m13463X(ref2.f36705e, c5844d.getRule(), c5844d.getEnabled());
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
            m20893a(abstractC1350S);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$F */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5827F extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20984e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesFragment f20985i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$F$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20986e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserRulesFragment f20987i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$F$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11336a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20988e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f20989i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$F$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11337a extends Lambda implements Function1<View, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ UserRulesFragment f20990e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11337a(UserRulesFragment userRulesFragment) {
                        super(1);
                        this.f20990e = userRulesFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20899a(View view) {
                        Intrinsics3.m34267g(view, "view");
                        this.f20990e.m20854K0(view);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view) {
                        m20899a(view);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11336a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
                    super(1);
                    this.f20988e = abstractC11867d;
                    this.f20989i = userRulesFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m20897c(UserRulesViewModel.AbstractC11867d configuration, UserRulesFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    boolean zM13475v;
                    Intrinsics3.m34267g(configuration, "$configuration");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    if (configuration instanceof UserRulesViewModel.AbstractC11867d.b) {
                        zM13475v = this$0.m20869t0().m13476w();
                    } else {
                        if (!(configuration instanceof UserRulesViewModel.AbstractC11867d.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zM13475v = this$0.m20869t0().m13475v();
                    }
                    if (!zM13475v) {
                        FragmentExtensions3.m39304a(this$0, UserRulesFragment.f20913u, new C11337a(this$0));
                    }
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m20898b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f30035jF);
                    final UserRulesViewModel.AbstractC11867d abstractC11867d = this.f20988e;
                    final UserRulesFragment userRulesFragment = this.f20989i;
                    negative.m1757e(new DialogInterface.b() { // from class: d2.z
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            UserRulesFragment.C5827F.a.C11336a.m20897c(abstractC11867d, userRulesFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20898b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$F$a$b */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f20991e = new b();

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
            public a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
                super(1);
                this.f20986e = abstractC11867d;
                this.f20987i = userRulesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20895a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1774w(true);
                buttons.m1769m(new C11336a(this.f20986e, this.f20987i));
                buttons.m1761c(b.f20991e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20895a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5827F(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
            super(1);
            this.f20984e = abstractC11867d;
            this.f20985i = userRulesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20894a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30293pF);
            defaultDialog.m1281o().m1315g(C7996l.f30164mF);
            defaultDialog.m1296A(new a(this.f20984e, this.f20985i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20894a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$G */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5828G extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20992e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesFragment f20993i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$G$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20994e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserRulesFragment f20995i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$G$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11338a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f20996e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f20997i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$G$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11339a extends Lambda implements Function1<View, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ UserRulesFragment f20998e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11339a(UserRulesFragment userRulesFragment) {
                        super(1);
                        this.f20998e = userRulesFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20905a(View view) {
                        Intrinsics3.m34267g(view, "view");
                        this.f20998e.m20854K0(view);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view) {
                        m20905a(view);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11338a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
                    super(1);
                    this.f20996e = abstractC11867d;
                    this.f20997i = userRulesFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m20903c(UserRulesViewModel.AbstractC11867d configuration, UserRulesFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    boolean zM13477x;
                    Intrinsics3.m34267g(configuration, "$configuration");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    if (configuration instanceof UserRulesViewModel.AbstractC11867d.b) {
                        zM13477x = this$0.m20869t0().m13478y();
                    } else {
                        if (!(configuration instanceof UserRulesViewModel.AbstractC11867d.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zM13477x = this$0.m20869t0().m13477x();
                    }
                    if (!zM13477x) {
                        FragmentExtensions3.m39304a(this$0, UserRulesFragment.f20913u, new C11339a(this$0));
                    }
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m20904b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f30078kF);
                    final UserRulesViewModel.AbstractC11867d abstractC11867d = this.f20996e;
                    final UserRulesFragment userRulesFragment = this.f20997i;
                    negative.m1757e(new DialogInterface.b() { // from class: d2.A
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            UserRulesFragment.C5828G.a.C11338a.m20903c(abstractC11867d, userRulesFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20904b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$G$a$b */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f20999e = new b();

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
            public a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
                super(1);
                this.f20994e = abstractC11867d;
                this.f20995i = userRulesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20901a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1774w(true);
                buttons.m1769m(new C11338a(this.f20994e, this.f20995i));
                buttons.m1761c(b.f20999e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20901a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5828G(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
            super(1);
            this.f20992e = abstractC11867d;
            this.f20993i = userRulesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20900a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30336qF);
            defaultDialog.m1281o().m1315g(C7996l.f30207nF);
            defaultDialog.m1296A(new a(this.f20992e, this.f20993i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20900a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$H */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5829H extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UserRulesViewModel.AbstractC11867d f21000e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesFragment f21001i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$H$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f21002e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserRulesFragment f21003i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$H$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11340a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f21004e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f21005i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$H$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11341a extends Lambda implements Function1<View, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ UserRulesFragment f21006e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11341a(UserRulesFragment userRulesFragment) {
                        super(1);
                        this.f21006e = userRulesFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20911a(View view) {
                        Intrinsics3.m34267g(view, "view");
                        this.f21006e.m20854K0(view);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view) {
                        m20911a(view);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11340a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
                    super(1);
                    this.f21004e = abstractC11867d;
                    this.f21005i = userRulesFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m20909c(UserRulesViewModel.AbstractC11867d configuration, UserRulesFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    boolean zM13446D;
                    Intrinsics3.m34267g(configuration, "$configuration");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    if (configuration instanceof UserRulesViewModel.AbstractC11867d.b) {
                        zM13446D = this$0.m20869t0().m13447E();
                    } else {
                        if (!(configuration instanceof UserRulesViewModel.AbstractC11867d.a)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        zM13446D = this$0.m20869t0().m13446D();
                    }
                    if (!zM13446D) {
                        FragmentExtensions3.m39304a(this$0, UserRulesFragment.f20913u, new C11341a(this$0));
                    }
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m20910b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30121lF);
                    final UserRulesViewModel.AbstractC11867d abstractC11867d = this.f21004e;
                    final UserRulesFragment userRulesFragment = this.f21005i;
                    positive.m1757e(new DialogInterface.b() { // from class: d2.B
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            UserRulesFragment.C5829H.a.C11340a.m20909c(abstractC11867d, userRulesFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20910b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$H$a$b */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f21007e = new b();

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
            public a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
                super(1);
                this.f21002e = abstractC11867d;
                this.f21003i = userRulesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20907a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11340a(this.f21002e, this.f21003i));
                buttons.m1761c(b.f21007e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20907a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5829H(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
            super(1);
            this.f21000e = abstractC11867d;
            this.f21001i = userRulesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20906a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30379rF);
            defaultDialog.m1281o().m1315g(C7996l.f30250oF);
            defaultDialog.m1296A(new a(this.f21000e, this.f21001i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20906a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "a", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5830I extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFilterType f21009i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f21010j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Activity f21011k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesFragment f21012e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserFilterType f21013i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Uri f21014j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f21015k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f21016l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11342a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesFragment f21017e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserFilterType f21018i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Uri f21019j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f21020k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f21021l;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11343a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ UserRulesFragment f21022e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ UserFilterType f21023i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Uri f21024j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ SceneDialog f21025k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ int f21026l;

                    /* JADX INFO: renamed from: m */
                    public final /* synthetic */ int f21027m;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11343a(UserRulesFragment userRulesFragment, UserFilterType userFilterType, Uri uri, SceneDialog sceneDialog, int i10, int i11) {
                        super(0);
                        this.f21022e = userRulesFragment;
                        this.f21023i = userFilterType;
                        this.f21024j = uri;
                        this.f21025k = sceneDialog;
                        this.f21026l = i10;
                        this.f21027m = i11;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        UserRulesViewModel.InterfaceC11868e interfaceC11868eM13448F = this.f21022e.m20869t0().m13448F(this.f21023i, this.f21024j);
                        if (interfaceC11868eM13448F instanceof UserRulesViewModel.InterfaceC11868e.a) {
                            this.f21025k.mo23881e(this.f21026l);
                        } else if (Intrinsics3.m34262b(interfaceC11868eM13448F, UserRulesViewModel.InterfaceC11868e.b.f12158a)) {
                            this.f21025k.mo23881e(this.f21027m);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11342a(UserRulesFragment userRulesFragment, UserFilterType userFilterType, Uri uri, int i10, int i11) {
                    super(1);
                    this.f21017e = userRulesFragment;
                    this.f21018i = userFilterType;
                    this.f21019j = uri;
                    this.f21020k = i10;
                    this.f21021l = i11;
                }

                /* JADX INFO: renamed from: c */
                public static final void m20915c(UserRulesFragment this$0, UserFilterType userRuleType, Uri uri, int i10, int i11, View view, SceneDialog dialog) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(userRuleType, "$userRuleType");
                    Intrinsics3.m34267g(uri, "$uri");
                    Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                    Intrinsics3.m34267g(dialog, "dialog");
                    this$0.m20841r0().getBackground().mo34931d(new C11343a(this$0, userRuleType, uri, dialog, i10, i11));
                }

                /* JADX INFO: renamed from: b */
                public final void m20916b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    final UserRulesFragment userRulesFragment = this.f21017e;
                    final UserFilterType userFilterType = this.f21018i;
                    final Uri uri = this.f21019j;
                    final int i10 = this.f21020k;
                    final int i11 = this.f21021l;
                    preview.m2894a(new ActViewConfiguration3() { // from class: d2.C
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            UserRulesFragment.C5830I.a.C11342a.m20915c(userRulesFragment, userFilterType, uri, i10, i11, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m20916b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a$b */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f21028e = new b();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11344a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11344a f21029e = new C11344a();

                    public C11344a() {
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

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20917a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2874c(C11344a.f21029e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20917a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UserRulesFragment userRulesFragment, UserFilterType userFilterType, Uri uri, int i10, int i11) {
                super(1);
                this.f21012e = userRulesFragment;
                this.f21013i = userFilterType;
                this.f21014j = uri;
                this.f21015k = i10;
                this.f21016l = i11;
            }

            /* JADX INFO: renamed from: a */
            public final void m20913a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3173l(C7991g.f28419r5, new C11342a(this.f21012e, this.f21013i, this.f21014j, this.f21015k, this.f21016l));
                defaultAct.getTitle().m29804h(C7996l.f29607ZE);
                defaultAct.m3165d(b.f21028e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20913a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$b */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f21030e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$b$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f21031e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: c */
                public static final void m20920c(View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                    if (imageView != null) {
                        imageView.setImageResource(C7989e.f27368L0);
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m20921b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    preview.m2894a(new ActViewConfiguration3() { // from class: d2.D
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            UserRulesFragment.C5830I.b.a.m20920c(view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m20921b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11345b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11345b f21032e = new C11345b();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$b$b$a */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final a f21033e = new a();

                    public a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20923a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30627x5);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20923a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public C11345b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20922a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(a.f21033e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20922a(actButtons);
                    return Unit.f31232a;
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20918a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3173l(C7991g.f28426s5, a.f21031e);
                defaultAct.getTitle().m29804h(C7996l.f29735cF);
                defaultAct.m3169h().m1315g(C7996l.f29650aF);
                defaultAct.m3165d(C11345b.f21032e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20918a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$c */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesFragment f21034e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Activity f21035i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$c$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f21036e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m20926c(View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                    if (imageView != null) {
                        imageView.setImageResource(C7989e.f27411V0);
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m20927b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    preview.m2894a(new ActViewConfiguration3() { // from class: d2.E
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            UserRulesFragment.C5830I.c.a.m20926c(view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m20927b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$c$b */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/p;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<MessageViewPackager<SceneDialog>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesFragment f21037e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Activity f21038i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(UserRulesFragment userRulesFragment, Activity activity) {
                    super(1);
                    this.f21037e = userRulesFragment;
                    this.f21038i = activity;
                }

                /* JADX INFO: renamed from: a */
                public final void m20928a(MessageViewPackager<SceneDialog> invoke) {
                    Intrinsics3.m34267g(invoke, "$this$invoke");
                    this.f21037e.m20871v0(invoke, this.f21038i, C7996l.f29693bF);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<SceneDialog> messageViewPackager) {
                    m20928a(messageViewPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11346c extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11346c f21039e = new C11346c();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$I$c$c$a */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final a f21040e = new a();

                    public a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20930a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30627x5);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20930a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public C11346c() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20929a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(a.f21040e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20929a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(UserRulesFragment userRulesFragment, Activity activity) {
                super(1);
                this.f21034e = userRulesFragment;
                this.f21035i = activity;
            }

            /* JADX INFO: renamed from: a */
            public final void m20924a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3173l(C7991g.f28426s5, a.f21036e);
                defaultAct.getTitle().m29804h(C7996l.f29565YE);
                defaultAct.m3169h().m1318j(new b(this.f21034e, this.f21035i));
                defaultAct.m3165d(C11346c.f21039e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20924a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5830I(UserFilterType userFilterType, Uri uri, Activity activity) {
            super(1);
            this.f21009i = userFilterType;
            this.f21010j = uri;
            this.f21011k = activity;
        }

        /* JADX INFO: renamed from: a */
        public final void m20912a(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            int iM1333e3 = sceneDialog.m1333e();
            sceneDialog.m1329a(iM1333e, "Export processing", new a(UserRulesFragment.this, this.f21009i, this.f21010j, iM1333e3, iM1333e2));
            sceneDialog.m1329a(iM1333e2, "Export successfully ended", b.f21030e);
            sceneDialog.m1329a(iM1333e3, "Export failed", new c(UserRulesFragment.this, this.f21011k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m20912a(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "a", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5831J extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFilterType f21042i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Uri f21043j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Activity f21044k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesFragment f21045e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserFilterType f21046i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Uri f21047j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f21048k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f21049l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f21050m;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11347a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesFragment f21051e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserFilterType f21052i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Uri f21053j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f21054k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f21055l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ int f21056m;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11348a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ UserRulesFragment f21057e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ UserFilterType f21058i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Uri f21059j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ SceneDialog f21060k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ int f21061l;

                    /* JADX INFO: renamed from: m */
                    public final /* synthetic */ int f21062m;

                    /* JADX INFO: renamed from: n */
                    public final /* synthetic */ int f21063n;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11348a(UserRulesFragment userRulesFragment, UserFilterType userFilterType, Uri uri, SceneDialog sceneDialog, int i10, int i11, int i12) {
                        super(0);
                        this.f21057e = userRulesFragment;
                        this.f21058i = userFilterType;
                        this.f21059j = uri;
                        this.f21060k = sceneDialog;
                        this.f21061l = i10;
                        this.f21062m = i11;
                        this.f21063n = i12;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        UserRulesViewModel.InterfaceC11870g interfaceC11870gM13454L = this.f21057e.m20869t0().m13454L(this.f21058i, this.f21059j);
                        if (interfaceC11870gM13454L instanceof UserRulesViewModel.InterfaceC11870g.a) {
                            this.f21060k.mo23881e(this.f21061l);
                        } else if (interfaceC11870gM13454L instanceof UserRulesViewModel.InterfaceC11870g.c) {
                            this.f21060k.mo23881e(this.f21062m);
                        } else if (Intrinsics3.m34262b(interfaceC11870gM13454L, UserRulesViewModel.InterfaceC11870g.b.f12162a)) {
                            this.f21060k.mo23881e(this.f21063n);
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11347a(UserRulesFragment userRulesFragment, UserFilterType userFilterType, Uri uri, int i10, int i11, int i12) {
                    super(1);
                    this.f21051e = userRulesFragment;
                    this.f21052i = userFilterType;
                    this.f21053j = uri;
                    this.f21054k = i10;
                    this.f21055l = i11;
                    this.f21056m = i12;
                }

                /* JADX INFO: renamed from: c */
                public static final void m20934c(UserRulesFragment this$0, UserFilterType userRuleType, Uri uri, int i10, int i11, int i12, View view, SceneDialog dialog) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(userRuleType, "$userRuleType");
                    Intrinsics3.m34267g(uri, "$uri");
                    Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                    Intrinsics3.m34267g(dialog, "dialog");
                    this$0.m20841r0().getBackground().mo34931d(new C11348a(this$0, userRuleType, uri, dialog, i10, i11, i12));
                }

                /* JADX INFO: renamed from: b */
                public final void m20935b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    final UserRulesFragment userRulesFragment = this.f21051e;
                    final UserFilterType userFilterType = this.f21052i;
                    final Uri uri = this.f21053j;
                    final int i10 = this.f21054k;
                    final int i11 = this.f21055l;
                    final int i12 = this.f21056m;
                    preview.m2894a(new ActViewConfiguration3() { // from class: d2.F
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            UserRulesFragment.C5831J.a.C11347a.m20934c(userRulesFragment, userFilterType, uri, i10, i11, i12, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m20935b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a$b */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f21064e = new b();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11349a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11349a f21065e = new C11349a();

                    public C11349a() {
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

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20936a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2874c(C11349a.f21065e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20936a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UserRulesFragment userRulesFragment, UserFilterType userFilterType, Uri uri, int i10, int i11, int i12) {
                super(1);
                this.f21045e = userRulesFragment;
                this.f21046i = userFilterType;
                this.f21047j = uri;
                this.f21048k = i10;
                this.f21049l = i11;
                this.f21050m = i12;
            }

            /* JADX INFO: renamed from: a */
            public final void m20932a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3173l(C7991g.f28419r5, new C11347a(this.f21045e, this.f21046i, this.f21047j, this.f21048k, this.f21049l, this.f21050m));
                defaultAct.getTitle().m29804h(C7996l.f29864fF);
                defaultAct.m3165d(b.f21064e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20932a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$b */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f21066e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$b$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f21067e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m20939c(View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                    if (imageView != null) {
                        imageView.setImageResource(C7989e.f27368L0);
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m20940b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    preview.m2894a(new ActViewConfiguration3() { // from class: d2.G
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            UserRulesFragment.C5831J.b.a.m20939c(view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m20940b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11350b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11350b f21068e = new C11350b();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$b$b$a */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final a f21069e = new a();

                    public a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20942a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30627x5);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20942a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public C11350b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20941a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(a.f21069e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20941a(actButtons);
                    return Unit.f31232a;
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20937a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3173l(C7991g.f28426s5, a.f21067e);
                defaultAct.getTitle().m29804h(C7996l.f29735cF);
                defaultAct.m3169h().m1315g(C7996l.f29907gF);
                defaultAct.m3165d(C11350b.f21068e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20937a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesFragment f21070e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Activity f21071i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f21072e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m20945c(View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                    if (imageView != null) {
                        imageView.setImageResource(C7989e.f27411V0);
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m20946b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    preview.m2894a(new ActViewConfiguration3() { // from class: d2.H
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            UserRulesFragment.C5831J.c.a.m20945c(view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m20946b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c$b */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/p;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<MessageViewPackager<SceneDialog>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesFragment f21073e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Activity f21074i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(UserRulesFragment userRulesFragment, Activity activity) {
                    super(1);
                    this.f21073e = userRulesFragment;
                    this.f21074i = activity;
                }

                /* JADX INFO: renamed from: a */
                public final void m20947a(MessageViewPackager<SceneDialog> invoke) {
                    Intrinsics3.m34267g(invoke, "$this$invoke");
                    this.f21073e.m20871v0(invoke, this.f21074i, C7996l.f29693bF);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<SceneDialog> messageViewPackager) {
                    m20947a(messageViewPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11351c extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11351c f21075e = new C11351c();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$c$c$a */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final a f21076e = new a();

                    public a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20949a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30627x5);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20949a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public C11351c() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20948a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(a.f21076e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20948a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(UserRulesFragment userRulesFragment, Activity activity) {
                super(1);
                this.f21070e = userRulesFragment;
                this.f21071i = activity;
            }

            /* JADX INFO: renamed from: a */
            public final void m20943a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3173l(C7991g.f28426s5, a.f21072e);
                defaultAct.getTitle().m29804h(C7996l.f29821eF);
                defaultAct.m3169h().m1318j(new b(this.f21070e, this.f21071i));
                defaultAct.m3165d(C11351c.f21075e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20943a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesFragment f21077e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Activity f21078i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f21079e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m20952c(View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                    if (imageView != null) {
                        imageView.setImageResource(C7989e.f27411V0);
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m20953b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    preview.m2894a(new ActViewConfiguration3() { // from class: d2.I
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            UserRulesFragment.C5831J.d.a.m20952c(view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m20953b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d$b */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/p;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<MessageViewPackager<SceneDialog>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesFragment f21080e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Activity f21081i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(UserRulesFragment userRulesFragment, Activity activity) {
                    super(1);
                    this.f21080e = userRulesFragment;
                    this.f21081i = activity;
                }

                /* JADX INFO: renamed from: a */
                public final void m20954a(MessageViewPackager<SceneDialog> invoke) {
                    Intrinsics3.m34267g(invoke, "$this$invoke");
                    this.f21080e.m20871v0(invoke, this.f21081i, C7996l.f29950hF);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<SceneDialog> messageViewPackager) {
                    m20954a(messageViewPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d$c */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final c f21082e = new c();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$J$d$c$a */
                /* JADX INFO: compiled from: UserRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "a", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final a f21083e = new a();

                    public a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m20956a(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30627x5);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m20956a(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public c() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20955a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(a.f21083e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m20955a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(UserRulesFragment userRulesFragment, Activity activity) {
                super(1);
                this.f21077e = userRulesFragment;
                this.f21078i = activity;
            }

            /* JADX INFO: renamed from: a */
            public final void m20950a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3173l(C7991g.f28426s5, a.f21079e);
                defaultAct.getTitle().m29804h(C7996l.f29993iF);
                defaultAct.m3169h().m1318j(new b(this.f21077e, this.f21078i));
                defaultAct.m3165d(c.f21082e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m20950a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5831J(UserFilterType userFilterType, Uri uri, Activity activity) {
            super(1);
            this.f21042i = userFilterType;
            this.f21043j = uri;
            this.f21044k = activity;
        }

        /* JADX INFO: renamed from: a */
        public final void m20931a(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            int iM1333e3 = sceneDialog.m1333e();
            int iM1333e4 = sceneDialog.m1333e();
            sceneDialog.m1329a(iM1333e, "Processing import", new a(UserRulesFragment.this, this.f21042i, this.f21043j, iM1333e3, iM1333e4, iM1333e2));
            sceneDialog.m1329a(iM1333e2, "Successfully finish import", b.f21066e);
            sceneDialog.m1329a(iM1333e3, "Failed import", new c(UserRulesFragment.this, this.f21044k));
            sceneDialog.m1329a(iM1333e4, "Wrong file format", new d(UserRulesFragment.this, this.f21044k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m20931a(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$K */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5832K extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f21084e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FragmentActivity f21085i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f21086j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$K$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f21087e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m20959c(View view, Dialog dialog) {
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
                if (imageView != null) {
                    imageView.setImageResource(C7989e.f27552y1);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m20960b(ViewConfiguration3<Dialog> preview) {
                Intrinsics3.m34267g(preview, "$this$preview");
                preview.m1806a(new ViewConfiguration() { // from class: d2.J
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        UserRulesFragment.C5832K.a.m20959c(view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m20960b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FragmentActivity f21088e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f21089i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f21090j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$K$b$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FragmentActivity f21091e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f21092i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f21093j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FragmentActivity fragmentActivity, View view, int i10) {
                    super(1);
                    this.f21091e = fragmentActivity;
                    this.f21092i = view;
                    this.f21093j = i10;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m20963c(FragmentActivity activity, View view, int i10, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(view, "$view");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    try {
                        Navigation2.f32346a.m29057z(activity);
                    } catch (Throwable unused) {
                        ((Snack) new Snack(view).m14362r(i10)).m14369y();
                    }
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m20964b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29439VE);
                    final FragmentActivity fragmentActivity = this.f21091e;
                    final View view = this.f21092i;
                    final int i10 = this.f21093j;
                    positive.m1757e(new DialogInterface.b() { // from class: d2.K
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            UserRulesFragment.C5832K.b.a.m20963c(fragmentActivity, view, i10, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20964b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FragmentActivity fragmentActivity, View view, int i10) {
                super(1);
                this.f21088e = fragmentActivity;
                this.f21089i = view;
                this.f21090j = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m20961a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f21088e, this.f21089i, this.f21090j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20961a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5832K(int i10, FragmentActivity fragmentActivity, View view) {
            super(1);
            this.f21084e = i10;
            this.f21085i = fragmentActivity;
            this.f21086j = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m20957a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1299D(C7991g.f28391n5, a.f21087e);
            defaultDialog.getTitle().m29804h(C7996l.f29481WE);
            defaultDialog.m1281o().m1315g(this.f21084e);
            defaultDialog.m1296A(new b(this.f21085i, this.f21086j, this.f21084e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20957a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$L */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5833L extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f21094e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f21095i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f21096j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ UserRulesFragment f21097k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Function1<String, UserRulesViewModel.AbstractC11866c> f21098l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ int f21099m;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/b;", "Le7/E;", "b", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<MessageViewPackager<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21100e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$L$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11352a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f21101e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11352a(String str) {
                    super(1);
                    this.f21101e = str;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    SpannableString spannableStringM16438a;
                    Intrinsics3.m34267g(context, "$this$null");
                    int i10 = C7996l.f29215Q0;
                    Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f21101e}, 1)), 63);
                    return (spannedFromHtml == null || (spannableStringM16438a = CharSequenceExtensions.m16438a(spannedFromHtml)) == null) ? "" : spannableStringM16438a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str) {
                super(1);
                this.f21100e = str;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m20969c(View view, Dialog dialog) {
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView == null) {
                    return;
                }
                textView.setMovementMethod(LinkMovementMethod.getInstance());
            }

            /* JADX INFO: renamed from: b */
            public final void m20970b(MessageViewPackager<Dialog> invoke) {
                Intrinsics3.m34267g(invoke, "$this$invoke");
                invoke.getText().m29806j(new C11352a(this.f21100e));
                invoke.m1311f(new ViewConfiguration() { // from class: d2.M
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        UserRulesFragment.C5833L.a.m20969c(view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<Dialog> messageViewPackager) {
                m20970b(messageViewPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f21102e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f21103i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ UserRulesFragment f21104j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<String, UserRulesViewModel.AbstractC11866c> f21105k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$L$b$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesFragment f21106e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<ConstructLEIT> f21107i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Dialog f21108j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function1<String, UserRulesViewModel.AbstractC11866c> f21109k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(UserRulesFragment userRulesFragment, Ref4<ConstructLEIT> ref4, Dialog dialog, Function1<? super String, ? extends UserRulesViewModel.AbstractC11866c> function1) {
                    super(0);
                    this.f21106e = userRulesFragment;
                    this.f21107i = ref4;
                    this.f21108j = dialog;
                    this.f21109k = function1;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f21106e.m20860j0(this.f21107i.f36707e, this.f21108j, this.f21109k);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Ref4<ConstructLEIT> ref4, String str, UserRulesFragment userRulesFragment, Function1<? super String, ? extends UserRulesViewModel.AbstractC11866c> function1) {
                super(1);
                this.f21102e = ref4;
                this.f21103i = str;
                this.f21104j = userRulesFragment;
                this.f21105k = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v1, types: [T, android.view.View] */
            /* JADX INFO: renamed from: c */
            public static final void m20973c(Ref4 input, String str, UserRulesFragment this$0, Function1 lambda, View view, Dialog dialog) {
                ConstructEditText editTextView;
                ConstructEditText editTextView2;
                Intrinsics3.m34267g(input, "$input");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(lambda, "$lambda");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                ?? FindViewById = view.findViewById(C7990f.f27888d6);
                input.f36707e = FindViewById;
                ConstructLEIT constructLEIT = (ConstructLEIT) FindViewById;
                if (constructLEIT != null && (editTextView2 = constructLEIT.getEditTextView()) != null) {
                    RequestFocusExtensions.m13010f(editTextView2, 0L, 1, null);
                }
                if (str != null) {
                    ConstructLEIT constructLEIT2 = (ConstructLEIT) input.f36707e;
                    if (constructLEIT2 != null) {
                        constructLEIT2.setText(str);
                    }
                    ConstructLEIT constructLEIT3 = (ConstructLEIT) input.f36707e;
                    if (constructLEIT3 != null && (editTextView = constructLEIT3.getEditTextView()) != null) {
                        editTextView.setSelection(str.length());
                    }
                }
                ConstructLEIT constructLEIT4 = (ConstructLEIT) input.f36707e;
                if (constructLEIT4 != null) {
                    ConstructLEITExtensions.m12992b(constructLEIT4, new a(this$0, input, dialog, lambda));
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m20974b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructLEIT> ref4 = this.f21102e;
                final String str = this.f21103i;
                final UserRulesFragment userRulesFragment = this.f21104j;
                final Function1<String, UserRulesViewModel.AbstractC11866c> function1 = this.f21105k;
                customView.m1806a(new ViewConfiguration() { // from class: d2.N
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        UserRulesFragment.C5833L.b.m20973c(ref4, str, userRulesFragment, function1, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m20974b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$L$c */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f21110e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserRulesFragment f21111i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<ConstructLEIT> f21112j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<String, UserRulesViewModel.AbstractC11866c> f21113k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$L$c$a */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f21114e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f21115i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<ConstructLEIT> f21116j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function1<String, UserRulesViewModel.AbstractC11866c> f21117k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(int i10, UserRulesFragment userRulesFragment, Ref4<ConstructLEIT> ref4, Function1<? super String, ? extends UserRulesViewModel.AbstractC11866c> function1) {
                    super(1);
                    this.f21114e = i10;
                    this.f21115i = userRulesFragment;
                    this.f21116j = ref4;
                    this.f21117k = function1;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m20977c(UserRulesFragment this$0, Ref4 input, Function1 lambda, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(lambda, "$lambda");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m20860j0((ConstructLEIT) input.f36707e, dialog, lambda);
                }

                /* JADX INFO: renamed from: b */
                public final void m20978b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(this.f21114e);
                    final UserRulesFragment userRulesFragment = this.f21115i;
                    final Ref4<ConstructLEIT> ref4 = this.f21116j;
                    final Function1<String, UserRulesViewModel.AbstractC11866c> function1 = this.f21117k;
                    positive.m1757e(new DialogInterface.b() { // from class: d2.O
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            UserRulesFragment.C5833L.c.a.m20977c(userRulesFragment, ref4, function1, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20978b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(int i10, UserRulesFragment userRulesFragment, Ref4<ConstructLEIT> ref4, Function1<? super String, ? extends UserRulesViewModel.AbstractC11866c> function1) {
                super(1);
                this.f21110e = i10;
                this.f21111i = userRulesFragment;
                this.f21112j = ref4;
                this.f21113k = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m20975a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f21110e, this.f21111i, this.f21112j, this.f21113k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20975a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5833L(int i10, String str, String str2, UserRulesFragment userRulesFragment, Function1<? super String, ? extends UserRulesViewModel.AbstractC11866c> function1, int i11) {
            super(1);
            this.f21094e = i10;
            this.f21095i = str;
            this.f21096j = str2;
            this.f21097k = userRulesFragment;
            this.f21098l = function1;
            this.f21099m = i11;
        }

        /* JADX INFO: renamed from: c */
        public static final void m20966c(String str, UserRulesFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            if (str == null || StringsJVM.m8997y(str)) {
                this$0.m20869t0().m7881b(EventRefererPage.AddUserRuleDialog, this$0.mo9433c());
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m20967b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(this.f21094e);
            defaultDialog.m1281o().m1318j(new a(this.f21095i));
            Ref4 ref4 = new Ref4();
            defaultDialog.m1298C(C7991g.f28385n, new b(ref4, this.f21096j, this.f21097k, this.f21098l));
            defaultDialog.m1296A(new c(this.f21099m, this.f21097k, ref4, this.f21098l));
            final String str = this.f21096j;
            final UserRulesFragment userRulesFragment = this.f21097k;
            defaultDialog.m1290x(new DialogInterface.f() { // from class: d2.L
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    UserRulesFragment.C5833L.m20966c(str, userRulesFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20967b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$M */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5834M extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21118e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5834M(String str) {
            super(0);
            this.f21118e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f21118e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$N */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5835N extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21119e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5835N(String str) {
            super(0);
            this.f21119e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f21119e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$O */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5836O extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f21120e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5836O(Fragment fragment) {
            super(0);
            this.f21120e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f21120e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$P */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5837P extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21121e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5837P(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f21121e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f21121e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$Q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5838Q extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f21122e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5838Q(Lazy5 lazy5) {
            super(0);
            this.f21122e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f21122e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$R */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5839R extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21123e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f21124i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5839R(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f21123e = interfaceC10177a;
            this.f21124i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f21123e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f21124i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$S */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5840S extends Lambda implements InterfaceC10177a<String> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFilterType f21126i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5840S(UserFilterType userFilterType) {
            super(0);
            this.f21126i = userFilterType;
        }

        @Override // p488t7.InterfaceC10177a
        public final String invoke() {
            return UserRulesFragment.this.m20869t0().m13449G(this.f21126i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$a */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a;", "LN4/A;", "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;", "LX2/c$d;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;)V", "g", "LX2/c$d;", "getConfiguration", "()LX2/c$d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5841a extends C1333A<C5841a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final UserRulesViewModel.AbstractC11867d configuration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ UserRulesFragment f21128h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$a$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesFragment f21129e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f21130i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "rule", "LX2/c$c;", "a", "(Ljava/lang/String;)LX2/c$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11353a extends Lambda implements Function1<String, UserRulesViewModel.AbstractC11866c> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f21131e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f21132i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11353a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
                    super(1);
                    this.f21131e = abstractC11867d;
                    this.f21132i = userRulesFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final UserRulesViewModel.AbstractC11866c invoke(String rule) {
                    Intrinsics3.m34267g(rule, "rule");
                    UserRulesViewModel.AbstractC11867d abstractC11867d = this.f21131e;
                    if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
                        return this.f21132i.m20869t0().m13473t(rule);
                    }
                    if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
                        return this.f21132i.m20869t0().m13472s(rule);
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UserRulesFragment userRulesFragment, UserRulesViewModel.AbstractC11867d abstractC11867d) {
                super(3);
                this.f21129e = userRulesFragment;
                this.f21130i = abstractC11867d;
            }

            /* JADX INFO: renamed from: c */
            public static final void m20980c(UserRulesFragment this$0, UserRulesViewModel.AbstractC11867d configuration, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(configuration, "$configuration");
                Intrinsics3.m34264d(view);
                this$0.m20847D0(configuration, view, new C11353a(configuration, this$0));
            }

            /* JADX INFO: renamed from: b */
            public final void m20981b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f21129e.m20862l0(this.f21130i));
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                final UserRulesFragment userRulesFragment = this.f21129e;
                final UserRulesViewModel.AbstractC11867d abstractC11867d = this.f21130i;
                view.setOnClickListener(new View.OnClickListener() { // from class: d2.x
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        UserRulesFragment.C5841a.a.m20980c(userRulesFragment, abstractC11867d, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m20981b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$a$b */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a;", "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5841a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21133e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5841a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$a$c */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a;", "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5841a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f21134e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5841a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5841a(UserRulesFragment userRulesFragment, UserRulesViewModel.AbstractC11867d configuration) {
            super(C7991g.f28219N2, new a(userRulesFragment, configuration), null, b.f21133e, c.f21134e, false, 36, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f21128h = userRulesFragment;
            this.configuration = configuration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$c */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5843c extends AbstractC1350S<C5843c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$c$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f21136e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m20985a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m20985a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$c$b */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$c;", "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5843c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21137e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5843c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$c$c */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$c;", "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5843c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f21138e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5843c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5843c() {
            super(C7991g.f28390n4, a.f21136e, null, b.f21137e, c.f21138e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$d */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\r\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;", "LN4/z;", "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;", "LX2/c$d;", "configuration", "", "rule", "", "enabled", "<init>", "(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;LX2/c$d;Ljava/lang/String;Z)V", "g", "LX2/c$d;", IntegerTokenConverter.CONVERTER_KEY, "()LX2/c$d;", "h", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "Z", "j", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5844d extends C1388z<C5844d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final UserRulesViewModel.AbstractC11867d configuration;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String rule;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean enabled;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ UserRulesFragment f21142j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$d$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructCTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21143e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f21144i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f21145j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ UserRulesFragment f21146k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: UserRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11354a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ UserRulesViewModel.AbstractC11867d f21147e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UserRulesFragment f21148i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f21149j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11354a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, String str) {
                    super(1);
                    this.f21147e = abstractC11867d;
                    this.f21148i = userRulesFragment;
                    this.f21149j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m20992a(boolean z9) {
                    UserRulesViewModel.AbstractC11867d abstractC11867d = this.f21147e;
                    if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
                        this.f21148i.m20869t0().m13470e0(this.f21149j, z9);
                    } else if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
                        this.f21148i.m20869t0().m13468c0(this.f21149j, z9);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20992a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z9, UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment) {
                super(3);
                this.f21143e = str;
                this.f21144i = z9;
                this.f21145j = abstractC11867d;
                this.f21146k = userRulesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20991a(UniversalViewHolder.a aVar, ConstructCTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f21143e);
                view.setMiddleTitleSingleLine(true);
                view.m24260t(this.f21144i, new C11354a(this.f21145j, this.f21146k, this.f21143e));
                view.setCompoundButtonTalkback(this.f21143e);
                ViewColorStrategyExtensions.m13524e(view, this.f21145j.getColorStrategy());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructCTI constructCTI, RecyclerAdapter.b bVar) {
                m20991a(aVar, constructCTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$d$b */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;", "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5844d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21150e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f21150e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5844d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getRule(), this.f21150e));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$d$c */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;", "Lcom/adguard/android/ui/fragment/protection/UserRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/UserRulesFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5844d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21151e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f21152i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f21153j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, boolean z9, UserRulesViewModel.AbstractC11867d abstractC11867d) {
                super(1);
                this.f21151e = str;
                this.f21152i = z9;
                this.f21153j = abstractC11867d;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5844d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getRule(), this.f21151e) && it.getEnabled() == this.f21152i && this.f21153j.getColorStrategy() == it.getConfiguration().getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5844d(UserRulesFragment userRulesFragment, UserRulesViewModel.AbstractC11867d configuration, String rule, boolean z9) {
            super(C7991g.f28221N4, new a(rule, z9, configuration, userRulesFragment), null, new b(rule), new c(rule, z9, configuration), false, 36, null);
            Intrinsics3.m34267g(configuration, "configuration");
            Intrinsics3.m34267g(rule, "rule");
            this.f21142j = userRulesFragment;
            this.configuration = configuration;
            this.rule = rule;
            this.enabled = z9;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final UserRulesViewModel.AbstractC11867d getConfiguration() {
            return this.configuration;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final boolean getEnabled() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getRule() {
            return this.rule;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$e */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5845e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f21154a;

        static {
            int[] iArr = new int[UserRulesViewModel.AbstractC11866c.a.EnumC11011a.values().length];
            try {
                iArr[UserRulesViewModel.AbstractC11866c.a.EnumC11011a.Duplicate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UserRulesViewModel.AbstractC11866c.a.EnumC11011a.Empty.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UserRulesViewModel.AbstractC11866c.a.EnumC11011a.MoreThanOne.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f21154a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$f */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5846f extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<UserRulesViewModel.AbstractC11867d> f21155e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5846f(OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder) {
            super(0);
            this.f21155e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            UserRulesViewModel.AbstractC11867d abstractC11867dM1363a = this.f21155e.m1363a();
            return Boolean.valueOf(abstractC11867dM1363a instanceof UserRulesViewModel.AbstractC11867d.a ? ((UserRulesViewModel.AbstractC11867d.a) abstractC11867dM1363a).getFakeDnsEnabled() : false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$g */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5847g extends Lambda implements InterfaceC10177a<Unit> {
        public C5847g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesFragment.this.m20869t0().m13466a0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$h */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5848h extends Lambda implements InterfaceC10177a<Unit> {
        public C5848h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesFragment.this.m14045o(C7990f.f28073u4, BundleExtensions.m39803i(new Bundle(), UserRulesFragment.this.mo9433c()));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$i */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5849i extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<UserRulesViewModel.AbstractC11867d> f21158e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5849i(OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder) {
            super(0);
            this.f21158e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            UserRulesViewModel.AbstractC11867d abstractC11867dM1363a = this.f21158e.m1363a();
            boolean z9 = false;
            if ((abstractC11867dM1363a instanceof UserRulesViewModel.AbstractC11867d.a) && !((UserRulesViewModel.AbstractC11867d.a) abstractC11867dM1363a).getDnsFilteringEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$j */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5850j extends Lambda implements InterfaceC10177a<Unit> {
        public C5850j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesFragment.this.m20869t0().m13467b0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$k */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5851k extends Lambda implements InterfaceC10177a<Unit> {
        public C5851k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesFragment.this.m14045o(C7990f.f28084v4, BundleExtensions.m39803i(new Bundle(), UserRulesFragment.this.mo9433c()));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$l */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5852l extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<UserRulesViewModel.AbstractC11867d> f21161e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5852l(OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder) {
            super(0);
            this.f21161e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            UserRulesViewModel.AbstractC11867d abstractC11867dM1363a = this.f21161e.m1363a();
            return Boolean.valueOf(abstractC11867dM1363a != null ? Intrinsics3.m34262b(abstractC11867dM1363a.getHighLevelFeatureEnabled(), Boolean.FALSE) : false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$m */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5853m extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<UserRulesViewModel.AbstractC11867d> f21162e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5853m(OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder) {
            super(0);
            this.f21162e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            UserRulesViewModel.AbstractC11867d abstractC11867dM1363a = this.f21162e.m1363a();
            return Boolean.valueOf(abstractC11867dM1363a instanceof UserRulesViewModel.AbstractC11867d.a ? ((UserRulesViewModel.AbstractC11867d.a) abstractC11867dM1363a).getManualProxyEnabled() : false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$n */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5854n extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<UserRulesViewModel.AbstractC11867d> f21163e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5854n(OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder) {
            super(0);
            this.f21163e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            UserRulesViewModel.AbstractC11867d abstractC11867dM1363a = this.f21163e.m1363a();
            return Boolean.valueOf(abstractC11867dM1363a instanceof UserRulesViewModel.AbstractC11867d.a ? ((UserRulesViewModel.AbstractC11867d.a) abstractC11867dM1363a).getPrivateDnsEnabled() : false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$o */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5855o extends Lambda implements InterfaceC10177a<Unit> {
        public C5855o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UserRulesFragment.this.m20869t0().m13479z();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$p */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5856p extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<UserRulesViewModel.AbstractC11867d> f21166i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5856p(OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder) {
            super(0);
            this.f21166i = optionalHolder;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxy selectedProxy;
            Integer id;
            UserRulesFragment userRulesFragment = UserRulesFragment.this;
            int[] iArr = {C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5, C7990f.f27975l5, C7990f.f27986m5};
            int i10 = C7990f.f27598D4;
            Bundle bundle = new Bundle();
            UserRulesViewModel.AbstractC11867d abstractC11867dM1363a = this.f21166i.m1363a();
            if ((abstractC11867dM1363a instanceof UserRulesViewModel.AbstractC11867d.a) && (selectedProxy = ((UserRulesViewModel.AbstractC11867d.a) abstractC11867dM1363a).getSelectedProxy()) != null && (id = selectedProxy.getId()) != null) {
                bundle.putInt("current_proxy_id", id.intValue());
            }
            Unit unit = Unit.f31232a;
            userRulesFragment.m14047s(iArr, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$q */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5857q extends Lambda implements InterfaceC10177a<Unit> {
        public C5857q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14042t(UserRulesFragment.this, new int[]{C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5}, C7990f.f28008o5, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$r */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5858r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f21168e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$r$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f21169e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.f21169e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((Snack) ((Snack) new Snack(this.f21169e).m14362r(C7996l.f30486tu)).m14356k(0)).m14369y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5858r(View view) {
            super(0);
            this.f21168e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f21168e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29053u(context, new a(this.f21168e));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$s */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ly4/o;", "requestResult", "Le7/E;", "a", "(Ly4/o;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5859s extends Lambda implements Function1<RequestResult3, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f21171i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$s$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f21172a;

            static {
                int[] iArr = new int[RequestResult3.values().length];
                try {
                    iArr[RequestResult3.Granted.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RequestResult3.Denied.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RequestResult3.DeniedForever.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f21172a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5859s(View view) {
            super(1);
            this.f21171i = view;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m20995a(RequestResult3 requestResult) {
            Intrinsics3.m34267g(requestResult, "requestResult");
            int i10 = a.f21172a[requestResult.ordinal()];
            if (i10 == 1) {
                UserRulesFragment.this.m20859P0();
            } else if (i10 == 2) {
                ((Snack) new Snack(this.f21171i).m14362r(C7996l.f29821eF)).m14369y();
            } else {
                if (i10 != 3) {
                    return;
                }
                UserRulesFragment.this.m20856M0(C7996l.f29778dF);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RequestResult3 requestResult3) {
            m20995a(requestResult3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$t */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ly4/o;", "requestResult", "Le7/E;", "a", "(Ly4/o;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5860t extends Lambda implements Function1<RequestResult3, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserFilterType f21174i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f21175j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$t$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f21176a;

            static {
                int[] iArr = new int[RequestResult3.values().length];
                try {
                    iArr[RequestResult3.Granted.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RequestResult3.Denied.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RequestResult3.DeniedForever.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f21176a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5860t(UserFilterType userFilterType, View view) {
            super(1);
            this.f21174i = userFilterType;
            this.f21175j = view;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m20996a(RequestResult3 requestResult) {
            Intrinsics3.m34267g(requestResult, "requestResult");
            int i10 = a.f21176a[requestResult.ordinal()];
            if (i10 == 1) {
                UserRulesFragment.this.m20858O0(this.f21174i);
            } else if (i10 == 2) {
                ((Snack) new Snack(this.f21175j).m14362r(C7996l.f29565YE)).m14369y();
            } else {
                if (i10 != 3) {
                    return;
                }
                UserRulesFragment.this.m20856M0(C7996l.f29523XE);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RequestResult3 requestResult3) {
            m20996a(requestResult3);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$u */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LX2/c$d;", "configurationHolder", "Le7/E;", "b", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5861u extends Lambda implements Function1<OptionalHolder<UserRulesViewModel.AbstractC11867d>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f21178i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f21179j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ CollapsingView f21180k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ConstructLEIT f21181l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$u$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f21182e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AnimationView animationView) {
                super(0);
                this.f21182e = animationView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f21182e;
                if (animationView != null) {
                    animationView.m24171e();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5861u(View view, RecyclerView recyclerView, CollapsingView collapsingView, ConstructLEIT constructLEIT) {
            super(1);
            this.f21178i = view;
            this.f21179j = recyclerView;
            this.f21180k = collapsingView;
            this.f21181l = constructLEIT;
        }

        /* JADX INFO: renamed from: c */
        public static final void m20998c(View view, UserRulesViewModel.AbstractC11867d configuration, View view2) {
            Intrinsics3.m34267g(view, "$view");
            Intrinsics3.m34267g(configuration, "$configuration");
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = view.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            Navigation2.m29027F(navigation2, context, configuration.getRedirectToKbLink(), null, false, 12, null);
        }

        /* JADX INFO: renamed from: b */
        public final void m20999b(OptionalHolder<UserRulesViewModel.AbstractC11867d> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            final UserRulesViewModel.AbstractC11867d abstractC11867dM1363a = configurationHolder.m1363a();
            if (abstractC11867dM1363a == null) {
                return;
            }
            UserRulesFragment.this.m20808C0(this.f21178i, configurationHolder);
            RecyclerAssistant recyclerAssistant = UserRulesFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                ImageView imageView = UserRulesFragment.this.headerIcon;
                if (imageView != null) {
                    ViewColorStrategyExtensions.m13526g(imageView, abstractC11867dM1363a.getColorStrategy());
                }
                recyclerAssistant.m8658a();
                return;
            }
            UserRulesFragment userRulesFragment = UserRulesFragment.this;
            userRulesFragment.recyclerAssistant = userRulesFragment.m20844z0(this.f21178i, configurationHolder);
            AnimationView animationView = (AnimationView) this.f21178i.findViewById(C7990f.f28109x7);
            ImageView imageView2 = (ImageView) this.f21178i.findViewById(C7990f.f27608E3);
            if (imageView2 != null) {
                final View view = this.f21178i;
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: d2.y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        UserRulesFragment.C5861u.m20998c(view, abstractC11867dM1363a, view2);
                    }
                });
            }
            View viewFindViewById = this.f21178i.findViewById(C7990f.f27654I5);
            UserRulesFragment userRulesFragment2 = UserRulesFragment.this;
            LinearLayout linearLayout = (LinearLayout) viewFindViewById;
            View viewInflate = userRulesFragment2.getLayoutInflater().inflate(userRulesFragment2.m20866p0(abstractC11867dM1363a), (ViewGroup) null);
            userRulesFragment2.headerIcon = (ImageView) viewInflate.findViewById(C7990f.f27797V5);
            ImageView imageView3 = userRulesFragment2.headerIcon;
            if (imageView3 != null) {
                ViewColorStrategyExtensions.m13526g(imageView3, abstractC11867dM1363a.getColorStrategy());
            }
            TextView textView = (TextView) viewInflate.findViewById(C7990f.f28133z9);
            if (textView != null) {
                textView.setText(userRulesFragment2.m20868s0(abstractC11867dM1363a));
            }
            linearLayout.addView(viewInflate);
            TextView textView2 = (TextView) this.f21178i.findViewById(C7990f.f27972l2);
            if (textView2 != null) {
                textView2.setText(UserRulesFragment.this.m20868s0(abstractC11867dM1363a));
            }
            Animation.m29565r(Animation.f32811a, new View[]{animationView}, false, new View[]{this.f21179j, this.f21180k}, false, new a(animationView), 10, null);
            CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
            CollapsingView collapsingView = this.f21180k;
            ConstructLEIT constructLEIT = UserRulesFragment.this.searchView;
            ConstructLEIT constructLEIT2 = this.f21181l;
            CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
            collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT, constructLEIT2, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f27990m9), Integer.valueOf(C7990f.f27567A6), Integer.valueOf(C7990f.f27816X2), Integer.valueOf(C7990f.f28132z8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder) {
            m20999b(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$v */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5862v implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f21183a;

        public C5862v(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f21183a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f21183a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f21183a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$w */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5863w extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesViewModel.AbstractC11867d f21185i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$w$a */
        /* JADX INFO: compiled from: UserRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "newRule", "LX2/c$c;", "a", "(Ljava/lang/String;)LX2/c$c;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<String, UserRulesViewModel.AbstractC11866c> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UserRulesViewModel.AbstractC11867d f21186e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ UserRulesFragment f21187i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C5844d f21188j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UserRulesViewModel.AbstractC11867d abstractC11867d, UserRulesFragment userRulesFragment, C5844d c5844d) {
                super(1);
                this.f21186e = abstractC11867d;
                this.f21187i = userRulesFragment;
                this.f21188j = c5844d;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final UserRulesViewModel.AbstractC11866c invoke(String newRule) {
                Intrinsics3.m34267g(newRule, "newRule");
                UserRulesViewModel.AbstractC11867d abstractC11867d = this.f21186e;
                if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
                    return this.f21187i.m20869t0().m13444B(this.f21188j.getRule(), newRule, this.f21188j.getEnabled());
                }
                if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
                    return this.f21187i.m20869t0().m13443A(this.f21188j.getRule(), newRule, this.f21188j.getEnabled());
                }
                throw new NoWhenBranchMatchedException();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5863w(UserRulesViewModel.AbstractC11867d abstractC11867d) {
            super(1);
            this.f21185i = abstractC11867d;
        }

        /* JADX INFO: renamed from: a */
        public final void m21000a(AbstractC1350S<?> action) {
            Intrinsics3.m34267g(action, "$this$action");
            C5844d c5844d = action instanceof C5844d ? (C5844d) action : null;
            if (c5844d != null) {
                UserRulesFragment userRulesFragment = UserRulesFragment.this;
                UserRulesViewModel.AbstractC11867d abstractC11867d = this.f21185i;
                userRulesFragment.m20850G0(abstractC11867d, c5844d.getRule(), new a(abstractC11867d, userRulesFragment, c5844d));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
            m21000a(abstractC1350S);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$x */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5864x extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final C5864x f21189e = new C5864x();

        public C5864x() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(AbstractC1350S<?> swipeIf) {
            Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
            return Boolean.valueOf(swipeIf instanceof C5844d);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$y */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5865y extends Lambda implements Function1<Context, CharSequence> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f21190e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5865y(int i10) {
            super(1);
            this.f21190e = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final CharSequence invoke(Context context) {
            Intrinsics3.m34267g(context, "$this$null");
            int i10 = this.f21190e;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{"showSupportScreen"}, 1)), 63);
            return spannedFromHtml == null ? "" : spannedFromHtml;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.UserRulesFragment$z */
    /* JADX INFO: compiled from: UserRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5866z extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Activity f21191e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UserRulesFragment f21192i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5866z(Activity activity, UserRulesFragment userRulesFragment) {
            super(0);
            this.f21191e = activity;
            this.f21192i = userRulesFragment;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.f32346a.m29033A(this.f21191e, MainActivity.class, new int[]{C7990f.f27909f5}, C7990f.f28096w5, BundleExtensions.m39803i(new Bundle(), this.f21192i.mo9433c()));
        }
    }

    public UserRulesFragment() {
        DI di = DI.f41138a;
        this.threading = LazyJVM.m27662b(new C5834M(null));
        C5835N c5835n = new C5835N(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5837P(new C5836O(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(UserRulesViewModel.class), new C5838Q(lazy5M27661a), new C5839R(null, lazy5M27661a), c5835n);
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public final void m20808C0(View view, OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder) {
        List<TransitiveWarningBundle> listM20864n0;
        UserRulesViewModel.AbstractC11867d abstractC11867dM1363a = optionalHolder.m1363a();
        if (abstractC11867dM1363a == null) {
            return;
        }
        if (abstractC11867dM1363a instanceof UserRulesViewModel.AbstractC11867d.b) {
            listM20864n0 = Collections4.m28624m();
        } else {
            if (!(abstractC11867dM1363a instanceof UserRulesViewModel.AbstractC11867d.a)) {
                throw new NoWhenBranchMatchedException();
            }
            listM20864n0 = m20864n0(view, optionalHolder);
        }
        TransitiveWarningHandler transitiveWarningHandler = new TransitiveWarningHandler(view, listM20864n0);
        this.transitiveWarningHandler = transitiveWarningHandler;
        transitiveWarningHandler.m105c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public final Threading m20841r0() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: w0 */
    public static final void m20842w0(Activity activity, UserRulesFragment this$0, View view, SceneDialog sceneDialog) {
        Intrinsics3.m34267g(activity, "$activity");
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
        TextView textView = view instanceof TextView ? (TextView) view : null;
        if (textView == null) {
            return;
        }
        textView.setMovementMethod(new CustomizableLinkMovementMethod(view, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showSupportScreen", new C5866z(activity, this$0))}));
    }

    /* JADX INFO: renamed from: y0 */
    public static final void m20843y0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public final RecyclerAssistant m20844z0(View view, OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder) {
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        return LinearRecyclerPackager2.m8586d((RecyclerView) viewFindViewById, null, new C5823B(optionalHolder, view, this), 2, null);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m20845A0(SwipeHandlers5 swipeHandlers5, UserRulesViewModel.AbstractC11867d abstractC11867d) {
        Ref2 ref2 = new Ref2();
        ref2.f36705e = -1;
        swipeHandlers5.m8751i(C5824C.f20977e);
        swipeHandlers5.m8743a(new C5825D(ref2, abstractC11867d, this));
        swipeHandlers5.m8752j(new C5826E(abstractC11867d, this, ref2));
        swipeHandlers5.getSnackMessageText().m29804h(C7996l.f30508uF);
    }

    /* JADX INFO: renamed from: B0 */
    public final void m20846B0(ConstructITS constructITS, UserRulesViewModel.AbstractC11867d abstractC11867d) {
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
            ViewColorStrategyExtensions.m13528i(constructITS, abstractC11867d.getColorStrategy(), C7989e.f27487l1, C7989e.f27492m1);
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m20847D0(UserRulesViewModel.AbstractC11867d configuration, View sourceView, Function1<? super String, ? extends UserRulesViewModel.AbstractC11866c> addRule) {
        m20857N0(null, addRule, "Add rule", m20861k0(configuration), C7996l.f29047M0, configuration.getRedirectToKbLink(), sourceView);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m20848E0(UserRulesViewModel.AbstractC11867d configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Clear UserRules dialog", null, sourceView, new C5827F(configuration, this), 4, null);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m20849F0(UserRulesViewModel.AbstractC11867d configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Disable UserRules dialog", null, sourceView, new C5828G(configuration, this), 4, null);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m20850G0(UserRulesViewModel.AbstractC11867d configuration, String rule, Function1<? super String, ? extends UserRulesViewModel.AbstractC11866c> editRule) {
        m20857N0(rule, editRule, "Edit rule", m20865o0(configuration), C7996l.f29089N0, configuration.getRedirectToKbLink(), null);
    }

    /* JADX INFO: renamed from: H0 */
    public final void m20851H0(UserRulesViewModel.AbstractC11867d configuration, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Enable UserRules dialog", null, sourceView, new C5829H(configuration, this), 4, null);
    }

    /* JADX INFO: renamed from: I0 */
    public final void m20852I0(Activity activity, Uri uri, UserFilterType userRuleType) {
        SceneDialogPackager3.m1345b(activity, "Export dialogs", null, null, new C5830I(userRuleType, uri, activity), 4, null);
    }

    /* JADX INFO: renamed from: J0 */
    public final void m20853J0(Activity activity, Uri uri, UserFilterType userRuleType) {
        SceneDialogPackager3.m1345b(activity, "Import dialogs", null, null, new C5831J(userRuleType, uri, activity), 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: K0 */
    public final void m20854K0(View view) {
        ((Snack) ((Snack) new Snack(view).m14362r(C7996l.f30422sF)).m14356k(-1)).m14369y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: L0 */
    public final void m20855L0() {
        View view = getView();
        if (view == null) {
            return;
        }
        ((Snack) ((Snack) new Snack(view).m14362r(C7996l.f30465tF)).m14356k(-1)).m14369y();
    }

    /* JADX INFO: renamed from: M0 */
    public final void m20856M0(@StringRes int dialogMessage) {
        View view;
        FragmentActivity activity = getActivity();
        if (activity == null || (view = getView()) == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Storage permission denined forever", null, null, new C5832K(dialogMessage, activity, view), 4, null);
    }

    /* JADX INFO: renamed from: N0 */
    public final void m20857N0(String rule, Function1<? super String, ? extends UserRulesViewModel.AbstractC11866c> lambda, String name, @StringRes int titleId, @StringRes int buttonId, String redirectToKbLink, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, name, null, sourceView, new C5833L(titleId, redirectToKbLink, rule, this, lambda, buttonId), 4, null);
    }

    /* JADX INFO: renamed from: O0 */
    public final void m20858O0(UserFilterType userRuleType) {
        FileManagerWrapper.m29003k(FileManagerWrapper.f32338a, this, PointerIconCompat.TYPE_CONTEXT_MENU, new C5840S(userRuleType), null, 8, null);
    }

    /* JADX INFO: renamed from: P0 */
    public final void m20859P0() {
        FileManagerWrapper.m29002i(FileManagerWrapper.f32338a, this, 1000, null, 4, null);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m20860j0(ConstructLEIT input, Dialog dialog, Function1<? super String, ? extends UserRulesViewModel.AbstractC11866c> addOrEditResult) {
        if (input != null) {
            String trimmedText = input.getTrimmedText();
            if (trimmedText == null) {
                trimmedText = "";
            }
            UserRulesViewModel.AbstractC11866c abstractC11866cInvoke = addOrEditResult.invoke(trimmedText);
            if (abstractC11866cInvoke instanceof UserRulesViewModel.AbstractC11866c.b) {
                dialog.dismiss();
                return;
            }
            if (abstractC11866cInvoke instanceof UserRulesViewModel.AbstractC11866c.a) {
                int i10 = C5845e.f21154a[((UserRulesViewModel.AbstractC11866c.a) abstractC11866cInvoke).getReason().ordinal()];
                if (i10 == 1) {
                    input.m24367y(C7996l.f29131O0, 1);
                } else if (i10 == 2) {
                    input.m24367y(C7996l.f29173P0, 1);
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    input.m24367y(C7996l.f29257R0, 1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final int m20861k0(UserRulesViewModel.AbstractC11867d abstractC11867d) {
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
            return C7996l.f29299S0;
        }
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
            return C7996l.f30665y0;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: l0 */
    public final int m20862l0(UserRulesViewModel.AbstractC11867d abstractC11867d) {
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
            return C7996l.f29397UE;
        }
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
            return C7996l.f30713z5;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.UserRulesScreen;
    }

    /* JADX INFO: renamed from: n0 */
    public final List<TransitiveWarningBundle> m20864n0(View view, OptionalHolder<UserRulesViewModel.AbstractC11867d> optionalHolder) {
        int i10;
        Spanned spannedFromHtml;
        C5857q c5857q = new C5857q();
        C5858r c5858r = new C5858r(view);
        C5856p c5856p = new C5856p(optionalHolder);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i11 = C7996l.f30680yF;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context.getString(i11, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30637xF), (InterfaceC10177a) new C5847g(), (InterfaceC10177a) new C5848h(), (InterfaceC10177a) new C5849i(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i12 = C7996l.f30723zF;
        TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) (i12 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i12, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30637xF), (InterfaceC10177a) new C5850j(), (InterfaceC10177a) new C5851k(), (InterfaceC10177a) new C5852l(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context3 = view.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        int i13 = C7996l.f28713E5;
        TransitiveWarningBundle transitiveWarningBundle3 = new TransitiveWarningBundle((CharSequence) (i13 == 0 ? null : HtmlCompat.fromHtml(context3.getString(i13, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f28627C5), (InterfaceC10177a) c5857q, (InterfaceC10177a) c5857q, (InterfaceC10177a) new C5853m(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context4 = view.getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        int i14 = C7996l.f28756F5;
        Object[] objArr = new Object[0];
        if (i14 == 0) {
            spannedFromHtml = null;
            i10 = 63;
        } else {
            String string = context4.getString(i14, Arrays.copyOf(objArr, 0));
            i10 = 63;
            spannedFromHtml = HtmlCompat.fromHtml(string, 63);
        }
        TransitiveWarningBundle transitiveWarningBundle4 = new TransitiveWarningBundle((CharSequence) spannedFromHtml, view.getContext().getText(C7996l.f28670D5), (InterfaceC10177a) c5858r, (InterfaceC10177a) c5858r, (InterfaceC10177a) new C5854n(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context5 = view.getContext();
        Intrinsics3.m34266f(context5, "getContext(...)");
        int i15 = C7996l.f29800dv;
        return Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, transitiveWarningBundle3, transitiveWarningBundle4, new TransitiveWarningBundle((CharSequence) (i15 == 0 ? null : HtmlCompat.fromHtml(context5.getString(i15, Arrays.copyOf(new Object[0], 0)), i10)), view.getContext().getText(C7996l.f29672av), (InterfaceC10177a) new C5855o(), (InterfaceC10177a) c5856p, (InterfaceC10177a) new C5846f(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null));
    }

    /* JADX INFO: renamed from: o0 */
    public final int m20865o0(UserRulesViewModel.AbstractC11867d abstractC11867d) {
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
            return C7996l.f29341T0;
        }
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
            return C7996l.f30708z0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Uri data2;
        FragmentActivity activity;
        super.onActivityResult(requestCode, resultCode, data);
        if (data == null || (data2 = data.getData()) == null || (activity = getActivity()) == null) {
            return;
        }
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("user_filter_mode") : null;
        UserFilterType userFilterType = serializable instanceof UserFilterType ? (UserFilterType) serializable : null;
        if (userFilterType != null && resultCode == -1) {
            if (requestCode == 1000) {
                m20853J0(activity, data2, userFilterType);
            } else {
                if (requestCode != 1001) {
                    return;
                }
                m20852I0(activity, data2, userFilterType);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28409q2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
        this.recyclerAssistant = null;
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
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("user_filter_mode") : null;
        UserFilterType userFilterType = serializable instanceof UserFilterType ? (UserFilterType) serializable : null;
        if (userFilterType == null) {
            return;
        }
        if (requestCode == 1) {
            ActivityExtensions.m23974b(activity, "android.permission.WRITE_EXTERNAL_STORAGE", grantResults, new C5860t(userFilterType, view));
        } else {
            if (requestCode != 2) {
                return;
            }
            ActivityExtensions.m23974b(activity, "android.permission.READ_EXTERNAL_STORAGE", grantResults, new C5859s(view));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Bundle arguments = getArguments();
        Serializable serializable = arguments != null ? arguments.getSerializable("user_filter_mode") : null;
        UserFilterType userFilterType = serializable instanceof UserFilterType ? (UserFilterType) serializable : null;
        if (userFilterType == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
        } else {
            m20869t0().m13456O(userFilterType);
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        this.searchView = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<UserRulesViewModel.AbstractC11867d>> realTimeLiveDataM13453K = m20869t0().m13453K();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM13453K.observe(viewLifecycleOwner, new C5862v(new C5861u(view, recyclerView, collapsingView, constructLEIT)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m20869t0(), null, 1, null);
    }

    /* JADX INFO: renamed from: p0 */
    public final int m20866p0(UserRulesViewModel.AbstractC11867d abstractC11867d) {
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
            return C7991g.f28184H3;
        }
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
            return C7991g.f28354i3;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: q0 */
    public final int m20867q0(UserRulesViewModel.AbstractC11867d abstractC11867d) {
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
            return C7996l.f30551vF;
        }
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
            return C7996l.f28541A5;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: s0 */
    public final int m20868s0(UserRulesViewModel.AbstractC11867d abstractC11867d) {
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.b) {
            return C7996l.f30594wF;
        }
        if (abstractC11867d instanceof UserRulesViewModel.AbstractC11867d.a) {
            return C7996l.f28584B5;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: t0 */
    public final UserRulesViewModel m20869t0() {
        return (UserRulesViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: u0 */
    public final void m20870u0(SwipeHandlers4 swipeHandlers4, UserRulesViewModel.AbstractC11867d abstractC11867d) {
        swipeHandlers4.m8743a(new C5863w(abstractC11867d));
        swipeHandlers4.m8751i(C5864x.f21189e);
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        ConstructLEIT constructLEIT = this.searchView;
        if (constructLEIT == null || !Intrinsics3.m34262b(constructLEIT.m24362t(), Boolean.TRUE)) {
            return super.mo14048v();
        }
        return true;
    }

    /* JADX INFO: renamed from: v0 */
    public final void m20871v0(MessageViewPackager<SceneDialog> messageViewPackager, final Activity activity, @StringRes int i10) {
        messageViewPackager.getText().m29806j(new C5865y(i10));
        messageViewPackager.m1313h(true);
        messageViewPackager.m1311f(new ViewConfiguration() { // from class: d2.v
            @Override // p035D4.ViewConfiguration
            /* JADX INFO: renamed from: a */
            public final void mo1778a(View view, DialogInterface dialogInterface) {
                UserRulesFragment.m20842w0(activity, this, view, (SceneDialog) dialogInterface);
            }
        });
    }

    /* JADX INFO: renamed from: x0 */
    public final void m20872x0(ImageView option, UserRulesViewModel.AbstractC11867d configuration) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28499x, new C5822A(configuration, this, option));
        option.setOnClickListener(new View.OnClickListener() { // from class: d2.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UserRulesFragment.m20843y0(popupInterface2M7711a, view);
            }
        });
    }
}
