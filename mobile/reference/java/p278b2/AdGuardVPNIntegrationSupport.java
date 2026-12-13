package p278b2;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Unit;
import p343g5.Navigation2;
import p488t7.InterfaceC10177a;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: b2.a, reason: use source file name */
/* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0007B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000e\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u000e\u0010\u000fJ7\u0010\u0012\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u000b\u001a\u00020\n2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\f¢\u0006\u0004\b\u0012\u0010\u0013JC\u0010\u0017\u001a\u00020\u0006*\u00020\t2\u0006\u0010\u0015\u001a\u00020\u00142\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0010\b\u0002\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\f¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lb2/a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(Landroid/content/Context;)V", "Landroid/app/Activity;", "Landroid/view/View;", "sourceView", "Lkotlin/Function0;", "negativeButtonAction", "b", "(Landroid/app/Activity;Landroid/view/View;Lt7/a;)V", "onShow", "positiveButtonAction", "c", "(Landroid/app/Activity;Landroid/view/View;Lt7/a;Lt7/a;)V", "Lb2/a$a;", "strategy", "onDismissAction", DateTokenConverter.CONVERTER_KEY, "(Landroid/app/Activity;Lb2/a$a;Landroid/view/View;Lt7/a;Lt7/a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdGuardVPNIntegrationSupport {

    /* JADX INFO: renamed from: a */
    public static final AdGuardVPNIntegrationSupport f13745a = new AdGuardVPNIntegrationSupport();

    /* JADX INFO: renamed from: b2.a$a */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\n\rB/\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\r\u0010\u0010\u0082\u0001\u0002\u0012\u0013¨\u0006\u0014"}, m34209d2 = {"Lb2/a$a;", "", "", "appName", "", "title", "summary", "icon", "<init>", "(Ljava/lang/String;III)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "I", DateTokenConverter.CONVERTER_KEY, "()I", "c", "Lb2/a$a$a;", "Lb2/a$a$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String appName;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int summary;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int icon;

        /* JADX INFO: renamed from: b2.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lb2/a$a$a;", "Lb2/a$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class C11032a extends a {

            /* JADX INFO: renamed from: e */
            public static final C11032a f13750e = new C11032a();

            public C11032a() {
                super("AdGuard", C7996l.f29807e1, C7996l.f29679b1, C7989e.f27406U, null);
            }
        }

        /* JADX INFO: renamed from: b2.a$a$b */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lb2/a$a$b;", "Lb2/a$a;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends a {

            /* JADX INFO: renamed from: e */
            public static final b f13751e = new b();

            public b() {
                super("AdGuard VPN", C7996l.f29850f1, C7996l.f29721c1, C7989e.f27386P, null);
            }
        }

        public /* synthetic */ a(String str, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, i10, i11, i12);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAppName() {
            return this.appName;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getTitle() {
            return this.title;
        }

        public a(String str, @StringRes int i10, @StringRes int i11, @DrawableRes int i12) {
            this.appName = str;
            this.title = i10;
            this.summary = i11;
            this.icon = i12;
        }
    }

    /* JADX INFO: renamed from: b2.a$b */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f13752e;

        /* JADX INFO: renamed from: b2.a$b$a */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f13753e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: c */
            public static final void m15255c(View view, Dialog dialog) {
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ((ImageView) view.findViewById(C7990f.f27797V5)).setImageResource(C7989e.f27372M);
                ((TextView) view.findViewById(C7990f.f28133z9)).setText(C7996l.f29425V0);
                ((TextView) view.findViewById(C7990f.f27990m9)).setText(C7996l.f29383U0);
            }

            /* JADX INFO: renamed from: b */
            public final void m15256b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                customView.m1806a(new ViewConfiguration() { // from class: b2.b
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        AdGuardVPNIntegrationSupport.b.a.m15255c(view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m15256b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11033b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f13754e;

            /* JADX INFO: renamed from: b2.a$b$b$a */
            /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f13755e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(InterfaceC10177a<Unit> interfaceC10177a) {
                    super(1);
                    this.f13755e = interfaceC10177a;
                }

                /* JADX INFO: renamed from: c */
                public static final void m15259c(InterfaceC10177a negativeButtonAction, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(negativeButtonAction, "$negativeButtonAction");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    negativeButtonAction.invoke();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m15260b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29467W0);
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f13755e;
                    negative.m1757e(new DialogInterface.b() { // from class: b2.c
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AdGuardVPNIntegrationSupport.b.C11033b.a.m15259c(interfaceC10177a, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m15260b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11033b(InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f13754e = interfaceC10177a;
            }

            /* JADX INFO: renamed from: a */
            public final void m15257a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1774w(true);
                buttons.m1769m(new a(this.f13754e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m15257a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f13752e = interfaceC10177a;
        }

        /* JADX INFO: renamed from: a */
        public final void m15253a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1298C(C7991g.f28263U4, a.f13753e);
            defaultDialog.m1296A(new C11033b(this.f13752e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m15253a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b2.a$c */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<Unit> f13756e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f13757i;

        /* JADX INFO: renamed from: b2.a$c$a */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f13758e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m15265c(View view, Dialog dialog) {
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ((ImageView) view.findViewById(C7990f.f27797V5)).setImageResource(C7989e.f27408U1);
                ((TextView) view.findViewById(C7990f.f28133z9)).setText(C7996l.f29764d1);
                ((TextView) view.findViewById(C7990f.f27990m9)).setText(C7996l.f29636a1);
            }

            /* JADX INFO: renamed from: b */
            public final void m15266b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                customView.m1806a(new ViewConfiguration() { // from class: b2.e
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        AdGuardVPNIntegrationSupport.c.a.m15265c(view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m15266b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.a$c$b */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f13759e;

            /* JADX INFO: renamed from: b2.a$c$b$a */
            /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f13760e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(InterfaceC10177a<Unit> interfaceC10177a) {
                    super(1);
                    this.f13760e = interfaceC10177a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m15269c(InterfaceC10177a positiveButtonAction, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(positiveButtonAction, "$positiveButtonAction");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    positiveButtonAction.invoke();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m15270b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29551Y0);
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f13760e;
                    positive.m1757e(new DialogInterface.b() { // from class: b2.f
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AdGuardVPNIntegrationSupport.c.b.a.m15269c(interfaceC10177a, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m15270b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f13759e = interfaceC10177a;
            }

            /* JADX INFO: renamed from: a */
            public final void m15267a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f13759e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m15267a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<Unit> interfaceC10177a2) {
            super(1);
            this.f13756e = interfaceC10177a;
            this.f13757i = interfaceC10177a2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m15262c(InterfaceC10177a onShow, Dialog it) {
            Intrinsics3.m34267g(onShow, "$onShow");
            Intrinsics3.m34267g(it, "it");
            onShow.invoke();
        }

        /* JADX INFO: renamed from: b */
        public final void m15263b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1298C(C7991g.f28269V4, a.f13758e);
            defaultDialog.m1296A(new b(this.f13756e));
            final InterfaceC10177a<Unit> interfaceC10177a = this.f13757i;
            defaultDialog.m1290x(new DialogInterface.f() { // from class: b2.d
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    AdGuardVPNIntegrationSupport.c.m15262c(interfaceC10177a, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m15263b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b2.a$d */
    /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ a f13761e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ InterfaceC10177a<Unit> f13762i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<Unit> f13763j;

        /* JADX INFO: renamed from: b2.a$d$a */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ a f13764e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(a aVar) {
                super(1);
                this.f13764e = aVar;
            }

            /* JADX INFO: renamed from: c */
            public static final void m15275c(a strategy, View view, Dialog dialog) {
                Intrinsics3.m34267g(strategy, "$strategy");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ((ImageView) view.findViewById(C7990f.f27797V5)).setImageResource(strategy.getIcon());
                ((TextView) view.findViewById(C7990f.f28133z9)).setText(strategy.getTitle());
                ((TextView) view.findViewById(C7990f.f27990m9)).setText(strategy.getSummary());
            }

            /* JADX INFO: renamed from: b */
            public final void m15276b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final a aVar = this.f13764e;
                customView.m1806a(new ViewConfiguration() { // from class: b2.h
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        AdGuardVPNIntegrationSupport.d.a.m15275c(aVar, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m15276b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: b2.a$d$b */
        /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10177a<Unit> f13765e;

            /* JADX INFO: renamed from: b2.a$d$b$a */
            /* JADX INFO: compiled from: AdGuardVPNIntegrationSupport.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f13766e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(InterfaceC10177a<Unit> interfaceC10177a) {
                    super(1);
                    this.f13766e = interfaceC10177a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m15279c(InterfaceC10177a positiveButtonAction, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(positiveButtonAction, "$positiveButtonAction");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    positiveButtonAction.invoke();
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m15280b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29593Z0);
                    final InterfaceC10177a<Unit> interfaceC10177a = this.f13766e;
                    positive.m1757e(new DialogInterface.b() { // from class: b2.i
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AdGuardVPNIntegrationSupport.d.b.a.m15279c(interfaceC10177a, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m15280b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(InterfaceC10177a<Unit> interfaceC10177a) {
                super(1);
                this.f13765e = interfaceC10177a;
            }

            /* JADX INFO: renamed from: a */
            public final void m15277a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f13765e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m15277a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(a aVar, InterfaceC10177a<Unit> interfaceC10177a, InterfaceC10177a<Unit> interfaceC10177a2) {
            super(1);
            this.f13761e = aVar;
            this.f13762i = interfaceC10177a;
            this.f13763j = interfaceC10177a2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final void m15272c(InterfaceC10177a interfaceC10177a, Dialog it) {
            Intrinsics3.m34267g(it, "it");
            if (interfaceC10177a != null) {
                interfaceC10177a.invoke();
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m15273b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1298C(C7991g.f28275W4, new a(this.f13761e));
            defaultDialog.m1296A(new b(this.f13762i));
            final InterfaceC10177a<Unit> interfaceC10177a = this.f13763j;
            defaultDialog.m1289w(new DialogInterface.c() { // from class: b2.g
                @Override // p539y4.DialogInterface.c
                /* JADX INFO: renamed from: a */
                public final void mo698a(DialogInterface dialogInterface) {
                    AdGuardVPNIntegrationSupport.d.m15272c(interfaceC10177a, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m15273b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m15244e(AdGuardVPNIntegrationSupport adGuardVPNIntegrationSupport, Activity activity, a aVar, View view, InterfaceC10177a interfaceC10177a, InterfaceC10177a interfaceC10177a2, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            interfaceC10177a2 = null;
        }
        adGuardVPNIntegrationSupport.m15248d(activity, aVar, view, interfaceC10177a, interfaceC10177a2);
    }

    /* JADX INFO: renamed from: a */
    public final void m15245a(Context context) {
        Intrinsics3.m34267g(context, "context");
        Navigation2.m29027F(Navigation2.f32346a, context, "adguardvpn:home", null, false, 12, null);
    }

    /* JADX INFO: renamed from: b */
    public final void m15246b(Activity activity, View sourceView, InterfaceC10177a<Unit> negativeButtonAction) {
        Intrinsics3.m34267g(activity, "<this>");
        Intrinsics3.m34267g(sourceView, "sourceView");
        Intrinsics3.m34267g(negativeButtonAction, "negativeButtonAction");
        DefaultDialogPackager2.m1302b(activity, "Disable AdGuard VPN integration dialog", null, sourceView, new b(negativeButtonAction), 4, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m15247c(Activity activity, View sourceView, InterfaceC10177a<Unit> onShow, InterfaceC10177a<Unit> positiveButtonAction) {
        Intrinsics3.m34267g(activity, "<this>");
        Intrinsics3.m34267g(sourceView, "sourceView");
        Intrinsics3.m34267g(onShow, "onShow");
        Intrinsics3.m34267g(positiveButtonAction, "positiveButtonAction");
        DefaultDialogPackager2.m1302b(activity, "Install AdGuard VPN app", null, sourceView, new c(positiveButtonAction, onShow), 4, null);
    }

    /* JADX INFO: renamed from: d */
    public final void m15248d(Activity activity, a strategy, View view, InterfaceC10177a<Unit> positiveButtonAction, InterfaceC10177a<Unit> interfaceC10177a) {
        Intrinsics3.m34267g(activity, "<this>");
        Intrinsics3.m34267g(strategy, "strategy");
        Intrinsics3.m34267g(positiveButtonAction, "positiveButtonAction");
        DefaultDialogPackager2.m1302b(activity, "Update " + strategy.getAppName() + " dialog", null, view, new d(strategy, positiveButtonAction, interfaceC10177a), 4, null);
    }
}
