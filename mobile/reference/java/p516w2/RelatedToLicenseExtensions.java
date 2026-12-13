package p516w2;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p298ui.activity.LicenseOrTrialSuccessActivationActivity;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructButton;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.Arrays;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p035D4.DialogProgressAnimation;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p045E4.ActViewConfiguration2;
import p045E4.ActViewConfiguration3;
import p055F4.DefaultActPackager;
import p126M5.TelemetryViewModel;
import p131N0.CheckLicenseActivationState;
import p131N0.LicenseActivationState;
import p139N8.StringsJVM;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p343g5.Navigation2;
import p363i3.C8499f;
import p376j5.CustomizableLinkMovementMethod;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p442p5.EndImage;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p528x3.BundleExtensions;
import p538y3.ColorExtensions;
import p539y4.DialogInterface;
import p539y4.NavigationBackPolicy;
import p539y4.SceneDialog;
import p544z.EventName2;
import p544z.EventRefererPage;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: w2.i, reason: use source file name */
/* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ak\u0010\u0013\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0013\u0010\u0014\u001a/\u0010\u0017\u001a\u00020\u000e*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\r¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lw2/d;", "Landroid/app/Activity;", "activity", "", "licenseUrl", "adBlockerUrl", "activateLicenseUrl", "LM5/a;", "telemetry", "Lz/e;", "refPage", "Landroid/view/View;", "sourceView", "Lkotlin/Function0;", "Le7/E;", "onOpenBrowser", "Lkotlin/Function1;", "LN0/f;", "onActivateLicense", "a", "(Lw2/d;Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;LM5/a;Lz/e;Landroid/view/View;Lt7/a;Lkotlin/jvm/functions/Function1;)V", "LN0/c;", "onCheckLicenseState", "b", "(Lw2/d;Landroid/app/Activity;Lz/e;Lt7/a;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RelatedToLicenseExtensions {

    /* JADX INFO: renamed from: w2.i$b */
    /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "a", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<CheckLicenseActivationState> f41435e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Activity f41436i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ EventRefererPage f41437j;

        /* JADX INFO: renamed from: w2.i$b$a */
        /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<CheckLicenseActivationState> f41438e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f41439i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Activity f41440j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ EventRefererPage f41441k;

            /* JADX INFO: renamed from: w2.i$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11731a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<CheckLicenseActivationState> f41442e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f41443i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Activity f41444j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ EventRefererPage f41445k;

                /* JADX INFO: renamed from: w2.i$b$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11732a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10177a<CheckLicenseActivationState> f41446e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ SceneDialog f41447i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ int f41448j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Activity f41449k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ EventRefererPage f41450l;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11732a(InterfaceC10177a<? extends CheckLicenseActivationState> interfaceC10177a, SceneDialog sceneDialog, int i10, Activity activity, EventRefererPage eventRefererPage) {
                        super(0);
                        this.f41446e = interfaceC10177a;
                        this.f41447i = sceneDialog;
                        this.f41448j = i10;
                        this.f41449k = activity;
                        this.f41450l = eventRefererPage;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        CheckLicenseActivationState checkLicenseActivationStateInvoke = this.f41446e.invoke();
                        if (Intrinsics3.m34262b(checkLicenseActivationStateInvoke, CheckLicenseActivationState.a.f7122a)) {
                            this.f41447i.mo23881e(this.f41448j);
                            return;
                        }
                        if (checkLicenseActivationStateInvoke instanceof CheckLicenseActivationState.Success) {
                            Navigation2 navigation2 = Navigation2.f32346a;
                            Activity activity = this.f41449k;
                            Bundle bundle = new Bundle();
                            EventRefererPage eventRefererPage = this.f41450l;
                            bundle.putSerializable("LICENSE_OR_TRIAL_SUCCESS_ACTIVATION_STRATEGY_KEY", ((CheckLicenseActivationState.Success) checkLicenseActivationStateInvoke).getStrategy());
                            BundleExtensions.m39803i(bundle, eventRefererPage);
                            Unit unit = Unit.f31232a;
                            Navigation2.m29032x(navigation2, activity, LicenseOrTrialSuccessActivationActivity.class, bundle, null, null, 0, 56, null);
                            this.f41447i.dismiss();
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11731a(InterfaceC10177a<? extends CheckLicenseActivationState> interfaceC10177a, int i10, Activity activity, EventRefererPage eventRefererPage) {
                    super(1);
                    this.f41442e = interfaceC10177a;
                    this.f41443i = i10;
                    this.f41444j = activity;
                    this.f41445k = eventRefererPage;
                }

                /* JADX INFO: renamed from: c */
                public static final void m39488c(InterfaceC10177a onCheckLicenseState, int i10, Activity activity, EventRefererPage refPage, View view, SceneDialog dialog) {
                    Intrinsics3.m34267g(onCheckLicenseState, "$onCheckLicenseState");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(refPage, "$refPage");
                    Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                    Intrinsics3.m34267g(dialog, "dialog");
                    ((Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null)).getBackground().mo34931d(new C11732a(onCheckLicenseState, dialog, i10, activity, refPage));
                }

                /* JADX INFO: renamed from: b */
                public final void m39489b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    final InterfaceC10177a<CheckLicenseActivationState> interfaceC10177a = this.f41442e;
                    final int i10 = this.f41443i;
                    final Activity activity = this.f41444j;
                    final EventRefererPage eventRefererPage = this.f41445k;
                    preview.m2894a(new ActViewConfiguration3() { // from class: w2.l
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToLicenseExtensions.b.a.C11731a.m39488c(interfaceC10177a, i10, activity, eventRefererPage, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m39489b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC10177a<? extends CheckLicenseActivationState> interfaceC10177a, int i10, Activity activity, EventRefererPage eventRefererPage) {
                super(1);
                this.f41438e = interfaceC10177a;
                this.f41439i = i10;
                this.f41440j = activity;
                this.f41441k = eventRefererPage;
            }

            /* JADX INFO: renamed from: a */
            public final void m39486a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3173l(C7991g.f28363j5, new C11731a(this.f41438e, this.f41439i, this.f41440j, this.f41441k));
                defaultAct.getTitle().m29804h(C7996l.f30282p4);
                defaultAct.m3169h().m1315g(C7996l.f30239o4);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m39486a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: w2.i$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11733b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C11733b f41451e = new C11733b();

            /* JADX INFO: renamed from: w2.i$b$b$a */
            /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f41452e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m39492c(View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    ((ImageView) view.findViewById(C7990f.f27819X5)).setImageResource(C7989e.f27410V);
                }

                /* JADX INFO: renamed from: b */
                public final void m39493b(ActViewConfiguration2 preview) {
                    Intrinsics3.m34267g(preview, "$this$preview");
                    preview.m2894a(new ActViewConfiguration3() { // from class: w2.m
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToLicenseExtensions.b.C11733b.a.m39492c(view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m39493b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: w2.i$b$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11734b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11734b f41453e = new C11734b();

                /* JADX INFO: renamed from: w2.i$b$b$b$a */
                /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final a f41454e = new a();

                    public a() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m39496c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.dismiss();
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m39497b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f30627x5);
                        positive.m2910d(new DialogInterface.b() { // from class: w2.n
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                RelatedToLicenseExtensions.b.C11733b.C11734b.a.m39496c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m39497b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                public C11734b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m39494a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(a.f41454e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m39494a(actButtons);
                    return Unit.f31232a;
                }
            }

            public C11733b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m39490a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.m3173l(C7991g.f28342g5, a.f41452e);
                defaultAct.getTitle().m29804h(C7996l.f28885I6);
                defaultAct.m3169h().m1315g(C7996l.f28843H6);
                defaultAct.m3165d(C11734b.f41453e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m39490a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC10177a<? extends CheckLicenseActivationState> interfaceC10177a, Activity activity, EventRefererPage eventRefererPage) {
            super(1);
            this.f41435e = interfaceC10177a;
            this.f41436i = activity;
            this.f41437j = eventRefererPage;
        }

        /* JADX INFO: renamed from: a */
        public final void m39485a(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            sceneDialog.m1329a(iM1333e, "Check license act", new a(this.f41435e, iM1333e2, this.f41436i, this.f41437j));
            sceneDialog.m1329a(iM1333e2, "Failed activation license act", C11733b.f41451e);
            sceneDialog.m1339k(NavigationBackPolicy.Close);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m39485a(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m39465a(RelatedToLicense relatedToLicense, Activity activity, String licenseUrl, String adBlockerUrl, String activateLicenseUrl, TelemetryViewModel telemetry, EventRefererPage refPage, View sourceView, InterfaceC10177a<Unit> onOpenBrowser, Function1<? super String, ? extends LicenseActivationState> onActivateLicense) {
        Intrinsics3.m34267g(relatedToLicense, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(licenseUrl, "licenseUrl");
        Intrinsics3.m34267g(adBlockerUrl, "adBlockerUrl");
        Intrinsics3.m34267g(activateLicenseUrl, "activateLicenseUrl");
        Intrinsics3.m34267g(telemetry, "telemetry");
        Intrinsics3.m34267g(refPage, "refPage");
        Intrinsics3.m34267g(sourceView, "sourceView");
        Intrinsics3.m34267g(onOpenBrowser, "onOpenBrowser");
        Intrinsics3.m34267g(onActivateLicense, "onActivateLicense");
        SceneDialogPackager3.m1345b(activity, "Already purchased dialog", null, sourceView, new a(telemetry, refPage, onOpenBrowser, activity, activateLicenseUrl, licenseUrl, onActivateLicense, adBlockerUrl), 4, null);
    }

    /* JADX INFO: renamed from: b */
    public static final void m39466b(RelatedToLicense relatedToLicense, Activity activity, EventRefererPage refPage, InterfaceC10177a<? extends CheckLicenseActivationState> onCheckLicenseState) {
        Intrinsics3.m34267g(relatedToLicense, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(refPage, "refPage");
        Intrinsics3.m34267g(onCheckLicenseState, "onCheckLicenseState");
        SceneDialogPackager3.m1345b(activity, "Check license dialog", null, null, new b(onCheckLicenseState, activity, refPage), 4, null);
    }

    /* JADX INFO: renamed from: w2.i$a */
    /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", "b", "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ TelemetryViewModel f41378e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ EventRefererPage f41379i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<Unit> f41380j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Activity f41381k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f41382l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ String f41383m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Function1<String, LicenseActivationState> f41384n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ String f41385o;

        /* JADX INFO: renamed from: w2.i$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11723a extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TelemetryViewModel f41386e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ EventRefererPage f41387i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ EventRefererPage f41388j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f41389k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC10177a<Unit> f41390l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Activity f41391m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ String f41392n;

            /* JADX INFO: renamed from: w2.i$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11724a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TelemetryViewModel f41393e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EventRefererPage f41394i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ EventRefererPage f41395j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ int f41396k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ InterfaceC10177a<Unit> f41397l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Activity f41398m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ String f41399n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11724a(TelemetryViewModel telemetryViewModel, EventRefererPage eventRefererPage, EventRefererPage eventRefererPage2, int i10, InterfaceC10177a<Unit> interfaceC10177a, Activity activity, String str) {
                    super(1);
                    this.f41393e = telemetryViewModel;
                    this.f41394i = eventRefererPage;
                    this.f41395j = eventRefererPage2;
                    this.f41396k = i10;
                    this.f41397l = interfaceC10177a;
                    this.f41398m = activity;
                    this.f41399n = str;
                }

                /* JADX INFO: renamed from: e */
                public static final void m39474e(final TelemetryViewModel telemetry, final EventRefererPage alreadyPurchasedDialogPage, final EventRefererPage enterActivationCodeDialogPage, final int i10, final InterfaceC10177a onOpenBrowser, final Activity activity, final String activateLicenseUrl, final View view, final SceneDialog dialog) {
                    Intrinsics3.m34267g(telemetry, "$telemetry");
                    Intrinsics3.m34267g(alreadyPurchasedDialogPage, "$alreadyPurchasedDialogPage");
                    Intrinsics3.m34267g(enterActivationCodeDialogPage, "$enterActivationCodeDialogPage");
                    Intrinsics3.m34267g(onOpenBrowser, "$onOpenBrowser");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(activateLicenseUrl, "$activateLicenseUrl");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(dialog, "dialog");
                    ((ConstructITI) view.findViewById(C7990f.f28094w3)).setOnClickListener(new View.OnClickListener() { // from class: w2.g
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            RelatedToLicenseExtensions.a.C11723a.C11724a.m39475f(telemetry, alreadyPurchasedDialogPage, enterActivationCodeDialogPage, dialog, i10, view2);
                        }
                    });
                    ((ConstructITI) view.findViewById(C7990f.f28086v6)).setOnClickListener(new View.OnClickListener() { // from class: w2.h
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            RelatedToLicenseExtensions.a.C11723a.C11724a.m39476g(telemetry, alreadyPurchasedDialogPage, dialog, onOpenBrowser, activity, activateLicenseUrl, view, view2);
                        }
                    });
                }

                /* JADX INFO: renamed from: f */
                public static final void m39475f(TelemetryViewModel telemetry, EventRefererPage alreadyPurchasedDialogPage, EventRefererPage enterActivationCodeDialogPage, SceneDialog dialog, int i10, View view) {
                    Intrinsics3.m34267g(telemetry, "$telemetry");
                    Intrinsics3.m34267g(alreadyPurchasedDialogPage, "$alreadyPurchasedDialogPage");
                    Intrinsics3.m34267g(enterActivationCodeDialogPage, "$enterActivationCodeDialogPage");
                    Intrinsics3.m34267g(dialog, "$dialog");
                    telemetry.m7880a(EventName2.EnterActivationCodeClick, alreadyPurchasedDialogPage);
                    telemetry.m7881b(enterActivationCodeDialogPage, alreadyPurchasedDialogPage);
                    dialog.mo23881e(i10);
                }

                /* JADX INFO: renamed from: g */
                public static final void m39476g(TelemetryViewModel telemetry, EventRefererPage alreadyPurchasedDialogPage, SceneDialog dialog, InterfaceC10177a onOpenBrowser, Activity activity, String activateLicenseUrl, View view, View view2) {
                    Intrinsics3.m34267g(telemetry, "$telemetry");
                    Intrinsics3.m34267g(alreadyPurchasedDialogPage, "$alreadyPurchasedDialogPage");
                    Intrinsics3.m34267g(dialog, "$dialog");
                    Intrinsics3.m34267g(onOpenBrowser, "$onOpenBrowser");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(activateLicenseUrl, "$activateLicenseUrl");
                    Intrinsics3.m34267g(view, "$view");
                    telemetry.m7880a(EventName2.LoginClick, alreadyPurchasedDialogPage);
                    dialog.dismiss();
                    onOpenBrowser.invoke();
                    Navigation2.m29027F(Navigation2.f32346a, activity, activateLicenseUrl, view, false, 8, null);
                }

                /* JADX INFO: renamed from: d */
                public final void m39477d(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final TelemetryViewModel telemetryViewModel = this.f41393e;
                    final EventRefererPage eventRefererPage = this.f41394i;
                    final EventRefererPage eventRefererPage2 = this.f41395j;
                    final int i10 = this.f41396k;
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f41397l;
                    final Activity activity = this.f41398m;
                    final String str = this.f41399n;
                    customView.m2894a(new ActViewConfiguration3() { // from class: w2.f
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToLicenseExtensions.a.C11723a.C11724a.m39474e(telemetryViewModel, eventRefererPage, eventRefererPage2, i10, interfaceC10177a, activity, str, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m39477d(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11723a(TelemetryViewModel telemetryViewModel, EventRefererPage eventRefererPage, EventRefererPage eventRefererPage2, int i10, InterfaceC10177a<Unit> interfaceC10177a, Activity activity, String str) {
                super(1);
                this.f41386e = telemetryViewModel;
                this.f41387i = eventRefererPage;
                this.f41388j = eventRefererPage2;
                this.f41389k = i10;
                this.f41390l = interfaceC10177a;
                this.f41391m = activity;
                this.f41392n = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m39470a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29719c);
                defaultAct.m3166e(C7991g.f28281X4, new C11724a(this.f41386e, this.f41387i, this.f41388j, this.f41389k, this.f41390l, this.f41391m, this.f41392n));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m39470a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(TelemetryViewModel telemetryViewModel, EventRefererPage eventRefererPage, InterfaceC10177a<Unit> interfaceC10177a, Activity activity, String str, String str2, Function1<? super String, ? extends LicenseActivationState> function1, String str3) {
            super(1);
            this.f41378e = telemetryViewModel;
            this.f41379i = eventRefererPage;
            this.f41380j = interfaceC10177a;
            this.f41381k = activity;
            this.f41382l = str;
            this.f41383m = str2;
            this.f41384n = function1;
            this.f41385o = str3;
        }

        /* JADX INFO: renamed from: c */
        public static final void m39468c(TelemetryViewModel telemetry, EventRefererPage alreadyPurchasedDialogPage, EventRefererPage refPage, SceneDialog it) {
            Intrinsics3.m34267g(telemetry, "$telemetry");
            Intrinsics3.m34267g(alreadyPurchasedDialogPage, "$alreadyPurchasedDialogPage");
            Intrinsics3.m34267g(refPage, "$refPage");
            Intrinsics3.m34267g(it, "it");
            telemetry.m7881b(alreadyPurchasedDialogPage, refPage);
        }

        /* JADX INFO: renamed from: b */
        public final void m39469b(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            final EventRefererPage eventRefererPage = EventRefererPage.AlreadyPurchasedDialog;
            EventRefererPage eventRefererPage2 = EventRefererPage.EnterActivationCodeDialog;
            final TelemetryViewModel telemetryViewModel = this.f41378e;
            final EventRefererPage eventRefererPage3 = this.f41379i;
            sceneDialog.m1337i(new DialogInterface.f() { // from class: w2.e
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    RelatedToLicenseExtensions.a.m39468c(telemetryViewModel, eventRefererPage, eventRefererPage3, (SceneDialog) dialogInterface);
                }
            });
            sceneDialog.m1329a(iM1333e, "Already purchased act", new C11723a(this.f41378e, eventRefererPage, eventRefererPage2, iM1333e2, this.f41380j, this.f41381k, this.f41382l));
            sceneDialog.m1329a(iM1333e2, "Enter activation code act", new b(this.f41383m, this.f41378e, eventRefererPage2, this.f41384n, this.f41381k, this.f41385o, this.f41379i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m39469b(sceneDialogPackager2);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: w2.i$a$b */
        /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f41400e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TelemetryViewModel f41401i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ EventRefererPage f41402j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<String, LicenseActivationState> f41403k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Activity f41404l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f41405m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ EventRefererPage f41406n;

            /* JADX INFO: renamed from: w2.i$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11725a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ String f41407e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11725a(String str) {
                    super(1);
                    this.f41407e = str;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    int i10 = C7996l.f29891g;
                    Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f41407e}, 1)), 63);
                    return spannedFromHtml == null ? "" : spannedFromHtml;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(String str, TelemetryViewModel telemetryViewModel, EventRefererPage eventRefererPage, Function1<? super String, ? extends LicenseActivationState> function1, Activity activity, String str2, EventRefererPage eventRefererPage2) {
                super(1);
                this.f41400e = str;
                this.f41401i = telemetryViewModel;
                this.f41402j = eventRefererPage;
                this.f41403k = function1;
                this.f41404l = activity;
                this.f41405m = str2;
                this.f41406n = eventRefererPage2;
            }

            /* JADX INFO: renamed from: a */
            public final void m39478a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                Ref4 ref4 = new Ref4();
                defaultAct.getTitle().m29804h(C7996l.f30148m);
                defaultAct.m3169h().m1317i(new C11725a(this.f41400e));
                defaultAct.m3166e(C7991g.f28314c5, new C11726b(ref4, this.f41401i, this.f41402j, this.f41403k, this.f41404l, this.f41405m, this.f41406n));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m39478a(defaultActPackager);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: w2.i$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "c", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11726b extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f41408e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ TelemetryViewModel f41409i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ EventRefererPage f41410j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function1<String, LicenseActivationState> f41411k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Activity f41412l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ String f41413m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ EventRefererPage f41414n;

                /* JADX INFO: renamed from: w2.i$a$b$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11727a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Function1<String, LicenseActivationState> f41415e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ String f41416i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Threading f41417j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Ref4<ConstructLEIT> f41418k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ ConstructButton f41419l;

                    /* JADX INFO: renamed from: m */
                    public final /* synthetic */ Activity f41420m;

                    /* JADX INFO: renamed from: n */
                    public final /* synthetic */ SceneDialog f41421n;

                    /* JADX INFO: renamed from: o */
                    public final /* synthetic */ String f41422o;

                    /* JADX INFO: renamed from: p */
                    public final /* synthetic */ EventRefererPage f41423p;

                    /* JADX INFO: renamed from: w2.i$a$b$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11728a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<ConstructLEIT> f41424e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ ConstructButton f41425i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ LicenseActivationState f41426j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ Activity f41427k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ SceneDialog f41428l;

                        /* JADX INFO: renamed from: m */
                        public final /* synthetic */ String f41429m;

                        /* JADX INFO: renamed from: n */
                        public final /* synthetic */ EventRefererPage f41430n;

                        /* JADX INFO: renamed from: w2.i$a$b$b$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: RelatedToLicenseExtensions.kt */
                        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11729a extends Lambda implements InterfaceC10177a<Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ Activity f41431e;

                            /* JADX INFO: renamed from: i */
                            public final /* synthetic */ SceneDialog f41432i;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11729a(Activity activity, SceneDialog sceneDialog) {
                                super(0);
                                this.f41431e = activity;
                                this.f41432i = sceneDialog;
                            }

                            @Override // p488t7.InterfaceC10177a
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.f31232a;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                Navigation2.m29025B(Navigation2.f32346a, this.f41431e, MainActivity.class, new int[]{C7990f.f27909f5}, C7990f.f28096w5, null, 16, null);
                                this.f41432i.dismiss();
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11728a(Ref4<ConstructLEIT> ref4, ConstructButton constructButton, LicenseActivationState licenseActivationState, Activity activity, SceneDialog sceneDialog, String str, EventRefererPage eventRefererPage) {
                            super(0);
                            this.f41424e = ref4;
                            this.f41425i = constructButton;
                            this.f41426j = licenseActivationState;
                            this.f41427k = activity;
                            this.f41428l = sceneDialog;
                            this.f41429m = str;
                            this.f41430n = eventRefererPage;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Spanned spannedFromHtml;
                            TextView textView;
                            ConstructLEIT constructLEIT = this.f41424e.f36707e;
                            if (constructLEIT != null) {
                                constructLEIT.setEnabled(true);
                            }
                            ConstructButton button = this.f41425i;
                            Intrinsics3.m34266f(button, "$button");
                            EndImage.a.m37253b(button, null, false, 2, null);
                            LicenseActivationState licenseActivationState = this.f41426j;
                            if (licenseActivationState instanceof LicenseActivationState.Success) {
                                Navigation2 navigation2 = Navigation2.f32346a;
                                Activity activity = this.f41427k;
                                Bundle bundle = new Bundle();
                                LicenseActivationState licenseActivationState2 = this.f41426j;
                                EventRefererPage eventRefererPage = this.f41430n;
                                bundle.putSerializable("LICENSE_OR_TRIAL_SUCCESS_ACTIVATION_STRATEGY_KEY", ((LicenseActivationState.Success) licenseActivationState2).getStrategy());
                                BundleExtensions.m39803i(bundle, eventRefererPage);
                                Unit unit = Unit.f31232a;
                                Navigation2.m29032x(navigation2, activity, LicenseOrTrialSuccessActivationActivity.class, bundle, null, null, 0, 56, null);
                                this.f41428l.dismiss();
                                return;
                            }
                            if (licenseActivationState instanceof LicenseActivationState.LicenseBlocked) {
                                ConstructLEIT constructLEIT2 = this.f41424e.f36707e;
                                if (constructLEIT2 != null) {
                                    constructLEIT2.m24367y(C7996l.f29934h, 1);
                                    return;
                                }
                                return;
                            }
                            if (licenseActivationState instanceof LicenseActivationState.LicenseExpired) {
                                ConstructLEIT constructLEIT3 = this.f41424e.f36707e;
                                if (constructLEIT3 != null) {
                                    constructLEIT3.m24367y(C7996l.f29977i, 1);
                                    return;
                                }
                                return;
                            }
                            if (licenseActivationState instanceof LicenseActivationState.d) {
                                ConstructLEIT constructLEIT4 = this.f41424e.f36707e;
                                if (constructLEIT4 != null) {
                                    constructLEIT4.m24367y(C7996l.f30062k, 1);
                                    return;
                                }
                                return;
                            }
                            if (licenseActivationState instanceof LicenseActivationState.f) {
                                String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(this.f41427k, C7986b.f27273G), false);
                                ConstructLEIT constructLEIT5 = this.f41424e.f36707e;
                                if (constructLEIT5 != null) {
                                    Activity activity2 = this.f41427k;
                                    int i10 = C7996l.f30105l;
                                    spannedFromHtml = i10 != 0 ? HtmlCompat.fromHtml(activity2.getString(i10, Arrays.copyOf(new Object[]{strM40367c, "support"}, 2)), 63) : null;
                                    constructLEIT5.m24368z(spannedFromHtml != null ? spannedFromHtml : "", 1);
                                }
                                ConstructLEIT constructLEIT6 = this.f41424e.f36707e;
                                if (constructLEIT6 != null && (textView = (TextView) constructLEIT6.findViewById(C8499f.f33216a)) != null) {
                                    textView.setMovementMethod(new CustomizableLinkMovementMethod(textView, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("support", new C11729a(this.f41427k, this.f41428l))}));
                                }
                                ConstructButton constructButton = this.f41425i;
                                if (constructButton == null) {
                                    return;
                                }
                                constructButton.setEnabled(true);
                                return;
                            }
                            if (licenseActivationState instanceof LicenseActivationState.LicenseMaxedOut) {
                                String strM40367c2 = ColorExtensions.m40367c(ColorExtensions.m40365a(this.f41427k, C7986b.f27273G), false);
                                ConstructLEIT constructLEIT7 = this.f41424e.f36707e;
                                TextView textView2 = constructLEIT7 != null ? (TextView) constructLEIT7.findViewById(C8499f.f33216a) : null;
                                if (textView2 != null) {
                                    textView2.setMovementMethod(LinkMovementMethod.getInstance());
                                }
                                ConstructLEIT constructLEIT8 = this.f41424e.f36707e;
                                if (constructLEIT8 != null) {
                                    Activity activity3 = this.f41427k;
                                    int i11 = C7996l.f30019j;
                                    spannedFromHtml = i11 != 0 ? HtmlCompat.fromHtml(activity3.getString(i11, Arrays.copyOf(new Object[]{strM40367c2, this.f41429m}, 2)), 63) : null;
                                    constructLEIT8.m24368z(spannedFromHtml != null ? spannedFromHtml : "", 1);
                                }
                                ConstructButton constructButton2 = this.f41425i;
                                if (constructButton2 == null) {
                                    return;
                                }
                                constructButton2.setEnabled(false);
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11727a(Function1<? super String, ? extends LicenseActivationState> function1, String str, Threading threading, Ref4<ConstructLEIT> ref4, ConstructButton constructButton, Activity activity, SceneDialog sceneDialog, String str2, EventRefererPage eventRefererPage) {
                        super(0);
                        this.f41415e = function1;
                        this.f41416i = str;
                        this.f41417j = threading;
                        this.f41418k = ref4;
                        this.f41419l = constructButton;
                        this.f41420m = activity;
                        this.f41421n = sceneDialog;
                        this.f41422o = str2;
                        this.f41423p = eventRefererPage;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        SerialWorkExecutor2.m34952a(this.f41417j.mo34953a(), new C11728a(this.f41418k, this.f41419l, this.f41415e.invoke(this.f41416i), this.f41420m, this.f41421n, this.f41422o, this.f41423p));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11726b(Ref4<ConstructLEIT> ref4, TelemetryViewModel telemetryViewModel, EventRefererPage eventRefererPage, Function1<? super String, ? extends LicenseActivationState> function1, Activity activity, String str, EventRefererPage eventRefererPage2) {
                    super(1);
                    this.f41408e = ref4;
                    this.f41409i = telemetryViewModel;
                    this.f41410j = eventRefererPage;
                    this.f41411k = function1;
                    this.f41412l = activity;
                    this.f41413m = str;
                    this.f41414n = eventRefererPage2;
                }

                /* JADX WARN: Type inference failed for: r0v1, types: [T, android.view.View] */
                /* JADX INFO: renamed from: d */
                public static final void m39482d(final Ref4 input, final TelemetryViewModel telemetry, final EventRefererPage enterActivationCodeDialogPage, final Function1 onActivateLicense, final Activity activity, final String adBlockerUrl, final EventRefererPage refPage, View view, final SceneDialog dialog) {
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(telemetry, "$telemetry");
                    Intrinsics3.m34267g(enterActivationCodeDialogPage, "$enterActivationCodeDialogPage");
                    Intrinsics3.m34267g(onActivateLicense, "$onActivateLicense");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(adBlockerUrl, "$adBlockerUrl");
                    Intrinsics3.m34267g(refPage, "$refPage");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(dialog, "dialog");
                    final ConstructButton constructButton = (ConstructButton) view.findViewById(C7990f.f27584C1);
                    ?? FindViewById = view.findViewById(C7990f.f27950j2);
                    input.f36707e = FindViewById;
                    ConstructLEIT constructLEIT = (ConstructLEIT) FindViewById;
                    if (constructLEIT != null) {
                        constructLEIT.mo23417k(new C11730b(input, constructButton));
                    }
                    constructButton.setOnClickListener(new View.OnClickListener() { // from class: w2.k
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            RelatedToLicenseExtensions.a.b.C11726b.m39483e(telemetry, enterActivationCodeDialogPage, input, constructButton, onActivateLicense, activity, dialog, adBlockerUrl, refPage, view2);
                        }
                    });
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: e */
                public static final void m39483e(TelemetryViewModel telemetry, EventRefererPage enterActivationCodeDialogPage, Ref4 input, ConstructButton constructButton, Function1 onActivateLicense, Activity activity, SceneDialog dialog, String adBlockerUrl, EventRefererPage refPage, View view) {
                    String trimmedText;
                    Intrinsics3.m34267g(telemetry, "$telemetry");
                    Intrinsics3.m34267g(enterActivationCodeDialogPage, "$enterActivationCodeDialogPage");
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(onActivateLicense, "$onActivateLicense");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(dialog, "$dialog");
                    Intrinsics3.m34267g(adBlockerUrl, "$adBlockerUrl");
                    Intrinsics3.m34267g(refPage, "$refPage");
                    telemetry.m7880a(EventName2.ActivateButtonClick, enterActivationCodeDialogPage);
                    ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                    if (constructLEIT != null && (trimmedText = constructLEIT.getTrimmedText()) != null) {
                        String str = StringsJVM.m8997y(trimmedText) ^ true ? trimmedText : null;
                        if (str != null) {
                            ConstructLEIT constructLEIT2 = (ConstructLEIT) input.f36707e;
                            if (constructLEIT2 != null) {
                                constructLEIT2.setEnabled(false);
                            }
                            if (constructButton != null) {
                                constructButton.setEnabled(false);
                            }
                            constructButton.mo23416j(C7989e.f27544w3, true);
                            Threading threading = (Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null);
                            threading.getBackground().mo34931d(new C11727a(onActivateLicense, str, threading, input, constructButton, activity, dialog, adBlockerUrl, refPage));
                            return;
                        }
                    }
                    ConstructLEIT constructLEIT3 = (ConstructLEIT) input.f36707e;
                    if (constructLEIT3 != null) {
                        constructLEIT3.m24367y(C7996l.f29025Lf, 1);
                    }
                }

                /* JADX INFO: renamed from: c */
                public final void m39484c(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<ConstructLEIT> ref4 = this.f41408e;
                    final TelemetryViewModel telemetryViewModel = this.f41409i;
                    final EventRefererPage eventRefererPage = this.f41410j;
                    final Function1<String, LicenseActivationState> function1 = this.f41411k;
                    final Activity activity = this.f41412l;
                    final String str = this.f41413m;
                    final EventRefererPage eventRefererPage2 = this.f41414n;
                    customView.m2894a(new ActViewConfiguration3() { // from class: w2.j
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            RelatedToLicenseExtensions.a.b.C11726b.m39482d(ref4, telemetryViewModel, eventRefererPage, function1, activity, str, eventRefererPage2, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m39484c(actViewConfiguration2);
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: w2.i$a$b$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: InputExtensions.kt */
                @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"w2/i$a$b$b$b", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
                public static final class C11730b implements TextWatcher {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4 f41433e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ ConstructButton f41434i;

                    public C11730b(Ref4 ref4, ConstructButton constructButton) {
                        this.f41433e = ref4;
                        this.f41434i = constructButton;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // android.text.TextWatcher
                    public void afterTextChanged(Editable s10) {
                        ConstructLEIT constructLEIT = (ConstructLEIT) this.f41433e.f36707e;
                        if (constructLEIT != null) {
                            constructLEIT.m24364v();
                        }
                        ConstructButton constructButton = this.f41434i;
                        if (constructButton != null) {
                            constructButton.setEnabled(true);
                        }
                    }

                    @Override // android.text.TextWatcher
                    public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                    }

                    @Override // android.text.TextWatcher
                    public void onTextChanged(CharSequence text, int start, int before, int count) {
                    }
                }
            }
        }
    }
}
