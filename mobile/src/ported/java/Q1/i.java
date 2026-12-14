package Q1;
import e.l;
import Z4.m;

/** AssistantFragment.kt */
public class i extends m {
    public i() {
        super();
    }

    public final String x(long value) {
        long value2 = System.currentTimeMillis();
        long value3 = (value2 - value);
        long value4 = (value3 / 1000L);
        int value5 = Long.compare(0L, value4);
        if (value5 > 0) {
            int value6 = Long.compare(60L, value4);
            if (value6 > 0) {
                int value7 = l.b3;
                long value8 = (long) 3600;
                long value9 = (value4 / value8);
                Long item = Long.valueOf(value9);
                Object[] array = new Object[] {item};
                return com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) this, value7, array, (String) null, 4, (Object) null);
            }
            int value10 = Long.compare(value4, 3600L);
            if (value10 >= 0) {
                int value11 = l.b3;
                long value12 = (long) 3600;
                long value13 = (value4 / value12);
                Long item2 = Long.valueOf(value13);
                Object[] array2 = new Object[] {item2};
                return com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) this, value11, array2, (String) null, 4, (Object) null);
            }
            int value14 = l.c3;
            long value15 = (long) 60;
            long value16 = (value4 / value15);
            Long item3 = Long.valueOf(value16);
            Object[] array3 = new Object[] {item3};
            String text = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) this, value14, array3, (String) null, 4, (Object) null);
            return text;
        }
        int value17 = Long.compare(value4, 60L);
        if (value17 >= 0) {
            int value18 = Long.compare(60L, value4);
            if (value18 > 0) {
                int value19 = l.b3;
                long value20 = (long) 3600;
                long value21 = (value4 / value20);
                Long item4 = Long.valueOf(value21);
                Object[] array4 = new Object[] {item4};
                return com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) this, value19, array4, (String) null, 4, (Object) null);
            }
            int value22 = Long.compare(value4, 3600L);
            if (value22 >= 0) {
                int value23 = l.b3;
                long value24 = (long) 3600;
                long value25 = (value4 / value24);
                Long item5 = Long.valueOf(value25);
                Object[] array5 = new Object[] {item5};
                return com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) this, value23, array5, (String) null, 4, (Object) null);
            }
            int value26 = l.c3;
            long value27 = (long) 60;
            long value28 = (value4 / value27);
            Long item6 = Long.valueOf(value28);
            Object[] array6 = new Object[] {item6};
            String text2 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) this, value26, array6, (String) null, 4, (Object) null);
            return text2;
        }
        int value29 = l.d3;
        Long item7 = Long.valueOf(value4);
        Object[] array7 = new Object[] {item7};
        String text3 = com.adguard.mobile.multikit.common.ui.extension.i.e((androidx.fragment.app.Fragment) this, value29, array7, (String) null, 4, (Object) null);
        return text3;
    }
}
