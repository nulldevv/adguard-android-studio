package p073H2;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7._Collections;
import p367i7.Comparisons;
import p552z7._Ranges;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: H2.h, reason: use source file name */
/* JADX INFO: compiled from: StackedBarWidthCalculator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J<\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\fJ5\u0010\u0011\u001a\u00020\u00102\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\r0\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0014\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0017"}, m34209d2 = {"LH2/h;", "", "<init>", "()V", "", "", "values", "LH2/c;", "availableWidth", "minPositiveWidth", "zeroWidth", "a", "(Ljava/util/List;III)Ljava/util/List;", "", "available", "minPositive", "LH2/h$a;", "b", "(Ljava/util/List;III)LH2/h$a;", "weights", "total", "c", "(Ljava/util/List;I)Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StackedBarWidthCalculator {

    /* JADX INFO: renamed from: a */
    public static final StackedBarWidthCalculator f3112a = new StackedBarWidthCalculator();

    /* JADX INFO: renamed from: H2.h$a, reason: from toString */
    /* JADX INFO: compiled from: StackedBarWidthCalculator.kt */
    @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0082\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0015\u001a\u0004\b\u0016\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m34209d2 = {"LH2/h$a;", "", "", "", "bases", "", "weights", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "a", "()Ljava/util/List;", "b", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getBases", "getWeights", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class DistributionPlan {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Integer> bases;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final List<Long> weights;

        public DistributionPlan(List<Integer> bases, List<Long> weights) {
            Intrinsics3.m34267g(bases, "bases");
            Intrinsics3.m34267g(weights, "weights");
            this.bases = bases;
            this.weights = weights;
        }

        /* JADX INFO: renamed from: a */
        public final List<Integer> m4296a() {
            return this.bases;
        }

        /* JADX INFO: renamed from: b */
        public final List<Long> m4297b() {
            return this.weights;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DistributionPlan)) {
                return false;
            }
            DistributionPlan distributionPlan = (DistributionPlan) other;
            return Intrinsics3.m34262b(this.bases, distributionPlan.bases) && Intrinsics3.m34262b(this.weights, distributionPlan.weights);
        }

        public int hashCode() {
            return (this.bases.hashCode() * 31) + this.weights.hashCode();
        }

        public String toString() {
            return "DistributionPlan(bases=" + this.bases + ", weights=" + this.weights + ")";
        }
    }

    /* JADX INFO: renamed from: H2.h$b */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b<T> implements Comparator {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List f3115e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ List f3116i;

        public b(List list, List list2) {
            this.f3115e = list;
            this.f3116i = list2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            int iIntValue = ((Number) t11).intValue();
            Double dValueOf = Double.valueOf(((Number) this.f3115e.get(iIntValue)).doubleValue() - ((Number) this.f3116i.get(iIntValue)).doubleValue());
            int iIntValue2 = ((Number) t10).intValue();
            return Comparisons.m29845d(dValueOf, Double.valueOf(((Number) this.f3115e.get(iIntValue2)).doubleValue() - ((Number) this.f3116i.get(iIntValue2)).doubleValue()));
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<Pixels> m4293a(List<Long> values, int availableWidth, int minPositiveWidth, int zeroWidth) {
        Intrinsics3.m34267g(values, "values");
        if (values.isEmpty()) {
            return Collections4.m28624m();
        }
        int iM40819c = _Ranges.m40819c(availableWidth, 0);
        if (iM40819c == 0) {
            int size = values.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.add(Pixels.m4269a(Pixels.m4270b(0)));
            }
            return arrayList;
        }
        DistributionPlan distributionPlanM4294b = m4294b(values, iM40819c, minPositiveWidth, zeroWidth);
        List<Integer> listM4296a = distributionPlanM4294b.m4296a();
        List<Integer> listM4295c = m4295c(distributionPlanM4294b.m4297b(), iM40819c - _Collections.m28186T0(listM4296a));
        Iterator<T> it = listM4296a.iterator();
        Iterator<T> it2 = listM4295c.iterator();
        ArrayList arrayList2 = new ArrayList(Math.min(Iterables2.m28635x(listM4296a, 10), Iterables2.m28635x(listM4295c, 10)));
        while (it.hasNext() && it2.hasNext()) {
            arrayList2.add(Integer.valueOf(((Number) it.next()).intValue() + ((Number) it2.next()).intValue()));
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(arrayList2, 10));
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(Pixels.m4269a(Pixels.m4270b(((Number) it3.next()).intValue())));
        }
        return arrayList3;
    }

    /* JADX INFO: renamed from: b */
    public final DistributionPlan m4294b(List<Long> values, int available, int minPositive, int zeroWidth) {
        int i10;
        if ((values instanceof Collection) && values.isEmpty()) {
            i10 = 0;
        } else {
            Iterator<T> it = values.iterator();
            i10 = 0;
            while (it.hasNext()) {
                if (((Number) it.next()).longValue() > 0 && (i10 = i10 + 1) < 0) {
                    Collections4.m28633v();
                }
            }
        }
        int size = values.size() - i10;
        if (i10 != 0 && size * zeroWidth < available) {
            if (available - (size * zeroWidth) < i10 * minPositive) {
                minPositive = 0;
            }
            ArrayList arrayList = new ArrayList(Iterables2.m28635x(values, 10));
            Iterator<T> it2 = values.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(((Number) it2.next()).longValue() > 0 ? minPositive : zeroWidth));
            }
            ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(values, 10));
            Iterator<T> it3 = values.iterator();
            while (it3.hasNext()) {
                arrayList2.add(Long.valueOf(_Ranges.m40820d(((Number) it3.next()).longValue(), 0L)));
            }
            return new DistributionPlan(arrayList, arrayList2);
        }
        int size2 = values.size();
        ArrayList arrayList3 = new ArrayList(size2);
        for (int i11 = 0; i11 < size2; i11++) {
            arrayList3.add(0);
        }
        int size3 = values.size();
        ArrayList arrayList4 = new ArrayList(size3);
        for (int i12 = 0; i12 < size3; i12++) {
            arrayList4.add(1L);
        }
        return new DistributionPlan(arrayList3, arrayList4);
    }

    /* JADX INFO: renamed from: c */
    public final List<Integer> m4295c(List<Long> weights, int total) {
        int i10 = 0;
        if (total <= 0) {
            int size = weights.size();
            ArrayList arrayList = new ArrayList(size);
            while (i10 < size) {
                arrayList.add(0);
                i10++;
            }
            return arrayList;
        }
        Iterator<T> it = weights.iterator();
        double dLongValue = 0.0d;
        while (it.hasNext()) {
            dLongValue += ((Number) it.next()).longValue();
        }
        if (dLongValue <= 0.0d) {
            int size2 = weights.size();
            ArrayList arrayList2 = new ArrayList(size2);
            while (i10 < size2) {
                arrayList2.add(0);
                i10++;
            }
            return arrayList2;
        }
        ArrayList arrayList3 = new ArrayList(Iterables2.m28635x(weights, 10));
        Iterator<T> it2 = weights.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Double.valueOf(((double) total) * (((Number) it2.next()).longValue() / dLongValue)));
        }
        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
        Iterator it3 = arrayList3.iterator();
        while (it3.hasNext()) {
            arrayList4.add(Integer.valueOf((int) ((Number) it3.next()).doubleValue()));
        }
        Set setM28202d1 = _Collections.m28202d1(_Collections.m28187U0(_Collections.m28185S0(Collections4.m28625n(arrayList3), new b(arrayList3, arrayList4)), total - _Collections.m28186T0(arrayList4)));
        ArrayList arrayList5 = new ArrayList(Iterables2.m28635x(arrayList4, 10));
        for (Object obj : arrayList4) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                Collections4.m28634w();
            }
            int iIntValue = ((Number) obj).intValue();
            if (setM28202d1.contains(Integer.valueOf(i10))) {
                iIntValue++;
            }
            arrayList5.add(Integer.valueOf(iIntValue));
            i10 = i11;
        }
        return arrayList5;
    }
}
