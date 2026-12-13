package com.adguard.android.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p191V1.ContextExtensions;
import p228Z2.Respawner;
import p349k.AutomationManager;
import p359l.BundleSuitableOptions;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Threading;
import p492y2.DI;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AutomationReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Lcom/adguard/android/receiver/AutomationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Lm6/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lk/b;", "a", "Lm6/g;", "c", "()Lk/b;", "automationManager", "Lp2/M;", "b", DateTokenConverter.CONVERTER_KEY, "()Lp2/M;", "threading", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AutomationReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f9364d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AutomationReceiver.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy5 automationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: com.adguard.android.receiver.AutomationReceiver$b */
    /* JADX INFO: compiled from: AutomationReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3581b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f9367e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f9368i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AutomationReceiver f9369j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3581b(Intent intent, Context context, AutomationReceiver automationReceiver) {
            super(0);
            this.f9367e = intent;
            this.f9368i = context;
            this.f9369j = automationReceiver;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String strValueOf;
            Logger2 logger2 = AutomationReceiver.f9364d;
            Intent intent = this.f9367e;
            Context context = this.f9368i;
            AutomationReceiver automationReceiver = this.f9369j;
            if (intent == null || context == null) {
                return;
            }
            try {
                Respawner.f6781a.m8434g(ContextExtensions.m6944a(context));
                AutomationReceiver.f9364d.debug("Receiver got an action " + intent.getAction());
                String action = intent.getAction();
                if (action == null) {
                    return;
                }
                Intrinsics.m19856c(action);
                Bundle extras = intent.getExtras();
                BundleSuitableOptions bundleSuitableOptions = null;
                Object obj = extras != null ? extras.get("password") : null;
                if (obj instanceof String) {
                    strValueOf = (String) obj;
                } else {
                    if (!(obj instanceof Integer)) {
                        AutomationReceiver.f9364d.mo1497l("No password extra specified in intent");
                        return;
                    }
                    strValueOf = String.valueOf(((Number) obj).intValue());
                }
                boolean booleanExtra = intent.getBooleanExtra("quiet", false);
                AutomationManager automationManagerM10725c = automationReceiver.m10725c();
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    Intrinsics.m19856c(extras2);
                    bundleSuitableOptions = new BundleSuitableOptions(extras2);
                }
                automationManagerM10725c.mo19171X0(action, strValueOf, booleanExtra, bundleSuitableOptions);
            } catch (Throwable th) {
                logger2.error("Error occurred while method running safe", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.AutomationReceiver$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3582c extends Lambda implements InterfaceC0107a<AutomationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9370e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3582c(String str) {
            super(0);
            this.f9370e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, k.b] */
        @Override // p016B6.InterfaceC0107a
        public final AutomationManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(AutomationManager.class), this.f9370e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.AutomationReceiver$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3583d extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9371e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3583d(String str) {
            super(0);
            this.f9371e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f9371e);
        }
    }

    public AutomationReceiver() {
        DI di = DI.f21784a;
        this.automationManager = LazyJVM.m21605a(new C3582c(null));
        this.threading = LazyJVM.m21605a(new C3583d(null));
    }

    /* JADX INFO: renamed from: c */
    public final AutomationManager m10725c() {
        return (AutomationManager) this.automationManager.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final Threading m10726d() {
        return (Threading) this.threading.getValue();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m10726d().getBackground().mo22949a(new C3581b(intent, context, this));
    }
}
