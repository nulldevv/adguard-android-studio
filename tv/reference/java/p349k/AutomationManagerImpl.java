package p349k;

import android.content.Context;
import android.os.Bundle;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.HashMap;
import p010B0.NotificationManager;
import p016B6.InterfaceC0107a;
import p117N.AutomationSettingsImpExData;
import p282d2.RandomTextUtils;
import p289e.C5315j;
import p359l.BundleSuitableOptions;
import p359l.SuitableOptions;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p441t1.AutomationSettingsStorage;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: k.c, reason: use source file name */
/* JADX INFO: compiled from: AutomationManagerImpl.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u0000 ;2\u00020\u0001:\u0002<=B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ1\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010*\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010)R0\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00160+j\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u0016`,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R$\u00105\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b1\u00102\"\u0004\b3\u00104R$\u0010:\u001a\u00020\f2\u0006\u00100\u001a\u00020\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109¨\u0006>"}, m19802d2 = {"Lk/c;", "Lk/b;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LB0/c;", "notificationManager", "Lt1/a;", "storage", "Lp2/M;", "threading", "<init>", "(Landroid/content/Context;LB0/c;Lt1/a;Lp2/M;)V", "", "action", "password", "", "quiet", "Ll/b;", "suitableOptions", "Lm6/E;", "X0", "(Ljava/lang/String;Ljava/lang/String;ZLl/b;)V", "Lk/a;", "moduleAction", "T0", "(Ljava/lang/String;Lk/a;)V", "LN/a;", "T1", "()LN/a;", "c", "Landroid/content/Context;", DateTokenConverter.CONVERTER_KEY, "LB0/c;", "e", "Lt1/a;", "Lk/c$a;", "f", "Lk/c$a;", "assistant", "Lp2/K;", "g", "Lp2/K;", "singleThread", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "h", "Ljava/util/HashMap;", "automatableModules", "value", "U1", "()Z", "setAutomationEnabled", "(Z)V", "automationEnabled", "V1", "()Ljava/lang/String;", "setAutomationPinCode", "(Ljava/lang/String;)V", "automationPinCode", IntegerTokenConverter.CONVERTER_KEY, "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class AutomationManagerImpl implements AutomationManager {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f16511j = LoggerFactory.f1319a.m1582b(Reflection.m19809b(AutomationManager.class));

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

    /* JADX INFO: renamed from: k.c$a */
    /* JADX INFO: compiled from: AutomationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048\u0006X\u0086D¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0005\u0010\u0007R\u0019\u0010\r\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\f¨\u0006\u000e"}, m19802d2 = {"Lk/c$a;", "", "<init>", "()V", "", "a", "Z", "()Z", "defaultAutomationEnabled", "", "b", "Ljava/lang/Void;", "()Ljava/lang/Void;", "defaultAutomationPinCode", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: k.c$c */
    /* JADX INFO: compiled from: AutomationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f16521i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f16522j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ String f16523k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ SuitableOptions f16524l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, boolean z9, String str2, SuitableOptions suitableOptions) {
            super(0);
            this.f16521i = str;
            this.f16522j = z9;
            this.f16523k = str2;
            this.f16524l = suitableOptions;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x00b2  */
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String string;
            Bundle extra;
            String string2;
            if (!AutomationManagerImpl.this.m19177U1()) {
                AutomationManagerImpl.f16511j.error("Automation is disabled, automation action will not be executed");
                return;
            }
            if (!Intrinsics.m19854a(this.f16521i, AutomationManagerImpl.this.m19178V1())) {
                AutomationManagerImpl.f16511j.error("Received wrong password, automation action will not be executed");
                if (this.f16522j) {
                    return;
                }
                NotificationManager notificationManager = AutomationManagerImpl.this.notificationManager;
                String string3 = AutomationManagerImpl.this.context.getString(C5315j.f12805y);
                Intrinsics.m19858e(string3, "getString(...)");
                NotificationManager.m232O(notificationManager, string3, false, 2, null);
                return;
            }
            AutomationManagerImpl.f16511j.info("Starting executing automation action '" + this.f16523k + "'");
            String str = this.f16523k;
            AutomationManagerImpl automationManagerImpl = AutomationManagerImpl.this;
            SuitableOptions suitableOptions = this.f16524l;
            AutomatableModule automatableModule = (AutomatableModule) automationManagerImpl.automatableModules.get(str);
            if (automatableModule instanceof AutomatableModule.b) {
                string = ((AutomatableModule.b) automatableModule).mo4467c();
            } else if (automatableModule instanceof AutomatableModule.a) {
                BundleSuitableOptions bundleSuitableOptions = suitableOptions instanceof BundleSuitableOptions ? (BundleSuitableOptions) suitableOptions : null;
                if (bundleSuitableOptions == null || (extra = bundleSuitableOptions.getExtra()) == null) {
                    string = automationManagerImpl.context.getString(C5315j.f12739n);
                    Intrinsics.m19858e(string, "getString(...)");
                } else {
                    AutomatableModule.a aVar = (AutomatableModule.a) automatableModule;
                    Object obj = extra.get(aVar.mo573b());
                    if (obj == null || (string2 = obj.toString()) == null || (string = aVar.mo572a(string2)) == null) {
                        string = automationManagerImpl.context.getString(C5315j.f12739n);
                        Intrinsics.m19858e(string, "getString(...)");
                    }
                }
            } else {
                if (automatableModule != null) {
                    throw new NoWhenBranchMatchedException();
                }
                string = automationManagerImpl.context.getString(C5315j.f12733m);
                Intrinsics.m19858e(string, "getString(...)");
            }
            if (this.f16522j) {
                return;
            }
            NotificationManager.m232O(AutomationManagerImpl.this.notificationManager, string, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: k.c$d */
    /* JADX INFO: compiled from: AutomationManagerImpl.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f16526i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AutomatableModule f16527j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, AutomatableModule automatableModule) {
            super(0);
            this.f16526i = str;
            this.f16527j = automatableModule;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AutomationManagerImpl.this.automatableModules.put(this.f16526i, this.f16527j);
            AutomationManagerImpl.f16511j.debug("Registered new module for action '" + this.f16526i + "'");
        }
    }

    public AutomationManagerImpl(Context context, NotificationManager notificationManager, AutomationSettingsStorage storage, Threading threading) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(storage, "storage");
        Intrinsics.m19859f(threading, "threading");
        this.context = context;
        this.notificationManager = notificationManager;
        this.storage = storage;
        this.assistant = new a();
        this.singleThread = threading.mo22973b("automation-manager");
        this.automatableModules = new HashMap<>();
    }

    @Override // p349k.AutomationManager
    /* JADX INFO: renamed from: T0 */
    public void mo19170T0(String action, AutomatableModule moduleAction) {
        Intrinsics.m19859f(action, "action");
        Intrinsics.m19859f(moduleAction, "moduleAction");
        this.singleThread.mo22949a(new d(action, moduleAction));
    }

    @Override // p108M.ImpexParamsProvider
    /* JADX INFO: renamed from: T1, reason: merged with bridge method [inline-methods] */
    public AutomationSettingsImpExData mo44P1() {
        return new AutomationSettingsImpExData(Boolean.valueOf(m19177U1()), m19178V1());
    }

    /* JADX INFO: renamed from: U1 */
    public boolean m19177U1() {
        Boolean boolMo24458c = this.storage.mo24458c();
        return boolMo24458c != null ? boolMo24458c.booleanValue() : this.assistant.getDefaultAutomationEnabled();
    }

    /* JADX INFO: renamed from: V1 */
    public String m19178V1() {
        String strMo24457b = this.storage.mo24457b();
        if (strMo24457b != null) {
            return strMo24457b;
        }
        Object defaultAutomationPinCode = this.assistant.getDefaultAutomationPinCode();
        if (defaultAutomationPinCode != null) {
            return (String) defaultAutomationPinCode;
        }
        String strM14325a = RandomTextUtils.f12113a.m14325a();
        this.storage.mo24456a(strM14325a);
        return strM14325a;
    }

    @Override // p349k.AutomationManager
    /* JADX INFO: renamed from: X0 */
    public void mo19171X0(String action, String password, boolean quiet, SuitableOptions suitableOptions) {
        Intrinsics.m19859f(action, "action");
        Intrinsics.m19859f(password, "password");
        this.singleThread.mo22949a(new c(password, quiet, action, suitableOptions));
    }
}
