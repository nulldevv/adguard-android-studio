package p506v3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: v3.l, reason: use source file name */
/* JADX INFO: compiled from: DIScope.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012.\u0010\b\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006`\u0007¢\u0006\u0004\b\t\u0010\nJE\u0010\u000f\u001a\u00020\u000e2.\u0010\u000b\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006`\u00072\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0013\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001¢\u0006\u0004\b\u0015\u0010\u0014J\u001f\u0010\u0016\u001a\u00028\u0000\"\b\b\u0000\u0010\u0011*\u00020\u00012\u0006\u0010\u0012\u001a\u00020\u0001¢\u0006\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR<\u0010\b\u001a*\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u0004j\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006`\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR2\u0010\u001e\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001`\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001cRB\u0010\u001f\u001a.\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00060\u0004j\u0016\u0012\u0004\u0012\u00020\u0005\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006`\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u001c¨\u0006 "}, m34209d2 = {"Lv3/l;", "", "", Action.NAME_ATTRIBUTE, "Ljava/util/HashMap;", "", "Lkotlin/Function0;", "Lkotlin/collections/HashMap;", "dependencyProviders", "<init>", "(Ljava/lang/String;Ljava/util/HashMap;)V", "providers", "", "overrideExistingDependencies", "Le7/E;", "h", "(Ljava/util/HashMap;Z)V", "T", "type", "g", "(Ljava/lang/Object;)Ljava/lang/Object;", "e", DateTokenConverter.CONVERTER_KEY, "a", "Ljava/lang/String;", "f", "()Ljava/lang/String;", "b", "Ljava/util/HashMap;", "c", "singletonInstances", "cachedFactoryWeakInstances", "di_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DIScope {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final HashMap<Integer, InterfaceC10177a<Object>> dependencyProviders;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public HashMap<Integer, Object> singletonInstances;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public HashMap<Integer, InterfaceC10177a<Object>> cachedFactoryWeakInstances;

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: v3.l$a */
    /* JADX INFO: compiled from: DIScope.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object f41162e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DIScope f41163i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Object obj, DIScope dIScope) {
            super(0);
            this.f41162e = obj;
            this.f41163i = dIScope;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() throws DIDependencyNotFoundException {
            T t10;
            DI di = DI.f41138a;
            int iIntValue = di.m39274d().m39287b().invoke(this.f41162e).intValue();
            InterfaceC10177a interfaceC10177a = (InterfaceC10177a) this.f41163i.cachedFactoryWeakInstances.get(Integer.valueOf(iIntValue));
            if (interfaceC10177a != null && (t10 = (T) interfaceC10177a.invoke()) != null) {
                return t10;
            }
            InterfaceC10177a interfaceC10177a2 = (InterfaceC10177a) this.f41163i.dependencyProviders.get(Integer.valueOf(iIntValue));
            if (interfaceC10177a2 == null) {
                throw new DIDependencyNotFoundException(this.f41163i.getName(), this.f41162e.toString(), iIntValue);
            }
            T t11 = (T) interfaceC10177a2.invoke();
            this.f41163i.cachedFactoryWeakInstances.put(Integer.valueOf(iIntValue), di.m39274d().m39288c().invoke(t11));
            Intrinsics3.m34265e(t11, "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.di.DIScope.getCachedFactory");
            return t11;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: v3.l$b */
    /* JADX INFO: compiled from: DIScope.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class b<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object f41164e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DIScope f41165i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Object obj, DIScope dIScope) {
            super(0);
            this.f41164e = obj;
            this.f41165i = dIScope;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() throws DIDependencyNotFoundException {
            int iIntValue = DI.f41138a.m39274d().m39287b().invoke(this.f41164e).intValue();
            InterfaceC10177a interfaceC10177a = (InterfaceC10177a) this.f41165i.dependencyProviders.get(Integer.valueOf(iIntValue));
            if (interfaceC10177a == null) {
                throw new DIDependencyNotFoundException(this.f41165i.getName(), this.f41164e.toString(), iIntValue);
            }
            T t10 = (T) interfaceC10177a.invoke();
            Intrinsics3.m34265e(t10, "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.di.DIScope.getFactory");
            return t10;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: v3.l$c */
    /* JADX INFO: compiled from: DIScope.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0002H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Object f41166e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DIScope f41167i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Object obj, DIScope dIScope) {
            super(0);
            this.f41166e = obj;
            this.f41167i = dIScope;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() throws DIDependencyNotFoundException {
            int iIntValue = DI.f41138a.m39274d().m39287b().invoke(this.f41166e).intValue();
            T t10 = (T) this.f41167i.singletonInstances.get(Integer.valueOf(iIntValue));
            if (t10 != null) {
                return t10;
            }
            InterfaceC10177a interfaceC10177a = (InterfaceC10177a) this.f41167i.dependencyProviders.get(Integer.valueOf(iIntValue));
            if (interfaceC10177a == null) {
                throw new DIDependencyNotFoundException(this.f41167i.getName(), this.f41166e.toString(), iIntValue);
            }
            T t11 = (T) interfaceC10177a.invoke();
            this.f41167i.singletonInstances.put(Integer.valueOf(iIntValue), t11);
            Intrinsics3.m34265e(t11, "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.di.DIScope.getSingleton");
            return t11;
        }
    }

    /* JADX INFO: renamed from: v3.l$d */
    /* JADX INFO: compiled from: DIScope.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ boolean f41168e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DIScope f41169i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HashMap<Integer, InterfaceC10177a<Object>> f41170j;

        /* JADX INFO: renamed from: v3.l$d$a */
        /* JADX INFO: compiled from: DIScope.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"", "<anonymous parameter 0>", "Lkotlin/Function0;", "", "old", "new", "a", "(ILt7/a;Lt7/a;)Lt7/a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<Integer, InterfaceC10177a<? extends Object>, InterfaceC10177a<? extends Object>, InterfaceC10177a<? extends Object>> {

            /* JADX INFO: renamed from: e */
            public static final a f41171e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final InterfaceC10177a<Object> m39300a(int i10, InterfaceC10177a<? extends Object> interfaceC10177a, InterfaceC10177a<? extends Object> interfaceC10177a2) {
                Intrinsics3.m34267g(interfaceC10177a2, "new");
                return interfaceC10177a == null ? interfaceC10177a2 : interfaceC10177a;
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ InterfaceC10177a<? extends Object> invoke(Integer num, InterfaceC10177a<? extends Object> interfaceC10177a, InterfaceC10177a<? extends Object> interfaceC10177a2) {
                return m39300a(num.intValue(), interfaceC10177a, interfaceC10177a2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z9, DIScope dIScope, HashMap<Integer, InterfaceC10177a<Object>> map) {
            super(0);
            this.f41168e = z9;
            this.f41169i = dIScope;
            this.f41170j = map;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (this.f41168e) {
                DIScope2.m39303c(this.f41169i.dependencyProviders, this.f41170j, null, 2, null);
            } else {
                DIScope2.m39302b(this.f41169i.dependencyProviders, this.f41170j, a.f41171e);
            }
        }
    }

    public DIScope(String name, HashMap<Integer, InterfaceC10177a<Object>> dependencyProviders) {
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(dependencyProviders, "dependencyProviders");
        this.name = name;
        this.dependencyProviders = dependencyProviders;
        this.singletonInstances = new HashMap<>();
        this.cachedFactoryWeakInstances = new HashMap<>();
    }

    /* JADX INFO: renamed from: d */
    public final <T> T m39295d(Object type) {
        Intrinsics3.m34267g(type, "type");
        return (T) DIRuntime2.m39291a(DI.f41138a.m39274d(), this, new a(type, this));
    }

    /* JADX INFO: renamed from: e */
    public final <T> T m39296e(Object type) {
        Intrinsics3.m34267g(type, "type");
        return (T) DIRuntime2.m39291a(DI.f41138a.m39274d(), this, new b(type, this));
    }

    /* JADX INFO: renamed from: f, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: g */
    public final <T> T m39298g(Object type) {
        Intrinsics3.m34267g(type, "type");
        return (T) DIRuntime2.m39291a(DI.f41138a.m39274d(), this, new c(type, this));
    }

    /* JADX INFO: renamed from: h */
    public final void m39299h(HashMap<Integer, InterfaceC10177a<Object>> providers, boolean overrideExistingDependencies) {
        Intrinsics3.m34267g(providers, "providers");
        DIRuntime2.m39291a(DI.f41138a.m39274d(), this, new d(overrideExistingDependencies, this, providers));
    }
}
