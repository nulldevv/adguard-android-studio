package p383k1;

import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p124M3.UpdateManager;
import p124M3.UpdateState;
import p323e7.Unit;
import p326f.UpdateModulesOnAppInitializedEvent;
import p407m3.Bus;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: k1.d, reason: use source file name */
/* JADX INFO: compiled from: UpdateManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\n2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m34209d2 = {"Lk1/d;", "LM3/c;", "Lm3/e;", "bus", "Lm3/N;", "threading", "<init>", "(Lm3/e;Lm3/N;)V", "Lf/a;", NotificationCompat.CATEGORY_EVENT, "Le7/E;", "g", "(Lf/a;)V", "", "", "moduleIds", "h", "(Ljava/util/List;)V", "c", "Lm3/N;", DateTokenConverter.CONVERTER_KEY, "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class UpdateManager2 extends UpdateManager {

    /* JADX INFO: renamed from: e */
    public static final Logger2 f36449e = LoggerFactory.f756a.m1215b(Reflection.m34216b(UpdateManager2.class));

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: k1.d$a */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<UpdateModulesOnAppInitializedEvent, Unit> {
        public a(Object obj) {
            super(1, obj, UpdateManager2.class, "onUpdateModulesOnAppInitialized", "onUpdateModulesOnAppInitialized(Lcom/adguard/android/boot/UpdateModulesOnAppInitializedEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m33742b(UpdateModulesOnAppInitializedEvent p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((UpdateManager2) this.receiver).m33740g(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdateModulesOnAppInitializedEvent updateModulesOnAppInitializedEvent) {
            m33742b(updateModulesOnAppInitializedEvent);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: k1.d$c */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ UpdateModulesOnAppInitializedEvent f36452i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(UpdateModulesOnAppInitializedEvent updateModulesOnAppInitializedEvent) {
            super(0);
            this.f36452i = updateModulesOnAppInitializedEvent;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            UpdateManager2.this.m33741h(this.f36452i.m27785a());
        }
    }

    /* JADX INFO: renamed from: k1.d$d */
    /* JADX INFO: compiled from: UpdateManager.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements Function1<UpdateState, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f36453e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(1);
            this.f36453e = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m33743a(UpdateState it) {
            Intrinsics3.m34267g(it, "it");
            if (it instanceof UpdateState.a) {
                UpdateManager2.f36449e.debug("Module " + this.f36453e + " updated on app initialization");
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
            m33743a(updateState);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateManager2(Bus bus, Threading threading) {
        super(threading);
        Intrinsics3.m34267g(bus, "bus");
        Intrinsics3.m34267g(threading, "threading");
        this.threading = threading;
        bus.mo35002b(Reflection.m34216b(UpdateModulesOnAppInitializedEvent.class), false, false, true, new a(this));
    }

    /* JADX INFO: renamed from: g */
    public final void m33740g(UpdateModulesOnAppInitializedEvent event) {
        this.threading.getBackground().mo34930a(5000L, new c(event));
    }

    /* JADX INFO: renamed from: h */
    public final void m33741h(List<String> moduleIds) {
        for (String str : moduleIds) {
            m7850c(str, new d(str));
        }
    }
}
