package com.adguard.android.p298ui.fragment.preferences;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import com.adguard.android.management.SupportManager;
import com.adguard.android.p298ui.fragment.preferences.FeedbackFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.ArrayList;
import java.util.Locale;
import p096J5.StateBox;
import p096J5.StateBoxBuilder;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p262a1.SettingsManager;
import p266a5.Snack;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p407m3.Bus;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p440p3.Subscription2;
import p488t7.InterfaceC10177a;
import p495u3.DataHashable;
import p506v3.DI;
import p528x3.StringExtensions3;
import p530x5.Countable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FeedbackFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 M2\u00020\u0001:\u0002NOB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001d\u001a\u00020\u001c*\u00020\u0014H\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0013\u0010\u001f\u001a\u00020\u001c*\u00020\u0014H\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0013\u0010 \u001a\u00020\u001c*\u00020\u0014H\u0003¢\u0006\u0004\b \u0010\u001eJ\u0013\u0010!\u001a\u00020\u001c*\u00020\u0014H\u0003¢\u0006\u0004\b!\u0010\u001eJ\u0013\u0010\"\u001a\u00020\u001c*\u00020\u0014H\u0003¢\u0006\u0004\b\"\u0010\u001eR\u001b\u0010(\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b*\u0010%\u001a\u0004\b+\u0010,R\u001b\u00102\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u0010%\u001a\u0004\b0\u00101R$\u00108\u001a\u0010\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205\u0018\u0001038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010<\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010>\u001a\u0002098\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u0010;R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR$\u0010H\u001a\u0012\u0012\u0004\u0012\u00020D0Cj\b\u0012\u0004\u0012\u00020D`E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010L\u001a\u00020I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006P"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onPause", "onDestroyView", "Lcom/adguard/android/management/SupportManager$FeedbackType;", "feedbackType", "Q", "(Lcom/adguard/android/management/SupportManager$FeedbackType;)V", "Lcom/adguard/android/management/SupportManager$b;", NotificationCompat.CATEGORY_EVENT, "O", "(Lcom/adguard/android/management/SupportManager$b;)V", "", "N", "(Lcom/adguard/android/management/SupportManager$FeedbackType;)I", "K", "H", "M", "I", "Lm3/e;", "m", "Le7/g;", "A", "()Lm3/e;", "bus", "Lcom/adguard/android/management/SupportManager;", "n", "L", "()Lcom/adguard/android/management/SupportManager;", "supportManager", "La1/a;", "o", "J", "()La1/a;", "settingsManager", "LJ5/a;", "", "Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;", "p", "LJ5/a;", "stateBox", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "q", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "emailInput", "r", "messageInput", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "s", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "sendLogs", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "t", "Ljava/util/ArrayList;", "subscriptions", "Lg5/q;", "u", "Lg5/q;", "softInputModeAssistant", "v", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FeedbackFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 supportManager;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public StateBox<Object, EnumC5302b> stateBox;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ConstructLEIT emailInput;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ConstructLEIT messageInput;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ConstructCTI sendLogs;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.FeedbackFragment$b */
    /* JADX INFO: compiled from: FeedbackFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/FeedbackFragment$b;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "StandBy", "ActivationInProgress", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC5302b implements DataHashable {
        StandBy,
        ActivationInProgress;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC5302b> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.FeedbackFragment$c */
    /* JADX INFO: compiled from: FeedbackFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5303c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18752a;

        static {
            int[] iArr = new int[SupportManager.FeedbackType.values().length];
            try {
                iArr[SupportManager.FeedbackType.FeatureRequest.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SupportManager.FeedbackType.BugReport.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18752a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.FeedbackFragment$d */
    /* JADX INFO: compiled from: FeedbackFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5304d extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AnimationView f18753e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FeedbackFragment f18754i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Button f18755j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5304d(AnimationView animationView, FeedbackFragment feedbackFragment, Button button) {
            super(1);
            this.f18753e = animationView;
            this.f18754i = feedbackFragment;
            this.f18755j = button;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            this.f18753e.m24171e();
            ConstructLEIT constructLEIT = this.f18754i.emailInput;
            ConstructCTI constructCTI = null;
            if (constructLEIT == null) {
                Intrinsics3.m34284x("emailInput");
                constructLEIT = null;
            }
            constructLEIT.setEnabled(true);
            ConstructLEIT constructLEIT2 = this.f18754i.messageInput;
            if (constructLEIT2 == null) {
                Intrinsics3.m34284x("messageInput");
                constructLEIT2 = null;
            }
            constructLEIT2.setEnabled(true);
            ConstructCTI constructCTI2 = this.f18754i.sendLogs;
            if (constructCTI2 == null) {
                Intrinsics3.m34284x("sendLogs");
            } else {
                constructCTI = constructCTI2;
            }
            constructCTI.setEnabled(true);
            Button button = this.f18755j;
            Intrinsics3.m34266f(button, "$button");
            Animation.m29558g(button, true, 0L, 0L, null, 28, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.FeedbackFragment$e */
    /* JADX INFO: compiled from: FeedbackFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5305e extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ AnimationView f18756e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FeedbackFragment f18757i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Button f18758j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5305e(AnimationView animationView, FeedbackFragment feedbackFragment, Button button) {
            super(1);
            this.f18756e = animationView;
            this.f18757i = feedbackFragment;
            this.f18758j = button;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            this.f18756e.m24170d();
            ConstructLEIT constructLEIT = this.f18757i.emailInput;
            ConstructCTI constructCTI = null;
            if (constructLEIT == null) {
                Intrinsics3.m34284x("emailInput");
                constructLEIT = null;
            }
            constructLEIT.setEnabled(false);
            ConstructLEIT constructLEIT2 = this.f18757i.messageInput;
            if (constructLEIT2 == null) {
                Intrinsics3.m34284x("messageInput");
                constructLEIT2 = null;
            }
            constructLEIT2.setEnabled(false);
            ConstructCTI constructCTI2 = this.f18757i.sendLogs;
            if (constructCTI2 == null) {
                Intrinsics3.m34284x("sendLogs");
            } else {
                constructCTI = constructCTI2;
            }
            constructCTI.setEnabled(false);
            Button button = this.f18758j;
            Intrinsics3.m34266f(button, "$button");
            Animation.m29561k(button, true, 0L, 0L, null, 28, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.FeedbackFragment$f */
    /* JADX INFO: compiled from: FeedbackFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5306f extends FunctionReferenceImpl implements Function1<SupportManager.InterfaceC4372b, Unit> {
        public C5306f(Object obj) {
            super(1, obj, FeedbackFragment.class, "onMessageSentResult", "onMessageSentResult(Lcom/adguard/android/management/SupportManager$MessageSentState;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m19421b(SupportManager.InterfaceC4372b p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((FeedbackFragment) this.receiver).m19419O(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SupportManager.InterfaceC4372b interfaceC4372b) {
            m19421b(interfaceC4372b);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.FeedbackFragment$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5309i extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18761e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5309i(String str) {
            super(0);
            this.f18761e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f18761e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.FeedbackFragment$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5310j extends Lambda implements InterfaceC10177a<SupportManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18762e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5310j(String str) {
            super(0);
            this.f18762e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [com.adguard.android.management.SupportManager, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SupportManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SupportManager.class), this.f18762e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.FeedbackFragment$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5311k extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f18763e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5311k(String str) {
            super(0);
            this.f18763e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f18763e);
        }
    }

    public FeedbackFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C5309i(null));
        this.supportManager = LazyJVM.m27662b(new C5310j(null));
        this.settingsManager = LazyJVM.m27662b(new C5311k(null));
        this.subscriptions = new ArrayList<>();
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: renamed from: A */
    private final Bus m19404A() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: J */
    private final SettingsManager m19411J() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: P */
    public static final void m19412P(FeedbackFragment this$0, SupportManager.FeedbackType feedbackType, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(feedbackType, "$feedbackType");
        this$0.m19420Q(feedbackType);
    }

    @StringRes
    /* JADX INFO: renamed from: H */
    public final int m19413H(SupportManager.FeedbackType feedbackType) {
        int i10 = C5303c.f18752a[feedbackType.ordinal()];
        if (i10 == 1) {
            return C7996l.f29625Zr;
        }
        if (i10 == 2) {
            return C7996l.f29926gs;
        }
        throw new NoWhenBranchMatchedException();
    }

    @StringRes
    /* JADX INFO: renamed from: I */
    public final int m19414I(SupportManager.FeedbackType feedbackType) {
        int i10 = C5303c.f18752a[feedbackType.ordinal()];
        if (i10 == 1) {
            return C7996l.f29669as;
        }
        if (i10 == 2) {
            return C7996l.f29969hs;
        }
        throw new NoWhenBranchMatchedException();
    }

    @StringRes
    /* JADX INFO: renamed from: K */
    public final int m19415K(SupportManager.FeedbackType feedbackType) {
        int i10 = C5303c.f18752a[feedbackType.ordinal()];
        if (i10 == 1) {
            return C7996l.f29712bs;
        }
        if (i10 == 2) {
            return C7996l.f30012is;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: L */
    public final SupportManager m19416L() {
        return (SupportManager) this.supportManager.getValue();
    }

    @DrawableRes
    /* JADX INFO: renamed from: M */
    public final int m19417M(SupportManager.FeedbackType feedbackType) {
        int i10 = C5303c.f18752a[feedbackType.ordinal()];
        if (i10 == 1) {
            return C7989e.f27518r2;
        }
        if (i10 == 2) {
            return C7989e.f27521s0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @StringRes
    /* JADX INFO: renamed from: N */
    public final int m19418N(SupportManager.FeedbackType feedbackType) {
        int i10 = C5303c.f18752a[feedbackType.ordinal()];
        if (i10 == 1) {
            return C7996l.f29754cs;
        }
        if (i10 == 2) {
            return C7996l.f30054js;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: O */
    public final void m19419O(SupportManager.InterfaceC4372b event) {
        StateBox<Object, EnumC5302b> stateBox = this.stateBox;
        if (stateBox != null) {
            stateBox.m6853a(EnumC5302b.StandBy);
        }
        ConstructLEIT constructLEIT = null;
        if (Intrinsics3.m34262b(event, SupportManager.InterfaceC4372b.c.f15523a)) {
            ConstructLEIT constructLEIT2 = this.messageInput;
            if (constructLEIT2 == null) {
                Intrinsics3.m34284x("messageInput");
            } else {
                constructLEIT = constructLEIT2;
            }
            constructLEIT.m24364v();
            constructLEIT.m24362t();
            ((Snack) new Snack(constructLEIT).m14362r(C7996l.f29883fs)).m14369y();
            return;
        }
        if (Intrinsics3.m34262b(event, SupportManager.InterfaceC4372b.a.f15521a) || Intrinsics3.m34262b(event, SupportManager.InterfaceC4372b.b.f15522a)) {
            ConstructLEIT constructLEIT3 = this.messageInput;
            if (constructLEIT3 == null) {
                Intrinsics3.m34284x("messageInput");
            } else {
                constructLEIT = constructLEIT3;
            }
            constructLEIT.m24367y(C7996l.f30729zf, 1);
        }
    }

    /* JADX INFO: renamed from: Q */
    public final void m19420Q(SupportManager.FeedbackType feedbackType) {
        ConstructLEIT constructLEIT = this.messageInput;
        ConstructLEIT constructLEIT2 = null;
        ConstructLEIT constructLEIT3 = null;
        ConstructCTI constructCTI = null;
        if (constructLEIT == null) {
            Intrinsics3.m34284x("messageInput");
            constructLEIT = null;
        }
        constructLEIT.m24364v();
        ConstructLEIT constructLEIT4 = this.emailInput;
        if (constructLEIT4 == null) {
            Intrinsics3.m34284x("emailInput");
            constructLEIT4 = null;
        }
        String trimmedText = constructLEIT4.getTrimmedText();
        if (trimmedText == null) {
            trimmedText = "";
        }
        if (!StringExtensions3.m39842f(trimmedText)) {
            ConstructLEIT constructLEIT5 = this.emailInput;
            if (constructLEIT5 == null) {
                Intrinsics3.m34284x("emailInput");
            } else {
                constructLEIT3 = constructLEIT5;
            }
            constructLEIT3.m24367y(C7996l.f29797ds, 1);
            return;
        }
        ConstructLEIT constructLEIT6 = this.emailInput;
        if (constructLEIT6 == null) {
            Intrinsics3.m34284x("emailInput");
            constructLEIT6 = null;
        }
        constructLEIT6.m24364v();
        ConstructLEIT constructLEIT7 = this.messageInput;
        if (constructLEIT7 == null) {
            Intrinsics3.m34284x("messageInput");
            constructLEIT7 = null;
        }
        String trimmedText2 = constructLEIT7.getTrimmedText();
        if (trimmedText2 == null || StringsJVM.m8997y(trimmedText2)) {
            ConstructLEIT constructLEIT8 = this.messageInput;
            if (constructLEIT8 == null) {
                Intrinsics3.m34284x("messageInput");
            } else {
                constructLEIT2 = constructLEIT8;
            }
            constructLEIT2.m24367y(C7996l.f29840es, 1);
            return;
        }
        StateBox<Object, EnumC5302b> stateBox = this.stateBox;
        if (stateBox != null) {
            stateBox.m6853a(EnumC5302b.ActivationInProgress);
        }
        SupportManager supportManagerM19416L = m19416L();
        ConstructCTI constructCTI2 = this.sendLogs;
        if (constructCTI2 == null) {
            Intrinsics3.m34284x("sendLogs");
        } else {
            constructCTI = constructCTI2;
        }
        supportManagerM19416L.m16453l(trimmedText, trimmedText2, constructCTI.isChecked(), feedbackType);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28230P1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        Bus.a.m35008c(m19404A(), this.subscriptions, false, 2, null);
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        this.softInputModeAssistant.m29079p();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.softInputModeAssistant.m29074k();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            final SupportManager.FeedbackType feedbackType = (SupportManager.FeedbackType) Countable.a.ofOrNull$default(SupportManager.FeedbackType.INSTANCE, arguments.getInt("feedback_type_key"), null, 2, null);
            if (feedbackType != null) {
                SoftInputModeAssistant.m29068r(this.softInputModeAssistant, null, 1, null);
                ((ImageView) view.findViewById(C7990f.f27797V5)).setImageResource(m19417M(feedbackType));
                ((TextView) view.findViewById(C7990f.f28133z9)).setText(m19418N(feedbackType));
                ((TextView) view.findViewById(C7990f.f27990m9)).setText(m19415K(feedbackType));
                AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
                View viewFindViewById = view.findViewById(C7990f.f27995n3);
                ConstructLEIT constructLEIT = (ConstructLEIT) viewFindViewById;
                String strMo14256P1 = m19411J().mo14256P1();
                if (strMo14256P1 != null) {
                    String lowerCase = strMo14256P1.toLowerCase(Locale.ROOT);
                    Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
                    if (lowerCase != null) {
                        constructLEIT.setText(lowerCase);
                    }
                }
                Intrinsics3.m34266f(viewFindViewById, "apply(...)");
                this.emailInput = constructLEIT;
                View viewFindViewById2 = view.findViewById(C7990f.f27611E6);
                ConstructLEIT constructLEIT2 = (ConstructLEIT) viewFindViewById2;
                constructLEIT2.setHint(m19414I(feedbackType));
                int i10 = C5303c.f18752a[feedbackType.ordinal()];
                if (i10 == 1) {
                    String strM16452k = m19416L().m16452k();
                    if (strM16452k != null) {
                        constructLEIT2.setText(strM16452k);
                    }
                    Intrinsics3.m34264d(constructLEIT2);
                    constructLEIT2.mo23417k(new C5307g());
                } else if (i10 == 2) {
                    String strM16450i = m19416L().m16450i();
                    if (strM16450i != null) {
                        constructLEIT2.setText(strM16450i);
                    }
                    Intrinsics3.m34264d(constructLEIT2);
                    constructLEIT2.mo23417k(new C5308h());
                }
                Intrinsics3.m34266f(viewFindViewById2, "apply(...)");
                this.messageInput = constructLEIT2;
                View viewFindViewById3 = view.findViewById(C7990f.f27646H8);
                ConstructCTI constructCTI = (ConstructCTI) viewFindViewById3;
                constructCTI.setCheckedQuietly(true);
                Intrinsics3.m34266f(viewFindViewById3, "apply(...)");
                this.sendLogs = constructCTI;
                Button button = (Button) view.findViewById(C7990f.f27628G1);
                button.setText(m19413H(feedbackType));
                button.setOnClickListener(new View.OnClickListener() { // from class: W1.P0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FeedbackFragment.m19412P(this.f11465e, feedbackType, view2);
                    }
                });
                StateBoxBuilder stateBoxBuilder = new StateBoxBuilder(new Object());
                EnumC5302b enumC5302b = EnumC5302b.StandBy;
                this.stateBox = stateBoxBuilder.m6856a(enumC5302b, new C5304d(animationView, this, button)).m6856a(EnumC5302b.ActivationInProgress, new C5305e(animationView, this, button)).m6858c(enumC5302b);
                this.subscriptions.add(m19404A().mo35002b(Reflection.m34216b(SupportManager.InterfaceC4372b.class), true, false, true, new C5306f(this)));
                return;
            }
        }
        FragmentExtensions.m23993b(this, false, null, 3, null);
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.FeedbackFragment$g */
    /* JADX INFO: compiled from: InputExtensions.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"com/adguard/android/ui/fragment/preferences/FeedbackFragment$g", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5307g implements TextWatcher {
        public C5307g() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            FeedbackFragment.this.m19416L().m16455n(String.valueOf(s10));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.FeedbackFragment$h */
    /* JADX INFO: compiled from: InputExtensions.kt */
    @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"com/adguard/android/ui/fragment/preferences/FeedbackFragment$h", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5308h implements TextWatcher {
        public C5308h() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s10) {
            FeedbackFragment.this.m19416L().m16454m(String.valueOf(s10));
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence text, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence text, int start, int before, int count) {
        }
    }
}
