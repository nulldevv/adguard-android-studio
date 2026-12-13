package p126M5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p014B3.LifecycleOwner2;
import p014B3.ViewLifecycleState;
import p094J3.EventsManager;
import p126M5.UiStateViewModel.a;
import p245Y4.LiveData2;
import p323e7.Unit;
import p332f5.DataModelUiAdapter;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p495u3.BaseDataModel;
import p528x3.DataModelExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: M5.b, reason: use source file name */
/* JADX INFO: compiled from: UiStateViewModel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u00013B5\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\f\u0010\rB!\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\f\u0010\u0012B)\b\u0012\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\f\u0010\u0013J3\u0010\u001b\u001a\u00020\u00192\u0010\u0010\u0017\u001a\f\u0012\u0004\u0012\u00020\u00150\u0014j\u0002`\u00162\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00190\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00028\u0000H$¢\u0006\u0004\b\u001f\u0010 J!\u0010#\u001a\u00020\u00192\b\u0010!\u001a\u0004\u0018\u00018\u00002\u0006\u0010\"\u001a\u00028\u0000H\u0014¢\u0006\u0004\b#\u0010$J\u0019\u0010%\u001a\u00028\u00002\b\u0010!\u001a\u0004\u0018\u00018\u0000H\u0004¢\u0006\u0004\b%\u0010&R\u001a\u0010\u0007\u001a\u00020\u00068\u0004X\u0084\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b%\u0010+\u001a\u0004\b,\u0010-R \u00102\u001a\b\u0012\u0004\u0012\u00028\u00000.8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u001f\u0010/\u001a\u0004\b0\u00101¨\u00064"}, m34209d2 = {"LM5/b;", "LM5/b$a;", "C", "LM5/a;", "LJ3/t;", "eventsManager", "Lm3/L;", "serial", "Lu3/a;", "dataModel", "LY4/a;", "liveData", "<init>", "(LJ3/t;Lm3/L;Lu3/a;LY4/a;)V", "", "vmPrefixName", "Lm3/N;", "threading", "(LJ3/t;Ljava/lang/String;Lm3/N;)V", "(LJ3/t;Lm3/L;Ljava/lang/String;Lm3/N;)V", "LB3/b;", "LB3/d;", "Lcom/adguard/mobile/multikit/common/lifecycle/ViewLifecycleOwner;", "observer", "Lkotlin/Function1;", "Le7/E;", "block", IntegerTokenConverter.CONVERTER_KEY, "(LB3/b;Lkotlin/jvm/functions/Function1;)V", "j", "()V", DateTokenConverter.CONVERTER_KEY, "()LM5/b$a;", "previousConfiguration", "configuration", "e", "(LM5/b$a;LM5/b$a;)V", "c", "(LM5/b$a;)LM5/b$a;", "b", "Lm3/L;", "h", "()Lm3/L;", "LY4/a;", "f", "()LY4/a;", "Lf5/a;", "Lf5/a;", "g", "()Lf5/a;", "modelAdapter", "a", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class UiStateViewModel<C extends a> extends TelemetryViewModel {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor serial;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final LiveData2<C> liveData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final DataModelUiAdapter<C> modelAdapter;

    /* JADX INFO: renamed from: M5.b$a */
    /* JADX INFO: compiled from: UiStateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m34209d2 = {"LM5/b$a;", "", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface a {
    }

    /* JADX INFO: renamed from: M5.b$b */
    /* JADX INFO: compiled from: UiStateViewModel.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM5/b$a;", "C", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ UiStateViewModel<C> f6816e;

        /* JADX INFO: renamed from: M5.b$b$a */
        /* JADX INFO: compiled from: UiStateViewModel.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM5/b$a;", "C", "it", "a", "(LM5/b$a;)LM5/b$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<C, C> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UiStateViewModel<C> f6817e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(UiStateViewModel<C> uiStateViewModel) {
                super(1);
                this.f6817e = uiStateViewModel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C invoke(C c10) {
                return (C) this.f6817e.m7882c(c10);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(UiStateViewModel<C> uiStateViewModel) {
            super(0);
            this.f6816e = uiStateViewModel;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f6816e.m7884g().m28161a(new a(this.f6816e));
        }
    }

    public UiStateViewModel(EventsManager eventsManager, SerialWorkExecutor serialWorkExecutor, BaseDataModel<C> baseDataModel, LiveData2<C> liveData2) {
        super(eventsManager);
        this.serial = serialWorkExecutor;
        this.liveData = liveData2;
        this.modelAdapter = DataModelExtensions.m39818a(baseDataModel, liveData2);
    }

    /* JADX INFO: renamed from: c */
    public final C m7882c(C previousConfiguration) {
        C c10 = (C) mo5657d();
        mo5658e(previousConfiguration, c10);
        return c10;
    }

    /* JADX INFO: renamed from: d */
    public abstract C mo5657d();

    /* JADX INFO: renamed from: e */
    public void mo5658e(C previousConfiguration, C configuration) {
        Intrinsics3.m34267g(configuration, "configuration");
    }

    /* JADX INFO: renamed from: f */
    public final LiveData2<C> m7883f() {
        return this.liveData;
    }

    /* JADX INFO: renamed from: g */
    public final DataModelUiAdapter<C> m7884g() {
        return this.modelAdapter;
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final SerialWorkExecutor getSerial() {
        return this.serial;
    }

    /* JADX INFO: renamed from: i */
    public final void m7886i(LifecycleOwner2<ViewLifecycleState> observer, Function1<? super C, Unit> block) {
        Intrinsics3.m34267g(observer, "observer");
        Intrinsics3.m34267g(block, "block");
        this.liveData.m13806c(observer, block);
    }

    /* JADX INFO: renamed from: j */
    public final void m7887j() {
        this.serial.mo34931d(new b(this));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UiStateViewModel(EventsManager eventsManager, String vmPrefixName, Threading threading) {
        this(eventsManager, threading.mo34954b(vmPrefixName + "-view-model"), vmPrefixName, threading);
        Intrinsics3.m34267g(eventsManager, "eventsManager");
        Intrinsics3.m34267g(vmPrefixName, "vmPrefixName");
        Intrinsics3.m34267g(threading, "threading");
    }

    public UiStateViewModel(EventsManager eventsManager, SerialWorkExecutor serialWorkExecutor, String str, Threading threading) {
        this(eventsManager, serialWorkExecutor, new BaseDataModel(str, threading.mo34954b("data-model-calculate-" + str)), new LiveData2(threading.mo34953a()));
    }
}
