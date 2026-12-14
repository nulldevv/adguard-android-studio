package V2;

/** Comparisons.kt */
public final class c$b$b implements java.util.Comparator {
    public final com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy e;

    public c$b$b(com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy) {
        this.e = groupedStatisticsSortedBy;
    }

    public final int compare(Object object, Object object2) {
        c1.g item = (c1.g) object2;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy = this.e;
        int[] array = V2.c$b$a.a;
        int value = ((Enum) groupedStatisticsSortedBy).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            long value3 = item.a();
            Long item2 = Long.valueOf(value3);
            c1.g item3 = (c1.g) object;
            com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy2 = this.e;
            int value4 = ((Enum) groupedStatisticsSortedBy2).ordinal();
            int value5 = array[value4];
            if (value5 == 1) {
                long value6 = item3.a();
                Long item4 = Long.valueOf(value6);
                return i7.a.d((Comparable) item2, (Comparable) item4);
            }
            if (value5 == 2) {
                long value7 = item3.b();
                Long item5 = Long.valueOf(value7);
                return i7.a.d((Comparable) item2, (Comparable) item5);
            }
            if (value5 != 3) {
                e7.l item6 = new e7.l();
                throw item6;
            }
            long value8 = item3.d();
            Long item7 = Long.valueOf(value8);
            return i7.a.d((Comparable) item2, (Comparable) item7);
        }
        if (value2 == 2) {
            long value9 = item.b();
            Long item8 = Long.valueOf(value9);
            c1.g item9 = (c1.g) object;
            com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy3 = this.e;
            int value10 = ((Enum) groupedStatisticsSortedBy3).ordinal();
            int value11 = array[value10];
            if (value11 == 1) {
                long value12 = item9.a();
                Long item10 = Long.valueOf(value12);
                return i7.a.d((Comparable) item8, (Comparable) item10);
            }
            if (value11 == 2) {
                long value13 = item9.b();
                Long item11 = Long.valueOf(value13);
                return i7.a.d((Comparable) item8, (Comparable) item11);
            }
            if (value11 != 3) {
                e7.l item12 = new e7.l();
                throw item12;
            }
            long value14 = item9.d();
            Long item13 = Long.valueOf(value14);
            return i7.a.d((Comparable) item8, (Comparable) item13);
        }
        if (value2 != 3) {
            e7.l item14 = new e7.l();
            throw item14;
        }
        long value15 = item.d();
        Long item15 = Long.valueOf(value15);
        c1.g item16 = (c1.g) object;
        com.adguard.android.ui.viewmodel.statistics.support.GroupedStatisticsSortedBy groupedStatisticsSortedBy4 = this.e;
        int value16 = ((Enum) groupedStatisticsSortedBy4).ordinal();
        int value17 = array[value16];
        if (value17 == 1) {
            long value18 = item16.a();
            Long item17 = Long.valueOf(value18);
            return i7.a.d((Comparable) item15, (Comparable) item17);
        }
        if (value17 == 2) {
            long value19 = item16.b();
            Long item18 = Long.valueOf(value19);
            return i7.a.d((Comparable) item15, (Comparable) item18);
        }
        if (value17 != 3) {
            e7.l item19 = new e7.l();
            throw item19;
        }
        long value20 = item16.d();
        Long item20 = Long.valueOf(value20);
        return i7.a.d((Comparable) item15, (Comparable) item20);
    }
}
