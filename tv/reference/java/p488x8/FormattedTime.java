package p488x8;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.TimeZone;

/* JADX INFO: renamed from: x8.A, reason: use source file name */
/* JADX INFO: compiled from: FormattedTime.java */
/* JADX INFO: loaded from: classes3.dex */
public final class FormattedTime {

    /* JADX INFO: renamed from: a */
    public static NumberFormat f21403a;

    /* JADX INFO: renamed from: b */
    public static NumberFormat f21404b;

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        f21403a = decimalFormat;
        decimalFormat.setMinimumIntegerDigits(2);
        DecimalFormat decimalFormat2 = new DecimalFormat();
        f21404b = decimalFormat2;
        decimalFormat2.setMinimumIntegerDigits(4);
        f21404b.setGroupingUsed(false);
    }

    /* JADX INFO: renamed from: a */
    public static String m25789a(Date date) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("UTC"));
        StringBuffer stringBuffer = new StringBuffer();
        gregorianCalendar.setTime(date);
        stringBuffer.append(f21404b.format(gregorianCalendar.get(1)));
        stringBuffer.append(f21403a.format(gregorianCalendar.get(2) + 1));
        stringBuffer.append(f21403a.format(gregorianCalendar.get(5)));
        stringBuffer.append(f21403a.format(gregorianCalendar.get(11)));
        stringBuffer.append(f21403a.format(gregorianCalendar.get(12)));
        stringBuffer.append(f21403a.format(gregorianCalendar.get(13)));
        return stringBuffer.toString();
    }
}
