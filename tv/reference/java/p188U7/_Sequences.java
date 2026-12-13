package p188U7;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p025C6.KMarkers;
import p197V7.Appendable;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Sets2;
import p386n6.SetsJVM;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: U7.p, reason: use source file name */
/* JADX INFO: compiled from: _Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a(\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000b\u0010\u0007\u001a+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u0012\u0010\u0011\u001a)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020\u0013*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a7\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u0016\u0010\u0011\u001a7\u0010\u0019\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\u0016*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0017*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0018\u001a\u00028\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a#\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u001e\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001f\u0010\u001d\u001a#\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 \"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b!\u0010\"\u001aC\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010#*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0010$\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00010\u000e¢\u0006\u0004\b%\u0010\u0011\u001a=\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010#*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e¢\u0006\u0004\b&\u0010\u0011\u001aC\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010#*\u00020\u0013*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010$\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000e¢\u0006\u0004\b'\u0010\u0011\u001a\u001d\u0010(\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b(\u0010)\u001a.\u0010*\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b*\u0010+\u001a4\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00000,H\u0086\u0002¢\u0006\u0004\b.\u0010/\u001a}\u00109\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\f\b\u0001\u0010.*\u000600j\u0002`1*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u00102\u001a\u00028\u00012\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u0002032\b\b\u0002\u00106\u001a\u0002032\b\b\u0002\u00107\u001a\u00020\b2\b\b\u0002\u00108\u001a\u0002032\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u000203\u0018\u00010\u000e¢\u0006\u0004\b9\u0010:\u001ag\u0010<\u001a\u00020;\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u00104\u001a\u0002032\b\b\u0002\u00105\u001a\u0002032\b\b\u0002\u00106\u001a\u0002032\b\b\u0002\u00107\u001a\u00020\b2\b\b\u0002\u00108\u001a\u0002032\u0016\b\u0002\u0010$\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u000203\u0018\u00010\u000e¢\u0006\u0004\b<\u0010=\u001a#\u0010>\u001a\b\u0012\u0004\u0012\u00028\u00000,\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b>\u0010?¨\u0006@"}, m19802d2 = {"T", "LU7/h;", "element", "", "l", "(LU7/h;Ljava/lang/Object;)Z", "r", "(LU7/h;)Ljava/lang/Object;", "", "t", "(LU7/h;Ljava/lang/Object;)I", "x", "n", "(LU7/h;I)LU7/h;", "Lkotlin/Function1;", "predicate", "o", "(LU7/h;Lkotlin/jvm/functions/Function1;)LU7/h;", "p", "", "q", "(LU7/h;)LU7/h;", "C", "", "destination", "D", "(LU7/h;Ljava/util/Collection;)Ljava/util/Collection;", "", "E", "(LU7/h;)Ljava/util/List;", "", "F", "", "G", "(LU7/h;)Ljava/util/Set;", "R", "transform", "s", "y", "z", "m", "(LU7/h;)I", "B", "(LU7/h;Ljava/lang/Object;)LU7/h;", "", "elements", "A", "(LU7/h;Ljava/lang/Iterable;)LU7/h;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "u", "(LU7/h;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "v", "(LU7/h;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "k", "(LU7/h;)Ljava/lang/Iterable;", "kotlin-stdlib"}, m19803k = 5, m19804mv = {1, 9, 0}, m19807xs = "kotlin/sequences/SequencesKt")
public class _Sequences extends _SequencesJvm {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: U7.p$a */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(m19801d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m19802d2 = {"U7/p$a", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a<T> implements Iterable<T>, KMarkers {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Sequence2 f5896e;

        public a(Sequence2 sequence2) {
            this.f5896e = sequence2;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f5896e.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: U7.p$b */
    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"", "T", "it", "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f5897e = new b();

        public b() {
            super(1);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(T t9) {
            return Boolean.valueOf(t9 == null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: U7.p$c */
    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c<R> extends FunctionReferenceImpl implements Function1<Sequence2<? extends R>, Iterator<? extends R>> {

        /* JADX INFO: renamed from: e */
        public static final c f5898e = new c();

        public c() {
            super(1, Sequence2.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Iterator<R> invoke(Sequence2<? extends R> p9) {
            Intrinsics.m19859f(p9, "p0");
            return p9.iterator();
        }
    }

    /* JADX INFO: renamed from: A */
    public static <T> Sequence2<T> m6906A(Sequence2<? extends T> sequence2, Iterable<? extends T> elements) {
        Intrinsics.m19859f(sequence2, "<this>");
        Intrinsics.m19859f(elements, "elements");
        return C1583n.m6900f(C1583n.m6904j(sequence2, _Collections.m21901Z(elements)));
    }

    /* JADX INFO: renamed from: B */
    public static <T> Sequence2<T> m6907B(Sequence2<? extends T> sequence2, T t9) {
        Intrinsics.m19859f(sequence2, "<this>");
        return C1583n.m6900f(C1583n.m6904j(sequence2, C1583n.m6904j(t9)));
    }

    /* JADX INFO: renamed from: C */
    public static <T> Sequence2<T> m6908C(Sequence2<? extends T> sequence2, Function1<? super T, Boolean> predicate) {
        Intrinsics.m19859f(sequence2, "<this>");
        Intrinsics.m19859f(predicate, "predicate");
        return new C1586q(sequence2, predicate);
    }

    /* JADX INFO: renamed from: D */
    public static final <T, C extends Collection<? super T>> C m6909D(Sequence2<? extends T> sequence2, C destination) {
        Intrinsics.m19859f(sequence2, "<this>");
        Intrinsics.m19859f(destination, "destination");
        Iterator<? extends T> it = sequence2.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    /* JADX INFO: renamed from: E */
    public static <T> List<T> m6910E(Sequence2<? extends T> sequence2) {
        Intrinsics.m19859f(sequence2, "<this>");
        Iterator<? extends T> it = sequence2.iterator();
        if (!it.hasNext()) {
            return Collections5.m22325m();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return CollectionsJVM.m22317e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F */
    public static <T> List<T> m6911F(Sequence2<? extends T> sequence2) {
        Intrinsics.m19859f(sequence2, "<this>");
        return (List) m6909D(sequence2, new ArrayList());
    }

    /* JADX INFO: renamed from: G */
    public static <T> Set<T> m6912G(Sequence2<? extends T> sequence2) {
        Intrinsics.m19859f(sequence2, "<this>");
        Iterator<? extends T> it = sequence2.iterator();
        if (!it.hasNext()) {
            return Sets2.m22029d();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return SetsJVM.m22028c(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: k */
    public static <T> Iterable<T> m6913k(Sequence2<? extends T> sequence2) {
        Intrinsics.m19859f(sequence2, "<this>");
        return new a(sequence2);
    }

    /* JADX INFO: renamed from: l */
    public static <T> boolean m6914l(Sequence2<? extends T> sequence2, T t9) {
        Intrinsics.m19859f(sequence2, "<this>");
        return m6922t(sequence2, t9) >= 0;
    }

    /* JADX INFO: renamed from: m */
    public static <T> int m6915m(Sequence2<? extends T> sequence2) {
        Intrinsics.m19859f(sequence2, "<this>");
        Iterator<? extends T> it = sequence2.iterator();
        int i9 = 0;
        while (it.hasNext()) {
            it.next();
            i9++;
            if (i9 < 0) {
                Collections5.m22334v();
            }
        }
        return i9;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static <T> Sequence2<T> m6916n(Sequence2<? extends T> sequence2, int i9) {
        Intrinsics.m19859f(sequence2, "<this>");
        if (i9 >= 0) {
            if (i9 == 0) {
                return sequence2;
            }
            return sequence2 instanceof InterfaceC1572c ? ((InterfaceC1572c) sequence2).mo6849a(i9) : new C1571b(sequence2, i9);
        }
        throw new IllegalArgumentException(("Requested element count " + i9 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: o */
    public static <T> Sequence2<T> m6917o(Sequence2<? extends T> sequence2, Function1<? super T, Boolean> predicate) {
        Intrinsics.m19859f(sequence2, "<this>");
        Intrinsics.m19859f(predicate, "predicate");
        return new C1574e(sequence2, true, predicate);
    }

    /* JADX INFO: renamed from: p */
    public static <T> Sequence2<T> m6918p(Sequence2<? extends T> sequence2, Function1<? super T, Boolean> predicate) {
        Intrinsics.m19859f(sequence2, "<this>");
        Intrinsics.m19859f(predicate, "predicate");
        return new C1574e(sequence2, false, predicate);
    }

    /* JADX INFO: renamed from: q */
    public static <T> Sequence2<T> m6919q(Sequence2<? extends T> sequence2) {
        Intrinsics.m19859f(sequence2, "<this>");
        Sequence2<T> sequence2M6918p = m6918p(sequence2, b.f5897e);
        Intrinsics.m19857d(sequence2M6918p, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return sequence2M6918p;
    }

    /* JADX INFO: renamed from: r */
    public static <T> T m6920r(Sequence2<? extends T> sequence2) {
        Intrinsics.m19859f(sequence2, "<this>");
        Iterator<? extends T> it = sequence2.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static <T, R> Sequence2<R> m6921s(Sequence2<? extends T> sequence2, Function1<? super T, ? extends Sequence2<? extends R>> transform) {
        Intrinsics.m19859f(sequence2, "<this>");
        Intrinsics.m19859f(transform, "transform");
        return new C1575f(sequence2, transform, c.f5898e);
    }

    /* JADX INFO: renamed from: t */
    public static final <T> int m6922t(Sequence2<? extends T> sequence2, T t9) {
        Intrinsics.m19859f(sequence2, "<this>");
        int i9 = 0;
        for (T t10 : sequence2) {
            if (i9 < 0) {
                Collections5.m22335w();
            }
            if (Intrinsics.m19854a(t9, t10)) {
                return i9;
            }
            i9++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: u */
    public static final <T, A extends Appendable> A m6923u(Sequence2<? extends T> sequence2, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i9, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) throws IOException {
        Intrinsics.m19859f(sequence2, "<this>");
        Intrinsics.m19859f(buffer, "buffer");
        Intrinsics.m19859f(separator, "separator");
        Intrinsics.m19859f(prefix, "prefix");
        Intrinsics.m19859f(postfix, "postfix");
        Intrinsics.m19859f(truncated, "truncated");
        buffer.append(prefix);
        int i10 = 0;
        for (T t9 : sequence2) {
            i10++;
            if (i10 > 1) {
                buffer.append(separator);
            }
            if (i9 >= 0 && i10 > i9) {
                break;
            }
            Appendable.m7106b(buffer, t9, function1);
        }
        if (i9 >= 0 && i10 > i9) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* JADX INFO: renamed from: v */
    public static final <T> String m6924v(Sequence2<? extends T> sequence2, CharSequence separator, CharSequence prefix, CharSequence postfix, int i9, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics.m19859f(sequence2, "<this>");
        Intrinsics.m19859f(separator, "separator");
        Intrinsics.m19859f(prefix, "prefix");
        Intrinsics.m19859f(postfix, "postfix");
        Intrinsics.m19859f(truncated, "truncated");
        String string = ((StringBuilder) m6923u(sequence2, new StringBuilder(), separator, prefix, postfix, i9, truncated, function1)).toString();
        Intrinsics.m19858e(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ String m6925w(Sequence2 sequence2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i9, CharSequence charSequence4, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i10 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i10 & 4) == 0 ? charSequence3 : "";
        if ((i10 & 8) != 0) {
            i9 = -1;
        }
        int i11 = i9;
        if ((i10 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i10 & 32) != 0) {
            function1 = null;
        }
        return m6924v(sequence2, charSequence, charSequence5, charSequence6, i11, charSequence7, function1);
    }

    /* JADX INFO: renamed from: x */
    public static <T> T m6926x(Sequence2<? extends T> sequence2) {
        Intrinsics.m19859f(sequence2, "<this>");
        Iterator<? extends T> it = sequence2.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException("Sequence is empty.");
        }
        T next = it.next();
        while (it.hasNext()) {
            next = it.next();
        }
        return next;
    }

    /* JADX INFO: renamed from: y */
    public static <T, R> Sequence2<R> m6927y(Sequence2<? extends T> sequence2, Function1<? super T, ? extends R> transform) {
        Intrinsics.m19859f(sequence2, "<this>");
        Intrinsics.m19859f(transform, "transform");
        return new C1587r(sequence2, transform);
    }

    /* JADX INFO: renamed from: z */
    public static <T, R> Sequence2<R> m6928z(Sequence2<? extends T> sequence2, Function1<? super T, ? extends R> transform) {
        Intrinsics.m19859f(sequence2, "<this>");
        Intrinsics.m19859f(transform, "transform");
        return m6919q(new C1587r(sequence2, transform));
    }
}
