package com.adguard.android.p298ui.fragment;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.content.ContextCompat;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavController;
import androidx.navigation.NavOptions;
import androidx.p561activity.result.ActivityResultCallback;
import androidx.p561activity.result.ActivityResultLauncher;
import androidx.p561activity.result.contract.ActivityResultContracts;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.protection.PauseDuration;
import com.adguard.android.model.Card;
import com.adguard.android.p298ui.activity.HttpsCaActivationActivity;
import com.adguard.android.p298ui.activity.LicenseOrTrialExpiredActivity;
import com.adguard.android.p298ui.activity.OnboardingActivity;
import com.adguard.android.p298ui.activity.PrivateBrowserActivity;
import com.adguard.android.p298ui.activity.PrivateBrowserOnboardingActivity;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.HomeFragment;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingDisplayStrategy;
import com.adguard.android.storage.Theme;
import com.adguard.mobile.multikit.common.p300ui.extension.CompoundButtonExtensions;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimatedSwitch;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructCheckBox;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import p013B2.RelatedToUsageAccess;
import p013B2.RelatedToUsageAccessExtensions;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p026C5.C0280c;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p032D1.Configurations;
import p032D1.Links;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.Recycler3;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p045E4.ActViewConfiguration2;
import p053F2.PauseCountdownTicker;
import p055F4.DefaultActPackager;
import p055F4.SceneStartPackager;
import p056F5.Localization;
import p090J.CheckHttpsCaEvent;
import p090J.HttpsFilteringState;
import p096J5.StateBox;
import p096J5.StateBoxBuilder;
import p111L0.FullFunctionalityStrategy;
import p191T0.StateInfo;
import p225W4.VisibilityExtensions;
import p243Y2.AppStoreDetector;
import p253Z2.DataConverters;
import p255Z4.NavigationFragment;
import p255Z4.NavigationTelemetryTrackingFragment;
import p262a1.SettingsManager;
import p266a5.Snack;
import p278b2.AdGuardVPNIntegrationSupport;
import p278b2.RelatedToHttpsFiltering;
import p278b2.RelatedToHttpsFilteringExtension;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7994j;
import p315e.C7995k;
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
import p334f7.Maps2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p337g.TupleDoubleDataUnitExtensions;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p343g5.ThemeAssistant;
import p354h5.Animation;
import p359i.AppBackendUpdateInfo;
import p376j5.CustomizableLinkMovementMethod;
import p385k3.AndroidVersion;
import p387k5.LottieCompositionSpec;
import p387k5.SwitchColorScheme;
import p398l5.CompositionSlot;
import p398l5.SwitchAnimationStrategy;
import p398l5.SwitchState;
import p398l5.TalkbackSlot;
import p407m3.Bus;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p437p0.LocalizationManager;
import p438p1.FilterWithMeta;
import p472s2.StoriesStrategy;
import p472s2.StoryArgs;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p494u2.RelatedToAnnoyanceFiltersConsent;
import p494u2.RelatedToAnnoyanceFiltersConsentExtensions4;
import p495u3.DataHashable;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p530x5.TaskAutomaticQueue;
import p532x7.Random3;
import p538y3.ColorExtensions;
import p538y3.DimensionExtensions;
import p538y3.StringExtensions4;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.SceneDialog;
import p540y5.DataConverter;
import p544z.EventName2;
import p544z.EventRefererPage;
import p546z1.FlavorBuildChannel;
import p550z5.InformationQuantityConverter;
import p552z7._Ranges;
import p554I2.HomeViewModel;
import p557N4.AbstractC1350S;
import p557N4.CustomSettingsHandler;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.RecyclerOrientation;
import p557N4.Shadows;
import p557N4.UniversalViewHolder;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: HomeFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000È\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0017©\u0001ª\u0001«\u0001¬\u0001\u00ad\u0001®\u0001¯\u0001°\u0001±\u0001²\u0001hnsB\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u000e\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b%\u0010\u001fJ\u0017\u0010&\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001cH\u0002¢\u0006\u0004\b&\u0010\u001fJ\u0017\u0010)\u001a\u00020\u00072\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0007H\u0002¢\u0006\u0004\b+\u0010\u0006J\u0019\u0010.\u001a\u00020\u00072\b\u0010-\u001a\u0004\u0018\u00010,H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J3\u0010:\u001a\u0002092\u0006\u00104\u001a\u0002032\u0006\u0010$\u001a\u00020\u001c2\u0012\u00108\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002070605H\u0002¢\u0006\u0004\b:\u0010;J\u0015\u0010>\u001a\u0004\u0018\u00010=*\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u0015\u0010@\u001a\u0004\u0018\u00010=*\u000207H\u0002¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u0004\u0018\u00010B*\u000207H\u0002¢\u0006\u0004\bC\u0010DJ'\u0010J\u001a\u00020G2\u0006\u0010F\u001a\u00020E2\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020GH\u0002¢\u0006\u0004\bJ\u0010KJ\u0017\u0010M\u001a\u00020\u00072\u0006\u0010L\u001a\u00020\u001cH\u0002¢\u0006\u0004\bM\u0010\u001fJ\u000f\u0010N\u001a\u00020\u0007H\u0002¢\u0006\u0004\bN\u0010\u0006J\u0019\u0010R\u001a\u0004\u0018\u00010Q2\u0006\u0010P\u001a\u00020OH\u0002¢\u0006\u0004\bR\u0010SJ-\u0010X\u001a\u0004\u0018\u00010\u001c2\u0006\u0010U\u001a\u00020T2\b\u0010W\u001a\u0004\u0018\u00010V2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bX\u0010YJ!\u0010Z\u001a\u00020\u00072\u0006\u0010$\u001a\u00020\u001c2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\bZ\u0010[J\u000f\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0007H\u0016¢\u0006\u0004\b_\u0010\u0006J\u000f\u0010`\u001a\u00020\u0007H\u0016¢\u0006\u0004\b`\u0010\u0006J)\u0010e\u001a\u00020\u00072\u0006\u0010a\u001a\u00020G2\u0006\u0010b\u001a\u00020G2\b\u0010d\u001a\u0004\u0018\u00010cH\u0016¢\u0006\u0004\be\u0010fR\u001b\u0010l\u001a\u00020g8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u001b\u0010q\u001a\u00020m8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010i\u001a\u0004\bo\u0010pR\u001b\u0010v\u001a\u00020r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bs\u0010i\u001a\u0004\bt\u0010uR\u001b\u0010{\u001a\u00020w8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010i\u001a\u0004\by\u0010zR\u001c\u0010\u0080\u0001\u001a\u00020|8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010i\u001a\u0004\b~\u0010\u007fR \u0010\u0085\u0001\u001a\u00030\u0081\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0082\u0001\u0010i\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001R \u0010\u008a\u0001\u001a\u00030\u0086\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0087\u0001\u0010i\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R \u0010\u008f\u0001\u001a\u00030\u008b\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008c\u0001\u0010i\u001a\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0093\u0001\u001a\t\u0018\u00010\u0090\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0091\u0001\u0010\u0092\u0001R \u0010\u0097\u0001\u001a\t\u0018\u00010\u0094\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R\u001c\u0010\u009b\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001c\u0010\u009d\u0001\u001a\u0005\u0018\u00010\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u009c\u0001\u0010\u009a\u0001R\u001a\u0010\u009f\u0001\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bj\u0010\u009e\u0001R\u001c\u0010£\u0001\u001a\u0005\u0018\u00010 \u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R#\u0010¨\u0001\u001a\f\u0012\u0005\u0012\u00030¥\u0001\u0018\u00010¤\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¦\u0001\u0010§\u0001¨\u0006³\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment;", "LZ4/m;", "LB2/a;", "Lu2/f;", "Lb2/s;", "<init>", "()V", "Le7/E;", "o0", "Lcom/adguard/android/ui/fragment/HomeFragment$j;", "expiredStrategy", "m0", "(Lcom/adguard/android/ui/fragment/HomeFragment$j;)V", "LI2/G$i$a$c;", "config", "A0", "(LI2/G$i$a$c;)V", "LI2/G$i;", "", "t0", "(LI2/G$i;)Ljava/lang/Object;", "LI2/G$k;", "configuration", "q0", "(LI2/G$k;)V", "LI2/G$i$c;", "C0", "(LI2/G$i$c;)V", "Landroid/view/View;", "sourceView", "z0", "(Landroid/view/View;)V", "y0", "LI2/G$i$b;", "B0", "(LI2/G$i$b;)V", "view", "s0", "n0", "Li/c;", "updateInfo", "x0", "(Li/c;)V", "r0", "Landroid/os/Bundle;", "savedInstanceState", "l0", "(Landroid/os/Bundle;)V", "LI2/G$i$d;", "D0", "(LI2/G$i$d;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/a;", "", "LI2/G$g;", "configsHolder", "LN4/Q;", "v0", "(Landroidx/recyclerview/widget/RecyclerView;Landroid/view/View;LC5/a;)LN4/Q;", "Lcom/adguard/android/model/Card;", "Ls2/n;", "G0", "(Lcom/adguard/android/model/Card;)Ls2/n;", "F0", "(LI2/G$g;)Ls2/n;", "Ls2/r;", "E0", "(LI2/G$g;)Ls2/r;", "Landroid/app/Activity;", "activity", "", "cardCount", "recyclerWidth", "b0", "(Landroid/app/Activity;II)I", "rootView", "w0", "u0", "Lz1/i;", "channel", "Lcom/adguard/android/ui/fragment/HomeFragment$e;", "c0", "(Lz1/i;)Lcom/adguard/android/ui/fragment/HomeFragment$e;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "f0", "()Lz/e;", "onResume", "onDestroyView", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "Lm3/e;", "k", "Le7/g;", "w", "()Lm3/e;", "bus", "LI2/G;", "l", "k0", "()LI2/G;", "vm", "LD1/a;", "m", "e0", "()LD1/a;", "configurations", "LD1/h;", "n", "g0", "()LD1/h;", "links", "La1/a;", "o", "j0", "()La1/a;", "settingsManager", "LY2/c;", "p", "d0", "()LY2/c;", "appStoreDetector", "Lp0/a;", "q", "i0", "()Lp0/a;", "localizationManager", "LF5/f;", "r", "h0", "()LF5/f;", "localization", "Lcom/adguard/android/ui/fragment/HomeFragment$h;", "s", "Lcom/adguard/android/ui/fragment/HomeFragment$h;", "protectionConfigIconsWrapper", "Lcom/adguard/android/ui/fragment/HomeFragment$i;", "t", "Lcom/adguard/android/ui/fragment/HomeFragment$i;", "protectionsStatusViewsWrapper", "Landroid/widget/ImageView;", "u", "Landroid/widget/ImageView;", "update", "v", "developerTools", "LN4/Q;", "assistant", "Lx5/t;", "x", "Lx5/t;", "taskAutomaticQueue", "Landroidx/activity/result/ActivityResultLauncher;", "", "y", "Landroidx/activity/result/ActivityResultLauncher;", "notificationPermissionLauncher", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HomeFragment extends NavigationTelemetryTrackingFragment implements RelatedToUsageAccess, RelatedToAnnoyanceFiltersConsent, RelatedToHttpsFiltering {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 configurations;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 appStoreDetector;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Lazy5 localizationManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public C4682h protectionConfigIconsWrapper;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public C4683i protectionsStatusViewsWrapper;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ImageView update;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ImageView developerTools;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public TaskAutomaticQueue taskAutomaticQueue;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public ActivityResultLauncher<String> notificationPermissionLauncher;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$A */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4654A extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f16451e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeFragment f16452i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HomeViewModel.AbstractC11789i f16453j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$A$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16454e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FragmentActivity f16455i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, FragmentActivity fragmentActivity) {
                super(0);
                this.f16454e = homeFragment;
                this.f16455i = fragmentActivity;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16454e.m17551k0().getQueueDialogsHandler().m4966j();
                Navigation2 navigation2 = Navigation2.f32346a;
                FragmentActivity fragmentActivity = this.f16455i;
                Links linksM17530g0 = this.f16454e.m17530g0();
                String lowerCase = this.f16454e.m17529e0().getFlavorBuildChannel().name().toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                Navigation2.m29027F(navigation2, fragmentActivity, linksM17530g0.mo1640b0("home_screen", lowerCase, String.valueOf(this.f16454e.m17549d0().mo13790a())), null, false, 12, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$A$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16456e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeViewModel.AbstractC11789i f16457i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Unit> f16458j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HomeFragment homeFragment, HomeViewModel.AbstractC11789i abstractC11789i, InterfaceC10177a<Unit> interfaceC10177a) {
                super(0);
                this.f16456e = homeFragment;
                this.f16457i = abstractC11789i;
                this.f16458j = interfaceC10177a;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16456e.m17551k0().getQueueDialogsHandler().m4963g(this.f16457i);
                this.f16458j.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4654A(FragmentActivity fragmentActivity, HomeFragment homeFragment, HomeViewModel.AbstractC11789i abstractC11789i) {
            super(1);
            this.f16451e = fragmentActivity;
            this.f16452i = homeFragment;
            this.f16453j = abstractC11789i;
        }

        /* JADX INFO: renamed from: a */
        public final void m17565a(InterfaceC10177a<Unit> queueElementDoneHandler) {
            Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
            AdGuardVPNIntegrationSupport adGuardVPNIntegrationSupport = AdGuardVPNIntegrationSupport.f13745a;
            FragmentActivity fragmentActivity = this.f16451e;
            adGuardVPNIntegrationSupport.m15248d(fragmentActivity, AdGuardVPNIntegrationSupport.a.b.f13751e, null, new a(this.f16452i, fragmentActivity), new b(this.f16452i, this.f16453j, queueElementDoneHandler));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m17565a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$B */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4655B extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Holder<List<HomeViewModel.AbstractC11787g>> f16460i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f16461j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$B$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16462e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<List<HomeViewModel.AbstractC11787g>> f16463i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ RecyclerView f16464j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$B$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/model/Card;", "card", "Le7/E;", "a", "(Lcom/adguard/android/model/Card;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11114a extends Lambda implements Function1<Card, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HomeFragment f16465e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ List<StoriesStrategy> f16466i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Map<String, StoryArgs> f16467j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11114a(HomeFragment homeFragment, List<? extends StoriesStrategy> list, Map<String, ? extends StoryArgs> map) {
                    super(1);
                    this.f16465e = homeFragment;
                    this.f16466i = list;
                    this.f16467j = map;
                }

                /* JADX INFO: renamed from: a */
                public final void m17567a(Card card) {
                    Intrinsics3.m34267g(card, "card");
                    StoriesStrategy storiesStrategyM17546G0 = this.f16465e.m17546G0(card);
                    if (storiesStrategyM17546G0 != null) {
                        HomeFragment homeFragment = this.f16465e;
                        List<StoriesStrategy> list = this.f16466i;
                        Map<String, StoryArgs> map = this.f16467j;
                        int i10 = C7990f.f27714O;
                        Bundle bundleM39803i = BundleExtensions.m39803i(new Bundle(), homeFragment.mo9433c());
                        bundleM39803i.putSerializable("arg_strategies", new ArrayList(list));
                        bundleM39803i.putSerializable("arg_current_strategy", storiesStrategyM17546G0);
                        bundleM39803i.putSerializable("arg_stories_args", new HashMap(map));
                        Unit unit = Unit.f31232a;
                        homeFragment.m14045o(i10, bundleM39803i);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Card card) {
                    m17567a(card);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, Holder<List<HomeViewModel.AbstractC11787g>> holder, RecyclerView recyclerView) {
                super(1);
                this.f16462e = homeFragment;
                this.f16463i = holder;
                this.f16464j = recyclerView;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                FragmentActivity activity = this.f16462e.getActivity();
                if (activity == null) {
                    return;
                }
                List<HomeViewModel.AbstractC11787g> listM1361a = this.f16463i.m1361a();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM1361a, 10));
                Iterator<T> it = listM1361a.iterator();
                while (it.hasNext()) {
                    arrayList.add((HomeViewModel.AbstractC11787g) it.next());
                }
                ArrayList<HomeViewModel.AbstractC11787g> arrayList2 = new ArrayList();
                for (Object obj : arrayList) {
                    if (((HomeViewModel.AbstractC11787g) obj).getShouldBeShown()) {
                        arrayList2.add(obj);
                    }
                }
                if (arrayList2.isEmpty()) {
                    return;
                }
                int iM17547b0 = this.f16462e.m17547b0(activity, arrayList2.size(), this.f16464j.getWidth());
                HomeFragment homeFragment = this.f16462e;
                ArrayList arrayList3 = new ArrayList();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    StoriesStrategy storiesStrategyM17545F0 = homeFragment.m17545F0((HomeViewModel.AbstractC11787g) it2.next());
                    if (storiesStrategyM17545F0 != null) {
                        arrayList3.add(storiesStrategyM17545F0);
                    }
                }
                HomeFragment homeFragment2 = this.f16462e;
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    StoryArgs storyArgsM17544E0 = homeFragment2.m17544E0((HomeViewModel.AbstractC11787g) it3.next());
                    if (storyArgsM17544E0 != null) {
                        arrayList4.add(storyArgsM17544E0);
                    }
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(_Ranges.m40819c(MapsJVM.m28274d(Iterables2.m28635x(arrayList4, 10)), 16));
                for (Object obj2 : arrayList4) {
                    linkedHashMap.put(((StoryArgs) obj2).getCh.qos.logback.core.joran.action.Action.KEY_ATTRIBUTE java.lang.String().name(), obj2);
                }
                C11114a c11114a = new C11114a(this.f16462e, arrayList3, linkedHashMap);
                HomeFragment homeFragment3 = this.f16462e;
                for (HomeViewModel.AbstractC11787g abstractC11787g : arrayList2) {
                    if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.d) {
                        entities.add(homeFragment3.new C4680f(iM17547b0, ((HomeViewModel.AbstractC11787g.d) abstractC11787g).getPrivateBrowserOnboardingShouldBeShown()));
                    } else if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.a) {
                        entities.add(new C4676b(homeFragment3, iM17547b0, c11114a));
                    } else if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.f.b) {
                        entities.add(new C4687m(homeFragment3, C7996l.f29738cc, TupleDoubleDataUnitExtensions.m28760d(DataConverter.m40422b(new InformationQuantityConverter(), ((HomeViewModel.AbstractC11787g.f.b) abstractC11787g).getData(), 0, 2, null), activity), C7986b.f27275I, C7989e.f27320B2, iM17547b0, Card.StatisticSavedDataUsage, c11114a));
                    } else if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.f.a) {
                        entities.add(new C4687m(homeFragment3, C7996l.f29696bc, TupleDoubleDataUnitExtensions.m28758b(DataConverter.m40422b(DataConverters.f12628a.m13957a(homeFragment3.m17531h0(), DataConverters.a.SinceMillions), ((HomeViewModel.AbstractC11787g.f.a) abstractC11787g).getData(), 0, 2, null), activity), C7986b.f27273G, C7989e.f27398S, iM17547b0, Card.StatisticAdsBlocked, c11114a));
                    } else if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.f.c) {
                        entities.add(new C4687m(homeFragment3, C7996l.f29824ec, TupleDoubleDataUnitExtensions.m28758b(DataConverter.m40422b(DataConverters.f12628a.m13957a(homeFragment3.m17531h0(), DataConverters.a.SinceMillions), ((HomeViewModel.AbstractC11787g.f.c) abstractC11787g).getData(), 0, 2, null), activity), C7986b.f27271E, C7989e.f27425Y2, iM17547b0, Card.StatisticTrackersBlocked, c11114a));
                    } else if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.C10908g) {
                        entities.add(new C4681g(homeFragment3, iM17547b0, C7996l.f28639Cb, C7989e.f27468h2, Card.UnlockAdvancedFeatures, c11114a));
                    } else if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.c) {
                        entities.add(new C4681g(homeFragment3, iM17547b0, C7996l.f30725zb, C7989e.f27473i2, Card.MorePrivacyTools, c11114a));
                    } else if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.h) {
                        entities.add(new C4681g(homeFragment3, iM17547b0, C7996l.f28682Db, C7989e.f27464g3, Card.WatchVideosAdFree, c11114a));
                    } else if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.e) {
                        entities.add(homeFragment3.new C4685k(iM17547b0));
                    } else if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.b) {
                        HomeViewModel.AbstractC11787g.b bVar = (HomeViewModel.AbstractC11787g.b) abstractC11787g;
                        if (bVar.getHttpsFilteringState().m6683d() && !bVar.getHttpsFilteringState().getHttpsFilteringEnabled()) {
                            entities.add(new C4678d(homeFragment3, bVar.getHttpsFilteringState(), iM17547b0));
                        } else if (!bVar.getHttpsFilteringState().m6683d()) {
                            entities.add(new C4677c(homeFragment3, bVar.getHttpsFilteringState(), iM17547b0));
                        }
                    }
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$B$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/W;", "Le7/E;", "a", "(LN4/W;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Shadows, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f16468e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17568a(Shadows shadows) {
                Intrinsics3.m34267g(shadows, "$this$shadows");
                shadows.m8681c(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Shadows shadows) {
                m17568a(shadows);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$B$c */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f16469e = new c();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$B$c$a */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f16470e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m17570a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m17570a(abstractC1350S, num.intValue());
                }
            }

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17569a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f16470e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m17569a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$B$d */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f16471e = new d();

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17571a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8567h(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m17571a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4655B(Holder<List<HomeViewModel.AbstractC11787g>> holder, RecyclerView recyclerView) {
            super(1);
            this.f16460i = holder;
            this.f16461j = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m17566a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(HomeFragment.this, this.f16460i, this.f16461j));
            linearRecycler.m8708N(b.f16468e);
            linearRecycler.m8718q(c.f16469e);
            linearRecycler.m8717p(d.f16471e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m17566a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$C */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4656C extends Lambda implements Function1<View, Unit> {
        public C4656C() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17572a(View it) {
            Intrinsics3.m34267g(it, "it");
            HomeFragment.this.m14045o(C7990f.f27725P, BundleExtensions.m39803i(new Bundle(), HomeFragment.this.mo9433c()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m17572a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4657D extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f16473e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f16474i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HomeFragment f16475j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "b", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SceneDialogPackager2, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16476e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC10177a<Unit> f16477i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11115a extends Lambda implements Function1<DefaultActPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HomeFragment f16478e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f16479i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11116a extends Lambda implements Function1<ActButtons, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ HomeFragment f16480e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ int f16481i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HomeFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11117a extends Lambda implements Function1<ActButtons3, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ HomeFragment f16482e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ int f16483i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11117a(HomeFragment homeFragment, int i10) {
                            super(1);
                            this.f16482e = homeFragment;
                            this.f16483i = i10;
                        }

                        /* JADX INFO: renamed from: c */
                        public static final void m17580c(HomeFragment this$0, int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                            Intrinsics3.m34267g(this$0, "this$0");
                            Intrinsics3.m34267g(dialog, "dialog");
                            Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                            this$0.m17551k0().m4886C0(true);
                            dialog.mo23881e(i10);
                        }

                        /* JADX INFO: renamed from: b */
                        public final void m17581b(ActButtons3 positive) {
                            Intrinsics3.m34267g(positive, "$this$positive");
                            positive.getText().m29804h(C7996l.f28853Hb);
                            final HomeFragment homeFragment = this.f16482e;
                            final int i10 = this.f16483i;
                            positive.m2910d(new DialogInterface.b() { // from class: P1.b0
                                @Override // p539y4.DialogInterface.b
                                /* JADX INFO: renamed from: a */
                                public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                    HomeFragment.C4657D.a.C11115a.C11116a.C11117a.m17580c(homeFragment, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                                }
                            });
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                            m17581b(actButtons3);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11116a(HomeFragment homeFragment, int i10) {
                        super(1);
                        this.f16480e = homeFragment;
                        this.f16481i = i10;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m17578a(ActButtons buttons) {
                        Intrinsics3.m34267g(buttons, "$this$buttons");
                        buttons.m2884q(new C11117a(this.f16480e, this.f16481i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                        m17578a(actButtons);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11115a(HomeFragment homeFragment, int i10) {
                    super(1);
                    this.f16478e = homeFragment;
                    this.f16479i = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m17577a(DefaultActPackager defaultAct) {
                    Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                    defaultAct.getTitle().m29804h(C7996l.f28937Jb);
                    defaultAct.m3169h().m1315g(C7996l.f28895Ib);
                    defaultAct.m3165d(new C11116a(this.f16478e, this.f16479i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                    m17577a(defaultActPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D$a$b */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f16484e = new b();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "a", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11118a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ DefaultActPackager f16485e;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D$a$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HomeFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11119a extends Lambda implements Function1<ActButtons, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11119a f16486e = new C11119a();

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D$a$b$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: HomeFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11120a extends Lambda implements Function1<ActButtons3, Unit> {

                            /* JADX INFO: renamed from: e */
                            public static final C11120a f16487e = new C11120a();

                            public C11120a() {
                                super(1);
                            }

                            /* JADX INFO: renamed from: c */
                            public static final void m17586c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                                Intrinsics3.m34267g(dialog, "dialog");
                                Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                                dialog.dismiss();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m17587b(ActButtons3 positive) {
                                Intrinsics3.m34267g(positive, "$this$positive");
                                positive.getText().m29804h(C7996l.f28979Kb);
                                positive.m2910d(new DialogInterface.b() { // from class: P1.c0
                                    @Override // p539y4.DialogInterface.b
                                    /* JADX INFO: renamed from: a */
                                    public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                        HomeFragment.C4657D.a.b.C11118a.C11119a.C11120a.m17586c((SceneDialog) dialogInterface, dialogProgressAnimation);
                                    }
                                });
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                                m17587b(actButtons3);
                                return Unit.f31232a;
                            }
                        }

                        public C11119a() {
                            super(1);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m17584a(ActButtons buttons) {
                            Intrinsics3.m34267g(buttons, "$this$buttons");
                            buttons.m2884q(C11120a.f16487e);
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                            m17584a(actButtons);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11118a(DefaultActPackager defaultActPackager) {
                        super(1);
                        this.f16485e = defaultActPackager;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m17583a(ActViewConfiguration2 customView) {
                        Intrinsics3.m34267g(customView, "$this$customView");
                        this.f16485e.m3165d(C11119a.f16486e);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                        m17583a(actViewConfiguration2);
                        return Unit.f31232a;
                    }
                }

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m17582a(DefaultActPackager defaultAct) {
                    Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                    defaultAct.m3166e(C7991g.f28335f5, new C11118a(defaultAct));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                    m17582a(defaultActPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D$a$c */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/d;", "Le7/E;", "a", "(LF4/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<SceneStartPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ int f16488e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$D$a$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "", "a", "(Landroid/view/View;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11121a extends Lambda implements Function1<View, Integer> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ int f16489e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11121a(int i10) {
                        super(1);
                        this.f16489e = i10;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Integer invoke(View it) {
                        Intrinsics3.m34267g(it, "it");
                        return Integer.valueOf(this.f16489e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(int i10) {
                    super(1);
                    this.f16488e = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m17588a(SceneStartPackager onStart) {
                    Intrinsics3.m34267g(onStart, "$this$onStart");
                    onStart.m3175b(new C11121a(this.f16488e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SceneStartPackager sceneStartPackager) {
                    m17588a(sceneStartPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f16476e = homeFragment;
                this.f16477i = interfaceC10177a;
            }

            /* JADX INFO: renamed from: c */
            public static final void m17575c(InterfaceC10177a queueElementDoneHandler, SceneDialog it) {
                Intrinsics3.m34267g(queueElementDoneHandler, "$queueElementDoneHandler");
                Intrinsics3.m34267g(it, "it");
                queueElementDoneHandler.invoke();
            }

            /* JADX INFO: renamed from: b */
            public final void m17576b(SceneDialogPackager2 sceneDialog) {
                Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
                int iM1333e = sceneDialog.m1333e();
                int iM1333e2 = sceneDialog.m1333e();
                sceneDialog.m1329a(iM1333e, "HTTPS filtering is disabled", new C11115a(this.f16476e, iM1333e2));
                sceneDialog.m1329a(iM1333e2, "HTTPS filtering is active", b.f16484e);
                sceneDialog.m1338j(new c(iM1333e));
                final InterfaceC10177a<Unit> interfaceC10177a = this.f16477i;
                sceneDialog.m1335g(new DialogInterface.c() { // from class: P1.a0
                    @Override // p539y4.DialogInterface.c
                    /* JADX INFO: renamed from: a */
                    public final void mo698a(DialogInterface dialogInterface) {
                        HomeFragment.C4657D.a.m17575c(interfaceC10177a, (SceneDialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
                m17576b(sceneDialogPackager2);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4657D(FragmentActivity fragmentActivity, View view, HomeFragment homeFragment) {
            super(1);
            this.f16473e = fragmentActivity;
            this.f16474i = view;
            this.f16475j = homeFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m17573a(InterfaceC10177a<Unit> queueElementDoneHandler) {
            Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
            SceneDialogPackager3.m1345b(this.f16473e, "HTTPS filtering is disabled", null, this.f16474i, new a(this.f16475j, queueElementDoneHandler), 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m17573a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$E */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4658E extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f16490e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f16491i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HomeFragment f16492j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$E$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16493e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC10177a<Unit> f16494i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$E$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11122a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public static final C11122a f16495e = new C11122a();

                public C11122a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    int i10 = C7996l.f29105Nb;
                    Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
                    return spannedFromHtml == null ? "" : spannedFromHtml;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$E$a$b */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons3, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HomeFragment f16496e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$E$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11123a extends Lambda implements Function1<Buttons2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11123a f16497e = new C11123a();

                    public C11123a() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m17597c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m17598b(Buttons2 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29063Mb);
                        positive.m1757e(new DialogInterface.b() { // from class: P1.e0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                HomeFragment.C4658E.a.b.C11123a.m17597c((Dialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                        m17598b(buttons2);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$E$a$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11124b extends Lambda implements Function1<Buttons2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ HomeFragment f16498e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11124b(HomeFragment homeFragment) {
                        super(1);
                        this.f16498e = homeFragment;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m17600c(HomeFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        this$0.m17551k0().m4919c0(Card.HttpsFiltering);
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m17601b(Buttons2 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29021Lb);
                        final HomeFragment homeFragment = this.f16498e;
                        neutral.m1757e(new DialogInterface.b() { // from class: P1.f0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                HomeFragment.C4658E.a.b.C11124b.m17600c(homeFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                        m17601b(buttons2);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(HomeFragment homeFragment) {
                    super(1);
                    this.f16496e = homeFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m17595a(Buttons3 buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m1771q(C11123a.f16497e);
                    buttons.m1770o(new C11124b(this.f16496e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                    m17595a(buttons3);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f16493e = homeFragment;
                this.f16494i = interfaceC10177a;
            }

            /* JADX INFO: renamed from: c */
            public static final void m17592c(InterfaceC10177a queueElementDoneHandler, Dialog it) {
                Intrinsics3.m34267g(queueElementDoneHandler, "$queueElementDoneHandler");
                Intrinsics3.m34267g(it, "it");
                queueElementDoneHandler.invoke();
            }

            /* JADX INFO: renamed from: b */
            public final void m17593b(DefaultDialogPackager defaultDialog) {
                Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
                defaultDialog.getTitle().m29804h(C7996l.f29147Ob);
                defaultDialog.m1281o().m1317i(C11122a.f16495e);
                defaultDialog.m1296A(new b(this.f16493e));
                final InterfaceC10177a<Unit> interfaceC10177a = this.f16494i;
                defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.d0
                    @Override // p539y4.DialogInterface.c
                    /* JADX INFO: renamed from: a */
                    public final void mo698a(DialogInterface dialogInterface) {
                        HomeFragment.C4658E.a.m17592c(interfaceC10177a, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
                m17593b(defaultDialogPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4658E(FragmentActivity fragmentActivity, View view, HomeFragment homeFragment) {
            super(1);
            this.f16490e = fragmentActivity;
            this.f16491i = view;
            this.f16492j = homeFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m17590a(InterfaceC10177a<Unit> queueElementDoneHandler) {
            Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
            DefaultDialogPackager2.m1302b(this.f16490e, "Are you sure you want to use AdGuard without HTTPS filtering?", null, this.f16491i, new a(this.f16492j, queueElementDoneHandler), 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m17590a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$F */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4659F extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f16499e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeFragment f16500i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HomeViewModel.AbstractC11789i.a.c f16501j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$F$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "c", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16502e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeViewModel.AbstractC11789i.a.c f16503i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Unit> f16504j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$F$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "a", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11125a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11125a f16505e = new C11125a();

                public C11125a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m17608a(ViewConfiguration3<Dialog> customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                    m17608a(viewConfiguration3);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$F$a$b */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons3, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f16506e = new b();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$F$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11126a extends Lambda implements Function1<Buttons2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11126a f16507e = new C11126a();

                    public C11126a() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m17611c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m17612b(Buttons2 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29509X0);
                        positive.m1757e(new DialogInterface.b() { // from class: P1.i0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                HomeFragment.C4659F.a.b.C11126a.m17611c((Dialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                        m17612b(buttons2);
                        return Unit.f31232a;
                    }
                }

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m17609a(Buttons3 buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m1771q(C11126a.f16507e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                    m17609a(buttons3);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, HomeViewModel.AbstractC11789i.a.c cVar, InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f16502e = homeFragment;
                this.f16503i = cVar;
                this.f16504j = interfaceC10177a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: d */
            public static final void m17605d(HomeFragment this$0, Dialog it) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(it, "it");
                this$0.m17551k0().m7881b(EventRefererPage.ShieldsDoubledVpnDialog, this$0.mo9433c());
            }

            /* JADX INFO: renamed from: e */
            public static final void m17606e(HomeFragment this$0, HomeViewModel.AbstractC11789i.a.c config, InterfaceC10177a queueElementDoneHandler, Dialog it) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(config, "$config");
                Intrinsics3.m34267g(queueElementDoneHandler, "$queueElementDoneHandler");
                Intrinsics3.m34267g(it, "it");
                this$0.m17551k0().getQueueDialogsHandler().m4963g(config);
                queueElementDoneHandler.invoke();
            }

            /* JADX INFO: renamed from: c */
            public final void m17607c(DefaultDialogPackager defaultDialog) {
                Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
                defaultDialog.m1298C(C7991g.f28349h5, C11125a.f16505e);
                defaultDialog.m1296A(b.f16506e);
                final HomeFragment homeFragment = this.f16502e;
                defaultDialog.m1290x(new DialogInterface.f() { // from class: P1.g0
                    @Override // p539y4.DialogInterface.f
                    /* JADX INFO: renamed from: a */
                    public final void mo700a(DialogInterface dialogInterface) {
                        HomeFragment.C4659F.a.m17605d(homeFragment, (Dialog) dialogInterface);
                    }
                });
                final HomeFragment homeFragment2 = this.f16502e;
                final HomeViewModel.AbstractC11789i.a.c cVar = this.f16503i;
                final InterfaceC10177a<Unit> interfaceC10177a = this.f16504j;
                defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.h0
                    @Override // p539y4.DialogInterface.c
                    /* JADX INFO: renamed from: a */
                    public final void mo698a(DialogInterface dialogInterface) {
                        HomeFragment.C4659F.a.m17606e(homeFragment2, cVar, interfaceC10177a, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
                m17607c(defaultDialogPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4659F(FragmentActivity fragmentActivity, HomeFragment homeFragment, HomeViewModel.AbstractC11789i.a.c cVar) {
            super(1);
            this.f16499e = fragmentActivity;
            this.f16500i = homeFragment;
            this.f16501j = cVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m17602a(InterfaceC10177a<Unit> queueElementDoneHandler) {
            Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
            DefaultDialogPackager2.m1302b(this.f16499e, "Protection was doubled", null, null, new a(this.f16500i, this.f16501j, queueElementDoneHandler), 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m17602a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$G */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4660G extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f16508e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeFragment f16509i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HomeViewModel.AbstractC11789i.b f16510j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$G$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "c", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16511e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeViewModel.AbstractC11789i.b f16512i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Unit> f16513j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$G$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11127a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HomeFragment f16514e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11127a(HomeFragment homeFragment) {
                    super(1);
                    this.f16514e = homeFragment;
                }

                /* JADX INFO: renamed from: e */
                public static final void m17622e(final HomeFragment this$0, final View view, final Dialog dialog) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(dialog, "dialog");
                    view.findViewById(C7990f.f28065t7).setOnClickListener(new View.OnClickListener() { // from class: P1.m0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            HomeFragment.C4660G.a.C11127a.m17623f(this$0, view, dialog, view2);
                        }
                    });
                    view.findViewById(C7990f.f27776T6).setOnClickListener(new View.OnClickListener() { // from class: P1.n0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            HomeFragment.C4660G.a.C11127a.m17624g(this$0, dialog, view2);
                        }
                    });
                }

                /* JADX INFO: renamed from: f */
                public static final void m17623f(HomeFragment this$0, View view, Dialog dialog, View view2) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(view, "$view");
                    Intrinsics3.m34267g(dialog, "$dialog");
                    this$0.m17551k0().m7880a(EventName2.EnableNotificationsClick, EventRefererPage.EnableNotificationsModal);
                    this$0.m17551k0().getQueueDialogsHandler().m4966j();
                    this$0.m17558s0(view);
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: g */
                public static final void m17624g(HomeFragment this$0, Dialog dialog, View view) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "$dialog");
                    this$0.m17551k0().m7880a(EventName2.DontShowAgainNotificationsClick, EventRefererPage.EnableNotificationsModal);
                    this$0.m17551k0().m4921e0();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: d */
                public final void m17625d(ViewConfiguration3<Dialog> customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final HomeFragment homeFragment = this.f16514e;
                    customView.m1806a(new ViewConfiguration() { // from class: P1.l0
                        @Override // p035D4.ViewConfiguration
                        /* JADX INFO: renamed from: a */
                        public final void mo1778a(View view, DialogInterface dialogInterface) {
                            HomeFragment.C4660G.a.C11127a.m17622e(homeFragment, view, (Dialog) dialogInterface);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                    m17625d(viewConfiguration3);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$G$a$b */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lz/e;", "page", "referrer", "Le7/E;", "a", "(Lz/e;Lz/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<EventRefererPage, EventRefererPage, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HomeFragment f16515e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(HomeFragment homeFragment) {
                    super(2);
                    this.f16515e = homeFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m17626a(EventRefererPage page, EventRefererPage referrer) {
                    Intrinsics3.m34267g(page, "page");
                    Intrinsics3.m34267g(referrer, "referrer");
                    this.f16515e.m17551k0().m7881b(page, referrer);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(EventRefererPage eventRefererPage, EventRefererPage eventRefererPage2) {
                    m17626a(eventRefererPage, eventRefererPage2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, HomeViewModel.AbstractC11789i.b bVar, InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f16511e = homeFragment;
                this.f16512i = bVar;
                this.f16513j = interfaceC10177a;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: d */
            public static final void m17616d(InterfaceC10177a sendModalPageView, Dialog it) {
                Intrinsics3.m34267g(sendModalPageView, "$sendModalPageView");
                Intrinsics3.m34267g(it, "it");
                sendModalPageView.invoke();
            }

            /* JADX INFO: renamed from: e */
            public static final void m17617e(HomeFragment this$0, HomeViewModel.AbstractC11789i.b config, InterfaceC10177a queueElementDoneHandler, Dialog it) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(config, "$config");
                Intrinsics3.m34267g(queueElementDoneHandler, "$queueElementDoneHandler");
                Intrinsics3.m34267g(it, "it");
                this$0.m17551k0().getQueueDialogsHandler().m4963g(config);
                queueElementDoneHandler.invoke();
            }

            /* JADX INFO: renamed from: c */
            public final void m17618c(DefaultDialogPackager defaultDialog) {
                Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
                final InterfaceC10177a<Unit> interfaceC10177aM18122b = HomeFragment2.m18122b(new b(this.f16511e));
                defaultDialog.getTitle().m29804h(C7996l.f29231Qb);
                defaultDialog.m1281o().m1315g(C7996l.f29189Pb);
                defaultDialog.m1298C(C7991g.f28370k5, new C11127a(this.f16511e));
                defaultDialog.m1290x(new DialogInterface.f() { // from class: P1.j0
                    @Override // p539y4.DialogInterface.f
                    /* JADX INFO: renamed from: a */
                    public final void mo700a(DialogInterface dialogInterface) {
                        HomeFragment.C4660G.a.m17616d(interfaceC10177aM18122b, (Dialog) dialogInterface);
                    }
                });
                final HomeFragment homeFragment = this.f16511e;
                final HomeViewModel.AbstractC11789i.b bVar = this.f16512i;
                final InterfaceC10177a<Unit> interfaceC10177a = this.f16513j;
                defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.k0
                    @Override // p539y4.DialogInterface.c
                    /* JADX INFO: renamed from: a */
                    public final void mo698a(DialogInterface dialogInterface) {
                        HomeFragment.C4660G.a.m17617e(homeFragment, bVar, interfaceC10177a, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
                m17618c(defaultDialogPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4660G(FragmentActivity fragmentActivity, HomeFragment homeFragment, HomeViewModel.AbstractC11789i.b bVar) {
            super(1);
            this.f16508e = fragmentActivity;
            this.f16509i = homeFragment;
            this.f16510j = bVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m17613a(InterfaceC10177a<Unit> queueElementDoneHandler) {
            Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
            DefaultDialogPackager2.m1302b(this.f16508e, "Notifications dialog", null, null, new a(this.f16509i, this.f16510j, queueElementDoneHandler), 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m17613a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$H */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4661H extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f16516e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeFragment f16517i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HomeViewModel.AbstractC11789i.c f16518j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$H$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "c", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16519e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FragmentActivity f16520i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HomeViewModel.AbstractC11789i.c f16521j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC10177a<Unit> f16522k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$H$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11128a extends Lambda implements Function1<Buttons3, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HomeFragment f16523e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FragmentActivity f16524i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$H$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "a", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11129a extends Lambda implements Function1<Buttons2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11129a f16525e = new C11129a();

                    public C11129a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m17634a(Buttons2 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29273Rb);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                        m17634a(buttons2);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$H$a$a$b */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<Buttons2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ HomeFragment f16526e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FragmentActivity f16527i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(HomeFragment homeFragment, FragmentActivity fragmentActivity) {
                        super(1);
                        this.f16526e = homeFragment;
                        this.f16527i = fragmentActivity;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m17636c(HomeFragment this$0, FragmentActivity activity, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(activity, "$activity");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        this$0.m17551k0().getQueueDialogsHandler().m4966j();
                        Navigation2 navigation2 = Navigation2.f32346a;
                        Bundle bundle = new Bundle();
                        bundle.putInt("display_strategy_code", OnboardingDisplayStrategy.Additional.getCode());
                        Unit unit = Unit.f31232a;
                        Navigation2.m29032x(navigation2, activity, OnboardingActivity.class, bundle, null, null, 0, 56, null);
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m17637b(Buttons2 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29315Sb);
                        final HomeFragment homeFragment = this.f16526e;
                        final FragmentActivity fragmentActivity = this.f16527i;
                        neutral.m1757e(new DialogInterface.b() { // from class: P1.q0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                HomeFragment.C4661H.a.C11128a.b.m17636c(homeFragment, fragmentActivity, (Dialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                        m17637b(buttons2);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11128a(HomeFragment homeFragment, FragmentActivity fragmentActivity) {
                    super(1);
                    this.f16523e = homeFragment;
                    this.f16524i = fragmentActivity;
                }

                /* JADX INFO: renamed from: a */
                public final void m17633a(Buttons3 buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m1771q(C11129a.f16525e);
                    buttons.m1770o(new b(this.f16523e, this.f16524i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                    m17633a(buttons3);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, FragmentActivity fragmentActivity, HomeViewModel.AbstractC11789i.c cVar, InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f16519e = homeFragment;
                this.f16520i = fragmentActivity;
                this.f16521j = cVar;
                this.f16522k = interfaceC10177a;
            }

            /* JADX INFO: renamed from: d */
            public static final void m17630d(HomeFragment this$0, HomeViewModel.AbstractC11789i.c config, InterfaceC10177a queueElementDoneHandler, Dialog it) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(config, "$config");
                Intrinsics3.m34267g(queueElementDoneHandler, "$queueElementDoneHandler");
                Intrinsics3.m34267g(it, "it");
                this$0.m17551k0().getQueueDialogsHandler().m4963g(config);
                queueElementDoneHandler.invoke();
            }

            /* JADX INFO: renamed from: e */
            public static final void m17631e(HomeFragment this$0, Dialog it) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(it, "it");
                this$0.m17551k0().m7881b(EventRefererPage.UpAdRunningDialog, this$0.mo9433c());
            }

            /* JADX INFO: renamed from: c */
            public final void m17632c(DefaultDialogPackager defaultDialog) {
                Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
                defaultDialog.m1297B(C7991g.f28377l5);
                defaultDialog.m1296A(new C11128a(this.f16519e, this.f16520i));
                final HomeFragment homeFragment = this.f16519e;
                final HomeViewModel.AbstractC11789i.c cVar = this.f16521j;
                final InterfaceC10177a<Unit> interfaceC10177a = this.f16522k;
                defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.o0
                    @Override // p539y4.DialogInterface.c
                    /* JADX INFO: renamed from: a */
                    public final void mo698a(DialogInterface dialogInterface) {
                        HomeFragment.C4661H.a.m17630d(homeFragment, cVar, interfaceC10177a, (Dialog) dialogInterface);
                    }
                });
                final HomeFragment homeFragment2 = this.f16519e;
                defaultDialog.m1290x(new DialogInterface.f() { // from class: P1.p0
                    @Override // p539y4.DialogInterface.f
                    /* JADX INFO: renamed from: a */
                    public final void mo700a(DialogInterface dialogInterface) {
                        HomeFragment.C4661H.a.m17631e(homeFragment2, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
                m17632c(defaultDialogPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4661H(FragmentActivity fragmentActivity, HomeFragment homeFragment, HomeViewModel.AbstractC11789i.c cVar) {
            super(1);
            this.f16516e = fragmentActivity;
            this.f16517i = homeFragment;
            this.f16518j = cVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m17627a(InterfaceC10177a<Unit> queueElementDoneHandler) {
            Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
            FragmentActivity fragmentActivity = this.f16516e;
            DefaultDialogPackager2.m1302b(fragmentActivity, "AdGuard is up and running after enabling protection for the first time", null, null, new a(this.f16517i, fragmentActivity, this.f16518j, queueElementDoneHandler), 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m17627a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$I */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4662I extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f16528e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeFragment f16529i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HomeViewModel.AbstractC11789i.d f16530j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$I$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FragmentActivity f16531e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeFragment f16532i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HomeViewModel.AbstractC11789i.d f16533j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC10177a<Unit> f16534k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$I$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "c", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11130a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FragmentActivity f16535e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HomeFragment f16536i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11130a(FragmentActivity fragmentActivity, HomeFragment homeFragment) {
                    super(1);
                    this.f16535e = fragmentActivity;
                    this.f16536i = homeFragment;
                }

                /* JADX INFO: renamed from: d */
                public static final void m17644d(final FragmentActivity activity, final HomeFragment this$0, View view, Dialog dialog) {
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                    TextView textView = (TextView) view.findViewById(C7990f.f27801V9);
                    int i10 = C7996l.f29061ME;
                    textView.setText(i10 == 0 ? null : HtmlCompat.fromHtml(activity.getString(i10, Arrays.copyOf(new Object[]{"showSupportScreen"}, 1)), 63));
                    textView.setOnClickListener(new View.OnClickListener() { // from class: P1.t0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            HomeFragment.C4662I.a.C11130a.m17645e(activity, this$0, view2);
                        }
                    });
                }

                /* JADX INFO: renamed from: e */
                public static final void m17645e(FragmentActivity activity, HomeFragment this$0, View view) {
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Navigation2.m29027F(Navigation2.f32346a, activity, this$0.m17530g0().mo1637a(), null, false, 12, null);
                }

                /* JADX INFO: renamed from: c */
                public final void m17646c(ViewConfiguration3<Dialog> customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final FragmentActivity fragmentActivity = this.f16535e;
                    final HomeFragment homeFragment = this.f16536i;
                    customView.m1806a(new ViewConfiguration() { // from class: P1.s0
                        @Override // p035D4.ViewConfiguration
                        /* JADX INFO: renamed from: a */
                        public final void mo1778a(View view, DialogInterface dialogInterface) {
                            HomeFragment.C4662I.a.C11130a.m17644d(fragmentActivity, homeFragment, view, (Dialog) dialogInterface);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                    m17646c(viewConfiguration3);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$I$a$b */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Buttons3, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HomeFragment f16537e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FragmentActivity f16538i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$I$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "a", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11131a extends Lambda implements Function1<Buttons2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11131a f16539e = new C11131a();

                    public C11131a() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m17648a(Buttons2 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29019LE);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                        m17648a(buttons2);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$I$a$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11132b extends Lambda implements Function1<Buttons2, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ HomeFragment f16540e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FragmentActivity f16541i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11132b(HomeFragment homeFragment, FragmentActivity fragmentActivity) {
                        super(1);
                        this.f16540e = homeFragment;
                        this.f16541i = fragmentActivity;
                    }

                    /* JADX INFO: renamed from: c */
                    public static final void m17650c(HomeFragment this$0, FragmentActivity activity, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(activity, "$activity");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        this$0.m17551k0().getQueueDialogsHandler().m4966j();
                        Navigation2.m29027F(Navigation2.f32346a, activity, this$0.m17530g0().mo1637a(), null, false, 12, null);
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m17651b(Buttons2 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29145OE);
                        final HomeFragment homeFragment = this.f16540e;
                        final FragmentActivity fragmentActivity = this.f16541i;
                        neutral.m1757e(new DialogInterface.b() { // from class: P1.u0
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                HomeFragment.C4662I.a.b.C11132b.m17650c(homeFragment, fragmentActivity, (Dialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                        m17651b(buttons2);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(HomeFragment homeFragment, FragmentActivity fragmentActivity) {
                    super(1);
                    this.f16537e = homeFragment;
                    this.f16538i = fragmentActivity;
                }

                /* JADX INFO: renamed from: a */
                public final void m17647a(Buttons3 buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m1773u(true);
                    buttons.m1771q(C11131a.f16539e);
                    buttons.m1770o(new C11132b(this.f16537e, this.f16538i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                    m17647a(buttons3);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FragmentActivity fragmentActivity, HomeFragment homeFragment, HomeViewModel.AbstractC11789i.d dVar, InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f16531e = fragmentActivity;
                this.f16532i = homeFragment;
                this.f16533j = dVar;
                this.f16534k = interfaceC10177a;
            }

            /* JADX INFO: renamed from: c */
            public static final void m17640c(HomeFragment this$0, HomeViewModel.AbstractC11789i.d config, InterfaceC10177a queueElementDoneHandler, Dialog it) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(config, "$config");
                Intrinsics3.m34267g(queueElementDoneHandler, "$queueElementDoneHandler");
                Intrinsics3.m34267g(it, "it");
                this$0.m17551k0().getQueueDialogsHandler().m4963g(config);
                queueElementDoneHandler.invoke();
            }

            /* JADX INFO: renamed from: b */
            public final void m17641b(DefaultDialogPackager defaultDialog) {
                Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
                defaultDialog.getTitle().m29804h(C7996l.f29187PE);
                defaultDialog.m1281o().m1315g(C7996l.f29103NE);
                defaultDialog.m1298C(C7991g.f28258U, new C11130a(this.f16531e, this.f16532i));
                defaultDialog.m1296A(new b(this.f16532i, this.f16531e));
                final HomeFragment homeFragment = this.f16532i;
                final HomeViewModel.AbstractC11789i.d dVar = this.f16533j;
                final InterfaceC10177a<Unit> interfaceC10177a = this.f16534k;
                defaultDialog.m1289w(new DialogInterface.c() { // from class: P1.r0
                    @Override // p539y4.DialogInterface.c
                    /* JADX INFO: renamed from: a */
                    public final void mo698a(DialogInterface dialogInterface) {
                        HomeFragment.C4662I.a.m17640c(homeFragment, dVar, interfaceC10177a, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
                m17641b(defaultDialogPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4662I(FragmentActivity fragmentActivity, HomeFragment homeFragment, HomeViewModel.AbstractC11789i.d dVar) {
            super(1);
            this.f16528e = fragmentActivity;
            this.f16529i = homeFragment;
            this.f16530j = dVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m17638a(InterfaceC10177a<Unit> queueElementDoneHandler) {
            Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
            FragmentActivity fragmentActivity = this.f16528e;
            DefaultDialogPackager2.m1302b(fragmentActivity, "Whats new", null, null, new a(fragmentActivity, this.f16529i, this.f16530j, queueElementDoneHandler), 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m17638a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$J */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4663J extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16542e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4663J(String str) {
            super(0);
            this.f16542e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f16542e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$K */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4664K extends Lambda implements InterfaceC10177a<Configurations> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16543e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4664K(String str) {
            super(0);
            this.f16543e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Configurations invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Configurations.class), this.f16543e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$L */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4665L extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16544e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4665L(String str) {
            super(0);
            this.f16544e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f16544e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$M */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4666M extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16545e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4666M(String str) {
            super(0);
            this.f16545e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f16545e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$N */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4667N extends Lambda implements InterfaceC10177a<AppStoreDetector> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16546e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4667N(String str) {
            super(0);
            this.f16546e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Y2.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final AppStoreDetector invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(AppStoreDetector.class), this.f16546e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$O */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4668O extends Lambda implements InterfaceC10177a<LocalizationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16547e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4668O(String str) {
            super(0);
            this.f16547e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p0.a] */
        @Override // p488t7.InterfaceC10177a
        public final LocalizationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(LocalizationManager.class), this.f16547e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$P */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4669P extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16548e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4669P(String str) {
            super(0);
            this.f16548e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f16548e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$Q */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4670Q extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16549e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4670Q(String str) {
            super(0);
            this.f16549e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16549e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$R */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4671R extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f16550e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4671R(Fragment fragment) {
            super(0);
            this.f16550e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f16550e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$S */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4672S extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16551e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4672S(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f16551e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f16551e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$T */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4673T extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f16552e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4673T(Lazy5 lazy5) {
            super(0);
            this.f16552e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f16552e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$U */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4674U extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16553e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f16554i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4674U(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f16553e = interfaceC10177a;
            this.f16554i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16553e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f16554i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$a */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$a;", "", "<init>", "(Ljava/lang/String;I)V", "Disabled", "EnabledWithCollectiveWorkOrOnlyAdGuardVpnWork", "EnabledWithoutCollectiveWork", "Hidden", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC4675a {
        Disabled,
        EnabledWithCollectiveWorkOrOnlyAdGuardVpnWork,
        EnabledWithoutCollectiveWork,
        Hidden;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC4675a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$b */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$b;", "LN4/S;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "", "size", "Lkotlin/Function1;", "Lcom/adguard/android/model/Card;", "Le7/E;", "openStories", "<init>", "(Lcom/adguard/android/ui/fragment/HomeFragment;ILkotlin/jvm/functions/Function1;)V", "g", "I", "h", "Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4676b extends AbstractC1350S<C4676b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int size;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Function1<Card, Unit> openStories;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeFragment f16557i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$b$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16558e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f16559i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<Card, Unit> f16560j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(HomeFragment homeFragment, int i10, Function1<? super Card, Unit> function1) {
                super(3);
                this.f16558e = homeFragment;
                this.f16559i = i10;
                this.f16560j = function1;
            }

            /* JADX INFO: renamed from: d */
            public static final void m17654d(HomeFragment this$0, RecyclerAdapter.b assistant, UniversalViewHolder.a this_null, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this_null, "$this_null");
                this$0.m17551k0().m7880a(EventName2.HideBackgroundServicesStoryClick, this$0.mo9433c());
                this$0.m17551k0().m4919c0(Card.BackgroundWork);
                assistant.m8639l(this_null);
            }

            /* JADX INFO: renamed from: e */
            public static final void m17655e(HomeFragment this$0, Function1 openStories, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(openStories, "$openStories");
                this$0.m17551k0().m7880a(EventName2.BackgroundServicesStoryClick, this$0.mo9433c());
                HomeViewModel homeViewModelM17551k0 = this$0.m17551k0();
                Card card = Card.BackgroundWork;
                homeViewModelM17551k0.m4896J0(card);
                openStories.invoke(card);
            }

            /* JADX INFO: renamed from: c */
            public final void m17656c(final UniversalViewHolder.a aVar, View view, final RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Context context = view.getContext();
                int i10 = C7989e.f27496n0;
                ((TextView) view.findViewById(C7990f.f27990m9)).setText(FragmentExtensions.m23996e(this.f16558e, C7996l.f30682yb, new Object[0], null, 4, null));
                ((ImageView) view.findViewById(C7990f.f27819X5)).setImageDrawable(ContextCompat.getDrawable(context, i10));
                View viewFindViewById = view.findViewById(C7990f.f27687L5);
                final HomeFragment homeFragment = this.f16558e;
                TextView textView = (TextView) viewFindViewById;
                Intrinsics3.m34264d(textView);
                VisibilityExtensions.m13036c(textView);
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.m
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4676b.a.m17654d(homeFragment, assistant, aVar, view2);
                    }
                });
                final HomeFragment homeFragment2 = this.f16558e;
                final Function1<Card, Unit> function1 = this.f16560j;
                view.setOnClickListener(new View.OnClickListener() { // from class: P1.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4676b.a.m17655e(homeFragment2, function1, view2);
                    }
                });
                view.getLayoutParams().width = this.f16559i;
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m17656c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$b$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$b;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4676b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f16561e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4676b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$b$c */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$b;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4676b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f16562e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4676b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4676b(HomeFragment homeFragment, int i10, Function1<? super Card, Unit> openStories) {
            super(C7991g.f28255T2, new a(homeFragment, i10, openStories), null, b.f16561e, c.f16562e, false, 36, null);
            Intrinsics3.m34267g(openStories, "openStories");
            this.f16557i = homeFragment;
            this.size = i10;
            this.openStories = openStories;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$c */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "LJ/l;", "state", "", "size", "<init>", "(Lcom/adguard/android/ui/fragment/HomeFragment;LJ/l;I)V", "g", "LJ/l;", "h", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4677c extends AbstractC1350S<C4677c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final HttpsFilteringState state;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int size;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeFragment f16565i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$c$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16566e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f16567i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HttpsFilteringState f16568j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, int i10, HttpsFilteringState httpsFilteringState) {
                super(3);
                this.f16566e = homeFragment;
                this.f16567i = i10;
                this.f16568j = httpsFilteringState;
            }

            /* JADX INFO: renamed from: d */
            public static final void m17662d(HomeFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17551k0().m7880a(EventName2.HideHttpsFilteringStoryClick, this$0.mo9433c());
                Intrinsics3.m34264d(view);
                this$0.m17539z0(view);
                this$0.m17557r0();
            }

            /* JADX INFO: renamed from: e */
            public static final void m17663e(HomeFragment this$0, HttpsFilteringState state, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(state, "$state");
                this$0.m17551k0().m7880a(EventName2.EnableHttpsFilteringClick, this$0.mo9433c());
                if (!state.m6683d()) {
                    HttpsCaActivationActivity.Companion.m17219d(HttpsCaActivationActivity.INSTANCE, this$0, false, null, 6, null);
                } else {
                    if (state.getHttpsFilteringEnabled()) {
                        return;
                    }
                    this$0.m17551k0().m4886C0(true);
                }
            }

            /* JADX INFO: renamed from: c */
            public final void m17664c(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Context context = view.getContext();
                int i10 = C7989e.f27486l0;
                ((TextView) view.findViewById(C7990f.f27990m9)).setText(this.f16566e.getString(C7996l.f30639xb));
                ((ImageView) view.findViewById(C7990f.f27819X5)).setImageDrawable(ContextCompat.getDrawable(context, i10));
                View viewFindViewById = view.findViewById(C7990f.f27687L5);
                final HomeFragment homeFragment = this.f16566e;
                TextView textView = (TextView) viewFindViewById;
                Intrinsics3.m34264d(textView);
                VisibilityExtensions.m13036c(textView);
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4677c.a.m17662d(homeFragment, view2);
                    }
                });
                final HomeFragment homeFragment2 = this.f16566e;
                final HttpsFilteringState httpsFilteringState = this.f16568j;
                view.setOnClickListener(new View.OnClickListener() { // from class: P1.p
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4677c.a.m17663e(homeFragment2, httpsFilteringState, view2);
                    }
                });
                view.getLayoutParams().width = this.f16567i;
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m17664c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$c$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$c;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4677c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f16569e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4677c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$c$c */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$c;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "other", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4677c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteringState f16570e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(HttpsFilteringState httpsFilteringState) {
                super(1);
                this.f16570e = httpsFilteringState;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4677c other) {
                Intrinsics3.m34267g(other, "other");
                return Boolean.valueOf(Intrinsics3.m34262b(other.state, this.f16570e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4677c(HomeFragment homeFragment, HttpsFilteringState state, int i10) {
            super(C7991g.f28249S2, new a(homeFragment, i10, state), null, b.f16569e, new c(state), false, 36, null);
            Intrinsics3.m34267g(state, "state");
            this.f16565i = homeFragment;
            this.state = state;
            this.size = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$d */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$d;", "LN4/S;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "LJ/l;", "state", "", "size", "<init>", "(Lcom/adguard/android/ui/fragment/HomeFragment;LJ/l;I)V", "g", "LJ/l;", "h", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4678d extends AbstractC1350S<C4678d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final HttpsFilteringState state;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int size;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeFragment f16573i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$d$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16574e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f16575i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, int i10) {
                super(3);
                this.f16574e = homeFragment;
                this.f16575i = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: d */
            public static final void m17670d(HomeFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34264d(view);
                this$0.m17539z0(view);
                this$0.m17557r0();
            }

            /* JADX INFO: renamed from: e */
            public static final void m17671e(HomeFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34264d(view);
                this$0.m17564y0(view);
            }

            /* JADX INFO: renamed from: c */
            public final void m17672c(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Context context = view.getContext();
                int i10 = C7989e.f27486l0;
                ((TextView) view.findViewById(C7990f.f27990m9)).setText(this.f16574e.getString(C7996l.f30596wb));
                ((ImageView) view.findViewById(C7990f.f27819X5)).setImageDrawable(ContextCompat.getDrawable(context, i10));
                View viewFindViewById = view.findViewById(C7990f.f27687L5);
                final HomeFragment homeFragment = this.f16574e;
                TextView textView = (TextView) viewFindViewById;
                Intrinsics3.m34264d(textView);
                VisibilityExtensions.m13036c(textView);
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4678d.a.m17670d(homeFragment, view2);
                    }
                });
                final HomeFragment homeFragment2 = this.f16574e;
                view.setOnClickListener(new View.OnClickListener() { // from class: P1.r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4678d.a.m17671e(homeFragment2, view2);
                    }
                });
                view.getLayoutParams().width = this.f16575i;
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m17672c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$d$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$d;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4678d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f16576e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4678d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$d$c */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$d;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "other", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4678d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteringState f16577e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(HttpsFilteringState httpsFilteringState) {
                super(1);
                this.f16577e = httpsFilteringState;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4678d other) {
                Intrinsics3.m34267g(other, "other");
                return Boolean.valueOf(Intrinsics3.m34262b(other.state, this.f16577e));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4678d(HomeFragment homeFragment, HttpsFilteringState state, int i10) {
            super(C7991g.f28249S2, new a(homeFragment, i10), null, b.f16576e, new c(state), false, 36, null);
            Intrinsics3.m34267g(state, "state");
            this.f16573i = homeFragment;
            this.state = state;
            this.size = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$e */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0003\u0005J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$e;", "", "", "a", "()I", "b", "Lcom/adguard/android/ui/fragment/HomeFragment$e$a;", "Lcom/adguard/android/ui/fragment/HomeFragment$e$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC4679e {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$e$a, reason: from toString */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\u0007J\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$e$a;", "Lcom/adguard/android/ui/fragment/HomeFragment$e;", "", "defaultRes", "<init>", "(I)V", "a", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Default implements InterfaceC4679e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int defaultRes;

            public Default(int i10) {
                this.defaultRes = i10;
            }

            @Override // com.adguard.android.p298ui.fragment.HomeFragment.InterfaceC4679e
            /* JADX INFO: renamed from: a, reason: from getter */
            public int getDefaultRes() {
                return this.defaultRes;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Default) && this.defaultRes == ((Default) other).defaultRes;
            }

            public int hashCode() {
                return Integer.hashCode(this.defaultRes);
            }

            public String toString() {
                return "Default(defaultRes=" + this.defaultRes + ")";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$e$b, reason: from toString */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\bJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$e$b;", "Lcom/adguard/android/ui/fragment/HomeFragment$e;", "", "darkRes", "lightRes", "<init>", "(II)V", "a", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "I", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class Dynamic implements InterfaceC4679e {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
            public final int darkRes;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
            public final int lightRes;

            public Dynamic(int i10, int i11) {
                this.darkRes = i10;
                this.lightRes = i11;
            }

            @Override // com.adguard.android.p298ui.fragment.HomeFragment.InterfaceC4679e
            /* JADX INFO: renamed from: a */
            public int getDefaultRes() {
                return ThemeAssistant.f32390a.m29094a() ? this.darkRes : this.lightRes;
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Dynamic)) {
                    return false;
                }
                Dynamic dynamic = (Dynamic) other;
                return this.darkRes == dynamic.darkRes && this.lightRes == dynamic.lightRes;
            }

            public int hashCode() {
                return (Integer.hashCode(this.darkRes) * 31) + Integer.hashCode(this.lightRes);
            }

            public String toString() {
                return "Dynamic(darkRes=" + this.darkRes + ", lightRes=" + this.lightRes + ")";
            }
        }

        /* JADX INFO: renamed from: a */
        int getDefaultRes();
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$f */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$f;", "LN4/S;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "", "size", "", "privateBrowserOnboardingShouldBeShown", "<init>", "(Lcom/adguard/android/ui/fragment/HomeFragment;IZ)V", "g", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4680f extends AbstractC1350S<C4680f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int size;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$f$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16583e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f16584i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f16585j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, boolean z9, int i10) {
                super(3);
                this.f16583e = homeFragment;
                this.f16584i = z9;
                this.f16585j = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: d */
            public static final void m17678d(HomeFragment this$0, RecyclerAdapter.b assistant, UniversalViewHolder.a this_null, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this_null, "$this_null");
                this$0.m17551k0().m7880a(EventName2.HidePrivateBrowserStoryClick, this$0.mo9433c());
                this$0.m17551k0().m4919c0(Card.PrivateBrowser);
                assistant.m8639l(this_null);
            }

            /* JADX INFO: renamed from: e */
            public static final void m17679e(HomeFragment this$0, boolean z9, Context context, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17551k0().m7880a(EventName2.PrivateBrowserStoryClick, this$0.mo9433c());
                if (z9) {
                    Navigation2.m29032x(Navigation2.f32346a, context, PrivateBrowserOnboardingActivity.class, BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()), null, null, 0, 56, null);
                } else {
                    Navigation2.m29032x(Navigation2.f32346a, this$0.getActivity(), PrivateBrowserActivity.class, BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()), null, null, 524288, 24, null);
                }
            }

            /* JADX INFO: renamed from: c */
            public final void m17680c(final UniversalViewHolder.a aVar, View view, final RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                final Context context = view.getContext();
                int i10 = C7989e.f27463g2;
                ((TextView) view.findViewById(C7990f.f27990m9)).setText(FragmentExtensions.m23996e(this.f16583e, this.f16584i ? C7996l.f28596Bb : C7996l.f28553Ab, new Object[0], null, 4, null));
                ((ImageView) view.findViewById(C7990f.f27819X5)).setImageDrawable(ContextCompat.getDrawable(context, i10));
                View viewFindViewById = view.findViewById(C7990f.f27687L5);
                final HomeFragment homeFragment = this.f16583e;
                TextView textView = (TextView) viewFindViewById;
                Intrinsics3.m34264d(textView);
                VisibilityExtensions.m13036c(textView);
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.s
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4680f.a.m17678d(homeFragment, assistant, aVar, view2);
                    }
                });
                final HomeFragment homeFragment2 = this.f16583e;
                final boolean z9 = this.f16584i;
                view.setOnClickListener(new View.OnClickListener() { // from class: P1.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4680f.a.m17679e(homeFragment2, z9, context, view2);
                    }
                });
                view.getLayoutParams().width = this.f16585j;
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m17680c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$f$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$f;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4680f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f16586e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4680f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$f$c */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$f;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4680f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f16587e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4680f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C4680f(int i10, boolean z9) {
            super(C7991g.f28255T2, new a(HomeFragment.this, z9, i10), null, b.f16586e, c.f16587e, false, 36, null);
            this.size = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$g */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0006\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000fR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$g;", "LN4/S;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "", "size", "summaryRes", "drawableRes", "Lcom/adguard/android/model/Card;", "card", "Lkotlin/Function1;", "Le7/E;", "openStories", "<init>", "(Lcom/adguard/android/ui/fragment/HomeFragment;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V", "g", "I", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "Lcom/adguard/android/model/Card;", "k", "Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4681g extends AbstractC1350S<C4681g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int size;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final int summaryRes;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int drawableRes;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Card card;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Function1<Card, Unit> openStories;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ HomeFragment f16593l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$g$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16594e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f16595i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f16596j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f16597k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Card f16598l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Function1<Card, Unit> f16599m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(HomeFragment homeFragment, int i10, int i11, int i12, Card card, Function1<? super Card, Unit> function1) {
                super(3);
                this.f16594e = homeFragment;
                this.f16595i = i10;
                this.f16596j = i11;
                this.f16597k = i12;
                this.f16598l = card;
                this.f16599m = function1;
            }

            /* JADX INFO: renamed from: d */
            public static final void m17687d(Card card, HomeFragment this$0, RecyclerAdapter.b assistant, UniversalViewHolder.a this_null, View view) {
                Intrinsics3.m34267g(card, "$card");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this_null, "$this_null");
                EventName2 eventName2M18121a = HomeFragment2.m18121a(card, true);
                if (eventName2M18121a != null) {
                    this$0.m17551k0().m7880a(eventName2M18121a, this$0.mo9433c());
                }
                this$0.m17551k0().m4919c0(card);
                assistant.m8639l(this_null);
            }

            /* JADX INFO: renamed from: e */
            public static final void m17688e(Card card, HomeFragment this$0, Function1 openStories, View view) {
                Intrinsics3.m34267g(card, "$card");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(openStories, "$openStories");
                EventName2 eventName2M18121a = HomeFragment2.m18121a(card, false);
                if (eventName2M18121a != null) {
                    this$0.m17551k0().m7880a(eventName2M18121a, this$0.mo9433c());
                }
                this$0.m17551k0().m4896J0(card);
                openStories.invoke(card);
            }

            /* JADX INFO: renamed from: c */
            public final void m17689c(final UniversalViewHolder.a aVar, View view, final RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                Context context = view.getContext();
                ((TextView) view.findViewById(C7990f.f27990m9)).setText(FragmentExtensions.m23996e(this.f16594e, this.f16595i, new Object[0], null, 4, null));
                ((ImageView) view.findViewById(C7990f.f27819X5)).setImageDrawable(ContextCompat.getDrawable(context, this.f16596j));
                View viewFindViewById = view.findViewById(C7990f.f27687L5);
                final Card card = this.f16598l;
                final HomeFragment homeFragment = this.f16594e;
                TextView textView = (TextView) viewFindViewById;
                Intrinsics3.m34264d(textView);
                VisibilityExtensions.m13036c(textView);
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.u
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4681g.a.m17687d(card, homeFragment, assistant, aVar, view2);
                    }
                });
                final Card card2 = this.f16598l;
                final HomeFragment homeFragment2 = this.f16594e;
                final Function1<Card, Unit> function1 = this.f16599m;
                view.setOnClickListener(new View.OnClickListener() { // from class: P1.v
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4681g.a.m17688e(card2, homeFragment2, function1, view2);
                    }
                });
                view.getLayoutParams().width = this.f16597k;
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m17689c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$g$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$g;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4681g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Card f16600e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Card card) {
                super(1);
                this.f16600e = card;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4681g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.card == this.f16600e);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$g$c */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$g;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4681g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f16601e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f16601e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4681g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.summaryRes == this.f16601e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4681g(HomeFragment homeFragment, int i10, int i11, int i12, Card card, Function1<? super Card, Unit> openStories) {
            super(C7991g.f28255T2, new a(homeFragment, i11, i12, i10, card, openStories), null, new b(card), new c(i11), false, 36, null);
            Intrinsics3.m34267g(card, "card");
            Intrinsics3.m34267g(openStories, "openStories");
            this.f16593l = homeFragment;
            this.size = i10;
            this.summaryRes = i11;
            this.drawableRes = i12;
            this.card = card;
            this.openStories = openStories;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0018\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015JA\u0010\u001f\u001a\u00020\b*\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00172\b\b\u0001\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u001dH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001b\u0010\"\u001a\u00020\b*\u00020\u00162\u0006\u0010!\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\"\u0010#J\u0013\u0010%\u001a\u00020\b*\u00020$H\u0002¢\u0006\u0004\b%\u0010&J+\u0010)\u001a\u00020\b2\u0006\u0010'\u001a\u00020\u00192\u0006\u0010(\u001a\u00020\u00192\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b)\u0010*J'\u0010,\u001a\u00020\b2\u0006\u0010+\u001a\u00020\u00172\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010-R\u0016\u00100\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u00104\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u00106\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010/R\u0016\u00108\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u0010/R\u0016\u0010;\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:¨\u0006<"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$h;", "", "Landroid/view/View;", "view", "<init>", "(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V", "LI2/G$n;", "config", "Le7/E;", "y", "(LI2/G$n;)V", "LI2/G$l;", "integrationState", "w", "(LI2/G$l;)V", "", "privacyUrl", "sourceView", "z", "(Ljava/lang/String;Landroid/view/View;)V", "A", "(Landroid/view/View;)V", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;", "", "checked", "", "navigationId", "Landroid/os/Bundle;", "bundle", "Lkotlin/Function1;", "onCheckChanged", "r", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;ZILandroid/os/Bundle;Lkotlin/jvm/functions/Function1;)V", "highlighted", "o", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;Z)V", "Landroid/widget/ImageView;", "u", "(Landroid/widget/ImageView;)V", "parentId", "id", "p", "(IILandroid/os/Bundle;)V", "isChecked", "q", "(ZLI2/G$n;Landroid/view/View;)V", "a", "Lcom/adguard/mobile/multikit/common/ui/view/ConstructCheckBox;", "ads", "b", "stealth", "c", "annoyances", DateTokenConverter.CONVERTER_KEY, "dns", "e", "firewall", "f", "Landroid/widget/ImageView;", "integrationView", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4682h {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public ConstructCheckBox ads;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public ConstructCheckBox stealth;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public ConstructCheckBox annoyances;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public ConstructCheckBox dns;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public ConstructCheckBox firewall;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public ImageView integrationView;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ HomeFragment f16608g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f16609a;

            static {
                int[] iArr = new int[EnumC4675a.values().length];
                try {
                    iArr[EnumC4675a.Disabled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4675a.EnabledWithCollectiveWorkOrOnlyAdGuardVpnWork.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC4675a.EnabledWithoutCollectiveWork.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC4675a.Hidden.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f16609a = iArr;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16610e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<FilterWithMeta> f16611i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f16612j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f16613k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C4682h f16614l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$b$a */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HomeFragment f16615e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ List<FilterWithMeta> f16616i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f16617j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ C4682h f16618k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(HomeFragment homeFragment, List<? extends FilterWithMeta> list, boolean z9, C4682h c4682h) {
                    super(0);
                    this.f16615e = homeFragment;
                    this.f16616i = list;
                    this.f16617j = z9;
                    this.f16618k = c4682h;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    HomeViewModel homeViewModelM17551k0 = this.f16615e.m17551k0();
                    List<FilterWithMeta> list = this.f16616i;
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
                    }
                    homeViewModelM17551k0.m4937y0(arrayList);
                    this.f16615e.m17551k0().m4938z0(this.f16617j);
                    Animation.m29562l(Animation.f32811a, new View[]{this.f16618k.ads, this.f16618k.stealth, this.f16618k.annoyances, this.f16618k.dns, this.f16618k.integrationView, this.f16618k.firewall}, false, 0L, null, 14, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(HomeFragment homeFragment, List<? extends FilterWithMeta> list, View view, boolean z9, C4682h c4682h) {
                super(1);
                this.f16610e = homeFragment;
                this.f16611i = list;
                this.f16612j = view;
                this.f16613k = z9;
                this.f16614l = c4682h;
            }

            /* JADX INFO: renamed from: a */
            public final void m17719a(InterfaceC10177a<Unit> queueElementDoneHandler) {
                Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
                C0280c c0280c = new C0280c(this.f16610e.getActivity());
                String strMo1652i = this.f16610e.m17530g0().mo1652i();
                LocalizationManager localizationManagerM17532i0 = this.f16610e.m17532i0();
                HomeFragment homeFragment = this.f16610e;
                List<FilterWithMeta> list = this.f16611i;
                RelatedToAnnoyanceFiltersConsentExtensions4.m38293e(homeFragment, c0280c, list, strMo1652i, localizationManagerM17532i0, this.f16612j, (64 & 32) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.a.f40148e : null, (64 & 64) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.b.f40149e : queueElementDoneHandler, new a(homeFragment, list, this.f16613k, this.f16614l));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
                m17719a(interfaceC10177a);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$c */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeFragment f16620i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(HomeFragment homeFragment) {
                super(0);
                this.f16620i = homeFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C4682h.this.m17712p(C7990f.f27964k5, C7990f.f27875c4, BundleExtensions.m39803i(new Bundle(), this.f16620i.mo9433c()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$d */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/content/Context;", "a", "()Landroid/content/Context;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Context> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16621e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(HomeFragment homeFragment) {
                super(0);
                this.f16621e = homeFragment;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Context invoke() {
                Context context = this.f16621e.getContext();
                if (context == null) {
                    return null;
                }
                AdGuardVPNIntegrationSupport.f13745a.m15245a(context);
                return context;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$e */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/content/Context;", "a", "()Landroid/content/Context;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC10177a<Context> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16622e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(HomeFragment homeFragment) {
                super(0);
                this.f16622e = homeFragment;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Context invoke() {
                Context context = this.f16622e.getContext();
                if (context == null) {
                    return null;
                }
                AdGuardVPNIntegrationSupport.f13745a.m15245a(context);
                return context;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$f */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final f f16623e = new f();

            public f() {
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

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$g */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16624e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(HomeFragment homeFragment) {
                super(1);
                this.f16624e = homeFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m17722a(boolean z9) {
                this.f16624e.m17551k0().m4936x0(z9);
                this.f16624e.m17551k0().m7880a(z9 ? EventName2.EnableAdBlockingClick : EventName2.DisableAdBlockingClick, this.f16624e.mo9433c());
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m17722a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$h */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16625e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(HomeFragment homeFragment) {
                super(1);
                this.f16625e = homeFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m17723a(boolean z9) {
                this.f16625e.m17551k0().m4884A0(z9);
                this.f16625e.m17551k0().m7880a(z9 ? EventName2.EnableDnsProtectionClick : EventName2.DisableDnsProtectionClick, this.f16625e.mo9433c());
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m17723a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$i */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeViewModel.C11793n f16627i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HomeFragment f16628j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(HomeViewModel.C11793n c11793n, HomeFragment homeFragment) {
                super(1);
                this.f16627i = c11793n;
                this.f16628j = homeFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m17724a(boolean z9) {
                C4682h c4682h = C4682h.this;
                c4682h.m17713q(z9, this.f16627i, c4682h.annoyances);
                this.f16628j.m17551k0().m7880a(z9 ? EventName2.EnableAnnoyanceBlockingClick : EventName2.DisableAnnoyanceBlockingClick, this.f16628j.mo9433c());
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m17724a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$j */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16629e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f16630i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C4682h f16631j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(HomeFragment homeFragment, boolean z9, C4682h c4682h) {
                super(1);
                this.f16629e = homeFragment;
                this.f16630i = z9;
                this.f16631j = c4682h;
            }

            /* JADX INFO: renamed from: a */
            public final void m17725a(boolean z9) {
                this.f16629e.m17551k0().m7880a(z9 ? EventName2.EnableTrackingProtectionClick : EventName2.DisableTrackingProtectionClick, this.f16629e.mo9433c());
                if (this.f16630i) {
                    this.f16629e.m17551k0().m4894I0(z9);
                } else {
                    this.f16631j.stealth.setChecked(false);
                    Navigation2.m29032x(Navigation2.f32346a, this.f16629e.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f16629e.mo9433c()), null, null, 0, 56, null);
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m17725a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$k */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class k extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16632e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeViewModel.C11793n f16633i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C4682h f16634j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public k(HomeFragment homeFragment, HomeViewModel.C11793n c11793n, C4682h c4682h) {
                super(1);
                this.f16632e = homeFragment;
                this.f16633i = c11793n;
                this.f16634j = c4682h;
            }

            /* JADX INFO: renamed from: a */
            public final void m17726a(boolean z9) {
                this.f16632e.m17551k0().m7880a(z9 ? EventName2.EnableFirewallClick : EventName2.DisableFirewallClick, this.f16632e.mo9433c());
                if (this.f16633i.getUsageAccessGiven()) {
                    this.f16632e.m17551k0().m4885B0(z9);
                    return;
                }
                this.f16634j.firewall.setChecked(false);
                if (z9) {
                    this.f16634j.m17718z(this.f16633i.getPrivacyUrl(), this.f16634j.firewall);
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m17726a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$l */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class l extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16635e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FragmentActivity f16636i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f16637j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f16638k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ C4682h f16639l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$l$a */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C4682h f16640e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f16641i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C4682h c4682h, View view) {
                    super(0);
                    this.f16640e = c4682h;
                    this.f16641i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f16640e.m17710A(this.f16641i);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$l$b */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HomeFragment f16642e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(HomeFragment homeFragment) {
                    super(0);
                    this.f16642e = homeFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f16642e.m17551k0().m7881b(EventRefererPage.AllowAppUsageStatsAccessDialog, this.f16642e.mo9433c());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$l$c */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f16643e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(InterfaceC10177a<Unit> interfaceC10177a) {
                    super(0);
                    this.f16643e = interfaceC10177a;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f16643e.invoke();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public l(HomeFragment homeFragment, FragmentActivity fragmentActivity, View view, String str, C4682h c4682h) {
                super(1);
                this.f16635e = homeFragment;
                this.f16636i = fragmentActivity;
                this.f16637j = view;
                this.f16638k = str;
                this.f16639l = c4682h;
            }

            /* JADX INFO: renamed from: a */
            public final void m17727a(InterfaceC10177a<Unit> queueElementDoneHandler) {
                Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
                HomeFragment homeFragment = this.f16635e;
                FragmentActivity fragmentActivity = this.f16636i;
                View view = this.f16637j;
                RelatedToUsageAccessExtensions.m679c(homeFragment, fragmentActivity, view, this.f16638k, new a(this.f16639l, view), new b(this.f16635e), new c(queueElementDoneHandler));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
                m17727a(interfaceC10177a);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$m */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class m extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16644e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FragmentActivity f16645i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f16646j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$h$m$a */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f16647e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(InterfaceC10177a<Unit> interfaceC10177a) {
                    super(0);
                    this.f16647e = interfaceC10177a;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f16647e.invoke();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public m(HomeFragment homeFragment, FragmentActivity fragmentActivity, View view) {
                super(1);
                this.f16644e = homeFragment;
                this.f16645i = fragmentActivity;
                this.f16646j = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m17728a(InterfaceC10177a<Unit> queueElementDoneHandler) {
                Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
                RelatedToUsageAccessExtensions.m678b(this.f16644e, this.f16645i, this.f16646j, 0, 0, 0, new a(queueElementDoneHandler), 28, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
                m17728a(interfaceC10177a);
                return Unit.f31232a;
            }
        }

        public C4682h(HomeFragment homeFragment, View view) {
            Intrinsics3.m34267g(view, "view");
            this.f16608g = homeFragment;
            View viewFindViewById = view.findViewById(C7990f.f27649I0);
            Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
            this.ads = (ConstructCheckBox) viewFindViewById;
            View viewFindViewById2 = view.findViewById(C7990f.f27891d9);
            Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
            this.stealth = (ConstructCheckBox) viewFindViewById2;
            View viewFindViewById3 = view.findViewById(C7990f.f27688L6);
            Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
            this.annoyances = (ConstructCheckBox) viewFindViewById3;
            View viewFindViewById4 = view.findViewById(C7990f.f27918g3);
            Intrinsics3.m34266f(viewFindViewById4, "findViewById(...)");
            this.dns = (ConstructCheckBox) viewFindViewById4;
            View viewFindViewById5 = view.findViewById(C7990f.f27795V3);
            Intrinsics3.m34266f(viewFindViewById5, "findViewById(...)");
            this.firewall = (ConstructCheckBox) viewFindViewById5;
            View viewFindViewById6 = view.findViewById(C7990f.f27910f6);
            Intrinsics3.m34266f(viewFindViewById6, "findViewById(...)");
            this.integrationView = (ImageView) viewFindViewById6;
        }

        /* JADX INFO: renamed from: s */
        public static final void m17706s(Function1 onCheckChanged, CompoundButton compoundButton, boolean z9) {
            Intrinsics3.m34267g(onCheckChanged, "$onCheckChanged");
            Intrinsics3.m34267g(compoundButton, "<anonymous parameter 0>");
            onCheckChanged.invoke(Boolean.valueOf(z9));
        }

        /* JADX INFO: renamed from: t */
        public static final boolean m17707t(HomeFragment this$0, int i10, Bundle bundle, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(bundle, "$bundle");
            this$0.m14047s(new int[]{C7990f.f27964k5}, i10, bundle);
            return true;
        }

        /* JADX INFO: renamed from: v */
        public static final boolean m17708v(HomeFragment this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m14047s(new int[]{C7990f.f27964k5}, C7990f.f27875c4, BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()));
            return true;
        }

        /* JADX INFO: renamed from: x */
        public static final void m17709x(InterfaceC10177a onClickListener, View view) {
            Intrinsics3.m34267g(onClickListener, "$onClickListener");
            onClickListener.invoke();
        }

        /* JADX INFO: renamed from: A */
        public final void m17710A(View sourceView) {
            TaskAutomaticQueue taskAutomaticQueue;
            FragmentActivity activity = this.f16608g.getActivity();
            if (activity == null || (taskAutomaticQueue = this.f16608g.taskAutomaticQueue) == null) {
                return;
            }
            taskAutomaticQueue.m39955c(new m(this.f16608g, activity, sourceView));
        }

        /* JADX INFO: renamed from: o */
        public final void m17711o(ConstructCheckBox constructCheckBox, boolean z9) {
            constructCheckBox.setCompoundDrawablesRelativeWithIntrinsicBounds(z9 ? C7989e.f27346G3 : C7989e.f27341F3, 0, 0, 0);
        }

        /* JADX INFO: renamed from: p */
        public final void m17712p(int parentId, int id, Bundle bundle) {
            NavController navControllerM23994c = FragmentExtensions.m23994c(this.f16608g);
            if (navControllerM23994c != null) {
                navControllerM23994c.navigate(parentId);
            }
            NavController navControllerM23994c2 = FragmentExtensions.m23994c(this.f16608g);
            if (navControllerM23994c2 != null) {
                navControllerM23994c2.navigate(id, bundle, NavOptions.Builder.setPopUpTo$default(new NavOptions.Builder(), id, true, false, 4, (Object) null).build());
            }
        }

        /* JADX INFO: renamed from: q */
        public final void m17713q(boolean isChecked, HomeViewModel.C11793n config, View sourceView) {
            List<FilterWithMeta> listM4979c = config.m4979c();
            if (!isChecked || listM4979c.isEmpty()) {
                this.f16608g.m17551k0().m4938z0(isChecked);
                return;
            }
            TaskAutomaticQueue taskAutomaticQueue = this.f16608g.taskAutomaticQueue;
            if (taskAutomaticQueue != null) {
                taskAutomaticQueue.m39955c(new b(this.f16608g, listM4979c, sourceView, isChecked, this));
            }
        }

        /* JADX INFO: renamed from: r */
        public final void m17714r(ConstructCheckBox constructCheckBox, boolean z9, @IdRes final int i10, final Bundle bundle, final Function1<? super Boolean, Unit> function1) {
            CompoundButtonExtensions.m23979c(constructCheckBox, z9, false, new CompoundButton.OnCheckedChangeListener() { // from class: P1.y
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z10) {
                    HomeFragment.C4682h.m17706s(function1, compoundButton, z10);
                }
            }, 2, null);
            final HomeFragment homeFragment = this.f16608g;
            constructCheckBox.setOnLongClickListener(new View.OnLongClickListener() { // from class: P1.z
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return HomeFragment.C4682h.m17707t(homeFragment, i10, bundle, view);
                }
            });
            constructCheckBox.setEnabled(false);
        }

        /* JADX INFO: renamed from: u */
        public final void m17715u(ImageView imageView) {
            final HomeFragment homeFragment = this.f16608g;
            imageView.setOnLongClickListener(new View.OnLongClickListener() { // from class: P1.w
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view) {
                    return HomeFragment.C4682h.m17708v(homeFragment, view);
                }
            });
            imageView.setEnabled(false);
        }

        /* JADX INFO: renamed from: w */
        public final void m17716w(HomeViewModel.AbstractC11791l integrationState) {
            EnumC4675a enumC4675a;
            Tuples tuplesM27680a;
            Intrinsics3.m34267g(integrationState, "integrationState");
            if (Intrinsics3.m34262b(integrationState, HomeViewModel.AbstractC11791l.a.f3852a) || Intrinsics3.m34262b(integrationState, HomeViewModel.AbstractC11791l.b.f3853a) || Intrinsics3.m34262b(integrationState, HomeViewModel.AbstractC11791l.c.f3854a)) {
                enumC4675a = EnumC4675a.Disabled;
            } else if (Intrinsics3.m34262b(integrationState, HomeViewModel.AbstractC11791l.f.f3857a) || Intrinsics3.m34262b(integrationState, HomeViewModel.AbstractC11791l.g.f3858a) || Intrinsics3.m34262b(integrationState, HomeViewModel.AbstractC11791l.d.f3855a)) {
                enumC4675a = EnumC4675a.EnabledWithCollectiveWorkOrOnlyAdGuardVpnWork;
            } else if (Intrinsics3.m34262b(integrationState, HomeViewModel.AbstractC11791l.e.f3856a) || Intrinsics3.m34262b(integrationState, HomeViewModel.AbstractC11791l.h.f3859a)) {
                enumC4675a = EnumC4675a.EnabledWithoutCollectiveWork;
            } else {
                if (!Intrinsics3.m34262b(integrationState, HomeViewModel.AbstractC11791l.i.f3860a)) {
                    throw new NoWhenBranchMatchedException();
                }
                enumC4675a = EnumC4675a.Hidden;
            }
            int i10 = a.f16609a[enumC4675a.ordinal()];
            if (i10 == 1) {
                tuplesM27680a = Tuples3.m27680a(Integer.valueOf(C7989e.f27390Q), new c(this.f16608g));
                C4683i c4683i = this.f16608g.protectionsStatusViewsWrapper;
                if (c4683i != null) {
                    c4683i.m17747s(false);
                }
            } else if (i10 == 2) {
                tuplesM27680a = Tuples3.m27680a(Integer.valueOf(C7989e.f27394R), new d(this.f16608g));
                C4683i c4683i2 = this.f16608g.protectionsStatusViewsWrapper;
                if (c4683i2 != null) {
                    c4683i2.m17747s(true);
                }
            } else if (i10 == 3) {
                tuplesM27680a = Tuples3.m27680a(Integer.valueOf(C7989e.f27390Q), new e(this.f16608g));
                C4683i c4683i3 = this.f16608g.protectionsStatusViewsWrapper;
                if (c4683i3 != null) {
                    c4683i3.m17747s(false);
                }
            } else {
                if (i10 != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                tuplesM27680a = Tuples3.m27680a(null, f.f16623e);
                C4683i c4683i4 = this.f16608g.protectionsStatusViewsWrapper;
                if (c4683i4 != null) {
                    c4683i4.m17747s(false);
                }
            }
            Integer num = (Integer) tuplesM27680a.m27664a();
            final InterfaceC10177a interfaceC10177a = (InterfaceC10177a) tuplesM27680a.m27665b();
            if (num != null) {
                this.integrationView.setImageResource(num.intValue());
            } else {
                this.integrationView.setVisibility(8);
            }
            this.integrationView.setOnClickListener(new View.OnClickListener() { // from class: P1.x
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HomeFragment.C4682h.m17709x(interfaceC10177a, view);
                }
            });
        }

        /* JADX INFO: renamed from: y */
        public final void m17717y(HomeViewModel.C11793n config) {
            Intrinsics3.m34267g(config, "config");
            if (config.getAdBlockingVisible()) {
                m17714r(this.ads, config.getAdBlockingEnabled(), C7990f.f27863b4, BundleExtensions.m39803i(new Bundle(), this.f16608g.mo9433c()), new g(this.f16608g));
            } else {
                VisibilityExtensions.m13035b(this.ads, false, 1, null);
            }
            if (config.getDnsVisible()) {
                m17714r(this.dns, config.getDnsModuleEnabled(), C7990f.f28084v4, BundleExtensions.m39803i(new Bundle(), this.f16608g.mo9433c()), new h(this.f16608g));
            } else {
                VisibilityExtensions.m13035b(this.dns, false, 1, null);
            }
            if (config.getAnnoyancesVisible()) {
                m17714r(this.annoyances, config.getAnnoyancesBlockingEnabled(), C7990f.f27930h4, BundleExtensions.m39803i(new Bundle(), this.f16608g.mo9433c()), new i(config, this.f16608g));
            } else {
                VisibilityExtensions.m13035b(this.annoyances, false, 1, null);
            }
            m17715u(this.integrationView);
            FullFunctionalityStrategy fullFunctionalityStrategy = config.getFullFunctionalityStrategy();
            boolean z9 = fullFunctionalityStrategy != null && fullFunctionalityStrategy.getFullFunctionality();
            if (config.getStealthVisible()) {
                m17714r(this.stealth, config.getStealthModeEnabled() && z9, C7990f.f28107x5, BundleExtensions.m39803i(new Bundle(), this.f16608g.mo9433c()), new j(this.f16608g, z9, this));
                m17711o(this.stealth, config.getTrackingProtectionHighlighted());
            } else {
                VisibilityExtensions.m13035b(this.stealth, false, 1, null);
            }
            if (config.getFirewallVisible()) {
                m17714r(this.firewall, config.getUsageAccessGiven() ? config.getFirewallEnabled() : false, C7990f.f27686L4, BundleExtensions.m39803i(new Bundle(), this.f16608g.mo9433c()), new k(this.f16608g, config, this));
            } else {
                VisibilityExtensions.m13035b(this.firewall, false, 1, null);
            }
            ArrayList arrayList = new ArrayList();
            if (config.getAdBlockingVisible()) {
                arrayList.add(this.ads);
            }
            if (config.getStealthVisible()) {
                arrayList.add(this.stealth);
            }
            if (config.getAnnoyancesVisible()) {
                arrayList.add(this.annoyances);
            }
            if (config.getDnsVisible()) {
                arrayList.add(this.dns);
            }
            if (config.getFirewallVisible()) {
                arrayList.add(this.firewall);
            }
            if (config.getAdBlockingVisible()) {
                arrayList.add(this.integrationView);
            }
            if (!arrayList.isEmpty()) {
                Animation animation = Animation.f32811a;
                View[] viewArr = (View[]) arrayList.toArray(new View[0]);
                Animation.m29559h(animation, (View[]) Arrays.copyOf(viewArr, viewArr.length), true, 0L, 4, null);
            }
        }

        /* JADX INFO: renamed from: z */
        public final void m17718z(String privacyUrl, View sourceView) {
            TaskAutomaticQueue taskAutomaticQueue;
            FragmentActivity activity = this.f16608g.getActivity();
            if (activity == null || (taskAutomaticQueue = this.f16608g.taskAutomaticQueue) == null) {
                return;
            }
            taskAutomaticQueue.m39955c(new l(this.f16608g, activity, sourceView, privacyUrl, this));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ1\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001b\u0010\u0016\u001a\u00020\t*\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\rJ\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010#\u001a\u00020\u001b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\"\u0010*\u001a\u00020\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R$\u0010-\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u00101\u001a\u0004\u0018\u00010.8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00105\u001a\u0002028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R\u0014\u00108\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107R\u0014\u0010:\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u00107R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020<0;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010>R \u0010C\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\t0@8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u0010B¨\u0006D"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$i;", "", "Landroid/view/View;", "view", "<init>", "(Lcom/adguard/android/ui/fragment/HomeFragment;Landroid/view/View;)V", "LC5/a;", "LI2/G$m;", "protectionConfigurationHolder", "Le7/E;", "p", "(Landroid/view/View;LC5/a;)V", "w", "()V", "holder", "LJ5/a;", "Lcom/adguard/android/ui/fragment/HomeFragment$l;", "t", "(Landroid/view/View;LC5/a;)LJ5/a;", "Landroid/widget/TextView;", "", "show", "x", "(Landroid/widget/TextView;Z)V", "u", "Lcom/adguard/android/management/protection/PauseDuration;", "selectedDuration", "Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;", "sourceView", "v", "(Lcom/adguard/android/management/protection/PauseDuration;Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;)V", "a", "Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;", "n", "()Lcom/adguard/mobile/multikit/common/ui/view/AnimatedSwitch;", "mainSwitch", "b", "Z", "getCollectiveWorkWithAdGuardVpn", "()Z", "s", "(Z)V", "collectiveWorkWithAdGuardVpn", "c", "LJ5/a;", "stateBox", "LF2/e;", DateTokenConverter.CONVERTER_KEY, "LF2/e;", "pauseCountdownTicker", "Landroid/widget/ImageView;", "e", "Landroid/widget/ImageView;", "pauseStartButton", "f", "Landroid/widget/TextView;", "protectionStatus", "g", "protectionConfiguration", "", "", "h", "Ljava/util/List;", "easterEggPhrases", "Lkotlin/Function1;", IntegerTokenConverter.CONVERTER_KEY, "Lkotlin/jvm/functions/Function1;", "onCheckedChangeListener", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4683i {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final AnimatedSwitch mainSwitch;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public boolean collectiveWorkWithAdGuardVpn;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public StateBox<Object, EnumC4686l> stateBox;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public PauseCountdownTicker pauseCountdownTicker;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final ImageView pauseStartButton;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final TextView protectionStatus;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final TextView protectionConfiguration;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final List<Integer> easterEggPhrases;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final Function1<Boolean, Unit> onCheckedChangeListener;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HomeFragment f16657j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f16658a;

            /* JADX INFO: renamed from: b */
            public static final /* synthetic */ int[] f16659b;

            static {
                int[] iArr = new int[EnumC4686l.values().length];
                try {
                    iArr[EnumC4686l.Enabled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4686l.EnabledTrial.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC4686l.Initial.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC4686l.Enabling.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC4686l.PausedDueToSamsungPay.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC4686l.PausedDueToThirdPartyVpn.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EnumC4686l.Restarting.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[EnumC4686l.RestartingDueToAdBlockingEnabled.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[EnumC4686l.RestartingDueToAdBlockingDisabled.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[EnumC4686l.RestartingDueToTrackingProtectionEnabled.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[EnumC4686l.RestartingDueToTrackingProtectionDisabled.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[EnumC4686l.RestartingDueToAnnoyanceBlockingEnabled.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[EnumC4686l.RestartingDueToAnnoyanceBlockingDisabled.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[EnumC4686l.RestartingDueToDnsProtectionEnabled.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[EnumC4686l.RestartingDueToDnsProtectionDisabled.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[EnumC4686l.RestartingDueToFirewallEnabled.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[EnumC4686l.RestartingDueToFirewallDisabled.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[EnumC4686l.PausedTimer.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[EnumC4686l.Disabled.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[EnumC4686l.Paused.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                f16658a = iArr;
                int[] iArr2 = new int[StateInfo.d.values().length];
                try {
                    iArr2[StateInfo.d.Stopped.ordinal()] = 1;
                } catch (NoSuchFieldError unused21) {
                }
                try {
                    iArr2[StateInfo.d.Paused.ordinal()] = 2;
                } catch (NoSuchFieldError unused22) {
                }
                try {
                    iArr2[StateInfo.d.Starting.ordinal()] = 3;
                } catch (NoSuchFieldError unused23) {
                }
                f16659b = iArr2;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16660e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C4683i f16661i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HomeFragment homeFragment, C4683i c4683i) {
                super(1);
                this.f16660e = homeFragment;
                this.f16661i = c4683i;
            }

            /* JADX INFO: renamed from: a */
            public final void m17753a(boolean z9) {
                if (!z9) {
                    this.f16660e.m17551k0().m7880a(EventName2.ProtectionDisableClick, this.f16660e.mo9433c());
                    this.f16660e.m17551k0().m4902M0();
                } else {
                    HomeViewModel homeViewModelM17551k0 = this.f16660e.m17551k0();
                    StateBox stateBox = this.f16661i.stateBox;
                    homeViewModelM17551k0.m7880a((stateBox != null ? (EnumC4686l) stateBox.m6854b() : null) == EnumC4686l.PausedTimer ? EventName2.PauseCancelClick : EventName2.ProtectionEnableClick, this.f16660e.mo9433c());
                    this.f16660e.m17551k0().m4900L0();
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m17753a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$c */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Object, Unit> {
            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public static final void m17755b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.D
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.c.m17755b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28726Ec);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f30511uc);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$d */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Object, Unit> {
            public d() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17757b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.E
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.d.m17757b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28726Ec);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f29910gc);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$e */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<Object, Unit> {
            public e() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17759b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.F
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.e.m17759b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28726Ec);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f29867fc);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$f */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function1<Object, Unit> {
            public f() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17761b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.G
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.f.m17761b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28726Ec);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f30640xc);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$g */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements Function1<Object, Unit> {
            public g() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17763b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.H
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.g.m17763b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28726Ec);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f30597wc);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$h */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements Function1<Object, Unit> {
            public h() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17765b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.I
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.h.m17765b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28726Ec);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f29996ic);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$i */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements Function1<Object, Unit> {
            public i() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17767b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.J
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.i.m17767b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28726Ec);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f29953hc);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$j */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements Function1<Object, Unit> {
            public j() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17769b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.K
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.j.m17769b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28726Ec);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f30081kc);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$k */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class k extends Lambda implements Function1<Object, Unit> {
            public k() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17771b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.L
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.k.m17771b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28726Ec);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f30038jc);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$l */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class l extends Lambda implements Function1<Object, Unit> {
            public l() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17773b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.M
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.l.m17773b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f30339qc);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$m */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class m extends Lambda implements Function1<Object, Unit> {
            public m() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                C4683i.this.getMainSwitch().setAlpha(0.0f);
                C4683i.this.protectionStatus.setAlpha(0.0f);
                C4683i.this.protectionConfiguration.setAlpha(0.0f);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$n */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class n extends Lambda implements Function1<Object, Unit> {
            public n() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17775b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.O
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.n.m17775b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                C4683i.this.protectionConfiguration.setText(C7996l.f30296pc);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$o */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class o extends Lambda implements Function1<Object, Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeFragment f16675i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(HomeFragment homeFragment) {
                super(1);
                this.f16675i = homeFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17777b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.N
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.o.m17777b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28554Ac);
                C4683i.this.m17747s(false);
                C4683i.this.protectionConfiguration.setText(C7996l.f30382rc);
                C4683i.this.getMainSwitch().m24160u(SwitchState.c.f36981a, C4683i.this.onCheckedChangeListener);
                this.f16675i.m17551k0().m4930r0();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$p */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class p extends Lambda implements Function1<Object, Unit> {
            public p() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17779b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.P
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.p.m17779b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28769Fc);
                C4683i.this.protectionConfiguration.setText(C7996l.f30554vc);
                C4683i.this.getMainSwitch().m24160u(C4683i.this.getMainSwitch().isChecked() ? SwitchState.e.f36993a : SwitchState.d.f36987a, C4683i.this.onCheckedChangeListener);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$q */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class q extends Lambda implements Function1<Object, Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<HomeViewModel.C11792m> f16678i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HomeFragment f16679j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(Holder<HomeViewModel.C11792m> holder, HomeFragment homeFragment) {
                super(1);
                this.f16678i = holder;
                this.f16679j = homeFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17781b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.Q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.q.m17781b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27428Z1);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28597Bc);
                C4683i c4683i2 = C4683i.this;
                c4683i2.m17752x(c4683i2.protectionConfiguration, this.f16678i.m1361a().getShowHomeBasicLevelText());
                C4683i.this.getMainSwitch().m24160u(SwitchState.e.f36993a, C4683i.this.onCheckedChangeListener);
                this.f16679j.m17551k0().m4930r0();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$r */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class r extends Lambda implements Function1<Object, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<HomeViewModel.C11792m> f16680e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f16681i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C4683i f16682j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ HomeFragment f16683k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$r$a */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HomeFragment f16684e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(HomeFragment homeFragment) {
                    super(0);
                    this.f16684e = homeFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f16684e.m17555o0();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public r(Holder<HomeViewModel.C11792m> holder, View view, C4683i c4683i, HomeFragment homeFragment) {
                super(1);
                this.f16680e = holder;
                this.f16681i = view;
                this.f16682j = c4683i;
                this.f16683k = homeFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17783b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Integer trialDaysBeforeExpiration;
                Intrinsics3.m34267g(it, "it");
                HomeViewModel.AbstractC11794o trialStatus = this.f16680e.m1361a().getTrialStatus();
                HomeViewModel.AbstractC11794o.b bVar = trialStatus instanceof HomeViewModel.AbstractC11794o.b ? (HomeViewModel.AbstractC11794o.b) trialStatus : null;
                if (bVar == null || (trialDaysBeforeExpiration = bVar.getTrialDaysBeforeExpiration()) == null) {
                    return;
                }
                int iIntValue = trialDaysBeforeExpiration.intValue();
                Context context = this.f16681i.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27299t), false);
                this.f16682j.m17751w();
                TextView textView = this.f16682j.protectionConfiguration;
                final C4683i c4683i = this.f16682j;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.S
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.r.m17783b(c4683i, view);
                    }
                });
                this.f16682j.pauseStartButton.setImageResource(C7989e.f27428Z1);
                Animation.m29559h(Animation.f32811a, new View[]{this.f16682j.getMainSwitch(), this.f16682j.protectionStatus, this.f16682j.protectionConfiguration, this.f16682j.pauseStartButton}, false, 0L, 6, null);
                this.f16682j.protectionStatus.setText(C7996l.f28597Bc);
                TextView textView2 = this.f16682j.protectionConfiguration;
                Context context2 = this.f16681i.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                textView2.setText(StringExtensions4.m40390d(context2, C7994j.f28511e, iIntValue, C7996l.f29554Y3, trialDaysBeforeExpiration, strM40367c, "showPromoActivity"));
                this.f16682j.protectionConfiguration.setMovementMethod(new CustomizableLinkMovementMethod(this.f16681i, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showPromoActivity", new a(this.f16683k))}));
                this.f16682j.getMainSwitch().m24160u(SwitchState.e.f36993a, this.f16682j.onCheckedChangeListener);
                this.f16683k.m17551k0().m4930r0();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$s */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class s extends Lambda implements Function1<Object, Unit> {
            public s() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17785b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.T
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.s.m17785b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28640Cc);
                C4683i.this.protectionConfiguration.setText(C7996l.f30382rc);
                C4683i.this.getMainSwitch().m24160u(SwitchState.c.f36981a, C4683i.this.onCheckedChangeListener);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$t */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class t extends Lambda implements Function1<Object, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<HomeViewModel.C11792m> f16686e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C4683i f16687i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f16688j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ HomeFragment f16689k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$t$a */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "remaining", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<String, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ C4683i f16690e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f16691i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f16692j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(C4683i c4683i, View view, String str) {
                    super(1);
                    this.f16690e = c4683i;
                    this.f16691i = view;
                    this.f16692j = str;
                }

                /* JADX INFO: renamed from: a */
                public final void m17788a(String remaining) {
                    Intrinsics3.m34267g(remaining, "remaining");
                    TextView textView = this.f16690e.protectionConfiguration;
                    Context context = this.f16691i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    int i10 = C7996l.f30468tc;
                    textView.setText(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f16692j, remaining}, 2)), 63));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m17788a(str);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(Holder<HomeViewModel.C11792m> holder, C4683i c4683i, View view, HomeFragment homeFragment) {
                super(1);
                this.f16686e = holder;
                this.f16687i = c4683i;
                this.f16688j = view;
                this.f16689k = homeFragment;
            }

            /* JADX INFO: renamed from: b */
            public static final void m17787b(HomeFragment this$0, C4683i this$1, StateInfo.c.Timer state, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(this$1, "this$1");
                Intrinsics3.m34267g(state, "$state");
                if (this$0.m17551k0().m4912V()) {
                    this$1.m17750v(state.getDuration(), this$1.getMainSwitch());
                } else {
                    this$1.m17749u();
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                StateInfo.c pauseReason = this.f16686e.m1361a().getStateInfo().getPauseReason();
                final StateInfo.c.Timer timer = pauseReason instanceof StateInfo.c.Timer ? (StateInfo.c.Timer) pauseReason : null;
                if (timer == null) {
                    return;
                }
                this.f16687i.m17751w();
                TextView textView = this.f16687i.protectionConfiguration;
                final HomeFragment homeFragment = this.f16689k;
                final C4683i c4683i = this.f16687i;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.U
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.t.m17787b(homeFragment, c4683i, timer, view);
                    }
                });
                this.f16687i.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{this.f16687i.getMainSwitch(), this.f16687i.protectionStatus, this.f16687i.protectionConfiguration, this.f16687i.pauseStartButton}, false, 0L, 6, null);
                this.f16687i.protectionStatus.setText(C7996l.f28683Dc);
                this.f16687i.getMainSwitch().m24160u(SwitchState.f.f36999a, this.f16687i.onCheckedChangeListener);
                Context context = this.f16688j.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                this.f16687i.pauseCountdownTicker = new PauseCountdownTicker(new a(this.f16687i, this.f16688j, ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27271E), false)));
                PauseCountdownTicker pauseCountdownTicker = this.f16687i.pauseCountdownTicker;
                if (pauseCountdownTicker != null) {
                    pauseCountdownTicker.m3116e(timer.getDeadlineMillis());
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$u */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class u extends Lambda implements Function1<Object, Unit> {
            public u() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17790b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.V
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.u.m17790b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28640Cc);
                C4683i.this.protectionConfiguration.setText(C7996l.f30683yc);
                C4683i.this.getMainSwitch().m24160u(SwitchState.c.f36981a, C4683i.this.onCheckedChangeListener);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$v */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class v extends Lambda implements Function1<Object, Unit> {
            public v() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: b */
            public static final void m17792b(C4683i this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17749u();
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                invoke2(obj);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Object it) {
                Intrinsics3.m34267g(it, "it");
                C4683i.this.m17751w();
                TextView textView = C4683i.this.protectionConfiguration;
                final C4683i c4683i = C4683i.this;
                textView.setOnClickListener(new View.OnClickListener() { // from class: P1.W
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HomeFragment.C4683i.v.m17792b(c4683i, view);
                    }
                });
                C4683i.this.pauseStartButton.setImageResource(C7989e.f27433a2);
                Animation.m29559h(Animation.f32811a, new View[]{C4683i.this.getMainSwitch(), C4683i.this.protectionStatus, C4683i.this.protectionConfiguration, C4683i.this.pauseStartButton}, false, 0L, 6, null);
                C4683i.this.protectionStatus.setText(C7996l.f28640Cc);
                C4683i.this.protectionConfiguration.setText(C7996l.f30726zc);
                C4683i.this.getMainSwitch().m24160u(SwitchState.c.f36981a, C4683i.this.onCheckedChangeListener);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$w */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/management/protection/PauseDuration;", "Le7/E;", "b", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class w extends Lambda implements Function1<SingleChoiceDialogPackager<PauseDuration>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ PauseDuration f16695e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeFragment f16696i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$w$a */
            /* JADX INFO: compiled from: HomeFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/management/protection/PauseDuration;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Recycler3<PauseDuration>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ PauseDuration f16697e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HomeFragment f16698i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$w$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "constructRTI", "Lcom/adguard/android/management/protection/PauseDuration;", "duration", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/management/protection/PauseDuration;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11133a extends Lambda implements Function2<ConstructRTI, PauseDuration, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11133a f16699e = new C11133a();

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$w$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HomeFragment.kt */
                    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                    public /* synthetic */ class C11134a {

                        /* JADX INFO: renamed from: a */
                        public static final /* synthetic */ int[] f16700a;

                        static {
                            int[] iArr = new int[PauseDuration.values().length];
                            try {
                                iArr[PauseDuration.Seconds_30.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[PauseDuration.Minutes_2.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[PauseDuration.Minutes_5.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            f16700a = iArr;
                        }
                    }

                    public C11133a() {
                        super(2);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m17797a(ConstructRTI constructRTI, PauseDuration duration) {
                        int i10;
                        Intrinsics3.m34267g(constructRTI, "constructRTI");
                        Intrinsics3.m34267g(duration, "duration");
                        int i11 = C11134a.f16700a[duration.ordinal()];
                        if (i11 == 1) {
                            i10 = C7996l.f29525Xb;
                        } else if (i11 == 2) {
                            i10 = C7996l.f29483Wb;
                        } else {
                            if (i11 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            i10 = C7996l.f29567Yb;
                        }
                        constructRTI.setMiddleTitle(i10);
                    }

                    @Override // p568kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, PauseDuration pauseDuration) {
                        m17797a(constructRTI, pauseDuration);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$w$a$b */
                /* JADX INFO: compiled from: HomeFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/management/protection/PauseDuration;", "duration", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/management/protection/PauseDuration;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function2<PauseDuration, Dialog, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ HomeFragment f16701e;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$w$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: HomeFragment.kt */
                    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                    public /* synthetic */ class C11135a {

                        /* JADX INFO: renamed from: a */
                        public static final /* synthetic */ int[] f16702a;

                        static {
                            int[] iArr = new int[PauseDuration.values().length];
                            try {
                                iArr[PauseDuration.Seconds_30.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[PauseDuration.Minutes_2.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            try {
                                iArr[PauseDuration.Minutes_5.ordinal()] = 3;
                            } catch (NoSuchFieldError unused3) {
                            }
                            f16702a = iArr;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(HomeFragment homeFragment) {
                        super(2);
                        this.f16701e = homeFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m17798a(PauseDuration duration, Dialog dialog) {
                        EventName2 eventName2;
                        Intrinsics3.m34267g(duration, "duration");
                        Intrinsics3.m34267g(dialog, "dialog");
                        HomeViewModel homeViewModelM17551k0 = this.f16701e.m17551k0();
                        int i10 = C11135a.f16702a[duration.ordinal()];
                        if (i10 == 1) {
                            eventName2 = EventName2.PauseDuration30sClick;
                        } else if (i10 == 2) {
                            eventName2 = EventName2.PauseDuration2mClick;
                        } else {
                            if (i10 != 3) {
                                throw new NoWhenBranchMatchedException();
                            }
                            eventName2 = EventName2.PauseDuration5mClick;
                        }
                        homeViewModelM17551k0.m7880a(eventName2, EventRefererPage.PauseDurationModal);
                        this.f16701e.m17551k0().m4890G0(duration);
                        this.f16701e.m17551k0().m4924k0();
                        dialog.dismiss();
                    }

                    @Override // p568kotlin.jvm.functions.Function2
                    /* JADX INFO: renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo40893invoke(PauseDuration pauseDuration, Dialog dialog) {
                        m17798a(pauseDuration, dialog);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(PauseDuration pauseDuration, HomeFragment homeFragment) {
                    super(1);
                    this.f16697e = pauseDuration;
                    this.f16698i = homeFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m17796a(Recycler3<PauseDuration> recycler) {
                    Intrinsics3.m34267g(recycler, "$this$recycler");
                    recycler.m1801f(PauseDuration.getEntries());
                    recycler.m1800e(this.f16697e);
                    recycler.m1798c(C11133a.f16699e);
                    recycler.m1799d(new b(this.f16698i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Recycler3<PauseDuration> recycler3) {
                    m17796a(recycler3);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public w(PauseDuration pauseDuration, HomeFragment homeFragment) {
                super(1);
                this.f16695e = pauseDuration;
                this.f16696i = homeFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m17794c(HomeFragment this$0, Dialog it) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(it, "it");
                this$0.m17551k0().m7881b(EventRefererPage.PauseDurationModal, this$0.mo9433c());
            }

            /* JADX INFO: renamed from: b */
            public final void m17795b(SingleChoiceDialogPackager<PauseDuration> singleChoiceDialog) {
                Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
                singleChoiceDialog.getTitle().m29804h(C7996l.f29609Zb);
                singleChoiceDialog.m1356A(new a(this.f16695e, this.f16696i));
                final HomeFragment homeFragment = this.f16696i;
                singleChoiceDialog.m1290x(new DialogInterface.f() { // from class: P1.X
                    @Override // p539y4.DialogInterface.f
                    /* JADX INFO: renamed from: a */
                    public final void mo700a(DialogInterface dialogInterface) {
                        HomeFragment.C4683i.w.m17794c(homeFragment, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<PauseDuration> singleChoiceDialogPackager) {
                m17795b(singleChoiceDialogPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$i$x */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class x extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16703e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TextView f16704i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public x(HomeFragment homeFragment, TextView textView) {
                super(0);
                this.f16703e = homeFragment;
                this.f16704i = textView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16703e.m17551k0().m7880a(EventName2.HomeScreenProtectionLevel, EventRefererPage.HomeScreen);
                Navigation2.m29032x(Navigation2.f32346a, this.f16704i.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f16703e.mo9433c()), null, null, 0, 56, null);
            }
        }

        public C4683i(final HomeFragment homeFragment, View view) {
            Intrinsics3.m34267g(view, "view");
            this.f16657j = homeFragment;
            View viewFindViewById = view.findViewById(C7990f.f27567A6);
            AnimatedSwitch animatedSwitch = (AnimatedSwitch) viewFindViewById;
            Intrinsics3.m34264d(animatedSwitch);
            Map mapM28281k = Maps2.m28281k(Tuples3.m27680a(CompositionSlot.Default, new LottieCompositionSpec(C7995k.f28521d, C7995k.f28520c)), Tuples3.m27680a(CompositionSlot.Pause, new LottieCompositionSpec(C7995k.f28523f, C7995k.f28522e)));
            Context context = animatedSwitch.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int iM40365a = ColorExtensions.m40365a(context, C7986b.f27290k);
            Context context2 = animatedSwitch.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            int iM40365a2 = ColorExtensions.m40365a(context2, C7986b.f27289j);
            Context context3 = animatedSwitch.getContext();
            Intrinsics3.m34266f(context3, "getContext(...)");
            AnimatedSwitch.m24148x(animatedSwitch, mapM28281k, new SwitchColorScheme(iM40365a, iM40365a2, ColorExtensions.m40365a(context3, C7986b.f27288i)), Maps2.m28281k(Tuples3.m27680a(TalkbackSlot.On, animatedSwitch.getContext().getString(C7996l.f29399Ub)), Tuples3.m27680a(TalkbackSlot.Off, animatedSwitch.getContext().getString(C7996l.f29357Tb)), Tuples3.m27680a(TalkbackSlot.Paused, animatedSwitch.getContext().getString(C7996l.f29441Vb))), null, null, SwitchAnimationStrategy.a.f36974e, 24, null);
            Intrinsics3.m34266f(viewFindViewById, "apply(...)");
            this.mainSwitch = animatedSwitch;
            View viewFindViewById2 = view.findViewById(C7990f.f28021p7);
            ImageView imageView = (ImageView) viewFindViewById2;
            if (homeFragment.m17551k0().m4912V()) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: P1.A
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4683i.m17742o(this.f7998e, homeFragment, view2);
                    }
                });
            } else {
                Intrinsics3.m34264d(imageView);
                VisibilityExtensions.m13035b(imageView, false, 1, null);
            }
            Intrinsics3.m34266f(viewFindViewById2, "apply(...)");
            this.pauseStartButton = imageView;
            View viewFindViewById3 = view.findViewById(C7990f.f27623F7);
            TextView textView = (TextView) viewFindViewById3;
            textView.setOnClickListener(new View.OnClickListener() { // from class: P1.B
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HomeFragment.C4683i.m17744r(this.f8001e, view2);
                }
            });
            Intrinsics3.m34266f(viewFindViewById3, "apply(...)");
            this.protectionStatus = textView;
            View viewFindViewById4 = view.findViewById(C7990f.f27579B7);
            TextView textView2 = (TextView) viewFindViewById4;
            textView2.setOnClickListener(new View.OnClickListener() { // from class: P1.C
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    HomeFragment.C4683i.m17743q(this.f8003e, view2);
                }
            });
            Intrinsics3.m34266f(viewFindViewById4, "apply(...)");
            this.protectionConfiguration = textView2;
            this.easterEggPhrases = Collections4.m28627p(Integer.valueOf(C7996l.f30124lc), Integer.valueOf(C7996l.f30167mc), Integer.valueOf(C7996l.f30210nc), Integer.valueOf(C7996l.f30253oc));
            this.onCheckedChangeListener = new b(homeFragment, this);
        }

        /* JADX INFO: renamed from: o */
        public static final void m17742o(C4683i this$0, HomeFragment this$1, View view) {
            EnumC4686l enumC4686l;
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(this$1, "this$1");
            StateBox<Object, EnumC4686l> stateBox = this$0.stateBox;
            if (stateBox == null || (enumC4686l = (EnumC4686l) stateBox.m6854b()) == null) {
                return;
            }
            switch (a.f16658a[enumC4686l.ordinal()]) {
                case 1:
                case 2:
                    this$1.m17551k0().m7880a(EventName2.PauseProtectionClick, this$1.mo9433c());
                    this$1.m17551k0().m4924k0();
                    break;
                case 3:
                    this$1.m17551k0().m4900L0();
                    break;
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                    this$1.m17551k0().m7880a(EventName2.ResumeProtectionClick, this$1.mo9433c());
                    this$1.m17551k0().m4900L0();
                    break;
            }
        }

        /* JADX INFO: renamed from: q */
        public static final void m17743q(C4683i this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m17749u();
        }

        /* JADX INFO: renamed from: r */
        public static final void m17744r(C4683i this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m17749u();
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final AnimatedSwitch getMainSwitch() {
            return this.mainSwitch;
        }

        /* JADX INFO: renamed from: p */
        public final void m17746p(View view, Holder<HomeViewModel.C11792m> protectionConfigurationHolder) {
            Intrinsics3.m34267g(view, "view");
            Intrinsics3.m34267g(protectionConfigurationHolder, "protectionConfigurationHolder");
            if (this.stateBox == null) {
                this.stateBox = m17748t(view, protectionConfigurationHolder);
            }
            HomeViewModel.C11792m c11792mM1361a = protectionConfigurationHolder.m1361a();
            StateBox<Object, EnumC4686l> stateBox = this.stateBox;
            if (stateBox != null) {
                HomeViewModel.AbstractC11786f applyingChangesReason = c11792mM1361a.getApplyingChangesReason();
                if (applyingChangesReason instanceof HomeViewModel.AbstractC11786f.b) {
                    HomeViewModel.AbstractC11786f.b.a pretendReason = ((HomeViewModel.AbstractC11786f.b) c11792mM1361a.getApplyingChangesReason()).getPretendReason();
                    if (pretendReason instanceof HomeViewModel.AbstractC11786f.b.a.C10906a) {
                        stateBox.m6853a(pretendReason.getEnabling() ? EnumC4686l.RestartingDueToAdBlockingEnabled : EnumC4686l.RestartingDueToAdBlockingDisabled);
                        return;
                    }
                    if (pretendReason instanceof HomeViewModel.AbstractC11786f.b.a.C10907b) {
                        stateBox.m6853a(pretendReason.getEnabling() ? EnumC4686l.RestartingDueToAnnoyanceBlockingEnabled : EnumC4686l.RestartingDueToAnnoyanceBlockingDisabled);
                        return;
                    }
                    if (pretendReason instanceof HomeViewModel.AbstractC11786f.b.a.c) {
                        stateBox.m6853a(pretendReason.getEnabling() ? EnumC4686l.RestartingDueToDnsProtectionEnabled : EnumC4686l.RestartingDueToDnsProtectionDisabled);
                        return;
                    } else if (pretendReason instanceof HomeViewModel.AbstractC11786f.b.a.e) {
                        stateBox.m6853a(pretendReason.getEnabling() ? EnumC4686l.RestartingDueToTrackingProtectionEnabled : EnumC4686l.RestartingDueToTrackingProtectionDisabled);
                        return;
                    } else {
                        if (!(pretendReason instanceof HomeViewModel.AbstractC11786f.b.a.d)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        stateBox.m6853a(pretendReason.getEnabling() ? EnumC4686l.RestartingDueToFirewallEnabled : EnumC4686l.RestartingDueToFirewallDisabled);
                        return;
                    }
                }
                if (Intrinsics3.m34262b(applyingChangesReason, HomeViewModel.AbstractC11786f.c.f3819a)) {
                    if (stateBox.m6854b() == EnumC4686l.Disabled || stateBox.m6854b() == EnumC4686l.Enabling || stateBox.m6854b() == EnumC4686l.Enabled || stateBox.m6854b() == EnumC4686l.EnabledTrial) {
                        stateBox.m6853a(EnumC4686l.Restarting);
                        return;
                    }
                    return;
                }
                if (!Intrinsics3.m34262b(applyingChangesReason, HomeViewModel.AbstractC11786f.a.f3816a)) {
                    throw new NoWhenBranchMatchedException();
                }
                int i10 = a.f16659b[c11792mM1361a.getStateInfo().getState().ordinal()];
                if (i10 == 1) {
                    stateBox.m6853a(EnumC4686l.Disabled);
                    return;
                }
                if (i10 != 2) {
                    if (i10 == 3) {
                        stateBox.m6853a(EnumC4686l.Enabling);
                        return;
                    }
                    HomeViewModel.AbstractC11794o trialStatus = c11792mM1361a.getTrialStatus();
                    if (trialStatus instanceof HomeViewModel.AbstractC11794o.a) {
                        stateBox.m6853a(EnumC4686l.Enabled);
                        return;
                    } else {
                        if (!(trialStatus instanceof HomeViewModel.AbstractC11794o.b)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        stateBox.m6853a(EnumC4686l.EnabledTrial);
                        return;
                    }
                }
                StateInfo.c pauseReason = c11792mM1361a.getStateInfo().getPauseReason();
                if (pauseReason instanceof StateInfo.c.Timer) {
                    stateBox.m6855c(EnumC4686l.PausedTimer);
                    return;
                }
                if (pauseReason instanceof StateInfo.c.C10981c) {
                    stateBox.m6853a(EnumC4686l.PausedDueToThirdPartyVpn);
                    return;
                }
                if (pauseReason instanceof StateInfo.c.d) {
                    stateBox.m6853a(EnumC4686l.PausedDueToSamsungPay);
                    return;
                }
                if (pauseReason instanceof StateInfo.c.b) {
                    stateBox.m6853a(EnumC4686l.Paused);
                } else if (pauseReason instanceof StateInfo.c.a) {
                    stateBox.m6853a(EnumC4686l.Paused);
                } else {
                    if (pauseReason != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    stateBox.m6853a(EnumC4686l.Paused);
                }
            }
        }

        /* JADX INFO: renamed from: s */
        public final void m17747s(boolean z9) {
            this.collectiveWorkWithAdGuardVpn = z9;
        }

        /* JADX INFO: renamed from: t */
        public final StateBox<Object, EnumC4686l> m17748t(View view, Holder<HomeViewModel.C11792m> holder) {
            StateBoxBuilder stateBoxBuilder = new StateBoxBuilder(new Object());
            EnumC4686l enumC4686l = EnumC4686l.Initial;
            return stateBoxBuilder.m6856a(enumC4686l, new m()).m6856a(EnumC4686l.Disabled, new o(this.f16657j)).m6856a(EnumC4686l.Enabling, new p()).m6856a(EnumC4686l.Enabled, new q(holder, this.f16657j)).m6856a(EnumC4686l.EnabledTrial, new r(holder, view, this, this.f16657j)).m6856a(EnumC4686l.Paused, new s()).m6856a(EnumC4686l.PausedTimer, new t(holder, this, view, this.f16657j)).m6856a(EnumC4686l.PausedDueToSamsungPay, new u()).m6856a(EnumC4686l.PausedDueToThirdPartyVpn, new v()).m6856a(EnumC4686l.Restarting, new c()).m6856a(EnumC4686l.RestartingDueToAdBlockingEnabled, new d()).m6856a(EnumC4686l.RestartingDueToAdBlockingDisabled, new e()).m6856a(EnumC4686l.RestartingDueToTrackingProtectionEnabled, new f()).m6856a(EnumC4686l.RestartingDueToTrackingProtectionDisabled, new g()).m6856a(EnumC4686l.RestartingDueToAnnoyanceBlockingEnabled, new h()).m6856a(EnumC4686l.RestartingDueToAnnoyanceBlockingDisabled, new i()).m6856a(EnumC4686l.RestartingDueToDnsProtectionEnabled, new j()).m6856a(EnumC4686l.RestartingDueToDnsProtectionDisabled, new k()).m6856a(EnumC4686l.RestartingDueToFirewallEnabled, new l()).m6856a(EnumC4686l.RestartingDueToFirewallDisabled, new n()).m6858c(enumC4686l);
        }

        /* JADX INFO: renamed from: u */
        public final void m17749u() {
            HomeViewModel.C11792m c11792mM1361a;
            StateBox<Object, EnumC4686l> stateBox = this.stateBox;
            if ((stateBox != null ? (EnumC4686l) stateBox.m6854b() : null) != EnumC4686l.Enabled) {
                return;
            }
            Holder<HomeViewModel.C11792m> value = this.f16657j.m17551k0().m4914X().getValue();
            if (value == null || (c11792mM1361a = value.m1361a()) == null || !c11792mM1361a.getShowHomeBasicLevelText()) {
                this.protectionConfiguration.setText(((Number) _Collections.m28176J0(this.easterEggPhrases, Random3.INSTANCE)).intValue());
            }
        }

        /* JADX INFO: renamed from: v */
        public final void m17750v(PauseDuration selectedDuration, AnimatedSwitch sourceView) {
            FragmentActivity activity = this.f16657j.getActivity();
            if (activity == null) {
                return;
            }
            SingleChoiceDialogPackager2.m1359b(activity, "Pause duration dialog", null, sourceView, new w(selectedDuration, this.f16657j), 4, null);
        }

        /* JADX INFO: renamed from: w */
        public final void m17751w() {
            PauseCountdownTicker pauseCountdownTicker = this.pauseCountdownTicker;
            if (pauseCountdownTicker != null) {
                pauseCountdownTicker.m3117f();
            }
            this.pauseCountdownTicker = null;
        }

        /* JADX INFO: renamed from: x */
        public final void m17752x(TextView textView, boolean z9) {
            if (!z9) {
                textView.setText(C7996l.f30425sc);
                return;
            }
            Context context = textView.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27271E), false);
            Context context2 = textView.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            int i10 = C7996l.f30553vb;
            textView.setText(i10 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i10, Arrays.copyOf(new Object[]{strM40367c, "showPromoActivity"}, 2)), 63));
            textView.setMovementMethod(new CustomizableLinkMovementMethod(textView, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showPromoActivity", new x(this.f16657j, textView))}));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$j */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$j;", "", "a", "b", "Lcom/adguard/android/ui/fragment/HomeFragment$j$a;", "Lcom/adguard/android/ui/fragment/HomeFragment$j$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC4684j {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$j$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$j$a;", "Lcom/adguard/android/ui/fragment/HomeFragment$j;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a implements InterfaceC4684j {

            /* JADX INFO: renamed from: a */
            public static final a f16705a = new a();
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$j$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$j$b;", "Lcom/adguard/android/ui/fragment/HomeFragment$j;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b implements InterfaceC4684j {

            /* JADX INFO: renamed from: a */
            public static final b f16706a = new b();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$k */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$k;", "LN4/S;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "", "size", "<init>", "(Lcom/adguard/android/ui/fragment/HomeFragment;I)V", "g", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4685k extends AbstractC1350S<C4685k> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int size;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$k$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f16709e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeFragment f16710i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, HomeFragment homeFragment) {
                super(3);
                this.f16709e = i10;
                this.f16710i = homeFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m17800c(HomeFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m17551k0().m4898K0();
                this$0.m17551k0().m7880a(EventName2.ShowHiddenStoriesClick, this$0.mo9433c());
            }

            /* JADX INFO: renamed from: b */
            public final void m17801b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.getLayoutParams().width = this.f16709e;
                final HomeFragment homeFragment = this.f16710i;
                view.setOnClickListener(new View.OnClickListener() { // from class: P1.Y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4685k.a.m17800c(homeFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m17801b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$k$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$k;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$k;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4685k, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f16711e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4685k it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$k$c */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$k;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$k;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4685k, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f16712e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4685k it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C4685k(int i10) {
            super(C7991g.f28418r4, new a(i10, HomeFragment.this), null, b.f16711e, c.f16712e, false, 36, null);
            this.size = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$l */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0018\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001c¨\u0006\u001d"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$l;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Initial", "Disabled", "Enabling", "Enabled", "EnabledTrial", "Paused", "PausedTimer", "PausedDueToSamsungPay", "PausedDueToThirdPartyVpn", "Restarting", "RestartingDueToAdBlockingEnabled", "RestartingDueToAdBlockingDisabled", "RestartingDueToTrackingProtectionEnabled", "RestartingDueToTrackingProtectionDisabled", "RestartingDueToAnnoyanceBlockingEnabled", "RestartingDueToAnnoyanceBlockingDisabled", "RestartingDueToDnsProtectionEnabled", "RestartingDueToDnsProtectionDisabled", "RestartingDueToFirewallEnabled", "RestartingDueToFirewallDisabled", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC4686l implements DataHashable {
        Initial,
        Disabled,
        Enabling,
        Enabled,
        EnabledTrial,
        Paused,
        PausedTimer,
        PausedDueToSamsungPay,
        PausedDueToThirdPartyVpn,
        Restarting,
        RestartingDueToAdBlockingEnabled,
        RestartingDueToAdBlockingDisabled,
        RestartingDueToTrackingProtectionEnabled,
        RestartingDueToTrackingProtectionDisabled,
        RestartingDueToAnnoyanceBlockingEnabled,
        RestartingDueToAnnoyanceBlockingDisabled,
        RestartingDueToDnsProtectionEnabled,
        RestartingDueToDnsProtectionDisabled,
        RestartingDueToFirewallEnabled,
        RestartingDueToFirewallDisabled;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC4686l> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$m */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BK\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u0014\u0010\b\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u0014\u0010\t\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$m;", "LN4/S;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "", "nameStatistic", "", "valueStatistic", TypedValues.Custom.S_COLOR, "drawable", "size", "Lcom/adguard/android/model/Card;", "card", "Lkotlin/Function1;", "Le7/E;", "openStories", "<init>", "(Lcom/adguard/android/ui/fragment/HomeFragment;ILjava/lang/String;IIILcom/adguard/android/model/Card;Lkotlin/jvm/functions/Function1;)V", "g", "I", "h", "Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "Lcom/adguard/android/model/Card;", "m", "Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C4687m extends AbstractC1350S<C4687m> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int nameStatistic;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String valueStatistic;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int color;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final int drawable;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final int size;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final Card card;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final Function1<Card, Unit> openStories;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ HomeFragment f16720n;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$m$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f16721e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f16722i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HomeFragment f16723j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f16724k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f16725l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f16726m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Function1<Card, Unit> f16727n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Card f16728o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(String str, int i10, HomeFragment homeFragment, int i11, int i12, int i13, Function1<? super Card, Unit> function1, Card card) {
                super(3);
                this.f16721e = str;
                this.f16722i = i10;
                this.f16723j = homeFragment;
                this.f16724k = i11;
                this.f16725l = i12;
                this.f16726m = i13;
                this.f16727n = function1;
                this.f16728o = card;
            }

            /* JADX INFO: renamed from: c */
            public static final void m17806c(Function1 openStories, Card card, View view) {
                Intrinsics3.m34267g(openStories, "$openStories");
                Intrinsics3.m34267g(card, "$card");
                openStories.invoke(card);
            }

            /* JADX INFO: renamed from: b */
            public final void m17807b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                Context context = view.getContext();
                TextView textView = (TextView) view.findViewById(C7990f.f27578B6);
                textView.setText(this.f16721e);
                Intrinsics3.m34264d(context);
                textView.setTextColor(ColorExtensions.m40365a(context, this.f16722i));
                ((TextView) view.findViewById(C7990f.f27990m9)).setText(FragmentExtensions.m23996e(this.f16723j, this.f16724k, new Object[0], null, 4, null));
                ((ImageView) view.findViewById(C7990f.f27819X5)).setImageDrawable(ContextCompat.getDrawable(context, this.f16725l));
                final Function1<Card, Unit> function1 = this.f16727n;
                final Card card = this.f16728o;
                view.setOnClickListener(new View.OnClickListener() { // from class: P1.Z
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HomeFragment.C4687m.a.m17806c(function1, card, view2);
                    }
                });
                view.getLayoutParams().width = this.f16726m;
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m17807b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$m$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$m;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C4687m, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f16729e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4687m it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$m$c */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/HomeFragment$m;", "Lcom/adguard/android/ui/fragment/HomeFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/HomeFragment$m;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C4687m, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f16730e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f16730e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C4687m it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.nameStatistic == this.f16730e);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C4687m(HomeFragment homeFragment, int i10, String valueStatistic, int i11, int i12, int i13, Card card, Function1<? super Card, Unit> openStories) {
            super(C7991g.f28243R2, new a(valueStatistic, i11, homeFragment, i10, i12, i13, openStories, card), null, b.f16729e, new c(i10), false, 36, null);
            Intrinsics3.m34267g(valueStatistic, "valueStatistic");
            Intrinsics3.m34267g(card, "card");
            Intrinsics3.m34267g(openStories, "openStories");
            this.f16720n = homeFragment;
            this.nameStatistic = i10;
            this.valueStatistic = valueStatistic;
            this.color = i11;
            this.drawable = i12;
            this.size = i13;
            this.card = card;
            this.openStories = openStories;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$n */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4688n {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16731a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f16732b;

        static {
            int[] iArr = new int[Card.values().length];
            try {
                iArr[Card.BackgroundWork.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Card.UnlockAdvancedFeatures.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Card.MorePrivacyTools.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Card.WatchVideosAdFree.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Card.StatisticAdsBlocked.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Card.StatisticTrackersBlocked.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[Card.StatisticSavedDataUsage.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f16731a = iArr;
            int[] iArr2 = new int[FlavorBuildChannel.values().length];
            try {
                iArr2[FlavorBuildChannel.Production.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[FlavorBuildChannel.Beta.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[FlavorBuildChannel.RC.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[FlavorBuildChannel.Nightly.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            f16732b = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$o */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4689o extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f16733e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4689o(View view) {
            super(0);
            this.f16733e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((Snack) new Snack(this.f16733e).m14362r(C7996l.f29653ac)).m14369y();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$p */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4690p extends Lambda implements Function1<Bundle, Unit> {
        public C4690p() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17810a(Bundle initNavDestination) {
            Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
            BundleExtensions.m39803i(initNavDestination, HomeFragment.this.mo9433c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m17810a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$q */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/G$l;", "it", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4691q extends Lambda implements Function1<OptionalHolder<HomeViewModel.AbstractC11791l>, Unit> {
        public C4691q() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17811a(OptionalHolder<HomeViewModel.AbstractC11791l> it) {
            C4682h c4682h;
            Intrinsics3.m34267g(it, "it");
            HomeViewModel.AbstractC11791l abstractC11791lM1363a = it.m1363a();
            if (abstractC11791lM1363a == null || (c4682h = HomeFragment.this.protectionConfigIconsWrapper) == null) {
                return;
            }
            c4682h.m17716w(abstractC11791lM1363a);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<HomeViewModel.AbstractC11791l> optionalHolder) {
            m17811a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$r */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LC5/a;", "", "LI2/G$g;", "holder", "Le7/E;", "a", "(LC5/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4692r extends Lambda implements Function1<Holder<List<? extends HomeViewModel.AbstractC11787g>>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f16737i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f16738j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AnimationView f16739k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4692r(RecyclerView recyclerView, View view, AnimationView animationView) {
            super(1);
            this.f16737i = recyclerView;
            this.f16738j = view;
            this.f16739k = animationView;
        }

        /* JADX INFO: renamed from: a */
        public final void m17812a(Holder<List<HomeViewModel.AbstractC11787g>> holder) {
            Intrinsics3.m34267g(holder, "holder");
            RecyclerAssistant recyclerAssistant = HomeFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            HomeFragment homeFragment = HomeFragment.this;
            homeFragment.assistant = homeFragment.m17561v0(this.f16737i, this.f16738j, holder);
            Animation.m29565r(Animation.f32811a, new View[]{this.f16739k}, false, new View[]{this.f16737i}, false, null, 26, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Holder<List<? extends HomeViewModel.AbstractC11787g>> holder) {
            m17812a(holder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$s */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/G$n;", "it", "Le7/E;", "a", "(LI2/G$n;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4693s extends Lambda implements Function1<HomeViewModel.C11793n, Unit> {
        public C4693s() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17813a(HomeViewModel.C11793n it) {
            Intrinsics3.m34267g(it, "it");
            if (it.getDeveloperToolsEnabled()) {
                Animation.m29559h(Animation.f32811a, new View[]{HomeFragment.this.developerTools}, true, 0L, 4, null);
            } else {
                Animation.m29562l(Animation.f32811a, new View[]{HomeFragment.this.developerTools}, false, 0L, null, 12, null);
            }
            C4682h c4682h = HomeFragment.this.protectionConfigIconsWrapper;
            if (c4682h != null) {
                c4682h.m17717y(it);
            }
            FullFunctionalityStrategy fullFunctionalityStrategy = it.getFullFunctionalityStrategy();
            if (fullFunctionalityStrategy instanceof FullFunctionalityStrategy.d) {
                HomeFragment.this.m17553m0(InterfaceC4684j.b.f16706a);
                return;
            }
            if (fullFunctionalityStrategy instanceof FullFunctionalityStrategy.b) {
                HomeFragment.this.m17553m0(InterfaceC4684j.a.f16705a);
            } else {
                if ((fullFunctionalityStrategy instanceof FullFunctionalityStrategy.c) || HomeFragment.this.m17551k0().m4913W()) {
                    return;
                }
                HomeFragment.this.m17555o0();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HomeViewModel.C11793n c11793n) {
            m17813a(c11793n);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$t */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/a;", "LI2/G$m;", "it", "Le7/E;", "a", "(LC5/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4694t extends Lambda implements Function1<Holder<HomeViewModel.C11792m>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f16742i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4694t(View view) {
            super(1);
            this.f16742i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m17814a(Holder<HomeViewModel.C11792m> it) {
            Intrinsics3.m34267g(it, "it");
            C4683i c4683i = HomeFragment.this.protectionsStatusViewsWrapper;
            if (c4683i != null) {
                c4683i.m17746p(this.f16742i, it);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Holder<HomeViewModel.C11792m> holder) {
            m17814a(holder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$u */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/G$k;", "it", "Le7/E;", "a", "(LI2/G$k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4695u extends Lambda implements Function1<HomeViewModel.C11790k, Unit> {
        public C4695u() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17815a(HomeViewModel.C11790k it) {
            Intrinsics3.m34267g(it, "it");
            HomeFragment.this.m17556q0(it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HomeViewModel.C11790k c11790k) {
            m17815a(c11790k);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$v */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/G$i;", "config", "Le7/E;", "a", "(LI2/G$i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4696v extends Lambda implements Function1<HomeViewModel.AbstractC11789i, Unit> {
        public C4696v() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17816a(HomeViewModel.AbstractC11789i config) {
            Intrinsics3.m34267g(config, "config");
            HomeFragment.this.m17559t0(config);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HomeViewModel.AbstractC11789i abstractC11789i) {
            m17816a(abstractC11789i);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$w */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/G$e;", "configuration", "Le7/E;", "a", "(LI2/G$e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4697w extends Lambda implements Function1<HomeViewModel.C11785e, Unit> {
        public C4697w() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17817a(HomeViewModel.C11785e c11785e) {
            ImageView imageView = HomeFragment.this.update;
            if (imageView != null) {
                imageView.setImageResource(c11785e != null ? C7989e.f27444c3 : C7989e.f27439b3);
            }
            if (c11785e != null) {
                HomeFragment homeFragment = HomeFragment.this;
                if (c11785e.getShowUpdateSnack()) {
                    homeFragment.m17563x0(c11785e.getUpdateInfo());
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(HomeViewModel.C11785e c11785e) {
            m17817a(c11785e);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$x */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4698x extends Lambda implements Function1<View, Unit> {
        public C4698x() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17818a(View it) {
            Intrinsics3.m34267g(it, "it");
            HttpsCaActivationActivity.Companion.m17219d(HttpsCaActivationActivity.INSTANCE, HomeFragment.this, false, null, 6, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m17818a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$y */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4699y extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FragmentActivity f16748i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$y$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16749e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment) {
                super(0);
                this.f16749e = homeFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16749e.m17551k0().m7881b(EventRefererPage.HttpsFilteringIsActiveDialog, this.f16749e.mo9433c());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$y$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f16750e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC10177a<Unit> interfaceC10177a) {
                super(0);
                this.f16750e = interfaceC10177a;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16750e.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4699y(FragmentActivity fragmentActivity) {
            super(1);
            this.f16748i = fragmentActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m17819a(InterfaceC10177a<Unit> queueElementDoneHandler) {
            Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
            HomeFragment homeFragment = HomeFragment.this;
            RelatedToHttpsFilteringExtension.m15320c(homeFragment, this.f16748i, null, new a(homeFragment), new b(queueElementDoneHandler), 2, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m17819a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$z */
    /* JADX INFO: compiled from: HomeFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lkotlin/Function0;", "Le7/E;", "queueElementDoneHandler", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4700z extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ FragmentActivity f16751e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HomeFragment f16752i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HomeViewModel.AbstractC11789i f16753j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$z$a */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16754e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FragmentActivity f16755i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HomeFragment homeFragment, FragmentActivity fragmentActivity) {
                super(0);
                this.f16754e = homeFragment;
                this.f16755i = fragmentActivity;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16754e.m17551k0().getQueueDialogsHandler().m4966j();
                Navigation2 navigation2 = Navigation2.f32346a;
                FragmentActivity fragmentActivity = this.f16755i;
                Links linksM17530g0 = this.f16754e.m17530g0();
                String lowerCase = this.f16754e.m17529e0().getFlavorBuildChannel().name().toLowerCase(Locale.ROOT);
                Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                Navigation2.m29027F(navigation2, fragmentActivity, linksM17530g0.mo1634X("home_screen", lowerCase), null, false, 12, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.HomeFragment$z$b */
        /* JADX INFO: compiled from: HomeFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HomeFragment f16756e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HomeViewModel.AbstractC11789i f16757i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Unit> f16758j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(HomeFragment homeFragment, HomeViewModel.AbstractC11789i abstractC11789i, InterfaceC10177a<Unit> interfaceC10177a) {
                super(0);
                this.f16756e = homeFragment;
                this.f16757i = abstractC11789i;
                this.f16758j = interfaceC10177a;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f16756e.m17551k0().getQueueDialogsHandler().m4963g(this.f16757i);
                this.f16758j.invoke();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4700z(FragmentActivity fragmentActivity, HomeFragment homeFragment, HomeViewModel.AbstractC11789i abstractC11789i) {
            super(1);
            this.f16751e = fragmentActivity;
            this.f16752i = homeFragment;
            this.f16753j = abstractC11789i;
        }

        /* JADX INFO: renamed from: a */
        public final void m17820a(InterfaceC10177a<Unit> queueElementDoneHandler) {
            Intrinsics3.m34267g(queueElementDoneHandler, "queueElementDoneHandler");
            AdGuardVPNIntegrationSupport adGuardVPNIntegrationSupport = AdGuardVPNIntegrationSupport.f13745a;
            FragmentActivity fragmentActivity = this.f16751e;
            adGuardVPNIntegrationSupport.m15248d(fragmentActivity, AdGuardVPNIntegrationSupport.a.C11032a.f13750e, null, new a(this.f16752i, fragmentActivity), new b(this.f16752i, this.f16753j, queueElementDoneHandler));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m17820a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    public HomeFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C4663J(null));
        C4670Q c4670q = new C4670Q(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C4672S(new C4671R(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(HomeViewModel.class), new C4673T(lazy5M27661a), new C4674U(null, lazy5M27661a), c4670q);
        this.configurations = LazyJVM.m27662b(new C4664K(null));
        this.links = LazyJVM.m27662b(new C4665L(null));
        this.settingsManager = LazyJVM.m27662b(new C4666M(null));
        this.appStoreDetector = LazyJVM.m27662b(new C4667N(null));
        this.localizationManager = LazyJVM.m27662b(new C4668O(null));
        this.localization = LazyJVM.m27662b(new C4669P(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final Configurations m17529e0() {
        return (Configurations) this.configurations.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final Links m17530g0() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final Localization m17531h0() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public final LocalizationManager m17532i0() {
        return (LocalizationManager) this.localizationManager.getValue();
    }

    /* JADX INFO: renamed from: j0 */
    private final SettingsManager m17533j0() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: p0 */
    public static final void m17534p0(HomeFragment this$0, View view, Boolean bool) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(view, "$view");
        if (bool.booleanValue() || this$0.shouldShowRequestPermissionRationale("android.permission.POST_NOTIFICATIONS")) {
            return;
        }
        this$0.m17554n0(view);
    }

    /* JADX INFO: renamed from: w */
    private final Bus m17535w() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public final void m17539z0(View sourceView) {
        TaskAutomaticQueue taskAutomaticQueue;
        FragmentActivity activity = getActivity();
        if (activity == null || (taskAutomaticQueue = this.taskAutomaticQueue) == null) {
            return;
        }
        taskAutomaticQueue.m39955c(new C4658E(activity, sourceView, this));
    }

    /* JADX INFO: renamed from: A0 */
    public final void m17540A0(HomeViewModel.AbstractC11789i.a.c config) {
        TaskAutomaticQueue taskAutomaticQueue;
        FragmentActivity activity = getActivity();
        if (activity == null || (taskAutomaticQueue = this.taskAutomaticQueue) == null) {
            return;
        }
        taskAutomaticQueue.m39955c(new C4659F(activity, this, config));
    }

    /* JADX INFO: renamed from: B0 */
    public final void m17541B0(HomeViewModel.AbstractC11789i.b config) {
        TaskAutomaticQueue taskAutomaticQueue;
        FragmentActivity activity = getActivity();
        if (activity == null || (taskAutomaticQueue = this.taskAutomaticQueue) == null) {
            return;
        }
        taskAutomaticQueue.m39955c(new C4660G(activity, this, config));
    }

    /* JADX INFO: renamed from: C0 */
    public final void m17542C0(HomeViewModel.AbstractC11789i.c config) {
        TaskAutomaticQueue taskAutomaticQueue;
        FragmentActivity activity = getActivity();
        if (activity == null || (taskAutomaticQueue = this.taskAutomaticQueue) == null) {
            return;
        }
        taskAutomaticQueue.m39955c(new C4661H(activity, this, config));
    }

    /* JADX INFO: renamed from: D0 */
    public final void m17543D0(HomeViewModel.AbstractC11789i.d config) {
        TaskAutomaticQueue taskAutomaticQueue;
        FragmentActivity activity = getActivity();
        if (activity == null || (taskAutomaticQueue = this.taskAutomaticQueue) == null) {
            return;
        }
        taskAutomaticQueue.m39955c(new C4662I(activity, this, config));
    }

    /* JADX INFO: renamed from: E0 */
    public final StoryArgs m17544E0(HomeViewModel.AbstractC11787g abstractC11787g) {
        if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.f.a) {
            return new StoryArgs.AdsBlocked(((HomeViewModel.AbstractC11787g.f.a) abstractC11787g).getData());
        }
        if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.f.c) {
            return new StoryArgs.TrackersBlocked(((HomeViewModel.AbstractC11787g.f.c) abstractC11787g).getData());
        }
        if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.f.b) {
            return new StoryArgs.SavedData(((HomeViewModel.AbstractC11787g.f.b) abstractC11787g).getData());
        }
        if (abstractC11787g instanceof HomeViewModel.AbstractC11787g.C10908g) {
            return new StoryArgs.UnlockFeatures(((HomeViewModel.AbstractC11787g.C10908g) abstractC11787g).getVariant());
        }
        return null;
    }

    /* JADX INFO: renamed from: F0 */
    public final StoriesStrategy m17545F0(HomeViewModel.AbstractC11787g abstractC11787g) {
        Card card = abstractC11787g.getCard();
        if (card != null) {
            return m17546G0(card);
        }
        return null;
    }

    /* JADX INFO: renamed from: G0 */
    public final StoriesStrategy m17546G0(Card card) {
        switch (C4688n.f16731a[card.ordinal()]) {
            case 1:
                return StoriesStrategy.BackgroundWork;
            case 2:
                return StoriesStrategy.UnlockAdvancedFeatures;
            case 3:
                return StoriesStrategy.MorePrivacyTools;
            case 4:
                return StoriesStrategy.WatchVideosAdFree;
            case 5:
                return StoriesStrategy.StatisticsAdsBlocked;
            case 6:
                return StoriesStrategy.StatisticsTrackersBlocked;
            case 7:
                return StoriesStrategy.StatisticsSavedData;
            default:
                return null;
        }
    }

    /* JADX INFO: renamed from: b0 */
    public final int m17547b0(Activity activity, int cardCount, int recyclerWidth) {
        int iM40375d = DimensionExtensions.m40375d(activity, C7986b.f27293n);
        int iM40375d2 = DimensionExtensions.m40375d(activity, C7986b.f27292m);
        int i10 = (recyclerWidth - ((cardCount + 1) * iM40375d)) / cardCount;
        int i11 = recyclerWidth;
        for (int i12 = 0; i12 < cardCount; i12++) {
            i11 -= iM40375d2 + iM40375d;
        }
        return i11 + iM40375d > 0 ? i10 : ((recyclerWidth - (iM40375d * 3)) / 2) - iM40375d;
    }

    /* JADX INFO: renamed from: c0 */
    public final InterfaceC4679e m17548c0(FlavorBuildChannel channel) {
        if (m17533j0().mo14271e() == Theme.SystemDynamic) {
            int i10 = C4688n.f16732b[channel.ordinal()];
            if (i10 == 1) {
                return new InterfaceC4679e.Dynamic(C7989e.f27530u, C7989e.f27535v);
            }
            if (i10 == 2 || i10 == 3) {
                return new InterfaceC4679e.Dynamic(C7989e.f27520s, C7989e.f27525t);
            }
            if (i10 == 4) {
                return new InterfaceC4679e.Dynamic(C7989e.f27545x, C7989e.f27550y);
            }
            throw new NoWhenBranchMatchedException();
        }
        int i11 = C4688n.f16732b[channel.ordinal()];
        if (i11 == 1) {
            return new InterfaceC4679e.Default(C7989e.f27510q);
        }
        if (i11 == 2 || i11 == 3) {
            return new InterfaceC4679e.Default(C7989e.f27515r);
        }
        if (i11 == 4) {
            return new InterfaceC4679e.Default(C7989e.f27540w);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: d0 */
    public final AppStoreDetector m17549d0() {
        return (AppStoreDetector) this.appStoreDetector.getValue();
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.HomeScreen;
    }

    /* JADX INFO: renamed from: k0 */
    public final HomeViewModel m17551k0() {
        return (HomeViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: l0 */
    public final void m17552l0(Bundle savedInstanceState) {
        if (savedInstanceState != null) {
            return;
        }
        FragmentActivity activity = getActivity();
        Intent intent = activity != null ? activity.getIntent() : null;
        if (intent == null) {
            return;
        }
        if (intent.getBooleanExtra("start_protection", false)) {
            m17551k0().m4900L0();
        }
        intent.removeExtra("start_protection");
    }

    /* JADX INFO: renamed from: m0 */
    public final void m17553m0(InterfaceC4684j expiredStrategy) {
        LicenseOrTrialExpiredActivity.EnumC4554b enumC4554b;
        if (Intrinsics3.m34262b(expiredStrategy, InterfaceC4684j.a.f16705a)) {
            enumC4554b = LicenseOrTrialExpiredActivity.EnumC4554b.License;
        } else {
            if (!Intrinsics3.m34262b(expiredStrategy, InterfaceC4684j.b.f16706a)) {
                throw new NoWhenBranchMatchedException();
            }
            enumC4554b = LicenseOrTrialExpiredActivity.EnumC4554b.Trial;
        }
        boolean zM4913W = m17551k0().m4913W();
        if (!zM4913W) {
            m17555o0();
            return;
        }
        if (!zM4913W || m17551k0().m4906P()) {
            return;
        }
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = getContext();
        Bundle bundle = new Bundle();
        bundle.putSerializable("expired_type_key", enumC4554b);
        BundleExtensions.m39803i(bundle, mo9433c());
        Unit unit = Unit.f31232a;
        Navigation2.m29032x(navigation2, context, LicenseOrTrialExpiredActivity.class, bundle, null, null, 0, 56, null);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m17554n0(View view) {
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        navigation2.m29048o(context, new Tuples[0], new C4689o(view));
    }

    /* JADX INFO: renamed from: o0 */
    public final void m17555o0() {
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = getContext();
        Bundle bundle = new Bundle();
        bundle.putBoolean("promo_shown", true);
        BundleExtensions.m39803i(bundle, mo9433c());
        Unit unit = Unit.f31232a;
        Navigation2.m29032x(navigation2, context, PromoActivity.class, bundle, null, null, 0, 56, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode != 123) {
            return;
        }
        if (resultCode != -1) {
            if (resultCode != 0) {
                return;
            }
            HomeViewModel.m4873p0(m17551k0(), 0L, 1, null);
        } else {
            m17535w().mo35001a(Reflection.m34216b(CheckHttpsCaEvent.class), CheckHttpsCaEvent.f5536a);
            m17551k0().m4929q0(true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28265V0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.assistant = null;
        this.notificationPermissionLauncher = null;
        TaskAutomaticQueue taskAutomaticQueue = this.taskAutomaticQueue;
        if (taskAutomaticQueue != null) {
            taskAutomaticQueue.m39956d();
        }
        this.taskAutomaticQueue = null;
        C4683i c4683i = this.protectionsStatusViewsWrapper;
        if (c4683i != null) {
            c4683i.m17751w();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m17551k0().m4930r0();
        m17551k0().m4932t0();
        m17551k0().m4934v0();
        m17551k0().m4931s0();
        m17551k0().m4926m0();
        m17551k0().m4933u0(mo9433c());
        m17557r0();
        m17551k0().getQueueDialogsHandler().m4968l();
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.notificationPermissionLauncher = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: P1.l
            @Override // androidx.p561activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                HomeFragment.m17534p0(this.f8097a, view, (Boolean) obj);
            }
        });
        View viewFindViewById = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        AnimationView animationView = (AnimationView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        m17562w0(view);
        m17560u0();
        this.protectionsStatusViewsWrapper = new C4683i(this, view);
        this.protectionConfigIconsWrapper = new C4682h(this, view);
        this.update = (ImageView) NavigationFragment.m14038m(this, view, C7990f.f27691L9, C7990f.f27725P, null, new C4690p(), 4, null);
        ImageView imageView = (ImageView) NavigationFragment.m14038m(this, view, C7990f.f27750R2, C7990f.f28062t4, null, null, 12, null);
        this.developerTools = imageView;
        if (imageView != null) {
            imageView.setEnabled(false);
        }
        RealTimeLiveData<OptionalHolder<HomeViewModel.AbstractC11791l>> realTimeLiveDataM4910T = m17551k0().m4910T();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM4910T.observe(viewLifecycleOwner, new HomeFragment2.b(new C4691q()));
        RealTimeLiveData<Holder<List<HomeViewModel.AbstractC11787g>>> realTimeLiveDataM4901M = m17551k0().m4901M();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM4901M.observe(viewLifecycleOwner2, new HomeFragment2.b(new C4692r(recyclerView, view, animationView)));
        RealTimeLiveData<HomeViewModel.C11793n> realTimeLiveDataM4916Z = m17551k0().m4916Z();
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        realTimeLiveDataM4916Z.observe(viewLifecycleOwner3, new HomeFragment2.b(new C4693s()));
        C4683i c4683i = this.protectionsStatusViewsWrapper;
        if (c4683i != null) {
            c4683i.m17746p(view, m17551k0().m4893I());
        }
        RealTimeLiveData<Holder<HomeViewModel.C11792m>> realTimeLiveDataM4914X = m17551k0().m4914X();
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        realTimeLiveDataM4914X.observe(viewLifecycleOwner4, new HomeFragment2.b(new C4694t(view)));
        RealTimeLiveData<HomeViewModel.C11790k> realTimeLiveDataM4908R = m17551k0().m4908R();
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        realTimeLiveDataM4908R.observe(viewLifecycleOwner5, new HomeFragment2.b(new C4695u()));
        this.taskAutomaticQueue = new TaskAutomaticQueue();
        RealTimeLiveData<HomeViewModel.AbstractC11789i> realTimeLiveDataM4964h = m17551k0().getQueueDialogsHandler().m4964h();
        LifecycleOwner viewLifecycleOwner6 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
        realTimeLiveDataM4964h.observe(viewLifecycleOwner6, new HomeFragment2.b(new C4696v()));
        RealTimeLiveData<HomeViewModel.C11785e> realTimeLiveDataM4899L = m17551k0().m4899L();
        LifecycleOwner viewLifecycleOwner7 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner7, "getViewLifecycleOwner(...)");
        realTimeLiveDataM4899L.observe(viewLifecycleOwner7, new HomeFragment2.b(new C4697w()));
        m17551k0().m4929q0(false);
        m17552l0(savedInstanceState);
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m17551k0(), null, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q0 */
    public final void m17556q0(HomeViewModel.C11790k configuration) {
        TaskAutomaticQueue taskAutomaticQueue;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        if (configuration.getHttpsFilteringState().m6684e() || !configuration.getShowDialogOnSuccess()) {
            if (configuration.getShowDialogOnSuccess() && (taskAutomaticQueue = this.taskAutomaticQueue) != null) {
                taskAutomaticQueue.m39955c(new C4699y(activity));
                return;
            }
            return;
        }
        View view = getView();
        if (view == null) {
            return;
        }
        ((Snack) new Snack(view).m14362r(C7996l.f29358Tc)).m14378D(C7996l.f29232Qc, new C4698x()).m14369y();
    }

    /* JADX INFO: renamed from: r0 */
    public final void m17557r0() {
        m17551k0().m4928o0(1500L);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m17558s0(View view) {
        if (!AndroidVersion.f36465a.m33752i()) {
            m17554n0(view);
            return;
        }
        ActivityResultLauncher<String> activityResultLauncher = this.notificationPermissionLauncher;
        if (activityResultLauncher != null) {
            activityResultLauncher.launch("android.permission.POST_NOTIFICATIONS");
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final Object m17559t0(HomeViewModel.AbstractC11789i config) {
        TaskAutomaticQueue taskAutomaticQueue;
        TaskAutomaticQueue taskAutomaticQueue2;
        if (config instanceof HomeViewModel.AbstractC11789i.d) {
            m17543D0((HomeViewModel.AbstractC11789i.d) config);
        } else if (config instanceof HomeViewModel.AbstractC11789i.c) {
            m17542C0((HomeViewModel.AbstractC11789i.c) config);
        } else if (config instanceof HomeViewModel.AbstractC11789i.b) {
            m17541B0((HomeViewModel.AbstractC11789i.b) config);
        } else if (config instanceof HomeViewModel.AbstractC11789i.a.c) {
            m17540A0((HomeViewModel.AbstractC11789i.a.c) config);
        } else if (config instanceof HomeViewModel.AbstractC11789i.a.C10909a) {
            FragmentActivity activity = getActivity();
            if (activity == null || (taskAutomaticQueue2 = this.taskAutomaticQueue) == null) {
                return null;
            }
            taskAutomaticQueue2.m39955c(new C4700z(activity, this, config));
        } else {
            if (!(config instanceof HomeViewModel.AbstractC11789i.a.b)) {
                throw new NoWhenBranchMatchedException();
            }
            FragmentActivity activity2 = getActivity();
            if (activity2 == null || (taskAutomaticQueue = this.taskAutomaticQueue) == null) {
                return null;
            }
            taskAutomaticQueue.m39955c(new C4654A(activity2, this, config));
        }
        return Unit.f31232a;
    }

    /* JADX INFO: renamed from: u0 */
    public final void m17560u0() {
        View view;
        ImageView imageView;
        InterfaceC4679e interfaceC4679eM17548c0 = m17548c0(m17529e0().getFlavorBuildChannel());
        if (interfaceC4679eM17548c0 == null || (view = getView()) == null || (imageView = (ImageView) view.findViewById(C7990f.f28097w6)) == null) {
            return;
        }
        imageView.setImageResource(interfaceC4679eM17548c0.getDefaultRes());
    }

    /* JADX INFO: renamed from: v0 */
    public final RecyclerAssistant m17561v0(RecyclerView recyclerView, View view, Holder<List<HomeViewModel.AbstractC11787g>> configsHolder) {
        return LinearRecyclerPackager2.m8583a(view, C7990f.f27788U7, RecyclerOrientation.HORIZONTAL, new C4655B(configsHolder, recyclerView));
    }

    /* JADX INFO: renamed from: w0 */
    public final void m17562w0(View rootView) {
        View viewFindViewById = rootView.findViewById(C7990f.f27913f9);
        ((ImageView) viewFindViewById.findViewById(C7990f.f27819X5)).setImageResource(C7989e.f27427Z0);
        ((TextView) viewFindViewById.findViewById(C7990f.f27578B6)).setText(rootView.getContext().getString(C7996l.f30663xz));
        ((TextView) viewFindViewById.findViewById(C7990f.f27990m9)).setText(rootView.getContext().getString(C7996l.f29738cc));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x0 */
    public final void m17563x0(AppBackendUpdateInfo updateInfo) {
        View view = getView();
        if (view == null) {
            return;
        }
        String versionTitle = updateInfo.getVersionTitle();
        if (versionTitle == null && (versionTitle = updateInfo.getVersion()) == null) {
            return;
        }
        String string = getString(C7996l.f28854Hc, versionTitle);
        Intrinsics3.m34266f(string, "getString(...)");
        ((Snack) ((Snack) new Snack(view).m14366v(string)).m14356k(-2)).m14378D(C7996l.f28812Gc, new C4656C()).m14369y();
        m17551k0().m4891H();
    }

    /* JADX INFO: renamed from: y0 */
    public final void m17564y0(View sourceView) {
        TaskAutomaticQueue taskAutomaticQueue;
        FragmentActivity activity = getActivity();
        if (activity == null || (taskAutomaticQueue = this.taskAutomaticQueue) == null) {
            return;
        }
        taskAutomaticQueue.m39955c(new C4657D(activity, sourceView, this));
    }
}
