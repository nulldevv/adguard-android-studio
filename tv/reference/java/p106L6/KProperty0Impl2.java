package p106L6;

import ch.qos.logback.core.joran.action.Action;
import p016B6.InterfaceC0107a;
import p079I6.KProperty5;
import p160R6.PropertyDescriptor2;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L6.v, reason: use source file name */
/* JADX INFO: compiled from: KProperty0Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0010\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001eB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000fJ\u000f\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0012\u0010\u0011J\u0010\u0010\u0013\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0011R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m19802d2 = {"LL6/v;", "V", "LI6/l;", "LL6/A;", "LL6/n;", "container", "LR6/V;", "descriptor", "<init>", "(LL6/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "", "boundReceiver", "(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "get", "()Ljava/lang/Object;", "getDelegate", "invoke", "Lm6/g;", "LL6/v$a;", "v", "Lm6/g;", "_getter", "w", "delegateValue", "Q", "()LL6/v$a;", "getter", "a", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public class KProperty0Impl2<V> extends KPropertyImpl<V> implements KProperty5<V> {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5<a<V>> _getter;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final Lazy5<Object> delegateValue;

    /* JADX INFO: renamed from: L6.v$a */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000*\u0006\b\u0001\u0010\u0001 \u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"LL6/v$a;", "R", "LL6/A$c;", "LI6/l$a;", "LL6/v;", "property", "<init>", "(LL6/v;)V", "invoke", "()Ljava/lang/Object;", "q", "LL6/v;", "M", "()LL6/v;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<R> extends KPropertyImpl.c<R> implements KProperty5.a<R> {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final KProperty0Impl2<R> property;

        /* JADX WARN: Multi-variable type inference failed */
        public a(KProperty0Impl2<? extends R> property) {
            Intrinsics.m19859f(property, "property");
            this.property = property;
        }

        @Override // p079I6.KProperty4.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public KProperty0Impl2<R> mo2459n() {
            return this.property;
        }

        @Override // p016B6.InterfaceC0107a
        public R invoke() {
            return mo2459n().get();
        }
    }

    /* JADX INFO: renamed from: L6.v$b */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0006\b\u0000\u0010\u0000 \u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"V", "LL6/v$a;", "a", "()LL6/v$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<a<? extends V>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty0Impl2<V> f3247e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(KProperty0Impl2<? extends V> kProperty0Impl2) {
            super(0);
            this.f3247e = kProperty0Impl2;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a<V> invoke() {
            return new a<>(this.f3247e);
        }
    }

    /* JADX INFO: renamed from: L6.v$c */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001\"\u0006\b\u0000\u0010\u0002 \u0001H\n¢\u0006\u0002\b\u0003"}, m19802d2 = {"<anonymous>", "", "V", "invoke"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<Object> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty0Impl2<V> f3248e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(KProperty0Impl2<? extends V> kProperty0Impl2) {
            super(0);
            this.f3248e = kProperty0Impl2;
        }

        @Override // p016B6.InterfaceC0107a
        public final Object invoke() {
            KProperty0Impl2<V> kProperty0Impl2 = this.f3248e;
            return kProperty0Impl2.m3690L(kProperty0Impl2.m3688J(), null, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty0Impl2(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        super(container, descriptor);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(descriptor, "descriptor");
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this._getter = LazyJVM.m21606b(lazy7, new b(this));
        this.delegateValue = LazyJVM.m21606b(lazy7, new c(this));
    }

    @Override // p079I6.KProperty4
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public a<V> getGetter() {
        return this._getter.getValue();
    }

    @Override // p079I6.KProperty5
    public V get() {
        return getGetter().call(new Object[0]);
    }

    @Override // p079I6.KProperty5
    public Object getDelegate() {
        return this.delegateValue.getValue();
    }

    @Override // p016B6.InterfaceC0107a
    public V invoke() {
        return get();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty0Impl2(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(signature, "signature");
        Lazy7 lazy7 = Lazy7.PUBLICATION;
        this._getter = LazyJVM.m21606b(lazy7, new b(this));
        this.delegateValue = LazyJVM.m21606b(lazy7, new c(this));
    }
}
