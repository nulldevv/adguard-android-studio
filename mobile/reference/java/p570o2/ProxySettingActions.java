package p570o2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.preferences.network.proxy.ProxyServerAddOrEditFragment;
import com.adguard.corelibs.network.OutboundProxyMode;
import java.lang.ref.WeakReference;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p081I0.OrbotSupporter;
import p081I0.OutboundProxyManager;
import p139N8.StringsJVM;
import p266a5.Snack;
import p315e.C7990f;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p407m3.WorkExecutor;
import p439p2.SettingFlows;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: o2.f0, reason: use source file name */
/* JADX INFO: compiled from: ProxySettingActions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ'\u0010\r\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001b\u0010'\u001a\u00020#8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001f\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001f\u001a\u0004\b*\u0010+R\u001c\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/¨\u00061"}, m34209d2 = {"Lo2/f0;", "", "<init>", "()V", "Lo2/z0;", "host", "", "orbotInstalled", "Le7/E;", "o", "(Lo2/z0;Z)V", "Landroid/view/View;", "sourceView", "k", "(Lo2/z0;ZLandroid/view/View;)V", "j", "(Lo2/z0;Landroid/view/View;)V", "n", "LI0/b$b;", "settings", "m", "(Lo2/z0;LI0/b$b;)V", "", "messageRes", "p", "(Lo2/z0;I)V", "view", "l", "(Landroid/view/View;)V", "LI0/d;", "b", "Le7/g;", "h", "()LI0/d;", "outboundProxyManager", "Lm3/e;", "c", "g", "()Lm3/e;", "bus", "Lm3/N;", DateTokenConverter.CONVERTER_KEY, IntegerTokenConverter.CONVERTER_KEY, "()Lm3/N;", "threading", "Ljava/lang/ref/WeakReference;", "e", "Ljava/lang/ref/WeakReference;", "pendingStarter", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProxySettingActions {

    /* JADX INFO: renamed from: a */
    public static final ProxySettingActions f38337a = new ProxySettingActions();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy5 outboundProxyManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy5 bus;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Lazy5 threading;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static WeakReference<SettingHost> pendingStarter;

    /* JADX INFO: renamed from: o2.f0$a */
    /* JADX INFO: compiled from: ProxySettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ WorkExecutor f38342e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Activity f38343i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SettingHost f38344j;

        /* JADX INFO: renamed from: o2.f0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ProxySettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11648a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public static final C11648a f38345e = new C11648a();

            public C11648a() {
                super(0);
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ProxySettingActions.f38337a.m35941h().mo4573Va();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(WorkExecutor workExecutor, Activity activity, SettingHost settingHost) {
            super(0);
            this.f38342e = workExecutor;
            this.f38343i = activity;
            this.f38344j = settingHost;
        }

        /* JADX INFO: renamed from: b */
        public static final void m35951b(SettingHost host, OrbotSupporter.b bVar) {
            ActionRowProgress rowProgress;
            Intrinsics3.m34267g(host, "$host");
            SettingFlows settingFlowsMo36139a = host.getSettingFlows();
            if (settingFlowsMo36139a != null && (rowProgress = settingFlowsMo36139a.getRowProgress()) != null) {
                rowProgress.m35876c();
            }
            if (bVar == null) {
                ProxySettingActions.f38337a.m35949p(host, C7996l.f29540Xq);
                return;
            }
            if (!bVar.getAvailable()) {
                ProxySettingActions.f38337a.m35949p(host, C7996l.f29456Vq);
                return;
            }
            String host2 = bVar.getHost();
            if (host2 == null || StringsJVM.m8997y(host2) || bVar.getPort() == null || bVar.getPort().intValue() <= 0 || bVar.getMode() == null) {
                ProxySettingActions.f38337a.m35949p(host, C7996l.f29498Wq);
            } else {
                ProxySettingActions.f38337a.m35946m(host, bVar);
            }
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            final OrbotSupporter.b bVar = (OrbotSupporter.b) ChannelExtensions.m35016a(ProxySettingActions.f38337a.m35940g(), this.f38342e, 5000L, new KClass[]{Reflection.m34216b(OrbotSupporter.b.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : C11648a.f38345e);
            Activity activity = this.f38343i;
            final SettingHost settingHost = this.f38344j;
            activity.runOnUiThread(new Runnable() { // from class: o2.e0
                @Override // java.lang.Runnable
                public final void run() {
                    ProxySettingActions.a.m35951b(settingHost, bVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: o2.f0$b */
    /* JADX INFO: compiled from: ProxySettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Bundle, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ProxyServerAddOrEditFragment.C5656d f38346e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ProxyServerAddOrEditFragment.C5656d c5656d) {
            super(1);
            this.f38346e = c5656d;
        }

        /* JADX INFO: renamed from: a */
        public final void m35952a(Bundle $receiver) {
            Intrinsics3.m34267g($receiver, "$this$$receiver");
            $receiver.putSerializable("tor_config", this.f38346e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m35952a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.f0$c */
    /* JADX INFO: compiled from: ProxySettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SettingHost f38347e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f38348i;

        /* JADX INFO: renamed from: o2.f0$c$a */
        /* JADX INFO: compiled from: ProxySettingActions.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SettingHost f38349e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f38350i;

            /* JADX INFO: renamed from: o2.f0$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProxySettingActions.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11649a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingHost f38351e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f38352i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11649a(SettingHost settingHost, View view) {
                    super(1);
                    this.f38351e = settingHost;
                    this.f38352i = view;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m35956c(SettingHost host, View view, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(host, "$host");
                    Intrinsics3.m34267g(view, "$view");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    if (ProxySettingActions.f38337a.m35941h().mo4576f4()) {
                        ProxySettingActions.pendingStarter = new WeakReference(host);
                    } else {
                        ((Snack) new Snack(view).m14362r(C7996l.f29414Uq)).m14369y();
                    }
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m35957b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29162Oq);
                    final SettingHost settingHost = this.f38351e;
                    final View view = this.f38352i;
                    positive.m1757e(new DialogInterface.b() { // from class: o2.g0
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            ProxySettingActions.c.a.C11649a.m35956c(settingHost, view, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m35957b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SettingHost settingHost, View view) {
                super(1);
                this.f38349e = settingHost;
                this.f38350i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m35954a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11649a(this.f38349e, this.f38350i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m35954a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(SettingHost settingHost, View view) {
            super(1);
            this.f38347e = settingHost;
            this.f38348i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m35953a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29246Qq);
            defaultDialog.m1281o().m1315g(C7996l.f29204Pq);
            defaultDialog.m1296A(new a(this.f38347e, this.f38348i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m35953a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.f0$d */
    /* JADX INFO: compiled from: ProxySettingActions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f38353e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(View view) {
            super(1);
            this.f38353e = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m35958a(View it) {
            Intrinsics3.m34267g(it, "it");
            ProxySettingActions.f38337a.m35945l(this.f38353e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m35958a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.f0$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<OutboundProxyManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38354e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(String str) {
            super(0);
            this.f38354e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [I0.d, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final OutboundProxyManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(OutboundProxyManager.class), this.f38354e);
        }
    }

    /* JADX INFO: renamed from: o2.f0$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38355e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(String str) {
            super(0);
            this.f38355e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f38355e);
        }
    }

    /* JADX INFO: renamed from: o2.f0$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f38356e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str) {
            super(0);
            this.f38356e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f38356e);
        }
    }

    static {
        DI di = DI.f41138a;
        outboundProxyManager = LazyJVM.m27662b(new e(null));
        bus = LazyJVM.m27662b(new f(null));
        threading = LazyJVM.m27662b(new g(null));
        pendingStarter = new WeakReference<>(null);
    }

    /* JADX INFO: renamed from: g */
    public final Bus m35940g() {
        return (Bus) bus.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final OutboundProxyManager m35941h() {
        return (OutboundProxyManager) outboundProxyManager.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final Threading m35942i() {
        return (Threading) threading.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final void m35943j(SettingHost host, View sourceView) {
        ActionRowProgress rowProgress;
        Intrinsics3.m34267g(host, "host");
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null) {
            return;
        }
        SettingFlows settingFlowsMo36139a = host.getSettingFlows();
        if (settingFlowsMo36139a != null && (rowProgress = settingFlowsMo36139a.getRowProgress()) != null) {
            rowProgress.m35878e(new SettingKey.Static(StaticSettingId.ProxyIntegrateWithTor), sourceView);
        }
        WorkExecutor background = m35942i().getBackground();
        background.mo34931d(new a(background, activityMo36149k, host));
    }

    /* JADX INFO: renamed from: k */
    public final void m35944k(SettingHost host, boolean orbotInstalled, View sourceView) {
        Intrinsics3.m34267g(host, "host");
        if (orbotInstalled) {
            m35943j(host, sourceView);
        } else {
            m35947n(host, sourceView);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m35945l(View view) {
        try {
            Intent launchIntentForPackage = view.getContext().getPackageManager().getLaunchIntentForPackage("org.torproject.android");
            if (launchIntentForPackage != null) {
                view.getContext().startActivity(launchIntentForPackage);
            }
        } catch (Throwable th) {
            ProxySettingActions2.f38376a.error("Failed to redirect user to Orbot application", th);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m35946m(SettingHost host, OrbotSupporter.b settings) {
        String host2;
        Integer port;
        OutboundProxyMode mode = settings.getMode();
        if (mode == null || (host2 = settings.getHost()) == null || (port = settings.getPort()) == null) {
            return;
        }
        host.mo36144f(new SettingRoute(C7990f.f27598D4, new b(new ProxyServerAddOrEditFragment.C5656d(mode, host2, port.intValue()))));
    }

    /* JADX INFO: renamed from: n */
    public final void m35947n(SettingHost host, View sourceView) {
        View viewMo36147i;
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null || (viewMo36147i = host.mo36147i()) == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activityMo36149k, "Propose Orbot installation", null, sourceView == null ? viewMo36147i : sourceView, new c(host, viewMo36147i), 4, null);
    }

    /* JADX INFO: renamed from: o */
    public final void m35948o(SettingHost host, boolean orbotInstalled) {
        Intrinsics3.m34267g(host, "host");
        if (pendingStarter.get() != host) {
            return;
        }
        pendingStarter.clear();
        if (orbotInstalled) {
            m35943j(host, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    public final void m35949p(SettingHost host, int messageRes) {
        View viewMo36147i = host.mo36147i();
        if (viewMo36147i == null) {
            return;
        }
        ((Snack) new Snack(viewMo36147i).m14362r(messageRes)).m14378D(C7996l.f29582Yq, new d(viewMo36147i)).m14369y();
    }
}
