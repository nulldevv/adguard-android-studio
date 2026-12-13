package p378j7;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p378j7.CoroutineContext4.b;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: j7.b, reason: use source file name */
/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00028\u00002\b\u0012\u0004\u0012\u00028\u00010\u0004B+\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00018\u00012\u0006\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\u00020\u000e2\n\u0010\r\u001a\u0006\u0012\u0002\b\u00030\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m34209d2 = {"Lj7/b;", "Lj7/g$b;", "B", "E", "Lj7/g$c;", "baseKey", "Lkotlin/Function1;", "safeCast", "<init>", "(Lj7/g$c;Lkotlin/jvm/functions/Function1;)V", "element", "b", "(Lj7/g$b;)Lj7/g$b;", Action.KEY_ATTRIBUTE, "", "a", "(Lj7/g$c;)Z", "e", "Lkotlin/jvm/functions/Function1;", IntegerTokenConverter.CONVERTER_KEY, "Lj7/g$c;", "topmostKey", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class CoroutineContextImpl2<B extends CoroutineContext4.b, E extends B> implements CoroutineContext4.c<E> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Function1<CoroutineContext4.b, E> safeCast;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final CoroutineContext4.c<?> topmostKey;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [j7.g$c<?>] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.jvm.functions.Function1<? super j7.g$b, ? extends E extends B>, kotlin.jvm.functions.Function1<j7.g$b, E extends B>] */
    public CoroutineContextImpl2(CoroutineContext4.c<B> baseKey, Function1<? super CoroutineContext4.b, ? extends E> safeCast) {
        Intrinsics3.m34267g(baseKey, "baseKey");
        Intrinsics3.m34267g(safeCast, "safeCast");
        this.safeCast = safeCast;
        this.topmostKey = baseKey instanceof CoroutineContextImpl2 ? (CoroutineContext4.c<B>) ((CoroutineContextImpl2) baseKey).topmostKey : baseKey;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m33154a(CoroutineContext4.c<?> key) {
        Intrinsics3.m34267g(key, "key");
        return key == this || this.topmostKey == key;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lj7/g$b;)TE; */
    /* JADX INFO: renamed from: b */
    public final CoroutineContext4.b m33155b(CoroutineContext4.b element) {
        Intrinsics3.m34267g(element, "element");
        return (CoroutineContext4.b) this.safeCast.invoke(element);
    }
}
