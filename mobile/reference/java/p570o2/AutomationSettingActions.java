package p570o2;

import android.app.Activity;
import android.content.Context;
import android.text.Spanned;
import android.view.View;
import androidx.core.text.HtmlCompat;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.Arrays;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.MessageViewPackager;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p139N8.StringsJVM;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Unit;
import p403m.AutomationManager;
import p488t7.InterfaceC10177a;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;

/* JADX INFO: renamed from: o2.d, reason: use source file name */
/* JADX INFO: compiled from: AutomationSettingActions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ3\u0010\u0013\u001a\u0004\u0018\u00010\b*\u0004\u0018\u00010\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lo2/d;", "", "<init>", "()V", "Lo2/z0;", "host", "Lm/b;", "automationManager", "", "currentPinCode", "Landroid/view/View;", "sourceView", "Le7/E;", "c", "(Lo2/z0;Lm/b;Ljava/lang/String;Landroid/view/View;)V", "", "minLength", "Lkotlin/Function1;", "payloadIfTooShort", "b", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AutomationSettingActions {

    /* JADX INFO: renamed from: a */
    public static final AutomationSettingActions f38284a = new AutomationSettingActions();

    /* JADX INFO: renamed from: o2.d$a */
    /* JADX INFO: compiled from: AutomationSettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38285e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingHost f38286i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Activity f38287j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AutomationManager f38288k;

        /* JADX INFO: renamed from: o2.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AutomationSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/b;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11639a extends Lambda implements Function1<MessageViewPackager<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final C11639a f38289e = new C11639a();

            /* JADX INFO: renamed from: o2.d$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AutomationSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11640a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public static final C11640a f38290e = new C11640a();

                public C11640a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    int i10 = C7996l.f30389rj;
                    Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
                    return spannedFromHtml == null ? "" : spannedFromHtml;
                }
            }

            public C11639a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m35916a(MessageViewPackager<Dialog> invoke) {
                Intrinsics3.m34267g(invoke, "$this$invoke");
                invoke.getText().m29806j(C11640a.f38290e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<Dialog> messageViewPackager) {
                m35916a(messageViewPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: o2.d$a$b */
        /* JADX INFO: compiled from: AutomationSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f38291e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f38292i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Ref4<ConstructLEIT> ref4, String str) {
                super(1);
                this.f38291e = ref4;
                this.f38292i = str;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: c */
            public static final void m35919c(Ref4 input, String currentPinCode, View view, Dialog dialog) {
                Intrinsics3.m34267g(input, "$input");
                Intrinsics3.m34267g(currentPinCode, "$currentPinCode");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                T t10 = 0;
                ConstructLEIT constructLEIT = view instanceof ConstructLEIT ? (ConstructLEIT) view : null;
                if (constructLEIT != null) {
                    constructLEIT.setText(currentPinCode);
                    t10 = constructLEIT;
                }
                input.f36707e = t10;
            }

            /* JADX INFO: renamed from: b */
            public final void m35920b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructLEIT> ref4 = this.f38291e;
                final String str = this.f38292i;
                customView.m1806a(new ViewConfiguration() { // from class: o2.e
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        AutomationSettingActions.a.b.m35919c(ref4, str, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m35920b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: o2.d$a$c */
        /* JADX INFO: compiled from: AutomationSettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f38293e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingHost f38294i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Activity f38295j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AutomationManager f38296k;

            /* JADX INFO: renamed from: o2.d$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AutomationSettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11641a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f38297e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SettingHost f38298i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Activity f38299j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ AutomationManager f38300k;

                /* JADX INFO: renamed from: o2.d$a$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AutomationSettingActions.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11642a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AutomationManager f38301e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ String f38302i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11642a(AutomationManager automationManager, String str) {
                        super(0);
                        this.f38301e = automationManager;
                        this.f38302i = str;
                    }

                    @Override // p488t7.InterfaceC10177a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final ToggleOutcome invoke() {
                        this.f38301e.mo34841w(this.f38302i);
                        return ToggleOutcome.a.f37822a;
                    }
                }

                /* JADX INFO: renamed from: o2.d$a$c$a$b */
                /* JADX INFO: compiled from: AutomationSettingActions.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<Integer, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ConstructLEIT> f38303e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Activity f38304i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(Ref4<ConstructLEIT> ref4, Activity activity) {
                        super(1);
                        this.f38303e = ref4;
                        this.f38304i = activity;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m35926a(int i10) {
                        ConstructLEIT constructLEIT = this.f38303e.f36707e;
                        if (constructLEIT != null) {
                            String string = this.f38304i.getString(C7996l.f30346qj, 4);
                            Intrinsics3.m34266f(string, "getString(...)");
                            constructLEIT.m24368z(string, 1);
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        m35926a(num.intValue());
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11641a(Ref4<ConstructLEIT> ref4, SettingHost settingHost, Activity activity, AutomationManager automationManager) {
                    super(1);
                    this.f38297e = ref4;
                    this.f38298i = settingHost;
                    this.f38299j = activity;
                    this.f38300k = automationManager;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m35923c(Ref4 input, SettingHost host, Activity activity, AutomationManager automationManager, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    String trimmedText;
                    String strM35913b;
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(host, "$host");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(automationManager, "$automationManager");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                    if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
                        return;
                    }
                    if (StringsJVM.m8997y(trimmedText)) {
                        ConstructLEIT constructLEIT2 = (ConstructLEIT) input.f36707e;
                        if (constructLEIT2 != null) {
                            constructLEIT2.m24367y(C7996l.f30303pj, 1);
                        }
                        trimmedText = null;
                    }
                    if (trimmedText == null || (strM35913b = AutomationSettingActions.f38284a.m35913b(trimmedText, 4, new b(input, activity))) == null) {
                        return;
                    }
                    C12032c0.m35904a(C12032c0.m35907d(new C11642a(automationManager, strM35913b)), new SettingKey.Static(StaticSettingId.AutomationPinCode), host);
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m35924b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30260oj);
                    final Ref4<ConstructLEIT> ref4 = this.f38297e;
                    final SettingHost settingHost = this.f38298i;
                    final Activity activity = this.f38299j;
                    final AutomationManager automationManager = this.f38300k;
                    positive.m1757e(new DialogInterface.b() { // from class: o2.f
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AutomationSettingActions.a.c.C11641a.m35923c(ref4, settingHost, activity, automationManager, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m35924b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Ref4<ConstructLEIT> ref4, SettingHost settingHost, Activity activity, AutomationManager automationManager) {
                super(1);
                this.f38293e = ref4;
                this.f38294i = settingHost;
                this.f38295j = activity;
                this.f38296k = automationManager;
            }

            /* JADX INFO: renamed from: a */
            public final void m35921a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11641a(this.f38293e, this.f38294i, this.f38295j, this.f38296k));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m35921a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, SettingHost settingHost, Activity activity, AutomationManager automationManager) {
            super(1);
            this.f38285e = str;
            this.f38286i = settingHost;
            this.f38287j = activity;
            this.f38288k = automationManager;
        }

        /* JADX INFO: renamed from: a */
        public final void m35915a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            Ref4 ref4 = new Ref4();
            defaultDialog.getTitle().m29804h(C7996l.f30432sj);
            defaultDialog.m1281o().m1318j(C11639a.f38289e);
            defaultDialog.m1298C(C7991g.f28204L, new b(ref4, this.f38285e));
            defaultDialog.m1296A(new c(ref4, this.f38286i, this.f38287j, this.f38288k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m35915a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m35913b(String str, int i10, Function1<? super Integer, Unit> function1) {
        if (str == null) {
            return null;
        }
        if (str.length() < i10) {
            function1.invoke(Integer.valueOf(i10));
            str = null;
        }
        return str;
    }

    /* JADX INFO: renamed from: c */
    public final void m35914c(SettingHost host, AutomationManager automationManager, String currentPinCode, View sourceView) {
        Intrinsics3.m34267g(host, "host");
        Intrinsics3.m34267g(automationManager, "automationManager");
        Intrinsics3.m34267g(currentPinCode, "currentPinCode");
        Intrinsics3.m34267g(sourceView, "sourceView");
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activityMo36149k, "Set up a password for Automation", null, sourceView, new a(currentPinCode, host, activityMo36149k, automationManager), 4, null);
    }
}
