package p106L6;

import p016B6.InterfaceC0121o;
import p079I6.KProperty;
import p079I6.KProperty4;
import p088J6.exceptions;
import p160R6.PropertyDescriptor2;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: L6.r, reason: use source file name */
/* JADX INFO: compiled from: KProperty2Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u0002*\u0004\b\u0002\u0010\u00032\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00042\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u0005:\u0001\u001aB\u0019\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00028\u00002\u0006\u0010\r\u001a\u00028\u00012\u0006\u0010\u000e\u001a\u00028\u0002H\u0016¢\u0006\u0004\b\u0010\u0010\u0011R,\u0010\u0016\u001a\u001a\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00130\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00020\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m19802d2 = {"LL6/r;", "D", "E", "V", "LL6/x;", "", "LL6/n;", "container", "LR6/V;", "descriptor", "<init>", "(LL6/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "receiver1", "receiver2", "value", "Lm6/E;", "T", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "Lm6/g;", "LL6/r$a;", "x", "Lm6/g;", "_setter", "S", "()LL6/r$a;", "setter", "a", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KProperty2Impl<D, E, V> extends KProperty2Impl3<D, E, V> implements KProperty4, Function2, KProperty {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Lazy5<a<D, E, V>> _setter;

    /* JADX INFO: renamed from: L6.r$a */
    /* JADX INFO: compiled from: KProperty2Impl.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0003\u0010\u0001*\u0004\b\u0004\u0010\u0002*\u0004\b\u0005\u0010\u00032\b\u0012\u0004\u0012\u00028\u00050\u00042\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0005B!\u0012\u0018\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u0006¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00028\u00032\u0006\u0010\u000b\u001a\u00028\u00042\u0006\u0010\f\u001a\u00028\u0005H\u0096\u0002¢\u0006\u0004\b\u000e\u0010\u000fR,\u0010\u0007\u001a\u0014\u0012\u0004\u0012\u00028\u0003\u0012\u0004\u0012\u00028\u0004\u0012\u0004\u0012\u00028\u00050\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m19802d2 = {"LL6/r$a;", "D", "E", "V", "LL6/A$d;", "", "LL6/r;", "property", "<init>", "(LL6/r;)V", "receiver1", "receiver2", "value", "Lm6/E;", "N", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V", "q", "LL6/r;", "M", "()LL6/r;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<D, E, V> extends KPropertyImpl.d<V> implements KProperty.a, InterfaceC0121o {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final KProperty2Impl<D, E, V> property;

        public a(KProperty2Impl<D, E, V> property) {
            Intrinsics.m19859f(property, "property");
            this.property = property;
        }

        @Override // p079I6.KProperty4.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public KProperty2Impl<D, E, V> mo2459n() {
            return this.property;
        }

        /* JADX INFO: renamed from: N */
        public void m3946N(D receiver1, E receiver2, V value) throws exceptions {
            mo2459n().m3944T(receiver1, receiver2, value);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p016B6.InterfaceC0121o
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws exceptions {
            m3946N(obj, obj2, obj3);
            return Unit.f18551a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty2Impl(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        super(container, descriptor);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(descriptor, "descriptor");
        this._setter = LazyJVM.m21606b(Lazy7.PUBLICATION, new KProperty2Impl2(this));
    }

    @Override // p079I6.KProperty
    /* JADX INFO: renamed from: S, reason: merged with bridge method [inline-methods] */
    public a<D, E, V> getSetter() {
        return this._setter.getValue();
    }

    /* JADX INFO: renamed from: T */
    public void m3944T(D receiver1, E receiver2, V value) throws exceptions {
        getSetter().call(receiver1, receiver2, value);
    }
}
