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
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p026C5.OptionalHolder;
import p319e3.Events;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.KitReportingExecution;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p407m3.WorkExecutor;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: renamed from: com.adguard.kit.integration.b, reason: use source file name */
/* JADX INFO: compiled from: MegazordConnection.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\u0018\u0000 42\u00020\u0001:\u0003#%'B?\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fB/\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u000e\u0010\u0012J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u001a2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0011\u0010\u001f\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001f\u0010\u0015J\u0011\u0010!\u001a\u0004\u0018\u00010 H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u000b\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010*R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0018\u00100\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102¨\u00065"}, m34209d2 = {"Lcom/adguard/kit/integration/b;", "Landroid/content/ServiceConnection;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm3/e;", "bus", "Lkotlin/Function0;", "Lcom/adguard/kit/integration/c;", "createListener", "Lm3/L;", "singleThreadToProvide", "singleThreadToConfigure", "Lm3/P;", "background", "<init>", "(Landroid/content/Context;Lm3/e;Lt7/a;Lm3/L;Lm3/L;Lm3/P;)V", "Lm3/N;", "threading", "(Landroid/content/Context;Lm3/e;Lt7/a;Lm3/N;)V", "Lcom/adguard/kit/integration/Megazord;", "m", "()Lcom/adguard/kit/integration/Megazord;", "Landroid/content/ComponentName;", Action.NAME_ATTRIBUTE, "Landroid/os/IBinder;", NotificationCompat.CATEGORY_SERVICE, "Le7/E;", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "l", "", "k", "()Ljava/lang/Boolean;", "a", "Landroid/content/Context;", "b", "Lm3/e;", "c", "Lt7/a;", DateTokenConverter.CONVERTER_KEY, "Lm3/L;", "e", "f", "Lm3/P;", "g", "Lcom/adguard/kit/integration/Megazord;", "megazord", "h", "Lcom/adguard/kit/integration/c;", "listener", IntegerTokenConverter.CONVERTER_KEY, "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MegazordConnection implements ServiceConnection {

    /* JADX INFO: renamed from: j */
    public static final AsyncLoggerDecorator f25020j = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(MegazordConnection.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<MegazordListener> createListener;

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
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/kit/integration/b$a;", "", "<init>", "()V", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$c */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/kit/integration/b$c;", "", "Lcom/adguard/kit/integration/Megazord;", "megazord", "<init>", "(Lcom/adguard/kit/integration/Megazord;)V", "a", "Lcom/adguard/kit/integration/Megazord;", "()Lcom/adguard/kit/integration/Megazord;", "android_apps_integration_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Megazord megazord;

        public c(Megazord megazord) {
            Intrinsics3.m34267g(megazord, "megazord");
            this.megazord = megazord;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Megazord getMegazord() {
            return this.megazord;
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$d */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ IBinder f25030e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ MegazordConnection f25031i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(IBinder iBinder, MegazordConnection megazordConnection) {
            super(0);
            this.f25030e = iBinder;
            this.f25031i = megazordConnection;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            MegazordConnection.f25020j.info("Request 'react to service connected' is starting to process...");
            try {
                Megazord megazordM23691n0 = Megazord.AbstractBinderC6775a.m23691n0(this.f25030e);
                this.f25031i.megazord = megazordM23691n0;
                if (this.f25031i.listener == null) {
                    MegazordConnection.f25020j.info("Megazord listener hasn't been created yet, let's create it and register");
                    MegazordListener megazordListener = (MegazordListener) this.f25031i.createListener.invoke();
                    this.f25031i.listener = megazordListener;
                    if (megazordM23691n0.mo23688X(megazordListener)) {
                        MegazordConnection.f25020j.info("Megazord listener has been created and registered");
                    } else {
                        MegazordConnection.f25020j.warn("Megazord listener hasn't been registered, something is wrong");
                    }
                }
                Bus bus = this.f25031i.bus;
                Intrinsics3.m34264d(megazordM23691n0);
                bus.mo35001a(Reflection.m34216b(c.class), new c(megazordM23691n0));
            } catch (Throwable th) {
                MegazordConnection.f25020j.error("The error occurred while processing the 'react to service connected' request", th);
                this.f25031i.listener = null;
                this.f25031i.megazord = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$e */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {
        public e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Megazord megazord;
            MegazordConnection.f25020j.info("Request 'react to service disconnected' is starting to process...");
            try {
                MegazordListener megazordListener = MegazordConnection.this.listener;
                if (megazordListener != null && (megazord = MegazordConnection.this.megazord) != null) {
                    megazord.mo23689f(megazordListener);
                }
                MegazordConnection.f25020j.info("Megazord listener has been unregistered");
            } catch (Throwable th) {
                MegazordConnection.f25020j.error("The error occurred while unregistering a Megazord listener", th);
            }
            MegazordConnection.this.listener = null;
            MegazordConnection.this.megazord = null;
            MegazordConnection.this.bus.mo35001a(Reflection.m34216b(Events.class), new Events());
            MegazordConnection.f25020j.info("Megazord and its listener have been nullified");
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$f */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC5/b;", "Lcom/adguard/kit/integration/Megazord;", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<OptionalHolder<Megazord>> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<Megazord> invoke() {
            MegazordConnection.f25020j.info("Request 'provide actual megazord synchronously' is starting to process...");
            return new OptionalHolder<>(MegazordConnection.this.megazord);
        }
    }

    /* JADX INFO: renamed from: com.adguard.kit.integration.b$g */
    /* JADX INFO: compiled from: MegazordConnection.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC5/b;", "Lcom/adguard/kit/integration/Megazord;", "a", "()LC5/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements InterfaceC10177a<OptionalHolder<Megazord>> {

        /* JADX INFO: renamed from: com.adguard.kit.integration.b$g$a */
        /* JADX INFO: compiled from: MegazordConnection.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ MegazordConnection f25035e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(MegazordConnection megazordConnection) {
                super(0);
                this.f25035e = megazordConnection;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Boolean boolM23714k = this.f25035e.m23714k();
                if (Intrinsics3.m34262b(boolM23714k, Boolean.TRUE)) {
                    return;
                }
                MegazordConnection.f25020j.error("Can't bind a connection to Megazord, it won't be provided, result: " + boolM23714k);
                this.f25035e.bus.mo35001a(Reflection.m34216b(a.class), new a());
            }
        }

        public g() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final OptionalHolder<Megazord> invoke() {
            MegazordConnection.f25020j.info("Request 'provide Megazord synchronously' is starting to process...");
            Megazord megazordM23715l = MegazordConnection.this.m23715l();
            if (megazordM23715l != null) {
                MegazordConnection.f25020j.info("Actual Megazord found");
                return new OptionalHolder<>(megazordM23715l);
            }
            MegazordConnection.f25020j.info("Actual Megazord hasn't been found, let's try to connect to it");
            MegazordConnection.this.bus.mo35004d(Reflection.m34216b(c.class));
            MegazordConnection.this.bus.mo35004d(Reflection.m34216b(a.class));
            Object objM35016a = ChannelExtensions.m35016a(MegazordConnection.this.bus, MegazordConnection.this.background, 5000L, new KClass[]{Reflection.m34216b(c.class), Reflection.m34216b(a.class)}, (496 & 16) != 0 ? null : null, (496 & 32) != 0 ? false : true, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new a(MegazordConnection.this));
            if (objM35016a instanceof c) {
                MegazordConnection.f25020j.info("Actual Megazord received after it has been connected");
                return new OptionalHolder<>(((c) objM35016a).getMegazord());
            }
            MegazordConnection.f25020j.error("Can't get Megazord, it won't be provided");
            return new OptionalHolder<>(null, 1, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MegazordConnection(Context context, Bus bus, InterfaceC10177a<? extends MegazordListener> interfaceC10177a, SerialWorkExecutor serialWorkExecutor, SerialWorkExecutor serialWorkExecutor2, WorkExecutor workExecutor) {
        this.context = context;
        this.bus = bus;
        this.createListener = interfaceC10177a;
        this.singleThreadToProvide = serialWorkExecutor;
        this.singleThreadToConfigure = serialWorkExecutor2;
        this.background = workExecutor;
    }

    /* JADX INFO: renamed from: k */
    public final Boolean m23714k() {
        AsyncLoggerDecorator asyncLoggerDecorator = f25020j;
        try {
            Intent component = new Intent(Reflection.m34216b(Megazord.class).mo2015d()).setComponent(new ComponentName("com.adguard.vpn", "com.adguard.vpn.service.megazord.MegazordService"));
            Intrinsics3.m34266f(component, "setComponent(...)");
            return Boolean.valueOf(this.context.bindService(component, this, 1));
        } catch (Throwable th) {
            asyncLoggerDecorator.error("The error occurred while binding a connection to Megazord", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final Megazord m23715l() {
        f25020j.info("Request 'provide actual megazord synchronously' received");
        return (Megazord) ((OptionalHolder) KitReportingExecution.m35064a(this.singleThreadToConfigure, new f())).m1363a();
    }

    /* JADX INFO: renamed from: m */
    public final Megazord m23716m() {
        f25020j.info("Request 'provide Megazord synchronously' received");
        return (Megazord) ((OptionalHolder) KitReportingExecution.m35064a(this.singleThreadToProvide, new g())).m1363a();
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        f25020j.info("Request 'react to service connected' received, name: " + name + "; service is null: " + (service == null));
        this.singleThreadToConfigure.mo34931d(new d(service, this));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        f25020j.info("Request 'react to service disconnected' received, name: " + name);
        this.singleThreadToConfigure.mo34931d(new e());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MegazordConnection(Context context, Bus bus, InterfaceC10177a<? extends MegazordListener> createListener, Threading threading) {
        this(context, bus, createListener, threading.mo34954b("megazord-connection-provide"), threading.mo34954b("megazord-connection-configure"), threading.getBackground());
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(createListener, "createListener");
        Intrinsics3.m34267g(threading, "threading");
    }
}
