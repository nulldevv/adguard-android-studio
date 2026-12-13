package p129M8;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import p139N8.Appendable;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p334f7._Collections;
import p499u7.KMarkers;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: M8.p, reason: use source file name */
/* JADX INFO: compiled from: _Sequences.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000h\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u001f\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\"\n\u0002\b\u000b\n\u0002\u0010\u001c\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a(\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001f\u0010\u0006\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001d\u0010\u000b\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u000b\u0010\u0007\u001a+\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\f\u0010\r\u001a7\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u0010\u0010\u0011\u001a7\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u0012\u0010\u0011\u001a)\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\b\b\u0000\u0010\u0000*\u00020\u0013*\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001a+\u0010\u0016\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\f\u001a\u00020\b¢\u0006\u0004\b\u0016\u0010\r\u001a7\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u00030\u000e¢\u0006\u0004\b\u0017\u0010\u0011\u001a7\u0010\u001a\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\u0010\b\u0001\u0010\u0016*\n\u0012\u0006\b\u0000\u0012\u00028\u00000\u0018*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0019\u001a\u00028\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a#\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u001c\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u001d\u0010\u001e\u001a#\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u001f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b \u0010\u001e\u001a#\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000!\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\"\u0010#\u001aC\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010$*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0018\u0010%\u001a\u0014\u0012\u0004\u0012\u00028\u0000\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00010\u000e¢\u0006\u0004\b&\u0010\u0011\u001a=\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010$*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000e¢\u0006\u0004\b'\u0010\u0011\u001aC\u0010(\u001a\b\u0012\u0004\u0012\u00028\u00010\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010$*\u00020\u0013*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0014\u0010%\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\u000e¢\u0006\u0004\b(\u0010\u0011\u001a\u001d\u0010)\u001a\u00020\b\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b)\u0010*\u001a.\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u0086\u0002¢\u0006\u0004\b+\u0010,\u001a4\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00000\u0001\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\f\u0010.\u001a\b\u0012\u0004\u0012\u00028\u00000-H\u0086\u0002¢\u0006\u0004\b/\u00100\u001a}\u0010:\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\f\b\u0001\u0010/*\u000601j\u0002`2*\b\u0012\u0004\u0012\u00028\u00000\u00012\u0006\u00103\u001a\u00028\u00012\b\b\u0002\u00105\u001a\u0002042\b\b\u0002\u00106\u001a\u0002042\b\b\u0002\u00107\u001a\u0002042\b\b\u0002\u00108\u001a\u00020\b2\b\b\u0002\u00109\u001a\u0002042\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u000204\u0018\u00010\u000e¢\u0006\u0004\b:\u0010;\u001ag\u0010=\u001a\u00020<\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\b\u0002\u00105\u001a\u0002042\b\b\u0002\u00106\u001a\u0002042\b\b\u0002\u00107\u001a\u0002042\b\b\u0002\u00108\u001a\u00020\b2\b\b\u0002\u00109\u001a\u0002042\u0016\b\u0002\u0010%\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u000204\u0018\u00010\u000e¢\u0006\u0004\b=\u0010>\u001a#\u0010?\u001a\b\u0012\u0004\u0012\u00028\u00000-\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b?\u0010@¨\u0006A"}, m34209d2 = {"T", "LM8/h;", "element", "", "l", "(LM8/h;Ljava/lang/Object;)Z", "r", "(LM8/h;)Ljava/lang/Object;", "", "t", "(LM8/h;Ljava/lang/Object;)I", "x", "n", "(LM8/h;I)LM8/h;", "Lkotlin/Function1;", "predicate", "o", "(LM8/h;Lkotlin/jvm/functions/Function1;)LM8/h;", "p", "", "q", "(LM8/h;)LM8/h;", "C", "D", "", "destination", "E", "(LM8/h;Ljava/util/Collection;)Ljava/util/Collection;", "", "F", "(LM8/h;)Ljava/util/List;", "", "G", "", "H", "(LM8/h;)Ljava/util/Set;", "R", "transform", "s", "y", "z", "m", "(LM8/h;)I", "B", "(LM8/h;Ljava/lang/Object;)LM8/h;", "", "elements", "A", "(LM8/h;Ljava/lang/Iterable;)LM8/h;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "buffer", "", "separator", "prefix", "postfix", "limit", "truncated", "u", "(LM8/h;Ljava/lang/Appendable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/Appendable;", "", "v", "(LM8/h;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "k", "(LM8/h;)Ljava/lang/Iterable;", "kotlin-stdlib"}, m34210k = 5, m34211mv = {1, 9, 0}, m34214xs = "kotlin/sequences/SequencesKt")
public class _Sequences extends _SequencesJvm {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: M8.p$a */
    /* JADX INFO: compiled from: Iterables.kt */
    @Metadata(m34208d1 = {"\u0000\u0011\n\u0000\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"M8/p$a", "", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a<T> implements Iterable<T>, KMarkers {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Sequence2 f7093e;

        public a(Sequence2 sequence2) {
            this.f7093e = sequence2;
        }

        @Override // java.lang.Iterable
        public Iterator<T> iterator() {
            return this.f7093e.iterator();
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: renamed from: M8.p$b */
    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00018\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "T", "it", "", "a", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> extends Lambda implements Function1<T, Boolean> {

        /* JADX INFO: renamed from: e */
        public static final b f7094e = new b();

        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(T t10) {
            return Boolean.valueOf(t10 == null);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: renamed from: M8.p$c */
    /* JADX INFO: compiled from: _Sequences.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c<R> extends FunctionReferenceImpl implements Function1<Sequence2<? extends R>, Iterator<? extends R>> {

        /* JADX INFO: renamed from: e */
        public static final c f7095e = new c();

        public c() {
            super(1, Sequence2.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Iterator<R> invoke(Sequence2<? extends R> p10) {
            Intrinsics3.m34267g(p10, "p0");
            return p10.iterator();
        }
    }

    /* JADX INFO: renamed from: A */
    public static <T> Sequence2<T> m8217A(Sequence2<? extends T> sequence2, Iterable<? extends T> elements) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Intrinsics3.m34267g(elements, "elements");
        return C1287n.m8211f(C1287n.m8215j(sequence2, _Collections.m28193Z(elements)));
    }

    /* JADX INFO: renamed from: B */
    public static <T> Sequence2<T> m8218B(Sequence2<? extends T> sequence2, T t10) {
        Intrinsics3.m34267g(sequence2, "<this>");
        return C1287n.m8211f(C1287n.m8215j(sequence2, C1287n.m8215j(t10)));
    }

    /* JADX INFO: renamed from: C */
    public static <T> Sequence2<T> m8219C(Sequence2<? extends T> sequence2, int i10) {
        Intrinsics3.m34267g(sequence2, "<this>");
        if (i10 >= 0) {
            if (i10 == 0) {
                return C1287n.m8210e();
            }
            return sequence2 instanceof InterfaceC1276c ? ((InterfaceC1276c) sequence2).mo8157a(i10) : new C1291r(sequence2, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: D */
    public static <T> Sequence2<T> m8220D(Sequence2<? extends T> sequence2, Function1<? super T, Boolean> predicate) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
        return new C1292s(sequence2, predicate);
    }

    /* JADX INFO: renamed from: E */
    public static final <T, C extends Collection<? super T>> C m8221E(Sequence2<? extends T> sequence2, C destination) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Intrinsics3.m34267g(destination, "destination");
        Iterator<? extends T> it = sequence2.iterator();
        while (it.hasNext()) {
            destination.add(it.next());
        }
        return destination;
    }

    /* JADX INFO: renamed from: F */
    public static <T> List<T> m8222F(Sequence2<? extends T> sequence2) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Iterator<? extends T> it = sequence2.iterator();
        if (!it.hasNext()) {
            return Collections4.m28624m();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return CollectionsJVM.m28616e(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: G */
    public static <T> List<T> m8223G(Sequence2<? extends T> sequence2) {
        Intrinsics3.m34267g(sequence2, "<this>");
        return (List) m8221E(sequence2, new ArrayList());
    }

    /* JADX INFO: renamed from: H */
    public static <T> Set<T> m8224H(Sequence2<? extends T> sequence2) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Iterator<? extends T> it = sequence2.iterator();
        if (!it.hasNext()) {
            return Sets2.m28321d();
        }
        T next = it.next();
        if (!it.hasNext()) {
            return SetsJVM.m28320c(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: k */
    public static <T> Iterable<T> m8225k(Sequence2<? extends T> sequence2) {
        Intrinsics3.m34267g(sequence2, "<this>");
        return new a(sequence2);
    }

    /* JADX INFO: renamed from: l */
    public static <T> boolean m8226l(Sequence2<? extends T> sequence2, T t10) {
        Intrinsics3.m34267g(sequence2, "<this>");
        return m8234t(sequence2, t10) >= 0;
    }

    /* JADX INFO: renamed from: m */
    public static <T> int m8227m(Sequence2<? extends T> sequence2) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Iterator<? extends T> it = sequence2.iterator();
        int i10 = 0;
        while (it.hasNext()) {
            it.next();
            i10++;
            if (i10 < 0) {
                Collections4.m28633v();
            }
        }
        return i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    public static <T> Sequence2<T> m8228n(Sequence2<? extends T> sequence2, int i10) {
        Intrinsics3.m34267g(sequence2, "<this>");
        if (i10 >= 0) {
            if (i10 == 0) {
                return sequence2;
            }
            return sequence2 instanceof InterfaceC1276c ? ((InterfaceC1276c) sequence2).mo8158b(i10) : new C1275b(sequence2, i10);
        }
        throw new IllegalArgumentException(("Requested element count " + i10 + " is less than zero.").toString());
    }

    /* JADX INFO: renamed from: o */
    public static <T> Sequence2<T> m8229o(Sequence2<? extends T> sequence2, Function1<? super T, Boolean> predicate) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
        return new C1278e(sequence2, true, predicate);
    }

    /* JADX INFO: renamed from: p */
    public static <T> Sequence2<T> m8230p(Sequence2<? extends T> sequence2, Function1<? super T, Boolean> predicate) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Intrinsics3.m34267g(predicate, "predicate");
        return new C1278e(sequence2, false, predicate);
    }

    /* JADX INFO: renamed from: q */
    public static <T> Sequence2<T> m8231q(Sequence2<? extends T> sequence2) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Sequence2<T> sequence2M8230p = m8230p(sequence2, b.f7094e);
        Intrinsics3.m34265e(sequence2M8230p, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
        return sequence2M8230p;
    }

    /* JADX INFO: renamed from: r */
    public static <T> T m8232r(Sequence2<? extends T> sequence2) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Iterator<? extends T> it = sequence2.iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    public static <T, R> Sequence2<R> m8233s(Sequence2<? extends T> sequence2, Function1<? super T, ? extends Sequence2<? extends R>> transform) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Intrinsics3.m34267g(transform, "transform");
        return new C1279f(sequence2, transform, c.f7095e);
    }

    /* JADX INFO: renamed from: t */
    public static final <T> int m8234t(Sequence2<? extends T> sequence2, T t10) {
        Intrinsics3.m34267g(sequence2, "<this>");
        int i10 = 0;
        for (T t11 : sequence2) {
            if (i10 < 0) {
                Collections4.m28634w();
            }
            if (Intrinsics3.m34262b(t10, t11)) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    /* JADX INFO: renamed from: u */
    public static final <T, A extends Appendable> A m8235u(Sequence2<? extends T> sequence2, A buffer, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) throws IOException {
        Intrinsics3.m34267g(sequence2, "<this>");
        Intrinsics3.m34267g(buffer, "buffer");
        Intrinsics3.m34267g(separator, "separator");
        Intrinsics3.m34267g(prefix, "prefix");
        Intrinsics3.m34267g(postfix, "postfix");
        Intrinsics3.m34267g(truncated, "truncated");
        buffer.append(prefix);
        int i11 = 0;
        for (T t10 : sequence2) {
            i11++;
            if (i11 > 1) {
                buffer.append(separator);
            }
            if (i10 >= 0 && i11 > i10) {
                break;
            }
            Appendable.m8960b(buffer, t10, function1);
        }
        if (i10 >= 0 && i11 > i10) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    /* JADX INFO: renamed from: v */
    public static final <T> String m8236v(Sequence2<? extends T> sequence2, CharSequence separator, CharSequence prefix, CharSequence postfix, int i10, CharSequence truncated, Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Intrinsics3.m34267g(separator, "separator");
        Intrinsics3.m34267g(prefix, "prefix");
        Intrinsics3.m34267g(postfix, "postfix");
        Intrinsics3.m34267g(truncated, "truncated");
        String string = ((StringBuilder) m8235u(sequence2, new StringBuilder(), separator, prefix, postfix, i10, truncated, function1)).toString();
        Intrinsics3.m34266f(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: w */
    public static /* synthetic */ String m8237w(Sequence2 sequence2, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i10, CharSequence charSequence4, Function1 function1, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = (i11 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i11 & 4) == 0 ? charSequence3 : "";
        if ((i11 & 8) != 0) {
            i10 = -1;
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i11 & 32) != 0) {
            function1 = null;
        }
        return m8236v(sequence2, charSequence, charSequence5, charSequence6, i12, charSequence7, function1);
    }

    /* JADX INFO: renamed from: x */
    public static <T> T m8238x(Sequence2<? extends T> sequence2) {
        Intrinsics3.m34267g(sequence2, "<this>");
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
    public static <T, R> Sequence2<R> m8239y(Sequence2<? extends T> sequence2, Function1<? super T, ? extends R> transform) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Intrinsics3.m34267g(transform, "transform");
        return new C1293t(sequence2, transform);
    }

    /* JADX INFO: renamed from: z */
    public static <T, R> Sequence2<R> m8240z(Sequence2<? extends T> sequence2, Function1<? super T, ? extends R> transform) {
        Intrinsics3.m34267g(sequence2, "<this>");
        Intrinsics3.m34267g(transform, "transform");
        return m8231q(new C1293t(sequence2, transform));
    }
}
