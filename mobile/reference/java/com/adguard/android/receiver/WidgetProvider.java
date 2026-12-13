package com.adguard.android.receiver;

import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProvider;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Arrays;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p405m1.WidgetManager;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: WidgetProvider.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/android/receiver/WidgetProvider;", "Landroid/appwidget/AppWidgetProvider;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Le7/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Landroid/appwidget/AppWidgetManager;", "appWidgetManager", "", "appWidgetIds", "onUpdate", "(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V", "", "action", DateTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;Ljava/lang/String;)V", "Lm1/b;", "a", "Le7/g;", "c", "()Lm1/b;", "widgetManager", "Lm3/N;", "b", "()Lm3/N;", "threading", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WidgetProvider extends AppWidgetProvider {

    /* JADX INFO: renamed from: d */
    public static final AsyncLoggerDecorator f15761d = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(WidgetProvider.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy5 widgetManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: com.adguard.android.receiver.WidgetProvider$b */
    /* JADX INFO: compiled from: WidgetProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4412b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15765i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Intent f15766j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4412b(Context context, Intent intent) {
            super(0);
            this.f15765i = context;
            this.f15766j = intent;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            WidgetProvider.this.m16858d(this.f15765i, this.f15766j.getAction());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.WidgetProvider$c */
    /* JADX INFO: compiled from: WidgetProvider.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4413c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15768i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4413c(Context context) {
            super(0);
            this.f15768i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            WidgetProvider.this.m16858d(this.f15768i, "android.appwidget.action.APPWIDGET_UPDATE_OPTIONS");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.WidgetProvider$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4414d extends Lambda implements InterfaceC10177a<WidgetManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15769e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4414d(String str) {
            super(0);
            this.f15769e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m1.b] */
        @Override // p488t7.InterfaceC10177a
        public final WidgetManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(WidgetManager.class), this.f15769e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.WidgetProvider$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4415e extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15770e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4415e(String str) {
            super(0);
            this.f15770e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f15770e);
        }
    }

    public WidgetProvider() {
        DI di = DI.f41138a;
        this.widgetManager = LazyJVM.m27662b(new C4414d(null));
        this.threading = LazyJVM.m27662b(new C4415e(null));
    }

    /* JADX INFO: renamed from: b */
    public final Threading m16856b() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final WidgetManager m16857c() {
        return (WidgetManager) this.widgetManager.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m16858d(Context context, String action) {
        if (action == null) {
            return;
        }
        m16857c().m34886f(action);
    }

    @Override // android.appwidget.AppWidgetProvider, android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        ComponentName component;
        if (context == null) {
            return;
        }
        if (intent != null && (component = intent.getComponent()) != null) {
            if (!Intrinsics3.m34262b(component.getClassName(), WidgetProvider.class.getName())) {
                component = null;
            }
            if (component != null) {
                super.onReceive(context, intent);
                m16856b().getBackground().mo34931d(new C4412b(context, intent));
                return;
            }
        }
        f15761d.debug("Received intent for wrong component");
    }

    @Override // android.appwidget.AppWidgetProvider
    public void onUpdate(Context context, AppWidgetManager appWidgetManager, int[] appWidgetIds) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(appWidgetManager, "appWidgetManager");
        Intrinsics3.m34267g(appWidgetIds, "appWidgetIds");
        super.onUpdate(context, appWidgetManager, appWidgetIds);
        AsyncLoggerDecorator asyncLoggerDecorator = f15761d;
        String string = Arrays.toString(appWidgetIds);
        Intrinsics3.m34266f(string, "toString(...)");
        asyncLoggerDecorator.debug("onUpdate for widgets " + string);
        m16856b().getBackground().mo34931d(new C4413c(context));
    }
}
