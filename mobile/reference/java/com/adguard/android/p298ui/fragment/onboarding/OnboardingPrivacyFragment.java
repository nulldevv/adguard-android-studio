package com.adguard.android.p298ui.fragment.onboarding;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.RawRes;
import androidx.annotation.StringRes;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.p562lifecycle.LifecycleOwner;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.onboarding.OnboardingPrivacyFragment;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingViewModel;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.io.Serializable;
import java.util.Arrays;
import p025C4.SingleChoiceDialogPackager;
import p025C4.SingleChoiceDialogPackager2;
import p035D4.Recycler3;
import p202U1.AnimationOnboardingFragment;
import p202U1.OnboardingPrivacyFragment2;
import p315e.C7986b;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7995k;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7._Arrays;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p376j5.CustomizableLinkMovementMethod;
import p488t7.InterfaceC10177a;
import p528x3.BundleExtensions;
import p539y4.Dialog;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: OnboardingPrivacyFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 72\u00020\u0001:\u00018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0015\u001a\u00020\u00042\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u0003J#\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u001d2\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u0013H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J%\u0010&\u001a\u0004\u0018\u00010%2\n\u0010\u0014\u001a\u00060\u0012j\u0002`\u00132\u0006\u0010$\u001a\u00020 H\u0002¢\u0006\u0004\b&\u0010'J\u000f\u0010(\u001a\u00020\u0004H\u0002¢\u0006\u0004\b(\u0010\u0003J\u0017\u0010*\u001a\u00020)*\u00060\u0012j\u0002`\u0013H\u0003¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020)*\u00060\u0012j\u0002`\u0013H\u0003¢\u0006\u0004\b,\u0010+J\u0017\u0010-\u001a\u00020)*\u00060\u0012j\u0002`\u0013H\u0003¢\u0006\u0004\b-\u0010+J\u0017\u0010/\u001a\u00020.*\u00060\u0012j\u0002`\u0013H\u0002¢\u0006\u0004\b/\u00100R\u001a\u00103\u001a\u00060\u0012j\u0002`\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u00106\u001a\u00020\u001d8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b4\u00105¨\u00069"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/onboarding/OnboardingPrivacyFragment;", "LU1/a;", "<init>", "()V", "Le7/E;", "onResume", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "X", "()Lz/e;", "savedState", "onSaveInstanceState", "(Landroid/os/Bundle;)V", "Lcom/adguard/android/ui/viewmodel/onboarding/a$c;", "Lcom/adguard/android/ui/fragment/onboarding/Level;", "level", "c0", "(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V", "Landroid/app/Activity;", "activity", "sourceView", "h0", "(Landroid/app/Activity;Landroid/view/View;)V", "f0", "Landroid/widget/TextView;", "g0", "(Landroid/widget/TextView;Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V", "", "functionalityAvailable", "d0", "(Z)V", "fullFunctionalityAvailable", "", "Y", "(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;Z)Ljava/lang/CharSequence;", "Z", "", "k0", "(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)I", "l0", "i0", "Lz/d;", "j0", "(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)Lz/d;", "s", "Lcom/adguard/android/ui/viewmodel/onboarding/a$c;", "selectedLevel", "t", "Landroid/widget/TextView;", "selectedPreview", "u", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OnboardingPrivacyFragment extends AnimationOnboardingFragment {

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public OnboardingViewModel.c selectedLevel;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public TextView selectedPreview;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$b */
    /* JADX INFO: compiled from: OnboardingPrivacyFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4968b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f17447a;

        static {
            int[] iArr = new int[OnboardingViewModel.c.values().length];
            try {
                iArr[OnboardingViewModel.c.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OnboardingViewModel.c.Standard.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OnboardingViewModel.c.High.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f17447a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$c */
    /* JADX INFO: compiled from: OnboardingPrivacyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "functionalityAvailable", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4969c extends Lambda implements Function1<Boolean, Unit> {
        public C4969c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18419a(boolean z9) {
            OnboardingPrivacyFragment.this.m18411d0(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18419a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$d */
    /* JADX INFO: compiled from: OnboardingPrivacyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4970d extends Lambda implements InterfaceC10177a<Unit> {
        public C4970d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OnboardingPrivacyFragment.this.m14045o(C7990f.f27824Y, BundleExtensions.m39803i(new Bundle(), OnboardingPrivacyFragment.this.mo9433c()));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e */
    /* JADX INFO: compiled from: OnboardingPrivacyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC4/k;", "Lcom/adguard/android/ui/viewmodel/onboarding/a$c;", "Lcom/adguard/android/ui/fragment/onboarding/Level;", "Le7/E;", "a", "(LC4/k;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4971e extends Lambda implements Function1<SingleChoiceDialogPackager<OnboardingViewModel.c>, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a */
        /* JADX INFO: compiled from: OnboardingPrivacyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\f\u0012\b\u0012\u00060\u0001j\u0002`\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LD4/q;", "Lcom/adguard/android/ui/viewmodel/onboarding/a$c;", "Lcom/adguard/android/ui/fragment/onboarding/Level;", "Le7/E;", "a", "(LD4/q;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Recycler3<OnboardingViewModel.c>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OnboardingPrivacyFragment f17451e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: OnboardingPrivacyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "Lcom/adguard/android/ui/viewmodel/onboarding/a$c;", "Lcom/adguard/android/ui/fragment/onboarding/Level;", "level", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/ui/viewmodel/onboarding/a$c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11159a extends Lambda implements Function2<ConstructRTI, OnboardingViewModel.c, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OnboardingPrivacyFragment f17452e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: OnboardingPrivacyFragment.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public /* synthetic */ class C11160a extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
                    public C11160a(Object obj) {
                        super(0, obj, OnboardingPrivacyFragment.class, "navigateToPromo", "navigateToPromo()V", 0);
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ((OnboardingPrivacyFragment) this.receiver).m18409Z();
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11159a(OnboardingPrivacyFragment onboardingPrivacyFragment) {
                    super(2);
                    this.f17452e = onboardingPrivacyFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m18422a(ConstructRTI view, OnboardingViewModel.c level) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(level, "level");
                    view.setMiddleTitle(this.f17452e.m18418l0(level));
                    view.setMiddleSummary(view.getContext().getString(this.f17452e.m18417k0(level)));
                    OnboardingPrivacyFragment onboardingPrivacyFragment = this.f17452e;
                    view.setMiddleNote(onboardingPrivacyFragment.m18408Y(level, onboardingPrivacyFragment.m11738H().getFunctionalityAvailable()));
                    view.setMiddleNoteMovementMethod(new CustomizableLinkMovementMethod(view, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showPromoActivity", new C11160a(this.f17452e))}));
                    view.setMiddleNoteLinkColorByAttr(C7986b.f27271E);
                    view.setCompoundButtonTalkback(this.f17452e.m18418l0(level));
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(ConstructRTI constructRTI, OnboardingViewModel.c cVar) {
                    m18422a(constructRTI, cVar);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.onboarding.OnboardingPrivacyFragment$e$a$b */
            /* JADX INFO: compiled from: OnboardingPrivacyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/viewmodel/onboarding/a$c;", "Lcom/adguard/android/ui/fragment/onboarding/Level;", "level", "Ly4/b;", "dialog", "Le7/E;", "a", "(Lcom/adguard/android/ui/viewmodel/onboarding/a$c;Ly4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<OnboardingViewModel.c, Dialog, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ OnboardingPrivacyFragment f17453e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(OnboardingPrivacyFragment onboardingPrivacyFragment) {
                    super(2);
                    this.f17453e = onboardingPrivacyFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m18423a(OnboardingViewModel.c level, Dialog dialog) {
                    Intrinsics3.m34267g(level, "level");
                    Intrinsics3.m34267g(dialog, "dialog");
                    this.f17453e.selectedLevel = level;
                    this.f17453e.m18412f0();
                    dialog.dismiss();
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(OnboardingViewModel.c cVar, Dialog dialog) {
                    m18423a(cVar, dialog);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OnboardingPrivacyFragment onboardingPrivacyFragment) {
                super(1);
                this.f17451e = onboardingPrivacyFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m18421a(Recycler3<OnboardingViewModel.c> recycler) {
                Intrinsics3.m34267g(recycler, "$this$recycler");
                recycler.m1801f(_Arrays.m28519y0(OnboardingViewModel.c.values()));
                recycler.m1800e(this.f17451e.selectedLevel);
                recycler.m1798c(new C11159a(this.f17451e));
                recycler.m1799d(new b(this.f17451e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Recycler3<OnboardingViewModel.c> recycler3) {
                m18421a(recycler3);
                return Unit.f31232a;
            }
        }

        public C4971e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18420a(SingleChoiceDialogPackager<OnboardingViewModel.c> singleChoiceDialog) {
            Intrinsics3.m34267g(singleChoiceDialog, "$this$singleChoiceDialog");
            singleChoiceDialog.getTitle().m29804h(C7996l.f30386rg);
            singleChoiceDialog.m1356A(new a(OnboardingPrivacyFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SingleChoiceDialogPackager<OnboardingViewModel.c> singleChoiceDialogPackager) {
            m18420a(singleChoiceDialogPackager);
            return Unit.f31232a;
        }
    }

    public OnboardingPrivacyFragment() {
        super(C7991g.f28331f1);
        this.selectedLevel = OnboardingViewModel.c.None;
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m18404a0(OnboardingPrivacyFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            this$0.m11738H().m7880a(EventName2.PrivacyProtectionLevelSelectorClick, this$0.mo9433c());
            Intrinsics3.m34264d(view);
            this$0.m18414h0(activity, view);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public static final void m18405b0(OnboardingPrivacyFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m18410c0(OnboardingViewModel.c.None);
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m18406e0(OnboardingPrivacyFragment this$0, boolean z9, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m11738H().m7880a(EventName2.PrivacyProtectionLevelConfirm, this$0.mo9433c());
        if (z9 || this$0.selectedLevel == OnboardingViewModel.c.None) {
            this$0.m18410c0(this$0.selectedLevel);
        } else {
            this$0.m18409Z();
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.TuneAppPrivacyProtectionScreen;
    }

    /* JADX INFO: renamed from: Y */
    public final CharSequence m18408Y(OnboardingViewModel.c level, boolean fullFunctionalityAvailable) {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        int i10 = C7996l.f30558vg;
        Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{"showPromoActivity"}, 1)), 63);
        if (level == OnboardingViewModel.c.None || fullFunctionalityAvailable) {
            return null;
        }
        return spannedFromHtml;
    }

    /* JADX INFO: renamed from: Z */
    public final void m18409Z() {
        Navigation2.m29032x(Navigation2.f32346a, getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), mo9433c()), null, null, 0, 56, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m18410c0(OnboardingViewModel.c level) {
        m11738H().m23644O(level);
        m11739I(new C4970d());
    }

    /* JADX INFO: renamed from: d0 */
    public final void m18411d0(final boolean functionalityAvailable) {
        Button positiveButton = getPositiveButton();
        if (positiveButton != null) {
            positiveButton.setOnClickListener(new View.OnClickListener() { // from class: U1.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OnboardingPrivacyFragment.m18406e0(this.f10292e, functionalityAvailable, view);
                }
            });
            positiveButton.setText(C7996l.f30343qg);
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final void m18412f0() {
        m11738H().m7880a(m18416j0(this.selectedLevel), mo9433c());
        m11740J(m18415i0(this.selectedLevel));
        TextView textView = this.selectedPreview;
        if (textView == null) {
            Intrinsics3.m34284x("selectedPreview");
            textView = null;
        }
        m18413g0(textView, this.selectedLevel);
        Button positiveButton = getPositiveButton();
        if (positiveButton != null) {
            positiveButton.setText(C7996l.f30343qg);
        }
    }

    /* JADX INFO: renamed from: g0 */
    public final void m18413g0(TextView view, OnboardingViewModel.c level) {
        if (getContext() != null) {
            view.setText(m18418l0(level));
        }
    }

    /* JADX INFO: renamed from: h0 */
    public final void m18414h0(Activity activity, View sourceView) {
        SingleChoiceDialogPackager2.m1359b(activity, "Choose a privacy level on Onboarding", null, sourceView, new C4971e(), 4, null);
    }

    @RawRes
    /* JADX INFO: renamed from: i0 */
    public final int m18415i0(OnboardingViewModel.c cVar) {
        int i10 = C4968b.f17447a[cVar.ordinal()];
        if (i10 == 1) {
            return C7995k.f28525h;
        }
        if (i10 == 2) {
            return C7995k.f28526i;
        }
        if (i10 == 3) {
            return C7995k.f28524g;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: j0 */
    public final EventName2 m18416j0(OnboardingViewModel.c cVar) {
        int i10 = C4968b.f17447a[cVar.ordinal()];
        if (i10 == 1) {
            return EventName2.NonePrivacyProtectionLevelSelect;
        }
        if (i10 == 2) {
            return EventName2.StandardPrivacyProtectionLevelSelect;
        }
        if (i10 == 3) {
            return EventName2.HighPrivacyProtectionLevelSelect;
        }
        throw new NoWhenBranchMatchedException();
    }

    @StringRes
    /* JADX INFO: renamed from: k0 */
    public final int m18417k0(OnboardingViewModel.c cVar) {
        int i10 = C4968b.f17447a[cVar.ordinal()];
        if (i10 == 1) {
            return C7996l.f30472tg;
        }
        if (i10 == 2) {
            return C7996l.f30515ug;
        }
        if (i10 == 3) {
            return C7996l.f30429sg;
        }
        throw new NoWhenBranchMatchedException();
    }

    @StringRes
    /* JADX INFO: renamed from: l0 */
    public final int m18418l0(OnboardingViewModel.c cVar) {
        int i10 = C4968b.f17447a[cVar.ordinal()];
        if (i10 == 1) {
            return C7996l.f30644xg;
        }
        if (i10 == 2) {
            return C7996l.f30687yg;
        }
        if (i10 == 3) {
            return C7996l.f30601wg;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m11738H().m23632C();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle savedState) {
        Intrinsics3.m34267g(savedState, "savedState");
        savedState.putSerializable("selected_level", this.selectedLevel);
        super.onSaveInstanceState(savedState);
    }

    @Override // p202U1.AnimationOnboardingFragment, p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f27778T8);
        TextView textView = (TextView) viewFindViewById;
        textView.setOnClickListener(new View.OnClickListener() { // from class: U1.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OnboardingPrivacyFragment.m18404a0(this.f10290e, view2);
            }
        });
        Intrinsics3.m34266f(viewFindViewById, "apply(...)");
        this.selectedPreview = textView;
        if (savedInstanceState != null && savedInstanceState.containsKey("selected_level")) {
            Serializable serializable = savedInstanceState.getSerializable("selected_level");
            OnboardingViewModel.c cVar = serializable instanceof OnboardingViewModel.c ? (OnboardingViewModel.c) serializable : null;
            if (cVar != null) {
                this.selectedLevel = cVar;
            }
        }
        m18412f0();
        m18411d0(m11738H().getFunctionalityAvailable());
        Button negativeButton = getNegativeButton();
        if (negativeButton != null) {
            negativeButton.setOnClickListener(new View.OnClickListener() { // from class: U1.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OnboardingPrivacyFragment.m18405b0(this.f10291e, view2);
                }
            });
        }
        RealTimeLiveData<Boolean> realTimeLiveDataM23658r = m11738H().m23658r();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM23658r.observe(viewLifecycleOwner, new OnboardingPrivacyFragment2(new C4969c()));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m11738H(), null, 1, null);
    }
}
