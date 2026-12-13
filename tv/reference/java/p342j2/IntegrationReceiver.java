package p342j2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: j2.e, reason: use source file name */
/* JADX INFO: compiled from: IntegrationReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Lj2/e;", "Landroid/content/BroadcastReceiver;", "Lp2/e;", "bus", "Lp2/K;", "singleThread", "<init>", "(Lp2/e;Lp2/K;)V", "Lp2/M;", "threading", "(Lp2/e;Lp2/M;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Lm6/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "Lp2/e;", "b", "Lp2/K;", "c", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class IntegrationReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final AsyncLoggerDecorator f16169d = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(IntegrationReceiver.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: j2.e$b */
    /* JADX INFO: compiled from: IntegrationReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f16172e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f16173i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ IntegrationReceiver f16174j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Intent intent, IntegrationReceiver integrationReceiver) {
            super(0);
            this.f16172e = context;
            this.f16173i = intent;
            this.f16174j = integrationReceiver;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationReceiver.f16169d.info("Starting to process...");
            if (this.f16172e != null) {
                Intent intent = this.f16173i;
                if (Intrinsics.m19854a(intent != null ? intent.getAction() : null, "synchronize")) {
                    String action = this.f16173i.getAction();
                    IntegrationReceiver.f16169d.info("Action '" + action + "' received, let's notify about the synchronization is needed");
                    this.f16174j.bus.mo23020b(Reflection.m19809b(Events2.class), new Events2());
                    IntegrationReceiver.f16169d.info("Intent processing is finished");
                    return;
                }
            }
            IntegrationReceiver.f16169d.info("Intent is not suitable");
        }
    }

    public IntegrationReceiver(Bus bus, SerialWorkExecutor serialWorkExecutor) {
        this.bus = bus;
        this.singleThread = serialWorkExecutor;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        f16169d.info("Intent received: [" + intent + "]");
        this.singleThread.mo22949a(new b(context, intent, this));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IntegrationReceiver(Bus bus, Threading threading) {
        this(bus, threading.mo22973b("integration-sync-receiver"));
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
    }
}
