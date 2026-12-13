package p403m;

import android.content.Context;
import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashMap;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p042E1.AutomationSettingsStorage;
import p061G0.NotificationManager;
import p170R.AutomationSettingsImpExData;
import p243Y2.RandomTextUtils;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p414n.BundleSuitableOptions;
import p414n.SuitableOptions;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: m.c, reason: use source file name */
/* JADX INFO: compiled from: AutomationManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 A2\u00020\u0001:\u0002BCB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0013H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\"\u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010,\u001a\u00020)8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u0014\u00100\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R0\u00105\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u001601j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0016`28\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00104R$\u0010;\u001a\u00020\u000f2\u0006\u00106\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R$\u0010@\u001a\u00020\f2\u0006\u00106\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?¨\u0006D"}, m34209d2 = {"Lm/c;", "Lm/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LG0/c;", "notificationManager", "LE1/a;", "storage", "Lm3/N;", "threading", "<init>", "(Landroid/content/Context;LG0/c;LE1/a;Lm3/N;)V", "", "action", "password", "", "quiet", "Ln/b;", "suitableOptions", "Le7/E;", "Z3", "(Ljava/lang/String;Ljava/lang/String;ZLn/b;)V", "Lm/a;", "moduleAction", "K9", "(Ljava/lang/String;Lm/a;)V", "LR/a;", "c2", "()LR/a;", "params", "K1", "(LR/a;)V", "F9", "()V", "b9", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "LG0/c;", "e", "LE1/a;", "Lm/c$a;", "f", "Lm/c$a;", "assistant", "Lm3/L;", "g", "Lm3/L;", "singleThread", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "h", "Ljava/util/HashMap;", "automatableModules", "value", "N2", "()Z", "G8", "(Z)V", "automationEnabled", "J", "()Ljava/lang/String;", "w", "(Ljava/lang/String;)V", "automationPinCode", IntegerTokenConverter.CONVERTER_KEY, "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AutomationManagerImpl implements AutomationManager {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f37161j = LoggerFactory.f756a.m1215b(Reflection.m34216b(AutomationManager.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final AutomationSettingsStorage storage;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final a assistant;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final SerialWorkExecutor singleThread;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public final HashMap<String, AutomatableModule> automatableModules;

    /* JADX INFO: renamed from: m.c$a */
    /* JADX INFO: compiled from: AutomationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lm/c$a;", "", "<init>", "()V", "", "a", "Z", "()Z", "defaultAutomationEnabled", "", "b", "Ljava/lang/Void;", "()Ljava/lang/Void;", "defaultAutomationPinCode", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final boolean defaultAutomationEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final Void defaultAutomationPinCode;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getDefaultAutomationEnabled() {
            return this.defaultAutomationEnabled;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Void getDefaultAutomationPinCode() {
            return this.defaultAutomationPinCode;
        }
    }

    /* JADX INFO: renamed from: m.c$c */
    /* JADX INFO: compiled from: AutomationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f37171i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f37172j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f37173k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ SuitableOptions f37174l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, boolean z9, String str2, SuitableOptions suitableOptions) {
            super(0);
            this.f37171i = str;
            this.f37172j = z9;
            this.f37173k = str2;
            this.f37174l = suitableOptions;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String string;
            Bundle extra;
            String string2;
            if (!AutomationManagerImpl.this.mo34838N2()) {
                AutomationManagerImpl.f37161j.error("Automation is disabled, automation action will not be executed");
                return;
            }
            if (!Intrinsics3.m34262b(this.f37171i, AutomationManagerImpl.this.mo34836J())) {
                AutomationManagerImpl.f37161j.error("Received wrong password, automation action will not be executed");
                if (this.f37172j) {
                    return;
                }
                NotificationManager notificationManager = AutomationManagerImpl.this.notificationManager;
                String string3 = AutomationManagerImpl.this.context.getString(C7996l.f29512X3);
                Intrinsics3.m34266f(string3, "getString(...)");
                NotificationManager.m3667Q(notificationManager, string3, false, 2, null);
                return;
            }
            AutomationManagerImpl.f37161j.info("Starting executing automation action '" + this.f37173k + "'");
            String str = this.f37173k;
            AutomationManagerImpl automationManagerImpl = AutomationManagerImpl.this;
            SuitableOptions suitableOptions = this.f37174l;
            AutomatableModule automatableModule = (AutomatableModule) automationManagerImpl.automatableModules.get(str);
            if (automatableModule instanceof AutomatableModule.b) {
                string = ((AutomatableModule.b) automatableModule).mo11371c();
            } else if (automatableModule instanceof AutomatableModule.a) {
                BundleSuitableOptions bundleSuitableOptions = suitableOptions instanceof BundleSuitableOptions ? (BundleSuitableOptions) suitableOptions : null;
                if (bundleSuitableOptions == null || (extra = bundleSuitableOptions.getExtra()) == null) {
                    string = automationManagerImpl.context.getString(C7996l.f29050M3);
                    Intrinsics3.m34266f(string, "getString(...)");
                } else {
                    AutomatableModule.a aVar = (AutomatableModule.a) automatableModule;
                    Object obj = extra.get(aVar.mo4634b());
                    if (obj == null || (string2 = obj.toString()) == null || (string = aVar.mo4633a(string2)) == null) {
                        string = automationManagerImpl.context.getString(C7996l.f29050M3);
                        Intrinsics3.m34266f(string, "getString(...)");
                    }
                }
            } else {
                if (automatableModule != null) {
                    throw new NoWhenBranchMatchedException();
                }
                string = automationManagerImpl.context.getString(C7996l.f29008L3);
                Intrinsics3.m34266f(string, "getString(...)");
            }
            if (this.f37172j) {
                return;
            }
            NotificationManager.m3667Q(AutomationManagerImpl.this.notificationManager, string, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: m.c$d */
    /* JADX INFO: compiled from: AutomationManagerImpl.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f37176i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AutomatableModule f37177j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, AutomatableModule automatableModule) {
            super(0);
            this.f37176i = str;
            this.f37177j = automatableModule;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AutomationManagerImpl.this.automatableModules.put(this.f37176i, this.f37177j);
            AutomationManagerImpl.f37161j.debug("Registered new module for action '" + this.f37176i + "'");
        }
    }

    public AutomationManagerImpl(Context context, NotificationManager notificationManager, AutomationSettingsStorage storage, Threading threading) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(storage, "storage");
        Intrinsics3.m34267g(threading, "threading");
        this.context = context;
        this.notificationManager = notificationManager;
        this.storage = storage;
        this.assistant = new a();
        this.singleThread = threading.mo34954b("automation-manager");
        this.automatableModules = new HashMap<>();
    }

    @Override // p403m.AutomationManager
    /* JADX INFO: renamed from: F9 */
    public void mo34834F9() {
        this.storage.mo2522O2(null);
    }

    @Override // p403m.AutomationManager
    /* JADX INFO: renamed from: G8 */
    public void mo34835G8(boolean z9) {
        this.storage.mo2522O2(Boolean.valueOf(z9));
    }

    @Override // p403m.AutomationManager
    /* JADX INFO: renamed from: J */
    public String mo34836J() {
        String strMo2520J = this.storage.mo2520J();
        if (strMo2520J != null) {
            return strMo2520J;
        }
        Object defaultAutomationPinCode = this.assistant.getDefaultAutomationPinCode();
        if (defaultAutomationPinCode != null) {
            return (String) defaultAutomationPinCode;
        }
        String strM13796a = RandomTextUtils.f12374a.m13796a();
        this.storage.mo2523w(strM13796a);
        return strM13796a;
    }

    @Override // p160Q.ImpexParamsApplier
    /* JADX INFO: renamed from: K1, reason: merged with bridge method [inline-methods] */
    public void mo1063nb(AutomationSettingsImpExData params) {
        boolean zBooleanValue;
        Intrinsics3.m34267g(params, "params");
        Boolean automationEnabled = params.getAutomationEnabled();
        if (automationEnabled != null && mo34838N2() != (zBooleanValue = automationEnabled.booleanValue())) {
            mo34835G8(zBooleanValue);
        }
        String automationPinCode = params.getAutomationPinCode();
        if (automationPinCode == null || Intrinsics3.m34262b(mo34836J(), automationPinCode)) {
            return;
        }
        mo34841w(automationPinCode);
    }

    @Override // p403m.AutomationManager
    /* JADX INFO: renamed from: K9 */
    public void mo34837K9(String action, AutomatableModule moduleAction) {
        Intrinsics3.m34267g(action, "action");
        Intrinsics3.m34267g(moduleAction, "moduleAction");
        this.singleThread.mo34931d(new d(action, moduleAction));
    }

    @Override // p403m.AutomationManager
    /* JADX INFO: renamed from: N2 */
    public boolean mo34838N2() {
        Boolean boolMo2521N2 = this.storage.mo2521N2();
        return boolMo2521N2 != null ? boolMo2521N2.booleanValue() : this.assistant.getDefaultAutomationEnabled();
    }

    @Override // p403m.AutomationManager
    /* JADX INFO: renamed from: Z3 */
    public void mo34839Z3(String action, String password, boolean quiet, SuitableOptions suitableOptions) {
        Intrinsics3.m34267g(action, "action");
        Intrinsics3.m34267g(password, "password");
        this.singleThread.mo34931d(new c(password, quiet, action, suitableOptions));
    }

    @Override // p403m.AutomationManager
    /* JADX INFO: renamed from: b9 */
    public void mo34840b9() {
        this.storage.mo2523w(null);
    }

    @Override // p160Q.ImpexParamsProvider
    /* JADX INFO: renamed from: c2, reason: merged with bridge method [inline-methods] */
    public AutomationSettingsImpExData mo1066sb() {
        return new AutomationSettingsImpExData(Boolean.valueOf(mo34838N2()), mo34836J());
    }

    @Override // p403m.AutomationManager
    /* JADX INFO: renamed from: w */
    public void mo34841w(String value) {
        Intrinsics3.m34267g(value, "value");
        this.storage.mo2523w(value);
    }
}
