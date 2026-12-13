package com.adguard.android.p269ui.fragment.p271tv;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.StringRes;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.CoreConstants;
import com.adguard.android.p269ui.activity.p270tv.TvAuthActivity;
import com.adguard.android.p269ui.activity.p270tv.TvLicenseOrTrialExpiredActivity;
import com.adguard.android.p269ui.activity.p270tv.TvSuccessLicenseOrTrialActivationActivity;
import com.adguard.android.p269ui.fragment.p271tv.TvAboutLicenseFragment;
import com.adguard.mobile.multikit.common.p274ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.ConstructITI;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import p003A2.BooleanExtensions;
import p003A2.SpannableStringBuilderExtensions;
import p012B2.ColorExtensions;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p056G1.RelatedToTvLicense;
import p056G1.RelatedToTvLicenseExtensions;
import p056G1.TvFocusableNavigationFragment;
import p058G3.TvDialog3;
import p064H0.PlusState;
import p137P1.ActivationStrategy;
import p175T3.ListenerExtensions;
import p175T3.VisibilityExtensions;
import p211X3.Snack;
import p211X3.SnackMessageBuilder;
import p220Y3.DefaultSnackbarWrapper;
import p251b2.TvAboutLicenseViewModel;
import p263c4.Navigation2;
import p263c4.QRCodeGenerator;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5307b;
import p289e.C5309d;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p289e.C5315j;
import p302f2.DateFormatStrategy;
import p302f2.DateFormatter;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p386n6.Collections5;
import p431s1.Links;
import p492y2.DI;
import p492y2.ViewModelFactory;
import p494y4.C7577c;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0086\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u009c\u00012\u00020\u00012\u00020\u0002:\u0002\u009d\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0017\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\r\u0010\u0004J\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u000f\u0010\u0013\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020!H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\u0004J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\nH\u0002¢\u0006\u0004\b)\u0010(J'\u0010-\u001a\u00020\u00052\n\b\u0002\u0010+\u001a\u0004\u0018\u00010*2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u0005H\u0002¢\u0006\u0004\b/\u0010\u0004J\u0017\u00101\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u000200H\u0002¢\u0006\u0004\b1\u00102J\u001d\u00105\u001a\u000203*\u0002032\b\u00104\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b5\u00106J'\u0010:\u001a\u000203*\u0002032\b\u00108\u001a\u0004\u0018\u0001072\b\u00109\u001a\u0004\u0018\u000107H\u0002¢\u0006\u0004\b:\u0010;J\u001d\u0010=\u001a\u000203*\u0002032\b\u0010<\u001a\u0004\u0018\u00010*H\u0002¢\u0006\u0004\b=\u00106J\u001d\u0010@\u001a\u000203*\u0002032\b\u0010?\u001a\u0004\u0018\u00010>H\u0002¢\u0006\u0004\b@\u0010AJ\u001b\u0010B\u001a\u000203*\u0002032\u0006\u0010?\u001a\u00020>H\u0002¢\u0006\u0004\bB\u0010AJ\u001b\u0010E\u001a\u000203*\u0002032\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ#\u0010J\u001a\u000203*\u0002032\u0006\u0010H\u001a\u00020G2\u0006\u0010D\u001a\u00020IH\u0002¢\u0006\u0004\bJ\u0010KJ'\u0010O\u001a\u000203*\u0002032\b\u0010M\u001a\u0004\u0018\u00010L2\b\b\u0001\u0010N\u001a\u000207H\u0002¢\u0006\u0004\bO\u0010PJ\u0013\u0010R\u001a\u000207*\u00020QH\u0003¢\u0006\u0004\bR\u0010SJ\u0013\u0010U\u001a\u000207*\u00020TH\u0003¢\u0006\u0004\bU\u0010VJ\u0013\u0010X\u001a\u00020\u0005*\u00020WH\u0002¢\u0006\u0004\bX\u0010YJ\u0013\u0010Z\u001a\u00020\u0005*\u00020WH\u0002¢\u0006\u0004\bZ\u0010YJ'\u0010]\u001a\u00020\u0005*\u00020\n2\u0012\u0010\\\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050[H\u0002¢\u0006\u0004\b]\u0010^J-\u0010e\u001a\u0004\u0018\u00010\n2\u0006\u0010`\u001a\u00020_2\b\u0010b\u001a\u0004\u0018\u00010a2\b\u0010d\u001a\u0004\u0018\u00010cH\u0016¢\u0006\u0004\be\u0010fJ!\u0010h\u001a\u00020\u00052\u0006\u0010g\u001a\u00020\n2\b\u0010d\u001a\u0004\u0018\u00010cH\u0016¢\u0006\u0004\bh\u0010iJ\u000f\u0010j\u001a\u00020\u0005H\u0016¢\u0006\u0004\bj\u0010\u0004J\u000f\u0010k\u001a\u00020\u0005H\u0016¢\u0006\u0004\bk\u0010\u0004J\u0011\u0010l\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\bl\u0010mR\u001b\u0010s\u001a\u00020n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010p\u001a\u0004\bq\u0010rR\u001b\u0010x\u001a\u00020t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010p\u001a\u0004\bv\u0010wR\u001b\u0010}\u001a\u00020y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010p\u001a\u0004\b{\u0010|R\u0019\u0010\u0080\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010\u007fR\u001a\u0010\u0082\u0001\u001a\u0004\u0018\u00010~8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0081\u0001\u0010\u007fR\u001c\u0010\u0086\u0001\u001a\u0005\u0018\u00010\u0083\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0089\u0001\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001b\u0010\u008b\u0001\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008a\u0001\u0010\u0088\u0001R\u001b\u0010\u008d\u0001\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008c\u0001\u0010\u0088\u0001R\u001b\u0010\u008f\u0001\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008e\u0001\u0010\u0088\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0088\u0001R\u001b\u0010\u0093\u0001\u001a\u0004\u0018\u00010W8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0088\u0001R\u001c\u0010\u0097\u0001\u001a\u0005\u0018\u00010\u0094\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0095\u0001\u0010\u0096\u0001R \u0010\u009b\u0001\u001a\t\u0012\u0004\u0012\u00020\n0\u0098\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u009a\u0001¨\u0006\u009e\u0001"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/TvAboutLicenseFragment;", "LG1/J;", "LG1/a;", "<init>", "()V", "Lm6/E;", "y0", "x0", "w0", "", "Landroid/view/View;", "Z", "()[Landroid/view/View;", "e0", "Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;", "expiredType", "f0", "(Lcom/adguard/android/ui/activity/tv/TvLicenseOrTrialExpiredActivity$b;)V", "g0", "s0", "Lb2/a$c$c$h;", "state", "r0", "(Lb2/a$c$c$h;)V", "Lb2/a$c$c$f;", "o0", "(Lb2/a$c$c$f;)V", "Lb2/a$c$c$e;", "n0", "(Lb2/a$c$c$e;)V", "Lb2/a$c$c$a;", "l0", "(Lb2/a$c$c$a;)V", "Lb2/a$c$c$g;", "p0", "(Lb2/a$c$c$g;)V", "d0", "m0", "sourceView", "A0", "(Landroid/view/View;)V", "z0", "", "licenseKeyOwner", "bindLicenseUrl", "t0", "(Ljava/lang/String;Ljava/lang/String;)V", "D0", "Lb2/a$c$c;", "q0", "(Lb2/a$c$c;)V", "Landroid/text/SpannableStringBuilder;", "licenseKey", "W", "(Landroid/text/SpannableStringBuilder;Ljava/lang/String;)Landroid/text/SpannableStringBuilder;", "", "devicesCount", "devicesLimit", "S", "(Landroid/text/SpannableStringBuilder;Ljava/lang/Integer;Ljava/lang/Integer;)Landroid/text/SpannableStringBuilder;", "owner", "X", "Ljava/util/Date;", "expirationDate", "Y", "(Landroid/text/SpannableStringBuilder;Ljava/util/Date;)Landroid/text/SpannableStringBuilder;", "V", "LH0/i$q;", "duration", "T", "(Landroid/text/SpannableStringBuilder;LH0/i$q;)Landroid/text/SpannableStringBuilder;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LH0/i$l;", "U", "(Landroid/text/SpannableStringBuilder;Landroid/content/Context;LH0/i$l;)Landroid/text/SpannableStringBuilder;", "", "text", TypedValues.Custom.S_COLOR, "R", "(Landroid/text/SpannableStringBuilder;Ljava/lang/CharSequence;I)Landroid/text/SpannableStringBuilder;", "LH0/i$r;", "C0", "(LH0/i$r;)I", "LH0/i$m;", "B0", "(LH0/i$m;)I", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "i0", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;)V", "h0", "Lkotlin/Function1;", "block", "j0", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onStart", "onDestroyView", "m", "()Landroid/view/View;", "Ls1/h;", "j", "Lm6/g;", "a0", "()Ls1/h;", "links", "LB4/f;", "k", "b0", "()LB4/f;", "localization", "Lb2/a;", "l", "c0", "()Lb2/a;", "vm", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "title", "n", "summary", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "o", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "p", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "buyAdguard", "q", "alreadyPurchased", "r", "upgrade", "s", "refreshStatus", "t", "bindLicense", "u", "reset", "LY3/a;", "v", "LY3/a;", "snack", "Ly4/c;", "w", "Ly4/c;", "focusedViewHolder", "x", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAboutLicenseFragment extends TvFocusableNavigationFragment implements RelatedToTvLicense {

    /* JADX INFO: renamed from: y */
    public static final AsyncLoggerDecorator f9731y = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(TvAboutLicenseFragment.class)));

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public TextView title;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public TextView summary;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ConstructITI buyAdguard;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ConstructITI alreadyPurchased;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ConstructITI upgrade;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ConstructITI refreshStatus;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public ConstructITI bindLicense;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public ConstructITI reset;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public DefaultSnackbarWrapper snack;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public C7577c<View> focusedViewHolder;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$b */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C3744b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f9746a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f9747b;

        /* JADX INFO: renamed from: c */
        public static final /* synthetic */ int[] f9748c;

        static {
            int[] iArr = new int[PlusState.q.values().length];
            try {
                iArr[PlusState.q.Monthly.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlusState.q.Yearly.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f9746a = iArr;
            int[] iArr2 = new int[PlusState.r.values().length];
            try {
                iArr2[PlusState.r.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[PlusState.r.Personal.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[PlusState.r.Family.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[PlusState.r.Standard.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[PlusState.r.Beta.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[PlusState.r.Bonus.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[PlusState.r.Custom.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            f9747b = iArr2;
            int[] iArr3 = new int[PlusState.m.values().length];
            try {
                iArr3[PlusState.m.Unknown.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr3[PlusState.m.Personal.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr3[PlusState.m.Family.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr3[PlusState.m.Standard.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr3[PlusState.m.Beta.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[PlusState.m.Bonus.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr3[PlusState.m.Custom.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            f9748c = iArr3;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$c */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/a$c;", "configuration", "Lm6/E;", "a", "(Lb2/a$c;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3745c extends Lambda implements Function1<TvAboutLicenseViewModel.c, Unit> {
        public C3745c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11162a(TvAboutLicenseViewModel.c configuration) {
            Intrinsics.m19859f(configuration, "configuration");
            if (configuration instanceof TvAboutLicenseViewModel.c.d) {
                TvAboutLicenseFragment.this.m11156s0();
                return;
            }
            if (configuration instanceof TvAboutLicenseViewModel.c.a) {
                TvAboutLicenseFragment.this.m11160y0();
                return;
            }
            if (configuration instanceof TvAboutLicenseViewModel.c.b) {
                ConstructITI constructITI = TvAboutLicenseFragment.this.buyAdguard;
                if (constructITI != null) {
                    constructITI.setOnClickListener(null);
                }
                ConstructITI constructITI2 = TvAboutLicenseFragment.this.alreadyPurchased;
                if (constructITI2 != null) {
                    constructITI2.setOnClickListener(null);
                }
                ConstructITI constructITI3 = TvAboutLicenseFragment.this.upgrade;
                if (constructITI3 != null) {
                    constructITI3.setOnClickListener(null);
                }
                ConstructITI constructITI4 = TvAboutLicenseFragment.this.reset;
                if (constructITI4 != null) {
                    constructITI4.setOnClickListener(null);
                }
                ConstructITI constructITI5 = TvAboutLicenseFragment.this.refreshStatus;
                if (constructITI5 != null) {
                    constructITI5.setOnClickListener(null);
                }
                ConstructITI constructITI6 = TvAboutLicenseFragment.this.bindLicense;
                if (constructITI6 != null) {
                    constructITI6.setOnClickListener(null);
                    return;
                }
                return;
            }
            if (configuration instanceof TvAboutLicenseViewModel.c.AbstractC7752c) {
                TvAboutLicenseFragment.this.m11150m0();
                TvAboutLicenseViewModel.c.AbstractC7752c abstractC7752c = (TvAboutLicenseViewModel.c.AbstractC7752c) configuration;
                if (abstractC7752c instanceof TvAboutLicenseViewModel.c.AbstractC7752c.d) {
                    TvAboutLicenseFragment.this.m11145g0();
                } else if (abstractC7752c instanceof TvAboutLicenseViewModel.c.AbstractC7752c.C7753c) {
                    TvAboutLicenseFragment.this.m11144f0(TvLicenseOrTrialExpiredActivity.EnumC3711b.Trial);
                } else if (abstractC7752c instanceof TvAboutLicenseViewModel.c.AbstractC7752c.b) {
                    TvAboutLicenseFragment.this.m11144f0(TvLicenseOrTrialExpiredActivity.EnumC3711b.License);
                } else if (abstractC7752c instanceof TvAboutLicenseViewModel.c.AbstractC7752c.Trial) {
                    TvAboutLicenseFragment.this.m11155r0((TvAboutLicenseViewModel.c.AbstractC7752c.Trial) configuration);
                } else if (abstractC7752c instanceof TvAboutLicenseViewModel.c.AbstractC7752c.PaidSubscription) {
                    TvAboutLicenseFragment.this.m11152o0((TvAboutLicenseViewModel.c.AbstractC7752c.PaidSubscription) configuration);
                } else if (abstractC7752c instanceof TvAboutLicenseViewModel.c.AbstractC7752c.PastDueSubscription) {
                    TvAboutLicenseFragment.this.m11153p0((TvAboutLicenseViewModel.c.AbstractC7752c.PastDueSubscription) configuration);
                } else if (abstractC7752c instanceof TvAboutLicenseViewModel.c.AbstractC7752c.PaidLicense) {
                    TvAboutLicenseFragment.this.m11151n0((TvAboutLicenseViewModel.c.AbstractC7752c.PaidLicense) configuration);
                } else if (abstractC7752c instanceof TvAboutLicenseViewModel.c.AbstractC7752c.CachedPaid) {
                    TvAboutLicenseFragment.this.m11149l0((TvAboutLicenseViewModel.c.AbstractC7752c.CachedPaid) configuration);
                }
                DefaultSnackbarWrapper defaultSnackbarWrapper = TvAboutLicenseFragment.this.snack;
                if (defaultSnackbarWrapper != null) {
                    defaultSnackbarWrapper.m8105a();
                }
                List<ConstructITI> listM22328p = Collections5.m22328p(TvAboutLicenseFragment.this.buyAdguard, TvAboutLicenseFragment.this.alreadyPurchased, TvAboutLicenseFragment.this.bindLicense, TvAboutLicenseFragment.this.refreshStatus, TvAboutLicenseFragment.this.upgrade, TvAboutLicenseFragment.this.reset);
                TvAboutLicenseFragment tvAboutLicenseFragment = TvAboutLicenseFragment.this;
                for (ConstructITI constructITI7 : listM22328p) {
                    if (constructITI7 != null) {
                        tvAboutLicenseFragment.m11146h0(constructITI7);
                    }
                }
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvAboutLicenseViewModel.c cVar) {
            m11162a(cVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$d */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C3746d implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f9750a;

        public C3746d(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f9750a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f9750a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f9750a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$e */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3747e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvAboutLicenseViewModel.c.AbstractC7752c.CachedPaid f9752i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3747e(TvAboutLicenseViewModel.c.AbstractC7752c.CachedPaid cachedPaid) {
            super(0);
            this.f9752i = cachedPaid;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = TvAboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m12132e();
            }
            TvAboutLicenseFragment.this.m11154q0(this.f9752i);
            ConstructITI constructITI = TvAboutLicenseFragment.this.buyAdguard;
            if (constructITI != null) {
                VisibilityExtensions.m6345b(constructITI, false, 1, null);
            }
            ConstructITI constructITI2 = TvAboutLicenseFragment.this.alreadyPurchased;
            if (constructITI2 != null) {
                VisibilityExtensions.m6345b(constructITI2, false, 1, null);
            }
            ConstructITI constructITI3 = TvAboutLicenseFragment.this.upgrade;
            if (constructITI3 != null) {
                VisibilityExtensions.m6345b(constructITI3, false, 1, null);
            }
            TvAboutLicenseFragment.m11120u0(TvAboutLicenseFragment.this, null, null, 3, null);
            TvAboutLicenseFragment.this.m11130D0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$f */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3748f extends Lambda implements Function1<View, Unit> {
        public C3748f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11163a(View it) {
            Intrinsics.m19859f(it, "it");
            TvAboutLicenseFragment tvAboutLicenseFragment = TvAboutLicenseFragment.this;
            FragmentActivity activity = tvAboutLicenseFragment.getActivity();
            if (activity == null) {
                return;
            }
            Lifecycle lifecycle = TvAboutLicenseFragment.this.getLifecycle();
            Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
            RelatedToTvLicenseExtensions.m1677d(tvAboutLicenseFragment, activity, lifecycle, it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11163a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$g */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3749g extends Lambda implements Function1<View, Unit> {
        public C3749g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11164a(View it) {
            Intrinsics.m19859f(it, "it");
            TvAboutLicenseFragment tvAboutLicenseFragment = TvAboutLicenseFragment.this;
            FragmentActivity activity = tvAboutLicenseFragment.getActivity();
            if (activity == null) {
                return;
            }
            Lifecycle lifecycle = TvAboutLicenseFragment.this.getLifecycle();
            Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
            RelatedToTvLicenseExtensions.m1674a(tvAboutLicenseFragment, activity, lifecycle, it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11164a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$h */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3750h extends Lambda implements Function1<View, Unit> {
        public C3750h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11165a(View it) {
            Intrinsics.m19859f(it, "it");
            TvAboutLicenseFragment.this.m11127A0(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11165a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$i */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3751i extends Lambda implements Function1<View, Unit> {
        public C3751i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11166a(View it) {
            Intrinsics.m19859f(it, "it");
            TvAboutLicenseFragment.this.m11161z0(it);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11166a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$j */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3752j extends Lambda implements Function1<View, Unit> {
        public C3752j() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11167a(View it) {
            Intrinsics.m19859f(it, "it");
            TvAboutLicenseFragment.this.m11159x0();
            TvAboutLicenseFragment.this.m11141c0().m9682k();
            List<ConstructITI> listM22328p = Collections5.m22328p(TvAboutLicenseFragment.this.buyAdguard, TvAboutLicenseFragment.this.alreadyPurchased, TvAboutLicenseFragment.this.refreshStatus, TvAboutLicenseFragment.this.bindLicense, TvAboutLicenseFragment.this.upgrade, TvAboutLicenseFragment.this.reset);
            TvAboutLicenseFragment tvAboutLicenseFragment = TvAboutLicenseFragment.this;
            for (ConstructITI constructITI : listM22328p) {
                if (constructITI != null) {
                    tvAboutLicenseFragment.m11147i0(constructITI);
                }
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11167a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$k */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3753k extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvAboutLicenseViewModel.c.AbstractC7752c.PaidLicense f9759i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3753k(TvAboutLicenseViewModel.c.AbstractC7752c.PaidLicense paidLicense) {
            super(0);
            this.f9759i = paidLicense;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = TvAboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m12132e();
            }
            TvAboutLicenseFragment.this.m11154q0(this.f9759i);
            ConstructITI constructITI = TvAboutLicenseFragment.this.buyAdguard;
            if (constructITI != null) {
                VisibilityExtensions.m6345b(constructITI, false, 1, null);
            }
            ConstructITI constructITI2 = TvAboutLicenseFragment.this.alreadyPurchased;
            if (constructITI2 != null) {
                VisibilityExtensions.m6345b(constructITI2, false, 1, null);
            }
            if (this.f9759i.getNeedHidePositiveButton()) {
                ConstructITI constructITI3 = TvAboutLicenseFragment.this.upgrade;
                if (constructITI3 != null) {
                    VisibilityExtensions.m6345b(constructITI3, false, 1, null);
                }
            } else {
                ConstructITI constructITI4 = TvAboutLicenseFragment.this.upgrade;
                if (constructITI4 != null) {
                    VisibilityExtensions.m6346c(constructITI4);
                }
            }
            TvAboutLicenseFragment.this.m11157t0(this.f9759i.getLicenseKeyOwner(), this.f9759i.getBindLicenseUrl());
            TvAboutLicenseFragment.this.m11130D0();
            if (this.f9759i.getUpgradedFromTrial()) {
                TvAboutLicenseFragment.this.m11142d0();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$l */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3754l extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvAboutLicenseViewModel.c.AbstractC7752c.PaidSubscription f9761i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3754l(TvAboutLicenseViewModel.c.AbstractC7752c.PaidSubscription paidSubscription) {
            super(0);
            this.f9761i = paidSubscription;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = TvAboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m12132e();
            }
            TvAboutLicenseFragment.this.m11154q0(this.f9761i);
            ConstructITI constructITI = TvAboutLicenseFragment.this.buyAdguard;
            if (constructITI != null) {
                VisibilityExtensions.m6345b(constructITI, false, 1, null);
            }
            ConstructITI constructITI2 = TvAboutLicenseFragment.this.alreadyPurchased;
            if (constructITI2 != null) {
                VisibilityExtensions.m6345b(constructITI2, false, 1, null);
            }
            ConstructITI constructITI3 = TvAboutLicenseFragment.this.upgrade;
            if (constructITI3 != null) {
                VisibilityExtensions.m6346c(constructITI3);
            }
            TvAboutLicenseFragment.this.m11157t0(this.f9761i.getLicenseKeyOwner(), this.f9761i.getBindLicenseUrl());
            TvAboutLicenseFragment.this.m11130D0();
            if (this.f9761i.getUpgradedFromTrial()) {
                TvAboutLicenseFragment.this.m11142d0();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$m */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3755m extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvAboutLicenseViewModel.c.AbstractC7752c.PastDueSubscription f9763i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3755m(TvAboutLicenseViewModel.c.AbstractC7752c.PastDueSubscription pastDueSubscription) {
            super(0);
            this.f9763i = pastDueSubscription;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = TvAboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m12132e();
            }
            TvAboutLicenseFragment.this.m11154q0(this.f9763i);
            ConstructITI constructITI = TvAboutLicenseFragment.this.buyAdguard;
            if (constructITI != null) {
                VisibilityExtensions.m6345b(constructITI, false, 1, null);
            }
            ConstructITI constructITI2 = TvAboutLicenseFragment.this.alreadyPurchased;
            if (constructITI2 != null) {
                VisibilityExtensions.m6345b(constructITI2, false, 1, null);
            }
            ConstructITI constructITI3 = TvAboutLicenseFragment.this.upgrade;
            if (constructITI3 != null) {
                VisibilityExtensions.m6346c(constructITI3);
            }
            TvAboutLicenseFragment.this.m11157t0(this.f9763i.getLicenseKeyOwner(), this.f9763i.getBindLicenseUrl());
            TvAboutLicenseFragment.this.m11130D0();
            if (this.f9763i.getUpgradedFromTrial()) {
                TvAboutLicenseFragment.this.m11142d0();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$n */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3756n extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TvAboutLicenseViewModel.c.AbstractC7752c.Trial f9765i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3756n(TvAboutLicenseViewModel.c.AbstractC7752c.Trial trial) {
            super(0);
            this.f9765i = trial;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AnimationView animationView = TvAboutLicenseFragment.this.preloader;
            if (animationView != null) {
                animationView.m12132e();
            }
            TvAboutLicenseFragment.this.m11154q0(this.f9765i);
            ConstructITI constructITI = TvAboutLicenseFragment.this.buyAdguard;
            if (constructITI != null) {
                VisibilityExtensions.m6346c(constructITI);
            }
            ConstructITI constructITI2 = TvAboutLicenseFragment.this.alreadyPurchased;
            if (constructITI2 != null) {
                VisibilityExtensions.m6346c(constructITI2);
            }
            ConstructITI constructITI3 = TvAboutLicenseFragment.this.upgrade;
            if (constructITI3 != null) {
                VisibilityExtensions.m6345b(constructITI3, false, 1, null);
            }
            TvAboutLicenseFragment.m11120u0(TvAboutLicenseFragment.this, null, null, 3, null);
            TvAboutLicenseFragment.this.m11130D0();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$o */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3757o extends Lambda implements InterfaceC0107a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9766e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3757o(String str) {
            super(0);
            this.f9766e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, s1.h] */
        @Override // p016B6.InterfaceC0107a
        public final Links invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Links.class), this.f9766e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$p */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3758p extends Lambda implements InterfaceC0107a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9767e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3758p(String str) {
            super(0);
            this.f9767e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [B4.f, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final Localization invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Localization.class), this.f9767e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$q */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3759q extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9768e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3759q(String str) {
            super(0);
            this.f9768e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f9768e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3760r extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f9769e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3760r(Fragment fragment) {
            super(0);
            this.f9769e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f9769e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3761s extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f9770e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3761s(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f9770e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f9770e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$t */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3762t extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f9771e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3762t(Lazy5 lazy5) {
            super(0);
            this.f9771e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f9771e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$u */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3763u extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f9772e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f9773i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3763u(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f9772e = interfaceC0107a;
            this.f9773i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f9772e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f9773i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.TvAboutLicenseFragment$v */
    /* JADX INFO: compiled from: TvAboutLicenseFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3764v extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C3764v f9774e = new C3764v();

        public C3764v() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11168a(View it) {
            Intrinsics.m19859f(it, "it");
            it.requestFocus();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11168a(view);
            return Unit.f18551a;
        }
    }

    public TvAboutLicenseFragment() {
        DI di = DI.f21784a;
        this.links = LazyJVM.m21605a(new C3757o(null));
        this.localization = LazyJVM.m21605a(new C3758p(null));
        C3759q c3759q = new C3759q(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C3761s(new C3760r(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvAboutLicenseViewModel.class), new C3762t(lazy5M21606b), new C3763u(null, lazy5M21606b), c3759q);
        this.focusedViewHolder = new C7577c<>(null, 1, null);
    }

    /* JADX INFO: renamed from: b0 */
    private final Localization m11110b0() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: k0 */
    public static final void m11111k0(TvAboutLicenseFragment this$0, Function1 block, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(block, "$block");
        this$0.focusedViewHolder.m26202b(view);
        Intrinsics.m19856c(view);
        block.invoke(view);
    }

    /* JADX INFO: renamed from: u0 */
    public static /* synthetic */ void m11120u0(TvAboutLicenseFragment tvAboutLicenseFragment, String str, String str2, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            str = "";
        }
        if ((i9 & 2) != 0) {
            str2 = null;
        }
        tvAboutLicenseFragment.m11157t0(str, str2);
    }

    /* JADX INFO: renamed from: v0 */
    public static final void m11122v0(TvAboutLicenseFragment this$0, String str, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = this$0.getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        int i9 = C5312g.f12479b;
        Bundle bundle = new Bundle();
        bundle.putSerializable("BIND_LICENSE_URL", str);
        Unit unit = Unit.f18551a;
        TvDialog3.m1732d("bind license", activity, lifecycle, i9, 0, bundle, view, 16, null);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m11127A0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        TvDialog3.m1732d("upgrade license", activity, lifecycle, C5312g.f12476F, 0, null, sourceView, 48, null);
    }

    @StringRes
    /* JADX INFO: renamed from: B0 */
    public final int m11128B0(PlusState.m mVar) {
        switch (C3744b.f9748c[mVar.ordinal()]) {
            case 1:
                return C5315j.f12635U3;
            case 2:
                return C5315j.f12640V3;
            case 3:
                return C5315j.f12630T3;
            case 4:
                return C5315j.f12645W3;
            case 5:
                return C5315j.f12614Q3;
            case 6:
                return C5315j.f12620R3;
            case 7:
                return C5315j.f12625S3;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @StringRes
    /* JADX INFO: renamed from: C0 */
    public final int m11129C0(PlusState.r rVar) {
        switch (C3744b.f9747b[rVar.ordinal()]) {
            case 1:
                return C5315j.f12635U3;
            case 2:
                return C5315j.f12640V3;
            case 3:
                return C5315j.f12630T3;
            case 4:
                return C5315j.f12645W3;
            case 5:
                return C5315j.f12614Q3;
            case 6:
                return C5315j.f12620R3;
            case 7:
                return C5315j.f12625S3;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m11130D0() {
        View viewM26201a;
        View viewM26201a2 = this.focusedViewHolder.m26201a();
        if (viewM26201a2 == null || viewM26201a2.getVisibility() != 0) {
            ConstructITI constructITI = this.upgrade;
            if (constructITI == null || constructITI.getVisibility() != 0) {
                ConstructITI constructITI2 = this.buyAdguard;
                if (constructITI2 == null || constructITI2.getVisibility() != 0) {
                    ConstructITI constructITI3 = this.bindLicense;
                    viewM26201a = (constructITI3 == null || constructITI3.getVisibility() != 0) ? this.refreshStatus : this.bindLicense;
                } else {
                    viewM26201a = this.buyAdguard;
                }
            } else {
                viewM26201a = this.upgrade;
            }
        } else {
            viewM26201a = this.focusedViewHolder.m26201a();
        }
        if ((viewM26201a == null || BooleanExtensions.m68b(viewM26201a.requestFocus()) == null) && viewM26201a != null) {
            ListenerExtensions.m6314b(viewM26201a, C3764v.f9774e);
            Unit unit = Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: R */
    public final SpannableStringBuilder m11131R(SpannableStringBuilder spannableStringBuilder, CharSequence charSequence, @ColorInt int i9) {
        if (charSequence == null) {
            return spannableStringBuilder;
        }
        SpannableString spannableString = new SpannableString(charSequence);
        spannableString.setSpan(new ForegroundColorSpan(i9), 0, charSequence.length(), 33);
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) spannableString);
        Intrinsics.m19858e(spannableStringBuilderAppend, "append(...)");
        return spannableStringBuilderAppend;
    }

    /* JADX INFO: renamed from: S */
    public final SpannableStringBuilder m11132S(SpannableStringBuilder spannableStringBuilder, Integer num, Integer num2) {
        Context context = getContext();
        if (context == null || num == null || num2 == null) {
            return spannableStringBuilder;
        }
        int i9 = C5315j.f12572J3;
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) (i9 == 0 ? null : HtmlCompat.fromHtml(context.getString(i9, Arrays.copyOf(new Object[]{num, num2}, 2)), 63)));
        Intrinsics.m19858e(spannableStringBuilderAppend, "append(...)");
        return SpannableStringBuilderExtensions.m105a(spannableStringBuilderAppend);
    }

    /* JADX INFO: renamed from: T */
    public final SpannableStringBuilder m11133T(SpannableStringBuilder spannableStringBuilder, PlusState.q qVar) {
        SpannableStringBuilder spannableStringBuilderAppend;
        int i9 = C3744b.f9746a[qVar.ordinal()];
        if (i9 == 1) {
            spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) FragmentExtensions.m12051f(this, C5315j.f12596N3, new Object[0], null, 4, null));
        } else {
            if (i9 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) FragmentExtensions.m12051f(this, C5315j.f12660Z3, new Object[0], null, 4, null));
        }
        Intrinsics.m19856c(spannableStringBuilderAppend);
        return SpannableStringBuilderExtensions.m105a(spannableStringBuilderAppend);
    }

    /* JADX INFO: renamed from: U */
    public final SpannableStringBuilder m11134U(SpannableStringBuilder spannableStringBuilder, Context context, PlusState.l lVar) {
        if (lVar instanceof PlusState.l.b) {
            return spannableStringBuilder;
        }
        if (lVar instanceof PlusState.l.WithExpirationDate) {
            int i9 = C5315j.f12655Y3;
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) (i9 != 0 ? HtmlCompat.fromHtml(context.getString(i9, Arrays.copyOf(new Object[]{DateFormatter.f13144a.m14818b(((PlusState.l.WithExpirationDate) lVar).getDate(), f9731y, m11110b0(), DateFormatStrategy.Date)}, 1)), 63) : null));
            Intrinsics.m19858e(spannableStringBuilderAppend, "append(...)");
            return SpannableStringBuilderExtensions.m105a(spannableStringBuilderAppend);
        }
        if (lVar instanceof PlusState.l.a) {
            SpannableStringBuilder spannableStringBuilderAppend2 = spannableStringBuilder.append((CharSequence) FragmentExtensions.m12051f(this, C5315j.f12590M3, new Object[0], null, 4, null));
            Intrinsics.m19858e(spannableStringBuilderAppend2, "append(...)");
            return SpannableStringBuilderExtensions.m105a(spannableStringBuilderAppend2);
        }
        if (!(lVar instanceof PlusState.l.WithNextBillingDate)) {
            throw new NoWhenBranchMatchedException();
        }
        int i10 = C5315j.f12602O3;
        SpannableStringBuilder spannableStringBuilderAppend3 = spannableStringBuilder.append((CharSequence) (i10 != 0 ? HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{DateFormatter.f13144a.m14818b(((PlusState.l.WithNextBillingDate) lVar).getDate(), f9731y, m11110b0(), DateFormatStrategy.Date)}, 1)), 63) : null));
        Intrinsics.m19858e(spannableStringBuilderAppend3, "append(...)");
        return SpannableStringBuilderExtensions.m105a(spannableStringBuilderAppend3);
    }

    /* JADX INFO: renamed from: V */
    public final SpannableStringBuilder m11135V(SpannableStringBuilder spannableStringBuilder, Date date) {
        Context context = getContext();
        if (context == null) {
            return spannableStringBuilder;
        }
        int i9 = C5315j.f12578K3;
        return SpannableStringBuilderExtensions.m105a(m11131R(spannableStringBuilder, i9 == 0 ? null : HtmlCompat.fromHtml(context.getString(i9, Arrays.copyOf(new Object[]{DateFormatter.f13144a.m14818b(date, f9731y, m11110b0(), DateFormatStrategy.Date)}, 1)), 63), ColorExtensions.m275a(context, C5307b.f12200i)));
    }

    /* JADX INFO: renamed from: W */
    public final SpannableStringBuilder m11136W(SpannableStringBuilder spannableStringBuilder, String str) {
        Context context = getContext();
        if (context == null || str == null) {
            return spannableStringBuilder;
        }
        int i9 = C5315j.f12584L3;
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) (i9 == 0 ? null : HtmlCompat.fromHtml(context.getString(i9, Arrays.copyOf(new Object[]{str}, 1)), 63)));
        Intrinsics.m19858e(spannableStringBuilderAppend, "append(...)");
        return spannableStringBuilderAppend;
    }

    /* JADX INFO: renamed from: X */
    public final SpannableStringBuilder m11137X(SpannableStringBuilder spannableStringBuilder, String str) {
        Context context = getContext();
        if (context == null || str == null) {
            return spannableStringBuilder;
        }
        int i9 = C5315j.f12608P3;
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) (i9 == 0 ? null : HtmlCompat.fromHtml(context.getString(i9, Arrays.copyOf(new Object[]{str}, 1)), 63)));
        Intrinsics.m19858e(spannableStringBuilderAppend, "append(...)");
        return SpannableStringBuilderExtensions.m105a(SpannableStringBuilderExtensions.m105a(spannableStringBuilderAppend));
    }

    /* JADX INFO: renamed from: Y */
    public final SpannableStringBuilder m11138Y(SpannableStringBuilder spannableStringBuilder, Date date) {
        Context context;
        if (date == null || (context = getContext()) == null) {
            return spannableStringBuilder;
        }
        int i9 = C5315j.f12655Y3;
        SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) (i9 == 0 ? null : HtmlCompat.fromHtml(context.getString(i9, Arrays.copyOf(new Object[]{DateFormatter.f13144a.m14818b(date, f9731y, m11110b0(), DateFormatStrategy.Date)}, 1)), 63)));
        Intrinsics.m19858e(spannableStringBuilderAppend, "append(...)");
        return SpannableStringBuilderExtensions.m105a(spannableStringBuilderAppend);
    }

    /* JADX INFO: renamed from: Z */
    public final View[] m11139Z() {
        return new View[]{this.buyAdguard, this.alreadyPurchased, this.bindLicense, this.refreshStatus, this.upgrade, this.reset, this.title, this.summary, this.preloader};
    }

    /* JADX INFO: renamed from: a0 */
    public final Links m11140a0() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: c0 */
    public final TvAboutLicenseViewModel m11141c0() {
        return (TvAboutLicenseViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: d0 */
    public final void m11142d0() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Navigation2 navigation2 = Navigation2.f8517a;
        Bundle bundle = new Bundle();
        bundle.putSerializable("activation_type_key", ActivationStrategy.License);
        Unit unit = Unit.f18551a;
        Navigation2.m10260i(navigation2, activity, TvSuccessLicenseOrTrialActivationActivity.class, bundle, null, null, 0, 56, null);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m11143e0() {
        RealTimeLiveData<TvAboutLicenseViewModel.c> realTimeLiveDataM9677f = m11141c0().m9677f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9677f.observe(viewLifecycleOwner, new C3746d(new C3745c()));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m11144f0(TvLicenseOrTrialExpiredActivity.EnumC3711b expiredType) {
        Navigation2 navigation2 = Navigation2.f8517a;
        Context context = getContext();
        Bundle bundle = new Bundle();
        bundle.putSerializable("expired_type_key", expiredType);
        Unit unit = Unit.f18551a;
        Navigation2.m10260i(navigation2, context, TvLicenseOrTrialExpiredActivity.class, bundle, null, null, 0, 56, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m11145g0() {
        Navigation2.m10260i(Navigation2.f8517a, getActivity(), TvAuthActivity.class, null, null, null, 0, 60, null);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m11146h0(ConstructITI constructITI) {
        boolean zIsFocused = constructITI.isFocused();
        if (zIsFocused) {
            constructITI.clearFocus();
        }
        constructITI.setMiddleTitleColorByAttr(C5307b.f12195d);
        constructITI.setMiddleSummaryColorByAttr(C5307b.f12195d);
        constructITI.setMiddleNoteColorByAttr(C5307b.f12195d);
        if (zIsFocused) {
            constructITI.requestFocus();
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m11147i0(ConstructITI constructITI) {
        constructITI.setMiddleTitleColorByAttr(C5307b.f12196e);
        constructITI.setMiddleSummaryColorByAttr(C5307b.f12196e);
        constructITI.setMiddleNoteColorByAttr(C5307b.f12196e);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m11148j0(View view, final Function1<? super View, Unit> function1) {
        view.setOnClickListener(new View.OnClickListener() { // from class: G1.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                TvAboutLicenseFragment.m11111k0(this.f1403e, function1, view2);
            }
        });
    }

    /* JADX INFO: renamed from: l0 */
    public final void m11149l0(TvAboutLicenseViewModel.c.AbstractC7752c.CachedPaid state) {
        Animation.m14340p(Animation.f12118a, m11139Z(), false, new View[]{this.title, this.summary, this.reset, this.refreshStatus, this.bindLicense}, true, new C3747e(state), 2, null);
    }

    @Override // p056G1.TvFocusableNavigationFragment
    /* JADX INFO: renamed from: m */
    public View getPrivacyPolicy() {
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public final void m11150m0() {
        ConstructITI constructITI = this.buyAdguard;
        if (constructITI != null) {
            m11148j0(constructITI, new C3748f());
        }
        ConstructITI constructITI2 = this.alreadyPurchased;
        if (constructITI2 != null) {
            m11148j0(constructITI2, new C3749g());
        }
        ConstructITI constructITI3 = this.upgrade;
        if (constructITI3 != null) {
            m11148j0(constructITI3, new C3750h());
        }
        ConstructITI constructITI4 = this.reset;
        if (constructITI4 != null) {
            m11148j0(constructITI4, new C3751i());
        }
        ConstructITI constructITI5 = this.refreshStatus;
        if (constructITI5 != null) {
            m11148j0(constructITI5, new C3752j());
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m11151n0(TvAboutLicenseViewModel.c.AbstractC7752c.PaidLicense state) {
        Animation.m14340p(Animation.f12118a, m11139Z(), false, new View[]{this.title, this.summary, this.upgrade, this.bindLicense, this.refreshStatus, this.reset}, true, new C3753k(state), 2, null);
    }

    /* JADX INFO: renamed from: o0 */
    public final void m11152o0(TvAboutLicenseViewModel.c.AbstractC7752c.PaidSubscription state) {
        Animation.m14340p(Animation.f12118a, m11139Z(), false, new View[]{this.title, this.summary, this.upgrade, this.bindLicense, this.refreshStatus, this.reset}, true, new C3754l(state), 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12398F, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m8105a();
        }
        this.snack = null;
    }

    @Override // p056G1.TvFocusableNavigationFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        m11141c0().m9681j();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.title = (TextView) view.findViewById(C5310e.f12250F1);
        this.summary = (TextView) view.findViewById(C5310e.f12389z1);
        this.preloader = (AnimationView) view.findViewById(C5310e.f12326e1);
        this.buyAdguard = (ConstructITI) view.findViewById(C5310e.f12275O);
        this.alreadyPurchased = (ConstructITI) view.findViewById(C5310e.f12242D);
        this.upgrade = (ConstructITI) view.findViewById(C5310e.f12307Y1);
        this.reset = (ConstructITI) view.findViewById(C5310e.f12359p1);
        this.refreshStatus = (ConstructITI) view.findViewById(C5310e.f12353n1);
        this.bindLicense = (ConstructITI) view.findViewById(C5310e.f12263K);
        ImageView imageView = (ImageView) view.findViewById(C5310e.f12341j1);
        if (imageView != null) {
            QRCodeGenerator.m10274d(QRCodeGenerator.f8519a, imageView, m11140a0().mo15076q(), 0, 4, null);
        }
        m11143e0();
    }

    /* JADX INFO: renamed from: p0 */
    public final void m11153p0(TvAboutLicenseViewModel.c.AbstractC7752c.PastDueSubscription state) {
        Animation.m14340p(Animation.f12118a, m11139Z(), false, new View[]{this.title, this.summary, this.upgrade, this.bindLicense, this.refreshStatus, this.reset}, true, new C3755m(state), 2, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final void m11154q0(TvAboutLicenseViewModel.c.AbstractC7752c state) {
        String string;
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        TextView textView = this.title;
        SpannableStringBuilder spannableStringBuilderM11136W = null;
        if (textView != null) {
            if (state instanceof TvAboutLicenseViewModel.c.AbstractC7752c.Trial) {
                string = getString(C5315j.f12650X3);
            } else if (state instanceof TvAboutLicenseViewModel.c.AbstractC7752c.PaidSubscription) {
                string = getString(m11129C0(((TvAboutLicenseViewModel.c.AbstractC7752c.PaidSubscription) state).getSubscriptionType()));
            } else if (state instanceof TvAboutLicenseViewModel.c.AbstractC7752c.PastDueSubscription) {
                string = getString(m11129C0(((TvAboutLicenseViewModel.c.AbstractC7752c.PastDueSubscription) state).getSubscriptionType()));
            } else if (state instanceof TvAboutLicenseViewModel.c.AbstractC7752c.PaidLicense) {
                string = getString(m11128B0(((TvAboutLicenseViewModel.c.AbstractC7752c.PaidLicense) state).getLicenseType()));
            } else if (state instanceof TvAboutLicenseViewModel.c.AbstractC7752c.CachedPaid) {
                string = getString(C5315j.f12635U3);
            } else {
                if (!Intrinsics.m19854a(state, TvAboutLicenseViewModel.c.AbstractC7752c.b.f7891a) && !Intrinsics.m19854a(state, TvAboutLicenseViewModel.c.AbstractC7752c.C7753c.f7892a) && !Intrinsics.m19854a(state, TvAboutLicenseViewModel.c.AbstractC7752c.d.f7893a)) {
                    throw new NoWhenBranchMatchedException();
                }
                string = null;
            }
            textView.setText(string);
        }
        TextView textView2 = this.summary;
        if (textView2 == null) {
            return;
        }
        if (state instanceof TvAboutLicenseViewModel.c.AbstractC7752c.Trial) {
            TvAboutLicenseViewModel.c.AbstractC7752c.Trial trial = (TvAboutLicenseViewModel.c.AbstractC7752c.Trial) state;
            spannableStringBuilderM11136W = m11136W(m11137X(m11132S(m11138Y(SpannableStringBuilderExtensions.m105a(new SpannableStringBuilder()), trial.getExpirationDate()), trial.getLicenseDeviceCount(), trial.getLicenseMaxDeviceCount()), trial.getLicenseKeyOwner()), trial.getLicenseKey());
        } else if (state instanceof TvAboutLicenseViewModel.c.AbstractC7752c.PaidSubscription) {
            TvAboutLicenseViewModel.c.AbstractC7752c.PaidSubscription paidSubscription = (TvAboutLicenseViewModel.c.AbstractC7752c.PaidSubscription) state;
            spannableStringBuilderM11136W = m11136W(m11137X(m11132S(m11138Y(m11133T(new SpannableStringBuilder(), paidSubscription.getDuration()), paidSubscription.getExpirationDate()), Integer.valueOf(paidSubscription.getLicenseDeviceCount()), Integer.valueOf(paidSubscription.getLicenseMaxDeviceCount())), paidSubscription.getLicenseKeyOwner()), paidSubscription.getLicenseKey());
        } else if (state instanceof TvAboutLicenseViewModel.c.AbstractC7752c.PastDueSubscription) {
            TvAboutLicenseViewModel.c.AbstractC7752c.PastDueSubscription pastDueSubscription = (TvAboutLicenseViewModel.c.AbstractC7752c.PastDueSubscription) state;
            spannableStringBuilderM11136W = m11136W(m11137X(m11132S(m11135V(m11133T(new SpannableStringBuilder(), pastDueSubscription.getDuration()), pastDueSubscription.getNextBillDate()), Integer.valueOf(pastDueSubscription.getLicenseDeviceCount()), Integer.valueOf(pastDueSubscription.getLicenseMaxDeviceCount())), pastDueSubscription.getLicenseKeyOwner()), pastDueSubscription.getLicenseKey());
        } else if (state instanceof TvAboutLicenseViewModel.c.AbstractC7752c.PaidLicense) {
            TvAboutLicenseViewModel.c.AbstractC7752c.PaidLicense paidLicense = (TvAboutLicenseViewModel.c.AbstractC7752c.PaidLicense) state;
            spannableStringBuilderM11136W = m11136W(m11137X(m11132S(m11134U(new SpannableStringBuilder(), activity, paidLicense.getDuration()), Integer.valueOf(paidLicense.getLicenseDeviceCount()), Integer.valueOf(paidLicense.getLicenseMaxDeviceCount())), paidLicense.getLicenseKeyOwner()), paidLicense.getLicenseKey());
        } else if (state instanceof TvAboutLicenseViewModel.c.AbstractC7752c.CachedPaid) {
            spannableStringBuilderM11136W = m11136W(new SpannableStringBuilder(), ((TvAboutLicenseViewModel.c.AbstractC7752c.CachedPaid) state).getLicenseKey());
        } else if (!Intrinsics.m19854a(state, TvAboutLicenseViewModel.c.AbstractC7752c.b.f7891a) && !Intrinsics.m19854a(state, TvAboutLicenseViewModel.c.AbstractC7752c.C7753c.f7892a) && !Intrinsics.m19854a(state, TvAboutLicenseViewModel.c.AbstractC7752c.d.f7893a)) {
            throw new NoWhenBranchMatchedException();
        }
        textView2.setText(spannableStringBuilderM11136W);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m11155r0(TvAboutLicenseViewModel.c.AbstractC7752c.Trial state) {
        Animation.m14340p(Animation.f12118a, m11139Z(), false, new View[]{this.title, this.summary, this.buyAdguard, this.alreadyPurchased, this.refreshStatus, this.reset}, true, new C3756n(state), 2, null);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m11156s0() {
        m11158w0();
        m11150m0();
        for (ConstructITI constructITI : Collections5.m22328p(this.buyAdguard, this.alreadyPurchased, this.refreshStatus, this.bindLicense, this.upgrade, this.reset)) {
            if (constructITI != null) {
                m11146h0(constructITI);
            }
        }
    }

    /* JADX INFO: renamed from: t0 */
    public final void m11157t0(String licenseKeyOwner, final String bindLicenseUrl) {
        if (licenseKeyOwner != null || bindLicenseUrl == null) {
            ConstructITI constructITI = this.bindLicense;
            if (constructITI != null) {
                VisibilityExtensions.m6345b(constructITI, false, 1, null);
                return;
            }
            return;
        }
        ConstructITI constructITI2 = this.bindLicense;
        if (constructITI2 != null) {
            VisibilityExtensions.m6346c(constructITI2);
        }
        ConstructITI constructITI3 = this.bindLicense;
        if (constructITI3 != null) {
            constructITI3.setOnClickListener(new View.OnClickListener() { // from class: G1.f
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TvAboutLicenseFragment.m11122v0(this.f1406e, bindLicenseUrl, view);
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: w0 */
    public final void m11158w0() {
        View view = getView();
        if (view == null) {
            return;
        }
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m8105a();
        }
        DefaultSnackbarWrapper defaultSnackbarWrapper2 = null;
        DefaultSnackbarWrapper defaultSnackbarWrapperM7517h = ((Snack) SnackMessageBuilder.a.m7543a((SnackMessageBuilder) ((Snack) new Snack(view).m7525q(C5315j.f12560H3)).m7518i(0), C5309d.f12218l, false, 2, null)).m7517h();
        if (defaultSnackbarWrapperM7517h != null) {
            defaultSnackbarWrapperM7517h.m8106b();
            defaultSnackbarWrapper2 = defaultSnackbarWrapperM7517h;
        }
        this.snack = defaultSnackbarWrapper2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: x0 */
    public final void m11159x0() {
        View view = getView();
        if (view == null) {
            return;
        }
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m8105a();
        }
        DefaultSnackbarWrapper defaultSnackbarWrapperM7517h = ((Snack) ((Snack) new Snack(view).m7525q(C5315j.f12554G3)).m7518i(-2)).mo7541a(C5309d.f12219m, true).m7517h();
        if (defaultSnackbarWrapperM7517h != null) {
            defaultSnackbarWrapperM7517h.m8106b();
        } else {
            defaultSnackbarWrapperM7517h = null;
        }
        this.snack = defaultSnackbarWrapperM7517h;
    }

    /* JADX INFO: renamed from: y0 */
    public final void m11160y0() {
        View view = getView();
        if (view == null) {
            return;
        }
        DefaultSnackbarWrapper defaultSnackbarWrapper = this.snack;
        if (defaultSnackbarWrapper != null) {
            defaultSnackbarWrapper.m8105a();
        }
        DefaultSnackbarWrapper defaultSnackbarWrapper2 = null;
        DefaultSnackbarWrapper defaultSnackbarWrapperM7517h = ((Snack) SnackMessageBuilder.a.m7543a((SnackMessageBuilder) new Snack(view).m7525q(C5315j.f12566I3), C5309d.f12218l, false, 2, null)).m7517h();
        if (defaultSnackbarWrapperM7517h != null) {
            defaultSnackbarWrapperM7517h.m8106b();
            defaultSnackbarWrapper2 = defaultSnackbarWrapperM7517h;
        }
        this.snack = defaultSnackbarWrapper2;
    }

    /* JADX INFO: renamed from: z0 */
    public final void m11161z0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        TvDialog3.m1732d("reset license", activity, lifecycle, C5312g.f12474D, 0, null, sourceView, 48, null);
    }
}
