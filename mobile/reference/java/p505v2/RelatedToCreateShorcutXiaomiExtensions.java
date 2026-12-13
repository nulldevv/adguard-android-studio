package p505v2;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.Spanned;
import android.view.View;
import androidx.core.text.HtmlCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Arrays;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p055F4.DefaultActPackager;
import p315e.C7996l;
import p323e7.Unit;
import p343g5.Navigation2;
import p488t7.InterfaceC10177a;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p539y4.DialogThemeStrategy;
import p539y4.SceneDialog;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;

/* JADX INFO: renamed from: v2.q, reason: use source file name */
/* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aC\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u000b\u0010\f\u001a7\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00060\u000f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000e\u001a\u00020\r2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lv2/w;", "Landroid/app/Activity;", "activity", "Landroid/view/View;", "sourceView", "Lkotlin/Function0;", "Le7/E;", "doNotShowAgainAction", "onDismissAction", "Ly4/d;", "Ly4/b;", "c", "(Lv2/w;Landroid/app/Activity;Landroid/view/View;Lt7/a;Lt7/a;)Ly4/d;", "", "nextScene", "Lkotlin/Function1;", "LF4/c;", "b", "(Landroid/app/Activity;ILt7/a;)Lkotlin/jvm/functions/Function1;", DateTokenConverter.CONVERTER_KEY, "(Landroid/app/Activity;)V", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class RelatedToCreateShorcutXiaomiExtensions {

    /* JADX INFO: renamed from: v2.q$a */
    /* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DefaultActPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Activity f41101e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f41102i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<Unit> f41103j;

        /* JADX INFO: renamed from: v2.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11716a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final C11716a f41104e = new C11716a();

            public C11716a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                String string;
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29003Kz;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
                return (spannedFromHtml == null || (string = spannedFromHtml.toString()) == null) ? "" : string;
            }
        }

        /* JADX INFO: renamed from: v2.q$a$b */
        /* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<ActButtons, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Activity f41105e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f41106i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10177a<Unit> f41107j;

            /* JADX INFO: renamed from: v2.q$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11717a extends Lambda implements Function1<ActButtons3, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Activity f41108e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f41109i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11717a(Activity activity, int i10) {
                    super(1);
                    this.f41108e = activity;
                    this.f41109i = i10;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m39253c(Activity activity, int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    RelatedToCreateShorcutXiaomiExtensions.m39248d(activity);
                    dialog.mo23881e(i10);
                }

                /* JADX INFO: renamed from: b */
                public final void m39254b(ActButtons3 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28961Jz);
                    final Activity activity = this.f41108e;
                    final int i10 = this.f41109i;
                    positive.m2910d(new DialogInterface.b() { // from class: v2.r
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToCreateShorcutXiaomiExtensions.a.b.C11717a.m39253c(activity, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                    m39254b(actButtons3);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: v2.q$a$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11718b extends Lambda implements Function1<ActButtons3, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f41110e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f41111i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11718b(InterfaceC10177a<Unit> interfaceC10177a, int i10) {
                    super(1);
                    this.f41110e = interfaceC10177a;
                    this.f41111i = i10;
                }

                /* JADX INFO: renamed from: c */
                public static final void m39256c(InterfaceC10177a doNotShowAgainAction, int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(doNotShowAgainAction, "$doNotShowAgainAction");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    doNotShowAgainAction.invoke();
                    dialog.mo23881e(i10);
                }

                /* JADX INFO: renamed from: b */
                public final void m39257b(ActButtons3 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f28919Iz);
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f41110e;
                    final int i10 = this.f41111i;
                    neutral.m2910d(new DialogInterface.b() { // from class: v2.s
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToCreateShorcutXiaomiExtensions.a.b.C11718b.m39256c(interfaceC10177a, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                    m39257b(actButtons3);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Activity activity, int i10, InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f41105e = activity;
                this.f41106i = i10;
                this.f41107j = interfaceC10177a;
            }

            /* JADX INFO: renamed from: a */
            public final void m39251a(ActButtons buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m2884q(new C11717a(this.f41105e, this.f41106i));
                buttons.m2883o(new C11718b(this.f41107j, this.f41106i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                m39251a(actButtons);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity, int i10, InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f41101e = activity;
            this.f41102i = i10;
            this.f41103j = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final void m39249a(DefaultActPackager defaultActPackager) {
            Intrinsics3.m34267g(defaultActPackager, "$this$null");
            defaultActPackager.getTitle().m29804h(C7996l.f29045Lz);
            defaultActPackager.m3169h().m1317i(C11716a.f41104e);
            defaultActPackager.m3165d(new b(this.f41101e, this.f41102i, this.f41103j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
            m39249a(defaultActPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: v2.q$b */
    /* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Activity f41112e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f41113i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<Unit> f41114j;

        /* JADX INFO: renamed from: v2.q$b$a */
        /* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public static final a f41115e = new a();

            public a() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                String string;
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f29003Kz;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
                return (spannedFromHtml == null || (string = spannedFromHtml.toString()) == null) ? "" : string;
            }
        }

        /* JADX INFO: renamed from: v2.q$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11719b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Activity f41116e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC10177a<Unit> f41117i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref f41118j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC10177a<Unit> f41119k;

            /* JADX INFO: renamed from: v2.q$b$b$a */
            /* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Activity f41120e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterfaceC10177a<Unit> f41121i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref f41122j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Activity activity, InterfaceC10177a<Unit> interfaceC10177a, Ref ref) {
                    super(1);
                    this.f41120e = activity;
                    this.f41121i = interfaceC10177a;
                    this.f41122j = ref;
                }

                /* JADX INFO: renamed from: c */
                public static final void m39264c(Activity activity, InterfaceC10177a onDismissAction, Ref dismissActionCalled, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(onDismissAction, "$onDismissAction");
                    Intrinsics3.m34267g(dismissActionCalled, "$dismissActionCalled");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    RelatedToCreateShorcutXiaomiExtensions.m39248d(activity);
                    dialog.dismiss();
                    onDismissAction.invoke();
                    dismissActionCalled.f36704e = true;
                }

                /* JADX INFO: renamed from: b */
                public final void m39265b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28961Jz);
                    final Activity activity = this.f41120e;
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f41121i;
                    final Ref ref = this.f41122j;
                    positive.m1757e(new DialogInterface.b() { // from class: v2.u
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToCreateShorcutXiaomiExtensions.b.C11719b.a.m39264c(activity, interfaceC10177a, ref, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m39265b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: v2.q$b$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: RelatedToCreateShorcutXiaomiExtensions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11720b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f41123e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11720b(InterfaceC10177a<Unit> interfaceC10177a) {
                    super(1);
                    this.f41123e = interfaceC10177a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m39267c(InterfaceC10177a doNotShowAgainAction, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(doNotShowAgainAction, "$doNotShowAgainAction");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    doNotShowAgainAction.invoke();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m39268b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f28919Iz);
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f41123e;
                    neutral.m1757e(new DialogInterface.b() { // from class: v2.v
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            RelatedToCreateShorcutXiaomiExtensions.b.C11719b.C11720b.m39267c(interfaceC10177a, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m39268b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11719b(Activity activity, InterfaceC10177a<Unit> interfaceC10177a, Ref ref, InterfaceC10177a<Unit> interfaceC10177a2) {
                super(1);
                this.f41116e = activity;
                this.f41117i = interfaceC10177a;
                this.f41118j = ref;
                this.f41119k = interfaceC10177a2;
            }

            /* JADX INFO: renamed from: a */
            public final void m39262a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f41116e, this.f41117i, this.f41118j));
                buttons.m1770o(new C11720b(this.f41119k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m39262a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Activity activity, InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<Unit> interfaceC10177a2) {
            super(1);
            this.f41112e = activity;
            this.f41113i = interfaceC10177a;
            this.f41114j = interfaceC10177a2;
        }

        /* JADX INFO: renamed from: c */
        public static final void m39259c(Ref dismissActionCalled, InterfaceC10177a onDismissAction, Dialog it) {
            Intrinsics3.m34267g(dismissActionCalled, "$dismissActionCalled");
            Intrinsics3.m34267g(onDismissAction, "$onDismissAction");
            Intrinsics3.m34267g(it, "it");
            if (dismissActionCalled.f36704e) {
                return;
            }
            onDismissAction.invoke();
        }

        /* JADX INFO: renamed from: b */
        public final void m39260b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            final Ref ref = new Ref();
            defaultDialog.getTitle().m29804h(C7996l.f29045Lz);
            defaultDialog.m1281o().m1317i(a.f41115e);
            defaultDialog.m1296A(new C11719b(this.f41112e, this.f41113i, ref, this.f41114j));
            final InterfaceC10177a<Unit> interfaceC10177a = this.f41113i;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: v2.t
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    RelatedToCreateShorcutXiaomiExtensions.b.m39259c(ref, interfaceC10177a, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m39260b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Function1<DefaultActPackager, Unit> m39246b(Activity activity, int i10, InterfaceC10177a<Unit> doNotShowAgainAction) {
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(doNotShowAgainAction, "doNotShowAgainAction");
        return new a(activity, i10, doNotShowAgainAction);
    }

    /* JADX INFO: renamed from: c */
    public static final DialogInterface<Dialog> m39247c(RelatedToCreateShortcutXiaomi relatedToCreateShortcutXiaomi, Activity activity, View sourceView, InterfaceC10177a<Unit> doNotShowAgainAction, InterfaceC10177a<Unit> onDismissAction) {
        Intrinsics3.m34267g(relatedToCreateShortcutXiaomi, "<this>");
        Intrinsics3.m34267g(activity, "activity");
        Intrinsics3.m34267g(sourceView, "sourceView");
        Intrinsics3.m34267g(doNotShowAgainAction, "doNotShowAgainAction");
        Intrinsics3.m34267g(onDismissAction, "onDismissAction");
        return DefaultDialogPackager2.m1301a(activity, "Create shortcut Xiaomi dialog", DialogThemeStrategy.FollowParent, sourceView, new b(activity, onDismissAction, doNotShowAgainAction));
    }

    /* JADX INFO: renamed from: d */
    public static final void m39248d(Activity activity) {
        try {
            try {
                Intent intent = new Intent("miui.intent.action.APP_PERM_EDITOR");
                intent.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity");
                intent.putExtra("extra_pkgname", activity.getPackageName());
                activity.startActivity(intent);
            } catch (Throwable unused) {
                Navigation2.f32346a.m29057z(activity);
            }
        } catch (Throwable unused2) {
            Intent intent2 = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent2.setClassName("com.miui.securitycenter", "com.miui.permcenter.permissions.PermissionsEditorActivity");
            intent2.putExtra("extra_pkgname", activity.getPackageName());
            activity.startActivity(intent2);
        }
    }
}
