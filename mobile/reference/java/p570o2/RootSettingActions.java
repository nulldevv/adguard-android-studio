package p570o2;

import android.app.Activity;
import android.app.ActivityManager;
import android.view.View;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import java.util.Iterator;
import java.util.List;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: o2.l0, reason: use source file name */
/* JADX INFO: compiled from: RootSettingActions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JI\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0014\u0010\f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lo2/l0;", "", "<init>", "()V", "Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "", "showDialog", "Lkotlin/Function1;", "Le7/E;", "onExitConfirmed", "Lkotlin/Function0;", "onDialogShown", "b", "(Lo2/z0;Landroid/view/View;ZLkotlin/jvm/functions/Function1;Lt7/a;)V", "Landroid/app/Activity;", "activity", "c", "(Landroid/app/Activity;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class RootSettingActions {

    /* JADX INFO: renamed from: a */
    public static final RootSettingActions f38406a = new RootSettingActions();

    /* JADX INFO: renamed from: o2.l0$a */
    /* JADX INFO: compiled from: RootSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Activity f38407e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<Boolean, Unit> f38408i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<Unit> f38409j;

        /* JADX INFO: renamed from: o2.l0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RootSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11652a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructCTI> f38410e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11652a(Ref4<ConstructCTI> ref4) {
                super(1);
                this.f38410e = ref4;
            }

            /* JADX WARN: Type inference failed for: r2v1, types: [T, android.view.View] */
            /* JADX INFO: renamed from: c */
            public static final void m35999c(Ref4 neverAskCheckbox, View view, Dialog dialog) {
                Intrinsics3.m34267g(neverAskCheckbox, "$neverAskCheckbox");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                neverAskCheckbox.f36707e = view.findViewById(C7990f.f27787U6);
            }

            /* JADX INFO: renamed from: b */
            public final void m36000b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructCTI> ref4 = this.f38410e;
                customView.m1806a(new ViewConfiguration() { // from class: o2.k0
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        RootSettingActions.a.C11652a.m35999c(ref4, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m36000b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: o2.l0$a$b */
        /* JADX INFO: compiled from: RootSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructCTI> f38411e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Activity f38412i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<Boolean, Unit> f38413j;

            /* JADX INFO: renamed from: o2.l0$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RootSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11653a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructCTI> f38414e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Activity f38415i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Function1<Boolean, Unit> f38416j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11653a(Ref4<ConstructCTI> ref4, Activity activity, Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f38414e = ref4;
                    this.f38415i = activity;
                    this.f38416j = function1;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m36003c(Ref4 neverAskCheckbox, Activity activity, Function1 onExitConfirmed, Dialog dialog, DialogProgressAnimation progress) {
                    Intrinsics3.m34267g(neverAskCheckbox, "$neverAskCheckbox");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(onExitConfirmed, "$onExitConfirmed");
                    Intrinsics3.m34267g(dialog, "<anonymous parameter 0>");
                    Intrinsics3.m34267g(progress, "progress");
                    ConstructCTI constructCTI = (ConstructCTI) neverAskCheckbox.f36707e;
                    Boolean boolValueOf = constructCTI != null ? Boolean.valueOf(constructCTI.isChecked()) : null;
                    progress.start();
                    RootSettingActions.f38406a.m35994c(activity);
                    onExitConfirmed.invoke(boolValueOf);
                }

                /* JADX INFO: renamed from: b */
                public final void m36004b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29281Rj);
                    final Ref4<ConstructCTI> ref4 = this.f38414e;
                    final Activity activity = this.f38415i;
                    final Function1<Boolean, Unit> function1 = this.f38416j;
                    negative.m1757e(new DialogInterface.b() { // from class: o2.m0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RootSettingActions.a.b.C11653a.m36003c(ref4, activity, function1, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m36004b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Ref4<ConstructCTI> ref4, Activity activity, Function1<? super Boolean, Unit> function1) {
                super(1);
                this.f38411e = ref4;
                this.f38412i = activity;
                this.f38413j = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m36001a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11653a(this.f38411e, this.f38412i, this.f38413j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m36001a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Activity activity, Function1<? super Boolean, Unit> function1, InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f38407e = activity;
            this.f38408i = function1;
            this.f38409j = interfaceC10177a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m35996c(InterfaceC10177a onDialogShown, Dialog it) {
            Intrinsics3.m34267g(onDialogShown, "$onDialogShown");
            Intrinsics3.m34267g(it, "it");
            onDialogShown.invoke();
        }

        /* JADX INFO: renamed from: b */
        public final void m35997b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            Ref4 ref4 = new Ref4();
            defaultDialog.m1298C(C7991g.f28321d5, new C11652a(ref4));
            defaultDialog.m1296A(new b(ref4, this.f38407e, this.f38408i));
            final InterfaceC10177a<Unit> interfaceC10177a = this.f38409j;
            defaultDialog.m1290x(new DialogInterface.f() { // from class: o2.j0
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    RootSettingActions.a.m35996c(interfaceC10177a, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m35997b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m35993b(SettingHost host, View sourceView, boolean showDialog, Function1<? super Boolean, Unit> onExitConfirmed, InterfaceC10177a<Unit> onDialogShown) {
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(sourceView, "sourceView");
        Intrinsics3.m34267g(onExitConfirmed, "onExitConfirmed");
        Intrinsics3.m34267g(onDialogShown, "onDialogShown");
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null) {
            return;
        }
        if (showDialog) {
            DefaultDialogPackager2.m1302b(activityMo36149k, "Exit dialog", null, sourceView, new a(activityMo36149k, onExitConfirmed, onDialogShown), 4, null);
        } else {
            m35994c(activityMo36149k);
            onExitConfirmed.invoke(null);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m35994c(Activity activity) {
        List<ActivityManager.AppTask> appTasks;
        Object systemService = activity.getSystemService("activity");
        Unit unit = null;
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager != null && (appTasks = activityManager.getAppTasks()) != null) {
            Iterator<T> it = appTasks.iterator();
            while (it.hasNext()) {
                ((ActivityManager.AppTask) it.next()).finishAndRemoveTask();
            }
            unit = Unit.f31232a;
        }
        if (unit == null) {
            activity.finishAndRemoveTask();
        }
    }
}
