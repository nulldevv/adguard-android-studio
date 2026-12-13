package p129M8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Iterator;
import p334f7._Arrays;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: M8.n */
/* JADX INFO: compiled from: Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0000\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a-\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0012\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0005\"\u00028\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000¢\u0006\u0004\b\t\u0010\n\u001a)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0002¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00010\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\r*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0018\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0002¢\u0006\u0004\b\u0012\u0010\f\u001a-\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00132\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0014¢\u0006\u0004\b\u0016\u0010\u0017\u001a?\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0000*\u00020\u00132\b\u0010\u0018\u001a\u0004\u0018\u00018\u00002\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"T", "", "LM8/h;", "c", "(Ljava/util/Iterator;)LM8/h;", "", "elements", "j", "([Ljava/lang/Object;)LM8/h;", "e", "()LM8/h;", "f", "(LM8/h;)LM8/h;", "R", "Lkotlin/Function1;", "iterator", "g", "(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h;", DateTokenConverter.CONVERTER_KEY, "", "Lkotlin/Function0;", "nextFunction", IntegerTokenConverter.CONVERTER_KEY, "(Lt7/a;)LM8/h;", "seed", "h", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LM8/h;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/sequences/SequencesKt")
public class C1287n extends SequencesJVM2 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: M8.n$a */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"M8/n$a", "LM8/h;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<T> implements Sequence2<T> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Iterator f7088a;

        public a(Iterator it) {
            this.f7088a = it;
        }

        @Override // p129M8.Sequence2
        public Iterator<T> iterator() {
            return this.f7088a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: M8.n$b */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"T", "LM8/h;", "it", "", "a", "(LM8/h;)Ljava/util/Iterator;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> extends Lambda implements Function1<Sequence2<? extends T>, Iterator<? extends T>> {

        /* JADX INFO: renamed from: e */
        public static final b f7089e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Iterator<T> invoke(Sequence2<? extends T> it) {
            Intrinsics3.m34267g(it, "it");
            return it.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: M8.n$d */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "T", "", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d<T> extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a<T> f7091e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC10177a<? extends T> interfaceC10177a) {
            super(1);
            this.f7091e = interfaceC10177a;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final T invoke(T it) {
            Intrinsics3.m34267g(it, "it");
            return this.f7091e.invoke();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: M8.n$e */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u0000\u001a\u0004\u0018\u0001H\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0002H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"<anonymous>", "T", "", "invoke", "()Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class e<T> extends Lambda implements InterfaceC10177a<T> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ T f7092e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(T t10) {
            super(0);
            this.f7092e = t10;
        }

        @Override // p488t7.InterfaceC10177a
        public final T invoke() {
            return this.f7092e;
        }
    }

    /* JADX INFO: renamed from: c */
    public static <T> Sequence2<T> m8208c(Iterator<? extends T> it) {
        Intrinsics3.m34267g(it, "<this>");
        return m8209d(new a(it));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static <T> Sequence2<T> m8209d(Sequence2<? extends T> sequence2) {
        Intrinsics3.m34267g(sequence2, "<this>");
        return sequence2 instanceof SequencesJVM ? sequence2 : new SequencesJVM(sequence2);
    }

    /* JADX INFO: renamed from: e */
    public static <T> Sequence2<T> m8210e() {
        return C1277d.f7064a;
    }

    /* JADX INFO: renamed from: f */
    public static final <T> Sequence2<T> m8211f(Sequence2<? extends Sequence2<? extends T>> sequence2) {
        Intrinsics3.m34267g(sequence2, "<this>");
        return m8212g(sequence2, b.f7089e);
    }

    /* JADX INFO: renamed from: g */
    public static final <T, R> Sequence2<R> m8212g(Sequence2<? extends T> sequence2, Function1<? super T, ? extends Iterator<? extends R>> function1) {
        return sequence2 instanceof C1293t ? ((C1293t) sequence2).m8255e(function1) : new C1279f(sequence2, c.f7090e, function1);
    }

    /* JADX INFO: renamed from: h */
    public static <T> Sequence2<T> m8213h(T t10, Function1<? super T, ? extends T> nextFunction) {
        Intrinsics3.m34267g(nextFunction, "nextFunction");
        return t10 == null ? C1277d.f7064a : new C1280g(new e(t10), nextFunction);
    }

    /* JADX INFO: renamed from: i */
    public static <T> Sequence2<T> m8214i(InterfaceC10177a<? extends T> nextFunction) {
        Intrinsics3.m34267g(nextFunction, "nextFunction");
        return m8209d(new C1280g(nextFunction, new d(nextFunction)));
    }

    /* JADX INFO: renamed from: j */
    public static final <T> Sequence2<T> m8215j(T... elements) {
        Intrinsics3.m34267g(elements, "elements");
        return elements.length == 0 ? m8210e() : _Arrays.m28518y(elements);
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: M8.n$c */
    /* JADX INFO: compiled from: Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0006\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "T", "R", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Object;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class c<T> extends Lambda implements Function1<T, T> {

        /* JADX INFO: renamed from: e */
        public static final c f7090e = new c();

        public c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public final T invoke(T t10) {
            return t10;
        }
    }
}
