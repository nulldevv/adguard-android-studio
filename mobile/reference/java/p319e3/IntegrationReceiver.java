package p319e3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: e3.e, reason: use source file name */
/* JADX INFO: compiled from: IntegrationReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0012B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m34209d2 = {"Le3/e;", "Landroid/content/BroadcastReceiver;", "Lm3/e;", "bus", "Lm3/L;", "singleThread", "<init>", "(Lm3/e;Lm3/L;)V", "Lm3/N;", "threading", "(Lm3/e;Lm3/N;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Le7/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "Lm3/e;", "b", "Lm3/L;", "c", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class IntegrationReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final AsyncLoggerDecorator f31193d = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(IntegrationReceiver.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: e3.e$b */
    /* JADX INFO: compiled from: IntegrationReceiver.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f31196e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Intent f31197i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ IntegrationReceiver f31198j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context, Intent intent, IntegrationReceiver integrationReceiver) {
            super(0);
            this.f31196e = context;
            this.f31197i = intent;
            this.f31198j = integrationReceiver;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            IntegrationReceiver.f31193d.info("Starting to process...");
            if (this.f31196e != null) {
                Intent intent = this.f31197i;
                if (Intrinsics3.m34262b(intent != null ? intent.getAction() : null, "synchronize")) {
                    String action = this.f31197i.getAction();
                    IntegrationReceiver.f31193d.info("Action '" + action + "' received, let's notify about the synchronization is needed");
                    this.f31198j.bus.mo35001a(Reflection.m34216b(Events2.class), new Events2());
                    IntegrationReceiver.f31193d.info("Intent processing is finished");
                    return;
                }
            }
            IntegrationReceiver.f31193d.info("Intent is not suitable");
        }
    }

    public IntegrationReceiver(Bus bus, SerialWorkExecutor serialWorkExecutor) {
        this.bus = bus;
        this.singleThread = serialWorkExecutor;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        f31193d.info("Intent received: [" + intent + "]");
        this.singleThread.mo34931d(new b(context, intent, this));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IntegrationReceiver(Bus bus, Threading threading) {
        this(bus, threading.mo34954b("integration-sync-receiver"));
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
    }
}
