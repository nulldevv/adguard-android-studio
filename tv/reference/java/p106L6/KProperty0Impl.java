package p106L6;

import ch.qos.logback.core.joran.action.Action;
import p016B6.InterfaceC0107a;
import p079I6.KProperty2;
import p088J6.exceptions;
import p160R6.PropertyDescriptor2;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: L6.p, reason: use source file name */
/* JADX INFO: compiled from: KProperty0Impl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001\u001cB\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB+\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\b\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00150\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001d"}, m19802d2 = {"LL6/p;", "V", "LL6/v;", "LI6/h;", "LL6/n;", "container", "LR6/V;", "descriptor", "<init>", "(LL6/n;Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;)V", "", Action.NAME_ATTRIBUTE, "signature", "", "boundReceiver", "(LL6/n;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;)V", "value", "Lm6/E;", "set", "(Ljava/lang/Object;)V", "Lm6/g;", "LL6/p$a;", "x", "Lm6/g;", "_setter", "R", "()LL6/p$a;", "setter", "a", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class KProperty0Impl<V> extends KProperty0Impl2<V> implements KProperty2<V> {

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final Lazy5<a<V>> _setter;

    /* JADX INFO: renamed from: L6.p$a */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u00022\b\u0012\u0004\u0012\u00028\u00010\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\n\u0010\u000bR \u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"LL6/p$a;", "R", "LL6/A$d;", "LI6/h$a;", "LL6/p;", "property", "<init>", "(LL6/p;)V", "value", "Lm6/E;", "N", "(Ljava/lang/Object;)V", "q", "LL6/p;", "M", "()LL6/p;", "kotlin-reflection"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<R> extends KPropertyImpl.d<R> implements KProperty2.a<R> {

        /* JADX INFO: renamed from: q, reason: from kotlin metadata */
        public final KProperty0Impl<R> property;

        public a(KProperty0Impl<R> property) {
            Intrinsics.m19859f(property, "property");
            this.property = property;
        }

        @Override // p079I6.KProperty4.a
        /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
        public KProperty0Impl<R> mo2459n() {
            return this.property;
        }

        /* JADX INFO: renamed from: N */
        public void m3937N(R value) throws exceptions {
            mo2459n().set(value);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) throws exceptions {
            m3937N(obj);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: L6.p$b */
    /* JADX INFO: compiled from: KProperty0Impl.kt */
    @Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"V", "LL6/p$a;", "a", "()LL6/p$a;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<a<V>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KProperty0Impl<V> f3209e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(KProperty0Impl<V> kProperty0Impl) {
            super(0);
            this.f3209e = kProperty0Impl;
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final a<V> invoke() {
            return new a<>(this.f3209e);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty0Impl(KDeclarationContainerImpl container, PropertyDescriptor2 descriptor) {
        super(container, descriptor);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(descriptor, "descriptor");
        this._setter = LazyJVM.m21606b(Lazy7.PUBLICATION, new b(this));
    }

    @Override // p079I6.KProperty2, p079I6.KProperty
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public a<V> getSetter() {
        return this._setter.getValue();
    }

    @Override // p079I6.KProperty2
    public void set(V value) throws exceptions {
        getSetter().call(value);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KProperty0Impl(KDeclarationContainerImpl container, String name, String signature, Object obj) {
        super(container, name, signature, obj);
        Intrinsics.m19859f(container, "container");
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(signature, "signature");
        this._setter = LazyJVM.m21606b(Lazy7.PUBLICATION, new b(this));
    }
}
