package com.adguard.kit.integration;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p016B6.InterfaceC0107a;
import p342j2.Events;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.ChannelExtensions;
import p402p2.KitReportingExecution;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p402p2.WorkExecutor;
import p494y4.OptionalHolder;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;
import p522kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.adguard.kit.integration.b, reason: use source file name */
/* JADX INFO: compiled from: MegazordConnection.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u0000 42\u00020\u0001:\u0003#%'B?\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u0015J\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, m19802d2 = {"Lcom/adguard/kit/integration/b;", "Landroid/content/ServiceConnection;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/e;", "bus", "Lkotlin/Function0;", "Lcom/adguard/kit/integration/c;", "createListener", "Lp2/K;", "singleThreadToProvide", "singleThreadToConfigure", "Lp2/O;", "background", "<init>", "(Landroid/content/Context;Lp2/e;LB6/a;Lp2/K;Lp2/K;Lp2/O;)V", "Lp2/M;", "threading", "(Landroid/content/Context;Lp2/e;LB6/a;Lp2/M;)V", "Lcom/adguard/kit/integration/Megazord;", "m", "()Lcom/adguard/kit/integration/Megazord;", "Landroid/content/ComponentName;", Action.NAME_ATTRIBUTE, "Landroid/os/IBinder;", NotificationCompat.CATEGORY_SERVICE, "Lm6/E;", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "l", "", "k", "()Ljava/lang/Boolean;", "a", "Landroid/content/Context;", "b", "Lp2/e;", "c", "LB6/a;", DateTokenConverter.CONVERTER_KEY, "Lp2/K;", "e", "f", "Lp2/O;", "g", "Lcom/adguard/kit/integration/Megazord;", "megazord", "h", "Lcom/adguard/kit/integration/c;", "listener", IntegerTokenConverter.CONVERTER_KEY, "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class MegazordConnection implements ServiceConnection {

    /* JADX INFO: renamed from: j */
    public static final AsyncLoggerDecorator f10704j = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(MegazordConnection.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC0107a<MegazordListener> createListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadToProvide;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThreadToConfigure;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final WorkExecutor background;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public Megazord megazord;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public MegazordListener listener;

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$a */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Lcom/adguard/kit/integration/b$a;", "", "<init>", "()V", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$c */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"Lcom/adguard/kit/integration/b$c;", "", "Lcom/adguard/kit/integration/Megazord;", "megazord", "<init>", "(Lcom/adguard/kit/integration/Megazord;)V", "a", "Lcom/adguard/kit/integration/Megazord;", "()Lcom/adguard/kit/integration/Megazord;", "android_apps_integration_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Megazord megazord;

        public c(Megazord megazord) {
            Intrinsics.m19859f(megazord, "megazord");
            this.megazord = megazord;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Megazord getMegazord() {
            return this.megazord;
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$d */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ IBinder f10714e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ MegazordConnection f10715i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(IBinder iBinder, MegazordConnection megazordConnection) {
            super(0);
            this.f10714e = iBinder;
            this.f10715i = megazordConnection;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MegazordConnection.f10704j.info("Request 'react to service connected' is starting to process...");
            try {
                Megazord megazordM11768n0 = Megazord.AbstractBinderC4187a.m11768n0(this.f10714e);
                this.f10715i.megazord = megazordM11768n0;
                if (this.f10715i.listener == null) {
                    MegazordConnection.f10704j.info("Megazord listener hasn't been created yet, let's create it and register");
                    MegazordListener megazordListener = (MegazordListener) this.f10715i.createListener.invoke();
                    this.f10715i.listener = megazordListener;
                    if (megazordM11768n0.mo11765W(megazordListener)) {
                        MegazordConnection.f10704j.info("Megazord listener has been created and registered");
                    } else {
                        MegazordConnection.f10704j.warn("Megazord listener hasn't been registered, something is wrong");
                    }
                }
                Bus bus = this.f10715i.bus;
                Intrinsics.m19856c(megazordM11768n0);
                bus.mo23020b(Reflection.m19809b(c.class), new c(megazordM11768n0));
            } catch (Throwable th) {
                MegazordConnection.f10704j.error("The error occurred while processing the 'react to service connected' request", th);
                this.f10715i.listener = null;
                this.f10715i.megazord = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$e */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC0107a<Unit> {
        public e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Megazord megazord;
            MegazordConnection.f10704j.info("Request 'react to service disconnected' is starting to process...");
            try {
                MegazordListener megazordListener = MegazordConnection.this.listener;
                if (megazordListener != null && (megazord = MegazordConnection.this.megazord) != null) {
                    megazord.mo11766d(megazordListener);
                }
                MegazordConnection.f10704j.info("Megazord listener has been unregistered");
            } catch (Throwable th) {
                MegazordConnection.f10704j.error("The error occurred while unregistering a Megazord listener", th);
            }
            MegazordConnection.this.listener = null;
            MegazordConnection.this.megazord = null;
            MegazordConnection.this.bus.mo23020b(Reflection.m19809b(Events.class), new Events());
            MegazordConnection.f10704j.info("Megazord and its listener have been nullified");
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$f */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Ly4/b;", "Lcom/adguard/kit/integration/Megazord;", "a", "()Ly4/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC0107a<OptionalHolder<Megazord>> {
        public f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<Megazord> invoke() {
            MegazordConnection.f10704j.info("Request 'provide actual megazord synchronously' is starting to process...");
            return new OptionalHolder<>(MegazordConnection.this.megazord);
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$g */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Ly4/b;", "Lcom/adguard/kit/integration/Megazord;", "a", "()Ly4/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC0107a<OptionalHolder<Megazord>> {

        /* JADX INFO: renamed from: com.adguard.kit.integration.b$g$a */
        /* JADX INFO: compiled from: MegazordConnection.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC0107a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ MegazordConnection f10719e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MegazordConnection megazordConnection) {
                super(0);
                this.f10719e = megazordConnection;
            }

            @Override // p016B6.InterfaceC0107a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Boolean boolM11791k = this.f10719e.m11791k();
                if (Intrinsics.m19854a(boolM11791k, Boolean.TRUE)) {
                    return;
                }
                MegazordConnection.f10704j.error("Can't bind a connection to Megazord, it won't be provided, result: " + boolM11791k);
                this.f10719e.bus.mo23020b(Reflection.m19809b(a.class), new a());
            }
        }

        public g() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<Megazord> invoke() {
            MegazordConnection.f10704j.info("Request 'provide Megazord synchronously' is starting to process...");
            Megazord megazordM11792l = MegazordConnection.this.m11792l();
            if (megazordM11792l != null) {
                MegazordConnection.f10704j.info("Actual Megazord found");
                return new OptionalHolder<>(megazordM11792l);
            }
            MegazordConnection.f10704j.info("Actual Megazord hasn't been found, let's try to connect to it");
            MegazordConnection.this.bus.mo23023e(Reflection.m19809b(c.class));
            MegazordConnection.this.bus.mo23023e(Reflection.m19809b(a.class));
            Object objM23033a = ChannelExtensions.m23033a(MegazordConnection.this.bus, MegazordConnection.this.background, 5000L, new KClass[]{Reflection.m19809b(c.class), Reflection.m19809b(a.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : true, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new a(MegazordConnection.this));
            if (objM23033a instanceof c) {
                MegazordConnection.f10704j.info("Actual Megazord received after it has been connected");
                return new OptionalHolder<>(((c) objM23033a).getMegazord());
            }
            MegazordConnection.f10704j.error("Can't get Megazord, it won't be provided");
            return new OptionalHolder<>(null, 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MegazordConnection(Context context, Bus bus, InterfaceC0107a<? extends MegazordListener> interfaceC0107a, SerialWorkExecutor serialWorkExecutor, SerialWorkExecutor serialWorkExecutor2, WorkExecutor workExecutor) {
        this.context = context;
        this.bus = bus;
        this.createListener = interfaceC0107a;
        this.singleThreadToProvide = serialWorkExecutor;
        this.singleThreadToConfigure = serialWorkExecutor2;
        this.background = workExecutor;
    }

    /* JADX INFO: renamed from: k */
    public final Boolean m11791k() {
        AsyncLoggerDecorator asyncLoggerDecorator = f10704j;
        try {
            Intent component = new Intent(Reflection.m19809b(Megazord.class).mo3858b()).setComponent(new ComponentName("com.adguard.vpn", "com.adguard.vpn.service.megazord.MegazordService"));
            Intrinsics.m19858e(component, "setComponent(...)");
            return Boolean.valueOf(this.context.bindService(component, this, 1));
        } catch (Throwable th) {
            asyncLoggerDecorator.error("The error occurred while binding a connection to Megazord", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final Megazord m11792l() {
        f10704j.info("Request 'provide actual megazord synchronously' received");
        return (Megazord) ((OptionalHolder) KitReportingExecution.m23081a(this.singleThreadToConfigure, new f())).m26196a();
    }

    /* JADX INFO: renamed from: m */
    public final Megazord m11793m() {
        f10704j.info("Request 'provide Megazord synchronously' received");
        return (Megazord) ((OptionalHolder) KitReportingExecution.m23081a(this.singleThreadToProvide, new g())).m26196a();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        f10704j.info("Request 'react to service connected' received, name: " + name + "; service is null: " + (service == null));
        this.singleThreadToConfigure.mo22949a(new d(service, this));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        f10704j.info("Request 'react to service disconnected' received, name: " + name);
        this.singleThreadToConfigure.mo22949a(new e());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MegazordConnection(Context context, Bus bus, InterfaceC0107a<? extends MegazordListener> createListener, Threading threading) {
        this(context, bus, createListener, threading.mo22973b("megazord-connection-provide"), threading.mo22973b("megazord-connection-configure"), threading.getBackground());
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(createListener, "createListener");
        Intrinsics.m19859f(threading, "threading");
    }
}
