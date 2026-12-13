package p302f2;

import ch.qos.logback.core.CoreConstants;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import p003A2.CollectionExtensions;
import p014B4.Localization;
import p014B4.LocalizationExtensions;
import p197V7.Strings2;
import p376m6.Tuples;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6._Collections;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: f2.c, reason: use source file name */
/* JADX INFO: compiled from: DateFormatter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"Lf2/c;", "", "<init>", "()V", "Ljava/util/Date;", "LF2/n;", "log", "LB4/f;", "localization", "Lf2/b;", "strategy", "", "b", "(Ljava/util/Date;LF2/n;LB4/f;Lf2/b;)Ljava/lang/String;", "Ljava/util/Locale;", "a", "(Ljava/lang/String;)Ljava/util/Locale;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DateFormatter {

    /* JADX INFO: renamed from: a */
    public static final DateFormatter f13144a = new DateFormatter();

    /* JADX INFO: renamed from: a */
    public final Locale m14817a(String str) {
        List list = (List) CollectionExtensions.m86b(Strings2.m7147C0(str, new char[]{CoreConstants.DASH_CHAR}, false, 0, 6, null));
        if (list != null) {
            return list.size() < 2 ? new Locale((String) list.get(0)) : new Locale((String) list.get(0), (String) list.get(1));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m14818b(Date date, Logger2 log, Localization localization, DateFormatStrategy strategy) {
        Object next;
        Intrinsics.m19859f(date, "<this>");
        Intrinsics.m19859f(log, "log");
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(strategy, "strategy");
        List listM22328p = Collections5.m22328p(localization.m369a().m368c(), localization.m369a().getLanguage());
        Iterator it = listM22328p.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!LocalizationExtensions.m372b().contains((String) next));
        String str = (String) next;
        Tuples tuplesM21624a = str == null ? Tuples3.m21624a(_Collections.m21923m0(listM22328p), new GeneralDatePrettyPrinter()) : Tuples3.m21624a(str, new AsianDatePrettyPrinter());
        String str2 = (String) tuplesM21624a.m21608a();
        DatePrettyPrinter datePrettyPrinter = (DatePrettyPrinter) tuplesM21624a.m21609b();
        Locale localeM14817a = m14817a(str2);
        if (localeM14817a == null) {
            localeM14817a = localization.m369a().getLocale().getPlatformLocale();
        }
        return datePrettyPrinter.mo14816a(date, log, localeM14817a, strategy);
    }
}
