package p278b2;

import android.app.Activity;
import android.view.View;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p315e.C7996l;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.o0, reason: use source file name */
/* JADX INFO: compiled from: RelatedToWatchdogExtension.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lb2/m0;", "Landroid/app/Activity;", "activity", "Landroid/view/View;", "sourceView", "Lkotlin/Function0;", "Le7/E;", "negativeButtonAction", "a", "(Lb2/m0;Landroid/app/Activity;Landroid/view/View;Lt7/a;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RelatedToWatchdogExtension {

    /* JADX INFO: renamed from: b2.o0$a */
    /* JADX INFO: compiled from: RelatedToWatchdogExtension.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f13836e;

        /* JADX INFO: renamed from: b2.o0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToWatchdogExtension.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11037a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f13837e;

            /* JADX INFO: renamed from: b2.o0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToWatchdogExtension.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11038a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f13838e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11038a(InterfaceC10177a<Unit> interfaceC10177a) {
                    super(1);
                    this.f13838e = interfaceC10177a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m15309c(InterfaceC10177a negativeButtonAction, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(negativeButtonAction, "$negativeButtonAction");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    negativeButtonAction.invoke();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m15310b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28699Ds);
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f13838e;
                    positive.m1757e(new DialogInterface.b() { // from class: b2.n0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToWatchdogExtension.a.C11037a.C11038a.m15309c(interfaceC10177a, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m15310b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11037a(InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f13837e = interfaceC10177a;
            }

            /* JADX INFO: renamed from: a */
            public final void m15307a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11038a(this.f13837e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m15307a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f13836e = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final void m15306a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28785Fs);
            defaultDialog.m1281o().m1315g(C7996l.f28742Es);
            defaultDialog.m1296A(new C11037a(this.f13836e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m15306a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m15305a(RelatedToWatchdog relatedToWatchdog, Activity activity, View sourceView, InterfaceC10177a<Unit> negativeButtonAction) {
        Intrinsics3.m34267g(relatedToWatchdog, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(sourceView, "sourceView");
        Intrinsics3.m34267g(negativeButtonAction, "negativeButtonAction");
        DefaultDialogPackager2.m1302b(activity, "Alarm access permission watchdog dialog", null, sourceView, new a(negativeButtonAction), 4, null);
    }
}
