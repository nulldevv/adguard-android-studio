package n;

/** BatteryUsageStatHistoryItem.kt */
public final class b$a {
    public b$a() {}

    public b$a(kotlin.jvm.internal.h item) {
        this();
    }

    public final n.b a(String text) {
        kotlin.jvm.internal.p.f((Object) text, "line");
        java.util.List list = A2.e.e((CharSequence) text, " ", false, 2, (Object) null);
        int value = list.size();
        if (value == 7) {
            n.b item = new n.b(false, 0, 0L, 0L, 0L, 0L, 0L, 127, (kotlin.jvm.internal.h) null);
            Object object = list.get(0);
            String text2 = (String) object;
            Long item2 = V7.o.o(text2);
            if (item2 == null) {
                F2.n item3 = n.b.a();
                Object object2 = list.get(0);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Error parse \'timestamp\' field: ");
                stringBuilder.append(object2);
                String text3 = stringBuilder.toString();
                item3.warn(text3);
                return null;
            }
            long value2 = item2.longValue();
            item.j(value2);
            Object object3 = list.get(1);
            String text4 = (String) object3;
            Integer integer = V7.o.m(text4);
            if (integer == null) {
                F2.n item4 = n.b.a();
                Object object4 = list.get(1);
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Error parse \'pid\' field: ");
                stringBuilder2.append(object4);
                String text5 = stringBuilder2.toString();
                item4.warn(text5);
                return null;
            }
            int value3 = integer.intValue();
            item.i(value3);
            Object object5 = list.get(2);
            String text6 = (String) object5;
            Long item5 = V7.o.o(text6);
            if (item5 == null) {
                F2.n item6 = n.b.a();
                Object object6 = list.get(2);
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Error parse \'cpuTime\' field: ");
                stringBuilder3.append(object6);
                String text7 = stringBuilder3.toString();
                item6.warn(text7);
                return null;
            }
            long value4 = item5.longValue();
            item.f(value4);
            Object object7 = list.get(3);
            String text8 = (String) object7;
            Long item7 = V7.o.o(text8);
            if (item7 == null) {
                F2.n item8 = n.b.a();
                Object object8 = list.get(3);
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("Error parse \'childCpuTime\' field: ");
                stringBuilder4.append(object8);
                String text9 = stringBuilder4.toString();
                item8.warn(text9);
                return null;
            }
            long value5 = item7.longValue();
            item.e(value5);
            Object object9 = list.get(4);
            String text10 = (String) object9;
            Long item9 = V7.o.o(text10);
            if (item9 == null) {
                F2.n item10 = n.b.a();
                Object object10 = list.get(4);
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("Error parse \'mobileBytesTransmitted\' field: ");
                stringBuilder5.append(object10);
                String text11 = stringBuilder5.toString();
                item10.warn(text11);
                return null;
            }
            long value6 = item9.longValue();
            item.h(value6);
            Object object11 = list.get(5);
            String text12 = (String) object11;
            Long item11 = V7.o.o(text12);
            if (item11 == null) {
                F2.n item12 = n.b.a();
                Object object12 = list.get(5);
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("Error parse \'wifiBytesTransmitted\' field: ");
                stringBuilder6.append(object12);
                String text13 = stringBuilder6.toString();
                item12.warn(text13);
                return null;
            }
            long value7 = item11.longValue();
            item.k(value7);
            Object object13 = list.get(6);
            String text14 = (String) object13;
            Boolean item13 = V7.o.b1(text14);
            if (item13 == null) {
                F2.n item14 = n.b.a();
                Object object14 = list.get(6);
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("Error parse \'foreground\' field: ");
                stringBuilder7.append(object14);
                String text15 = stringBuilder7.toString();
                item14.warn(text15);
                return null;
            }
            boolean flag = item13.booleanValue();
            item.g(flag);
            return item;
        }
        F2.n item15 = n.b.a();
        StringBuilder stringBuilder8 = new StringBuilder();
        stringBuilder8.append("Line has wrong data: ");
        stringBuilder8.append(text);
        String text16 = stringBuilder8.toString();
        item15.warn(text16);
        return null;
    }
}
