package com.adguard.android.receiver;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p063G2.ContextExtensions;
import p141O0.PrivateBrowserWidgetManager;
import p224W3.Respawner;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PrivateBrowserWidgetProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u001a2\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001c\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, m34209d2 = {"Lcom/adguard/android/receiver/PrivateBrowserWidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Le7/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetIds", "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", DateTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;)V", "LO0/c;", "a", "Le7/g;", "b", "()LO0/c;", "privateBrowserWidgetManager", "Lm3/N;", "c", "()Lm3/N;", "threading", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateBrowserWidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: d */
    public static final AsyncLoggerDecorator f15751d = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(PrivateBrowserWidgetProvider.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy5 privateBrowserWidgetManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: com.adguard.android.receiver.PrivateBrowserWidgetProvider$b */
    /* JADX INFO: compiled from: PrivateBrowserWidgetProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4407b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15755i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4407b(Context context) {
            super(0);
            this.f15755i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PrivateBrowserWidgetProvider.this.m16854d(this.f15755i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.PrivateBrowserWidgetProvider$c */
    /* JADX INFO: compiled from: PrivateBrowserWidgetProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4408c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15757i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4408c(Context context) {
            super(0);
            this.f15757i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PrivateBrowserWidgetProvider.this.m16854d(this.f15757i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.PrivateBrowserWidgetProvider$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4409d extends Lambda implements InterfaceC10177a<PrivateBrowserWidgetManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15758e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4409d(String str) {
            super(0);
            this.f15758e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [O0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final PrivateBrowserWidgetManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(PrivateBrowserWidgetManager.class), this.f15758e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.PrivateBrowserWidgetProvider$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4410e extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15759e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4410e(String str) {
            super(0);
            this.f15759e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f15759e);
        }
    }

    public PrivateBrowserWidgetProvider() {
        DI di = DI.f41138a;
        this.privateBrowserWidgetManager = LazyJVM.m27662b(new C4409d(null));
        this.threading = LazyJVM.m27662b(new C4410e(null));
    }

    /* JADX INFO: renamed from: b */
    public final PrivateBrowserWidgetManager m16852b() {
        return (PrivateBrowserWidgetManager) this.privateBrowserWidgetManager.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Threading m16853c() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m16854d(Context context) {
        Respawner.f11701a.m12970g(ContextExtensions.m3748a(context));
        m16852b().m9114a();
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ComponentName component;
        if (context == null) {
            return;
        }
        if (intent != null && (component = intent.getComponent()) != null) {
            if (!Intrinsics3.m34262b(component.getClassName(), PrivateBrowserWidgetProvider.class.getName())) {
                component = null;
            }
            if (component != null) {
                super.onReceive(context, intent);
                m16853c().getBackground().mo34931d(new C4407b(context));
                return;
            }
        }
        f15751d.debug("Received intent for wrong component");
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(appWidgetManager, "appWidgetManager");
        Intrinsics3.m34267g(appWidgetIds, "appWidgetIds");
        m16853c().getBackground().mo34931d(new C4408c(context));
    }
}
