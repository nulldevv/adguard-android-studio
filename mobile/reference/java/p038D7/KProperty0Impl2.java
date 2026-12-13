package p038D7;

import ch.qos.logback.core.joran.action.Action;
import p008A7.KProperty5;
import p098J7.PropertyDescriptor2;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: D7.v, reason: use source file name */
/* JADX INFO: compiled from: KProperty0Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001eB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000fJ\u000f\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0011R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m34209d2 = {"LD7/v;", "V", "LA7/l;", "LD7/A;", "LD7/n;", "container", "LJ7/V;", "descriptor", "<init>", "(LD7/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "", "boundReceiver", "(LD7/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "get", "()Ljava/lang/Object;", "getDelegate", "invoke", "Le7/g;", "LD7/v$a;", "v", "Le7/g;", "_getter", "w", "delegateValue", "Q", "()LD7/v$a;", "getter", "a", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
public class KProperty0Impl2<V> extends KPropertyImpl<V> implements KProperty5<V> {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5<a<V>> _getter;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy5<Object> delegateValue;

    /* JADX INFO: renamed from: D7.v$a */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LD7/v$a;", "R", "LD7/A$c;", "LA7/l$a;", "LD7/v;", "property", "<init>", "(LD7/v;)V", "invoke", "()Ljava/lang/Object;", "q", "LD7/v;", "M", "()LD7/v;", "kotlin-reflection"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<R> extends KPropertyImpl.c<R> implements KProperty5.a<R> {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final KProperty0Impl2<R> property;

        /* JADX WARN: Multi-variable type inference failed */
        public a(KProperty0Impl2<? extends R> property) {
            Intrinsics3.m34267g(property, "property");
            this.property = property;
        }

        @Override // p008A7.KProperty4.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public KProperty0Impl2<R> mo227b() {
            return this.property;
        }

        @Override // p488t7.InterfaceC10177a
        public R invoke() {
            return mo227b().get();
        }
    }

    /* JADX INFO: renamed from: D7.v$b */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"V", "LD7/v$a;", "a", "()LD7/v$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<a<? extends V>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty0Impl2<V> f1359e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(KProperty0Impl2<? extends V> kProperty0Impl2) {
            super(0);
            this.f1359e = kProperty0Impl2;
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a<V> invoke() {
            return new a<>(this.f1359e);
        }
    }

    /* JADX INFO: renamed from: D7.v$c */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002 \u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "V", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<Object> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty0Impl2<V> f1360e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(KProperty0Impl2<? extends V> kProperty0Impl2) {
            super(0);
            this.f1360e = kProperty0Impl2;
        }

        @Override // p488t7.InterfaceC10177a
        public final Object invoke() {
            KProperty0Impl2<V> kProperty0Impl2 = this.f1360e;
            return kProperty0Impl2.m1846L(kProperty0Impl2.m1844J(), null, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty0Impl2(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        super(container, descriptor);
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(descriptor, "descriptor");
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this._getter = LazyJVM.m27661a(lazy7, new b(this));
        this.delegateValue = LazyJVM.m27661a(lazy7, new c(this));
    }

    @Override // p008A7.KProperty4
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public a<V> getGetter() {
        return this._getter.getValue();
    }

    @Override // p008A7.KProperty5
    public V get() {
        return getGetter().call(new Object[0]);
    }

    @Override // p008A7.KProperty5
    public Object getDelegate() {
        return this.delegateValue.getValue();
    }

    @Override // p488t7.InterfaceC10177a
    public V invoke() {
        return get();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty0Impl2(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics3.m34267g(container, "container");
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(signature, "signature");
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this._getter = LazyJVM.m27661a(lazy7, new b(this));
        this.delegateValue = LazyJVM.m27661a(lazy7, new c(this));
    }
}
