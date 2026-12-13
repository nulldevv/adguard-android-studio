package com.adguard.mobile.multikit.common.p300ui.activity;

import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import androidx.p561activity.ComponentActivity;
import androidx.p561activity.result.ActivityResultCallback;
import androidx.p561activity.result.ActivityResultLauncher;
import androidx.p561activity.result.contract.ActivityResultContract;
import androidx.p562lifecycle.ViewModelLazy;
import androidx.work.WorkRequest;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.activity.VpnPrepareActivity;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p215V4.VpnNotPreparedException;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p343g5.Navigation2;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p474s4.VpnPrepareViewModel;
import p488t7.InterfaceC10177a;
import p506v3.ActivityExtensions3;
import p506v3.ActivityViewModelLazy4;
import p506v3.ActivityViewModelLazy5;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: VpnPrepareActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001b2\u00020\u0001:\u0003\u001c\u001d\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0014\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u0012\u0010\u0013R\"\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0017*\u0004\u0018\u00010\u00160\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "Le7/E;", "onStart", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;", "result", "p", "(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;)V", "Ls4/c;", "e", "Le7/g;", "r", "()Ls4/c;", "vm", "Lm3/e;", IntegerTokenConverter.CONVERTER_KEY, "q", "()Lm3/e;", "bus", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "j", "Landroidx/activity/result/ActivityResultLauncher;", "activityLauncher", "k", "a", "b", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class VpnPrepareActivity extends ComponentActivity {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final AsyncLoggerDecorator f25103l = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(VpnPrepareActivity.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 vm = new ViewModelLazy(Reflection.m34216b(VpnPrepareViewModel.class), new ActivityViewModelLazy4(this), new ActivityExtensions3(null), new ActivityViewModelLazy5(null, this));

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ActivityResultLauncher<Intent> activityLauncher;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VpnPrepareActivity.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/e;", "bus", "Le7/E;", "a", "(Landroid/content/Context;Lm3/e;)V", "LC3/a;", "LOG", "LC3/a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a$a */
        /* JADX INFO: compiled from: VpnPrepareActivity.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f25107e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context) {
                super(0);
                this.f25107e = context;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    Navigation2.m29032x(Navigation2.f32346a, this.f25107e, VpnPrepareActivity.class, null, null, null, 1342177280, 28, null);
                } catch (Throwable th) {
                    VpnPrepareActivity.f25103l.error("Failed to execute the 'redirectToActivity' method", th);
                }
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m23809a(Context context, Bus bus) {
            try {
                Intrinsics3.m34267g(context, "context");
                Intrinsics3.m34267g(bus, "bus");
                Exception exception = null;
                Threading threading = (Threading) DI.f41138a.m39276f(Reflection.m34216b(Threading.class), null);
                if (threading.mo34953a().mo34950c()) {
                    throw new IllegalStateException("This method cannot be called from the UI thread");
                }
                C6806c c6806c = (C6806c) ChannelExtensions.m35016a(bus, threading.getBackground(), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new KClass[]{Reflection.m34216b(C6806c.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new a(context));
                C6806c.a result = c6806c != null ? c6806c.getResult() : null;
                if (!(result instanceof C6806c.a.b)) {
                    if (result instanceof C6806c.a.c) {
                        VpnPrepareActivity.f25103l.info("User didn't allow the creation of a VPN connection.");
                    } else if (result instanceof C6806c.a.C11553a) {
                        VpnPrepareActivity.f25103l.info("An error occurred while creating the dialog", ((C6806c.a.C11553a) result).getException());
                        exception = ((C6806c.a.C11553a) result).getException();
                    } else {
                        VpnPrepareActivity.f25103l.info("The dialog did not return any result");
                    }
                    throw new VpnNotPreparedException(exception);
                }
                VpnPrepareActivity.f25103l.info("User has allowed the creation of a VPN connection.");
            } catch (Throwable th) {
                throw th;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$b */
    /* JADX INFO: compiled from: VpnPrepareActivity.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$b;", "Landroidx/activity/result/contract/ActivityResultContract;", "Landroid/content/Intent;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "input", "createIntent", "(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/Intent;", "", "resultCode", "intent", "a", "(ILandroid/content/Intent;)Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6805b extends ActivityResultContract<Intent, C6806c.a> {
        @Override // androidx.p561activity.result.contract.ActivityResultContract
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C6806c.a parseResult(int resultCode, Intent intent) {
            VpnPrepareActivity.f25103l.info("onActivityResult resultCode=" + resultCode);
            return resultCode == -1 ? C6806c.a.b.f25110a : C6806c.a.c.f25111a;
        }

        @Override // androidx.p561activity.result.contract.ActivityResultContract
        public Intent createIntent(Context context, Intent input) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(input, "input");
            return input;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c */
    /* JADX INFO: compiled from: VpnPrepareActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;", "", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "result", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;)V", "a", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "()Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6806c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final a result;

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a */
        /* JADX INFO: compiled from: VpnPrepareActivity.kt */
        @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "", "<init>", "()V", "a", "b", "c", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$b;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class a {

            /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: VpnPrepareActivity.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "a", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C11553a extends a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final Exception exception;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11553a(Exception exception) {
                    super(null);
                    Intrinsics3.m34267g(exception, "exception");
                    this.exception = exception;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final Exception getException() {
                    return this.exception;
                }
            }

            /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$b */
            /* JADX INFO: compiled from: VpnPrepareActivity.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$b;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class b extends a {

                /* JADX INFO: renamed from: a */
                public static final b f25110a = new b();

                public b() {
                    super(null);
                }
            }

            /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$c */
            /* JADX INFO: compiled from: VpnPrepareActivity.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$c;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "<init>", "()V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class c extends a {

                /* JADX INFO: renamed from: a */
                public static final c f25111a = new c();

                public c() {
                    super(null);
                }
            }

            public a() {
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public C6806c(a result) {
            Intrinsics3.m34267g(result, "result");
            this.result = result;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getResult() {
            return this.result;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6807d extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f25112e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6807d(String str) {
            super(0);
            this.f25112e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f25112e);
        }
    }

    public VpnPrepareActivity() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C6807d(null));
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new C6805b(), new ActivityResultCallback() { // from class: s4.b
            @Override // androidx.p561activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                VpnPrepareActivity.m23805o(this.f39769a, (VpnPrepareActivity.C6806c.a) obj);
            }
        });
        Intrinsics3.m34266f(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.activityLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: renamed from: o */
    public static final void m23805o(VpnPrepareActivity this$0, C6806c.a aVar) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34264d(aVar);
        this$0.m23807p(new C6806c(aVar));
    }

    /* JADX INFO: renamed from: q */
    private final Bus m23806q() {
        return (Bus) this.bus.getValue();
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (m23808r().m37951a()) {
            return;
        }
        try {
            Intent intentPrepare = VpnService.prepare(this);
            if (intentPrepare == null) {
                m23807p(new C6806c(C6806c.a.b.f25110a));
                return;
            }
            f25103l.info("Showing the VPN preparation dialog");
            this.activityLauncher.launch(intentPrepare);
            m23808r().m37952b();
        } catch (Exception e10) {
            f25103l.error("Error while preparing the VpnService", e10);
            m23807p(new C6806c(new C6806c.a.C11553a(e10)));
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m23807p(C6806c result) {
        m23806q().mo35001a(Reflection.m34216b(C6806c.class), result);
        if (isTaskRoot()) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    /* JADX INFO: renamed from: r */
    public final VpnPrepareViewModel m23808r() {
        return (VpnPrepareViewModel) this.vm.getValue();
    }
}
