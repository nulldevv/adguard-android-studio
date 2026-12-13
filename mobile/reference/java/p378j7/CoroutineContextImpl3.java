package p378j7;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.Serializable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: j7.c, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\b\u0001\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u0003B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ*\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\f*\u00020\u00052\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0015\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00112\u0006\u0010\u0012\u001a\u00028\u00002\u0018\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00028\u00000\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\u00012\n\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0096\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u000bJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0000H\u0002¢\u0006\u0004\b%\u0010&R\u0014\u0010\u0004\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, m34209d2 = {"Lj7/c;", "Lj7/g;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "left", "Lj7/g$b;", "element", "<init>", "(Lj7/g;Lj7/g$b;)V", "", "c", "()I", "E", "Lj7/g$c;", Action.KEY_ATTRIBUTE, "get", "(Lj7/g$c;)Lj7/g$b;", "R", "initial", "Lkotlin/Function2;", "operation", "fold", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;", "minusKey", "(Lj7/g$c;)Lj7/g;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "", "toString", "()Ljava/lang/String;", "a", "(Lj7/g$b;)Z", CoreConstants.CONTEXT_SCOPE_VALUE, "b", "(Lj7/c;)Z", "e", "Lj7/g;", IntegerTokenConverter.CONVERTER_KEY, "Lj7/g$b;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CoroutineContextImpl3 implements CoroutineContext4, Serializable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final CoroutineContext4 left;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final CoroutineContext4.b element;

    /* JADX INFO: renamed from: j7.c$a */
    /* JADX INFO: compiled from: CoroutineContextImpl.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "acc", "Lj7/g$b;", "element", "a", "(Ljava/lang/String;Lj7/g$b;)Ljava/lang/String;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<String, CoroutineContext4.b, String> {

        /* JADX INFO: renamed from: e */
        public static final a f36103e = new a();

        public a() {
            super(2);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String mo40893invoke(String acc, CoroutineContext4.b element) {
            Intrinsics3.m34267g(acc, "acc");
            Intrinsics3.m34267g(element, "element");
            if (acc.length() == 0) {
                return element.toString();
            }
            return acc + ", " + element;
        }
    }

    public CoroutineContextImpl3(CoroutineContext4 left, CoroutineContext4.b element) {
        Intrinsics3.m34267g(left, "left");
        Intrinsics3.m34267g(element, "element");
        this.left = left;
        this.element = element;
    }

    /* JADX INFO: renamed from: c */
    private final int m33156c() {
        int i10 = 2;
        CoroutineContextImpl3 coroutineContextImpl3 = this;
        while (true) {
            CoroutineContext4 coroutineContext4 = coroutineContextImpl3.left;
            coroutineContextImpl3 = coroutineContext4 instanceof CoroutineContextImpl3 ? (CoroutineContextImpl3) coroutineContext4 : null;
            if (coroutineContextImpl3 == null) {
                return i10;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m33157a(CoroutineContext4.b element) {
        return Intrinsics3.m34262b(get(element.getKey()), element);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m33158b(CoroutineContextImpl3 context) {
        while (m33157a(context.element)) {
            CoroutineContext4 coroutineContext4 = context.left;
            if (!(coroutineContext4 instanceof CoroutineContextImpl3)) {
                Intrinsics3.m34265e(coroutineContext4, "null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
                return m33157a((CoroutineContext4.b) coroutineContext4);
            }
            context = (CoroutineContextImpl3) coroutineContext4;
        }
        return false;
    }

    public boolean equals(Object other) {
        if (this != other) {
            if (other instanceof CoroutineContextImpl3) {
                CoroutineContextImpl3 coroutineContextImpl3 = (CoroutineContextImpl3) other;
                if (coroutineContextImpl3.m33156c() != m33156c() || !coroutineContextImpl3.m33158b(this)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // p378j7.CoroutineContext4
    public <R> R fold(R initial, Function2<? super R, ? super CoroutineContext4.b, ? extends R> operation) {
        Intrinsics3.m34267g(operation, "operation");
        return operation.mo40893invoke((Object) this.left.fold(initial, operation), this.element);
    }

    @Override // p378j7.CoroutineContext4
    public <E extends CoroutineContext4.b> E get(CoroutineContext4.c<E> key) {
        Intrinsics3.m34267g(key, "key");
        CoroutineContextImpl3 coroutineContextImpl3 = this;
        while (true) {
            E e10 = (E) coroutineContextImpl3.element.get(key);
            if (e10 != null) {
                return e10;
            }
            CoroutineContext4 coroutineContext4 = coroutineContextImpl3.left;
            if (!(coroutineContext4 instanceof CoroutineContextImpl3)) {
                return (E) coroutineContext4.get(key);
            }
            coroutineContextImpl3 = (CoroutineContextImpl3) coroutineContext4;
        }
    }

    public int hashCode() {
        return this.left.hashCode() + this.element.hashCode();
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 minusKey(CoroutineContext4.c<?> key) {
        Intrinsics3.m34267g(key, "key");
        if (this.element.get(key) != null) {
            return this.left;
        }
        CoroutineContext4 coroutineContext4MinusKey = this.left.minusKey(key);
        if (coroutineContext4MinusKey == this.left) {
            return this;
        }
        return coroutineContext4MinusKey == CoroutineContextImpl4.f36107e ? this.element : new CoroutineContextImpl3(coroutineContext4MinusKey, this.element);
    }

    @Override // p378j7.CoroutineContext4
    public CoroutineContext4 plus(CoroutineContext4 coroutineContext4) {
        return CoroutineContext4.a.m33164a(this, coroutineContext4);
    }

    public String toString() {
        return '[' + ((String) fold("", a.f36103e)) + ']';
    }
}
