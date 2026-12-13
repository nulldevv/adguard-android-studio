package p106L6;

import ch.qos.logback.core.joran.action.Action;
import p016B6.InterfaceC0107a;
import p079I6.KProperty3;
import p088J6.exceptions;
import p160R6.PropertyDescriptor2;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L6.q, reason: use source file name */
/* JADX INFO: compiled from: KProperty1Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004:\u0001\u001eB\u0019\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB+\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\t\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00028\u00002\u0006\u0010\u0012\u001a\u00028\u0001H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R&\u0010\u001a\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R \u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00178VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m19802d2 = {"LL6/q;", "T", "V", "LL6/w;", "LI6/i;", "LL6/n;", "container", "LR6/V;", "descriptor", "<init>", "(LL6/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "", "boundReceiver", "(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "receiver", "value", "Lm6/E;", "set", "(Ljava/lang/Object;Ljava/lang/Object;)V", "Lm6/g;", "LL6/q$a;", "x", "Lm6/g;", "_setter", "R", "()LL6/q$a;", "setter", "a", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KProperty1Impl<T, V> extends KProperty1Impl2<T, V> implements KProperty3<T, V> {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Lazy5<a<T, V>> _setter;

    /* JADX INFO: renamed from: L6.q$a */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0002\u0010\u0001*\u0004\b\u0003\u0010\u00022\b\u0012\u0004\u0012\u00028\u00030\u00032\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0004B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ \u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00028\u00022\u0006\u0010\n\u001a\u00028\u0003H\u0096\u0002¢\u0006\u0004\b\f\u0010\rR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0002\u0012\u0004\u0012\u00028\u00030\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"LL6/q$a;", "T", "V", "LL6/A$d;", "LI6/i$a;", "LL6/q;", "property", "<init>", "(LL6/q;)V", "receiver", "value", "Lm6/E;", "N", "(Ljava/lang/Object;Ljava/lang/Object;)V", "q", "LL6/q;", "M", "()LL6/q;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<T, V> extends KPropertyImpl.d<V> implements KProperty3.a<T, V> {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final KProperty1Impl<T, V> property;

        public a(KProperty1Impl<T, V> property) {
            Intrinsics.m19859f(property, "property");
            this.property = property;
        }

        @Override // p079I6.KProperty4.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public KProperty1Impl<T, V> mo2459n() {
            return this.property;
        }

        /* JADX INFO: renamed from: N */
        public void m3941N(T receiver, V value) throws exceptions {
            mo2459n().set(receiver, value);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(Object obj, Object obj2) throws exceptions {
            m3941N(obj, obj2);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: L6.q$b */
    /* JADX INFO: compiled from: KProperty1Impl.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"T", "V", "LL6/q$a;", "a", "()LL6/q$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<a<T, V>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty1Impl<T, V> f3212e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(KProperty1Impl<T, V> kProperty1Impl) {
            super(0);
            this.f3212e = kProperty1Impl;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a<T, V> invoke() {
            return new a<>(this.f3212e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty1Impl(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(signature, "signature");
        this._setter = LazyJVM.m21606b(Lazy7.PUBLICATION, new b(this));
    }

    @Override // p079I6.KProperty3, p079I6.KProperty
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public a<T, V> getSetter() {
        return this._setter.getValue();
    }

    @Override // p079I6.KProperty3
    public void set(T receiver, V value) throws exceptions {
        getSetter().call(receiver, value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty1Impl(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        super(container, descriptor);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(descriptor, "descriptor");
        this._setter = LazyJVM.m21606b(Lazy7.PUBLICATION, new b(this));
    }
}
