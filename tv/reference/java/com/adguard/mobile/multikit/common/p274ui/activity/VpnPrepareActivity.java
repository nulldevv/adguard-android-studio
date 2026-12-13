package com.adguard.mobile.multikit.common.p274ui.activity;

import android.content.Context;
import android.content.Intent;
import android.net.VpnService;
import androidx.p515activity.ComponentActivity;
import androidx.p515activity.result.ActivityResultCallback;
import androidx.p515activity.result.ActivityResultLauncher;
import androidx.p515activity.result.contract.ActivityResultContract;
import androidx.p516lifecycle.ViewModelLazy;
import androidx.work.WorkRequest;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.activity.VpnPrepareActivity;
import p016B6.InterfaceC0107a;
import p166S3.VpnNotPreparedException;
import p263c4.Navigation2;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.Threading;
import p463v3.VpnPrepareViewModel;
import p492y2.ActivityExtensions2;
import p492y2.ActivityViewModelLazy4;
import p492y2.ActivityViewModelLazy5;
import p492y2.DI;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: compiled from: VpnPrepareActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \r2\u00020\u0001:\u0003\u0019\u001a\u001bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0013\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\f\u001a\u0004\b\u0011\u0010\u0012R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00150\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0017¨\u0006\u001c"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity;", "Landroidx/activity/ComponentActivity;", "<init>", "()V", "Lm6/E;", "onStart", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;", "result", IntegerTokenConverter.CONVERTER_KEY, "(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;)V", "Lv3/c;", "e", "Lm6/g;", "k", "()Lv3/c;", "vm", "Lp2/e;", "j", "()Lp2/e;", "bus", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "Landroidx/activity/result/ActivityResultLauncher;", "activityLauncher", "a", "b", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class VpnPrepareActivity extends ComponentActivity {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: l */
    public static final AsyncLoggerDecorator f10784l = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(VpnPrepareActivity.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 vm = new ViewModelLazy(Reflection.m19809b(VpnPrepareViewModel.class), new ActivityViewModelLazy4(this), new ActivityExtensions2(null), new ActivityViewModelLazy5(null, this));

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ActivityResultLauncher<Intent> activityLauncher;

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: VpnPrepareActivity.kt */
    @Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$a;", "", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/e;", "bus", "Lm6/E;", "a", "(Landroid/content/Context;Lp2/e;)V", "LF2/a;", "LOG", "LF2/a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$a$a */
        /* JADX INFO: compiled from: VpnPrepareActivity.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Context f10788e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Context context) {
                super(0);
                this.f10788e = context;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                try {
                    Navigation2.m10260i(Navigation2.f8517a, this.f10788e, VpnPrepareActivity.class, null, null, null, 1342177280, 28, null);
                } catch (Throwable th) {
                    VpnPrepareActivity.f10784l.error("Failed to execute the 'redirectToActivity' method", th);
                }
            }
        }

        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final synchronized void m11878a(Context context, Bus bus) {
            try {
                Intrinsics.m19859f(context, "context");
                Intrinsics.m19859f(bus, "bus");
                Exception exception = null;
                Threading threading = (Threading) DI.f21784a.m26163f(Reflection.m19809b(Threading.class), null);
                if (threading.mo22972a().mo22969c()) {
                    throw new IllegalStateException("This method cannot be called from the UI thread");
                }
                C4216c c4216c = (C4216c) ChannelExtensions.m23033a(bus, threading.getBackground(), WorkRequest.DEFAULT_BACKOFF_DELAY_MILLIS, new KClass[]{Reflection.m19809b(C4216c.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new a(context));
                C4216c.a result = c4216c != null ? c4216c.getResult() : null;
                if (!(result instanceof C4216c.a.b)) {
                    if (result instanceof C4216c.a.c) {
                        VpnPrepareActivity.f10784l.info("User didn't allow the creation of a VPN connection.");
                    } else if (result instanceof C4216c.a.C7789a) {
                        VpnPrepareActivity.f10784l.info("An error occurred while creating the dialog", ((C4216c.a.C7789a) result).getException());
                        exception = ((C4216c.a.C7789a) result).getException();
                    } else {
                        VpnPrepareActivity.f10784l.info("The dialog did not return any result");
                    }
                    throw new VpnNotPreparedException(exception);
                }
                VpnPrepareActivity.f10784l.info("User has allowed the creation of a VPN connection.");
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
    @Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000e\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$b;", "Landroidx/activity/result/contract/ActivityResultContract;", "Landroid/content/Intent;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "input", "createIntent", "(Landroid/content/Context;Landroid/content/Intent;)Landroid/content/Intent;", "", "resultCode", "intent", "a", "(ILandroid/content/Intent;)Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4215b extends ActivityResultContract<Intent, C4216c.a> {
        @Override // androidx.p515activity.result.contract.ActivityResultContract
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public C4216c.a parseResult(int resultCode, Intent intent) {
            VpnPrepareActivity.f10784l.info("onActivityResult resultCode=" + resultCode);
            return resultCode == -1 ? C4216c.a.b.f10791a : C4216c.a.c.f10792a;
        }

        @Override // androidx.p515activity.result.contract.ActivityResultContract
        public Intent createIntent(Context context, Intent input) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(input, "input");
            return input;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c */
    /* JADX INFO: compiled from: VpnPrepareActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0006B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c;", "", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "result", "<init>", "(Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;)V", "a", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "()Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C4216c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final a result;

        /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a */
        /* JADX INFO: compiled from: VpnPrepareActivity.kt */
        @Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "", "<init>", "()V", "a", "b", "c", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$b;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static abstract class a {

            /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: VpnPrepareActivity.kt */
            @Metadata(m19801d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u001b\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$a;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "exception", "<init>", "(Ljava/lang/Exception;)V", "a", "Ljava/lang/Exception;", "()Ljava/lang/Exception;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final class C7789a extends a {

                /* JADX INFO: renamed from: a, reason: from kotlin metadata */
                public final Exception exception;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7789a(Exception exception) {
                    super(null);
                    Intrinsics.m19859f(exception, "exception");
                    this.exception = exception;
                }

                /* JADX INFO: renamed from: a, reason: from getter */
                public final Exception getException() {
                    return this.exception;
                }
            }

            /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$b */
            /* JADX INFO: compiled from: VpnPrepareActivity.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$b;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final class b extends a {

                /* JADX INFO: renamed from: a */
                public static final b f10791a = new b();

                public b() {
                    super(null);
                }
            }

            /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$c$a$c */
            /* JADX INFO: compiled from: VpnPrepareActivity.kt */
            @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a$c;", "Lcom/adguard/mobile/multikit/common/ui/activity/VpnPrepareActivity$c$a;", "<init>", "()V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final class c extends a {

                /* JADX INFO: renamed from: a */
                public static final c f10792a = new c();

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

        public C4216c(a result) {
            Intrinsics.m19859f(result, "result");
            this.result = result;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final a getResult() {
            return this.result;
        }
    }

    /* JADX INFO: renamed from: com.adguard.mobile.multikit.common.ui.activity.VpnPrepareActivity$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4217d extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10793e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4217d(String str) {
            super(0);
            this.f10793e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f10793e);
        }
    }

    public VpnPrepareActivity() {
        DI di = DI.f21784a;
        this.bus = LazyJVM.m21605a(new C4217d(null));
        ActivityResultLauncher<Intent> activityResultLauncherRegisterForActivityResult = registerForActivityResult(new C4215b(), new ActivityResultCallback() { // from class: v3.b
            @Override // androidx.p515activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                VpnPrepareActivity.m11874h(this.f21085a, (VpnPrepareActivity.C4216c.a) obj);
            }
        });
        Intrinsics.m19858e(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.activityLauncher = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: renamed from: h */
    public static final void m11874h(VpnPrepareActivity this$0, C4216c.a aVar) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19856c(aVar);
        this$0.m11876i(new C4216c(aVar));
    }

    /* JADX INFO: renamed from: j */
    private final Bus m11875j() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final void m11876i(C4216c result) {
        m11875j().mo23020b(Reflection.m19809b(C4216c.class), result);
        if (isTaskRoot()) {
            finishAndRemoveTask();
        } else {
            finish();
        }
    }

    /* JADX INFO: renamed from: k */
    public final VpnPrepareViewModel m11877k() {
        return (VpnPrepareViewModel) this.vm.getValue();
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (m11877k().m25430a()) {
            return;
        }
        try {
            Intent intentPrepare = VpnService.prepare(this);
            if (intentPrepare == null) {
                m11876i(new C4216c(C4216c.a.b.f10791a));
                return;
            }
            f10784l.info("Showing the VPN preparation dialog");
            this.activityLauncher.launch(intentPrepare);
            m11877k().m25431b();
        } catch (Exception e9) {
            f10784l.error("Error while preparing the VpnService", e9);
            m11876i(new C4216c(new C4216c.a.C7789a(e9)));
        }
    }
}
