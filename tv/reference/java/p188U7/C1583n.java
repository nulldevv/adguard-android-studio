package p188U7;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import p016B6.InterfaceC0107a;
import p386n6._Arrays;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: U7.n */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005\"\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0012\u0010\f\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00132\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a?\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00018\u00002\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m19802d2 = {"T", "", "LU7/h;", "c", "(Ljava/util/Iterator;)LU7/h;", "", "elements", "j", "([Ljava/lang/Object;)LU7/h;", "e", "()LU7/h;", "f", "(LU7/h;)LU7/h;", "R", "Lkotlin/Function1;", "iterator", "g", "(LU7/h;Lkotlin/jvm/functions/Function1;)LU7/h;", DateTokenConverter.CONVERTER_KEY, "", "Lkotlin/Function0;", "nextFunction", "h", "(LB6/a;)LU7/h;", "seed", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LU7/h;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/sequences/SequencesKt")
public class C1583n extends SequencesJVM2 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: U7.n$a */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"U7/n$a", "LU7/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<T> implements Sequence2<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Iterator f5891a;

        public a(Iterator it) {
            this.f5891a = it;
        }

        @Override // p188U7.Sequence2
        public Iterator<T> iterator() {
            return this.f5891a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: U7.n$b */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"T", "LU7/h;", "it", "", "a", "(LU7/h;)Ljava/util/Iterator;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b<T> extends Lambda implements Function1<Sequence2<? extends T>, Iterator<? extends T>> {

        /* JADX INFO: renamed from: e */
        public static final b f5892e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> invoke(Sequence2<? extends T> it) {
            Intrinsics.m19859f(it, "it");
            return it.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: U7.n$d */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class d<T> extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a<T> f5894e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC0107a<? extends T> interfaceC0107a) {
            super(1);
            this.f5894e = interfaceC0107a;
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final T invoke(T it) {
            Intrinsics.m19859f(it, "it");
            return this.f5894e.invoke();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: U7.n$e */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class e<T> extends Lambda implements InterfaceC0107a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ T f5895e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(T t9) {
            super(0);
            this.f5895e = t9;
        }

        @Override // p016B6.InterfaceC0107a
        public final T invoke() {
            return this.f5895e;
        }
    }

    /* JADX INFO: renamed from: c */
    public static <T> Sequence2<T> m6897c(Iterator<? extends T> it) {
        Intrinsics.m19859f(it, "<this>");
        return m6898d(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static <T> Sequence2<T> m6898d(Sequence2<? extends T> sequence2) {
        Intrinsics.m19859f(sequence2, "<this>");
        return sequence2 instanceof SequencesJVM ? sequence2 : new SequencesJVM(sequence2);
    }

    /* JADX INFO: renamed from: e */
    public static <T> Sequence2<T> m6899e() {
        return C1573d.f5867a;
    }

    /* JADX INFO: renamed from: f */
    public static final <T> Sequence2<T> m6900f(Sequence2<? extends Sequence2<? extends T>> sequence2) {
        Intrinsics.m19859f(sequence2, "<this>");
        return m6901g(sequence2, b.f5892e);
    }

    /* JADX INFO: renamed from: g */
    public static final <T, R> Sequence2<R> m6901g(Sequence2<? extends T> sequence2, Function1<? super T, ? extends Iterator<? extends R>> function1) {
        return sequence2 instanceof C1587r ? ((C1587r) sequence2).m6936d(function1) : new C1575f(sequence2, c.f5893e, function1);
    }

    /* JADX INFO: renamed from: h */
    public static <T> Sequence2<T> m6902h(InterfaceC0107a<? extends T> nextFunction) {
        Intrinsics.m19859f(nextFunction, "nextFunction");
        return m6898d(new C1576g(nextFunction, new d(nextFunction)));
    }

    /* JADX INFO: renamed from: i */
    public static <T> Sequence2<T> m6903i(T t9, Function1<? super T, ? extends T> nextFunction) {
        Intrinsics.m19859f(nextFunction, "nextFunction");
        return t9 == null ? C1573d.f5867a : new C1576g(new e(t9), nextFunction);
    }

    /* JADX INFO: renamed from: j */
    public static final <T> Sequence2<T> m6904j(T... elements) {
        Intrinsics.m19859f(elements, "elements");
        return elements.length == 0 ? m6899e() : _Arrays.m22219y(elements);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: U7.n$c */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0006\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"<anonymous>", "T", "R", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class c<T> extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public static final c f5893e = new c();

        public c() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public final T invoke(T t9) {
            return t9;
        }
    }
}
