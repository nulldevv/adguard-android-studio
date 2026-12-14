package x8;

/** FormattedTime.java */
public final class A {
    public static java.text.NumberFormat a;
    public static java.text.NumberFormat b;

    private A() {}

    static {
        java.text.DecimalFormat decimalFormat = new java.text.DecimalFormat();
        a = decimalFormat;
        ((java.text.NumberFormat) decimalFormat).setMinimumIntegerDigits(2);
        java.text.DecimalFormat decimalFormat2 = new java.text.DecimalFormat();
        b = decimalFormat2;
        ((java.text.NumberFormat) decimalFormat2).setMinimumIntegerDigits(4);
        java.text.NumberFormat numberFormat = x8.A.b;
        numberFormat.setGroupingUsed(false);
    }

    public static String a(java.util.Date date) {
        java.util.TimeZone timeZone = java.util.TimeZone.getTimeZone("UTC");
        java.util.GregorianCalendar gregorianCalendar = new java.util.GregorianCalendar(timeZone);
        StringBuffer stringBuffer = new StringBuffer();
        ((java.util.Calendar) gregorianCalendar).setTime(date);
        java.text.NumberFormat numberFormat = x8.A.b;
        int value = ((java.util.Calendar) gregorianCalendar).get(1);
        long value2 = (long) value;
        String text = numberFormat.format(value2);
        stringBuffer.append(text);
        java.text.NumberFormat numberFormat2 = x8.A.a;
        int value3 = ((java.util.Calendar) gregorianCalendar).get(2);
        int value4 = (value3 + 1);
        long value5 = (long) value4;
        String text2 = numberFormat2.format(value5);
        stringBuffer.append(text2);
        java.text.NumberFormat numberFormat3 = x8.A.a;
        int value6 = ((java.util.Calendar) gregorianCalendar).get(5);
        long value7 = (long) value6;
        String text3 = numberFormat3.format(value7);
        stringBuffer.append(text3);
        java.text.NumberFormat numberFormat4 = x8.A.a;
        int value8 = ((java.util.Calendar) gregorianCalendar).get(11);
        long value9 = (long) value8;
        String text4 = numberFormat4.format(value9);
        stringBuffer.append(text4);
        java.text.NumberFormat numberFormat5 = x8.A.a;
        int value10 = ((java.util.Calendar) gregorianCalendar).get(12);
        long value11 = (long) value10;
        String text5 = numberFormat5.format(value11);
        stringBuffer.append(text5);
        java.text.NumberFormat numberFormat6 = x8.A.a;
        int value12 = ((java.util.Calendar) gregorianCalendar).get(13);
        long value13 = (long) value12;
        String text6 = numberFormat6.format(value13);
        stringBuffer.append(text6);
        return stringBuffer.toString();
    }
}
