package p245Y4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import p014B3.LifecycleObserver2;
import p014B3.LifecycleOwner2;
import p014B3.ViewLifecycleState;
import p323e7.Unit;
import p334f7.Maps2;
import p407m3.AtomicHolder;
import p407m3.SerialWorkExecutor;
import p407m3.SerialWorkExecutor2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Y4.a, reason: use source file name */
/* JADX INFO: compiled from: LiveData.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\f\u0012\u0004\u0012\u00020\u00040\u0003j\u0002`\u0005B#\b\u0002\u0012\u0018\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\n\u0010\u000bB\u0011\b\u0016\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\n\u0010\u000eJ3\u0010\u0013\u001a\u00020\b2\u0010\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u00040\u000fj\u0002`\u00102\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00020\b2\u0010\u0010\u0011\u001a\f\u0012\u0004\u0012\u00020\u00040\u000fj\u0002`\u0010¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00028\u0000¢\u0006\u0004\b\u0018\u0010\u0019J)\u0010\u001c\u001a\u00020\b2\u0010\u0010\u001a\u001a\f\u0012\u0004\u0012\u00020\u00040\u000fj\u0002`\u00102\u0006\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001c\u0010\u001dR&\u0010\t\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0004\u0012\u00020\b0\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR*\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b!\u0010#\"\u0004\b$\u0010%R\\\u0010*\u001aJ\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00040\u000fj\u0002`\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u00060'j$\u0012\u000e\u0012\f\u0012\u0004\u0012\u00020\u00040\u000fj\u0002`\u0010\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\b0\u0006`(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010)R\u0014\u0010,\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010+¨\u0006-"}, m34209d2 = {"LY4/a;", "", "T", "LB3/a;", "LB3/d;", "Lcom/adguard/mobile/multikit/common/lifecycle/ViewLifecycleObserver;", "Lkotlin/Function1;", "Lkotlin/Function0;", "Le7/E;", "runOnMain", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "Lm3/L;", "main", "(Lm3/L;)V", "LB3/b;", "Lcom/adguard/mobile/multikit/common/lifecycle/ViewLifecycleOwner;", "observer", "block", "c", "(LB3/b;Lkotlin/jvm/functions/Function1;)V", "f", "(LB3/b;)V", "value", "e", "(Ljava/lang/Object;)V", "owner", "state", DateTokenConverter.CONVERTER_KEY, "(LB3/b;LB3/d;)V", "a", "Lkotlin/jvm/functions/Function1;", "Lm3/b;", "b", "Lm3/b;", "()Lm3/b;", "setCurrentData", "(Lm3/b;)V", "currentData", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "observers", "Ljava/lang/Object;", "sync", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LiveData2<T> implements LifecycleObserver2<ViewLifecycleState> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function1<InterfaceC10177a<Unit>, Unit> runOnMain;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public AtomicHolder<T> currentData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final HashMap<LifecycleOwner2<ViewLifecycleState>, Function1<T, Unit>> observers;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: Y4.a$a */
    /* JADX INFO: compiled from: LiveData.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "T", "Lkotlin/Function0;", "Le7/E;", "it", "a", "(Lt7/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<InterfaceC10177a<? extends Unit>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ SerialWorkExecutor f12383e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SerialWorkExecutor serialWorkExecutor) {
            super(1);
            this.f12383e = serialWorkExecutor;
        }

        /* JADX INFO: renamed from: a */
        public final void m13810a(InterfaceC10177a<Unit> it) {
            Intrinsics3.m34267g(it, "it");
            SerialWorkExecutor2.m34952a(this.f12383e, it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC10177a<? extends Unit> interfaceC10177a) {
            m13810a(interfaceC10177a);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Y4.a$b */
    /* JADX INFO: compiled from: LiveData.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ LifecycleOwner2<ViewLifecycleState> f12384e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<T, Unit> f12385i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ T f12386j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(LifecycleOwner2<ViewLifecycleState> lifecycleOwner2, Function1<? super T, Unit> function1, T t10) {
            super(0);
            this.f12384e = lifecycleOwner2;
            this.f12385i = function1;
            this.f12386j = t10;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ViewLifecycleState viewLifecycleState = (ViewLifecycleState) this.f12384e.m703b();
            if (viewLifecycleState == ViewLifecycleState.Destroyed || viewLifecycleState == ViewLifecycleState.Paused) {
                return;
            }
            this.f12385i.invoke(this.f12386j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public LiveData2(Function1<? super InterfaceC10177a<Unit>, Unit> function1) {
        this.runOnMain = function1;
        this.currentData = new AtomicHolder<>(null);
        this.observers = new HashMap<>(new LinkedHashMap());
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: b */
    public final AtomicHolder<T> m13805b() {
        return this.currentData;
    }

    /* JADX INFO: renamed from: c */
    public final void m13806c(LifecycleOwner2<ViewLifecycleState> observer, Function1<? super T, Unit> block) {
        Intrinsics3.m34267g(observer, "observer");
        Intrinsics3.m34267g(block, "block");
        synchronized (this.sync) {
            observer.m702a(this);
            this.observers.put(observer, block);
            Unit unit = Unit.f31232a;
        }
    }

    @Override // p014B3.LifecycleObserver2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void mo701a(LifecycleOwner2<ViewLifecycleState> owner, ViewLifecycleState state) {
        Intrinsics3.m34267g(owner, "owner");
        Intrinsics3.m34267g(state, "state");
        if (state == ViewLifecycleState.Destroyed) {
            m13809f(owner);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m13808e(T value) {
        Map mapM28291u;
        Intrinsics3.m34267g(value, "value");
        synchronized (this.sync) {
            mapM28291u = Maps2.m28291u(this.observers);
        }
        this.currentData.m34995b(value);
        for (Map.Entry entry : mapM28291u.entrySet()) {
            this.runOnMain.invoke(new b((LifecycleOwner2) entry.getKey(), (Function1) entry.getValue(), value));
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m13809f(LifecycleOwner2<ViewLifecycleState> observer) {
        Intrinsics3.m34267g(observer, "observer");
        synchronized (this.sync) {
            this.observers.remove(observer);
            observer.m705d(this);
            Unit unit = Unit.f31232a;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LiveData2(SerialWorkExecutor main) {
        this(new a(main));
        Intrinsics3.m34267g(main, "main");
    }
}
