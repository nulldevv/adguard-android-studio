package com.adguard.android.receiver;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p063G2.ContextExtensions;
import p224W3.Respawner;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p403m.AutomationManager;
import p407m3.Threading;
import p414n.BundleSuitableOptions;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AutomationReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0015\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/receiver/AutomationReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Le7/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lm/b;", "a", "Le7/g;", "c", "()Lm/b;", "automationManager", "Lm3/N;", "b", DateTokenConverter.CONVERTER_KEY, "()Lm3/N;", "threading", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AutomationReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f15722d = LoggerFactory.f756a.m1215b(Reflection.m34216b(AutomationReceiver.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy5 automationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: com.adguard.android.receiver.AutomationReceiver$b */
    /* JADX INFO: compiled from: AutomationReceiver.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4395b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f15725e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15726i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AutomationReceiver f15727j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4395b(Intent intent, Context context, AutomationReceiver automationReceiver) {
            super(0);
            this.f15725e = intent;
            this.f15726i = context;
            this.f15727j = automationReceiver;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String strValueOf;
            Logger2 logger2 = AutomationReceiver.f15722d;
            Intent intent = this.f15725e;
            Context context = this.f15726i;
            AutomationReceiver automationReceiver = this.f15727j;
            if (intent == null || context == null) {
                return;
            }
            try {
                Respawner.f11701a.m12970g(ContextExtensions.m3748a(context));
                AutomationReceiver.f15722d.debug("Receiver got an action " + intent.getAction());
                String action = intent.getAction();
                if (action == null) {
                    return;
                }
                Intrinsics3.m34264d(action);
                Bundle extras = intent.getExtras();
                BundleSuitableOptions bundleSuitableOptions = null;
                Object obj = extras != null ? extras.get("password") : null;
                if (obj instanceof String) {
                    strValueOf = (String) obj;
                } else {
                    if (!(obj instanceof Integer)) {
                        AutomationReceiver.f15722d.mo1130n("No password extra specified in intent");
                        return;
                    }
                    strValueOf = String.valueOf(((Number) obj).intValue());
                }
                boolean booleanExtra = intent.getBooleanExtra("quiet", false);
                AutomationManager automationManagerM16835c = automationReceiver.m16835c();
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    Intrinsics3.m34264d(extras2);
                    bundleSuitableOptions = new BundleSuitableOptions(extras2);
                }
                automationManagerM16835c.mo34839Z3(action, strValueOf, booleanExtra, bundleSuitableOptions);
            } catch (Throwable th) {
                logger2.error("Error occurred while method running safe", th);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.AutomationReceiver$c */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4396c extends Lambda implements InterfaceC10177a<AutomationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15728e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4396c(String str) {
            super(0);
            this.f15728e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m.b] */
        @Override // p488t7.InterfaceC10177a
        public final AutomationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(AutomationManager.class), this.f15728e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.receiver.AutomationReceiver$d */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4397d extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15729e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4397d(String str) {
            super(0);
            this.f15729e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f15729e);
        }
    }

    public AutomationReceiver() {
        DI di = DI.f41138a;
        this.automationManager = LazyJVM.m27662b(new C4396c(null));
        this.threading = LazyJVM.m27662b(new C4397d(null));
    }

    /* JADX INFO: renamed from: c */
    public final AutomationManager m16835c() {
        return (AutomationManager) this.automationManager.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final Threading m16836d() {
        return (Threading) this.threading.getValue();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m16836d().getBackground().mo34931d(new C4395b(intent, context, this));
    }
}
