package p264a3;

import ch.qos.logback.core.CoreConstants;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Logger2;
import p056F5.Localization;
import p056F5.LocalizationExtensions;
import p139N8.Strings2;
import p323e7.Tuples;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7._Collections;
import p528x3.CollectionExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: a3.c, reason: use source file name */
/* JADX INFO: compiled from: DateFormatter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u0004\u0018\u00010\u000e*\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"La3/c;", "", "<init>", "()V", "Ljava/util/Date;", "LC3/n;", "log", "LF5/f;", "localization", "La3/b;", "strategy", "", "b", "(Ljava/util/Date;LC3/n;LF5/f;La3/b;)Ljava/lang/String;", "Ljava/util/Locale;", "a", "(Ljava/lang/String;)Ljava/util/Locale;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DateFormatter {

    /* JADX INFO: renamed from: a */
    public static final DateFormatter f12866a = new DateFormatter();

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ String m14341c(DateFormatter dateFormatter, Date date, Logger2 logger2, Localization localization, DateFormatStrategy dateFormatStrategy, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            dateFormatStrategy = DateFormatStrategy.Full;
        }
        return dateFormatter.m14343b(date, logger2, localization, dateFormatStrategy);
    }

    /* JADX INFO: renamed from: a */
    public final Locale m14342a(String str) {
        List list = (List) CollectionExtensions.m39815b(Strings2.m9001C0(str, new char[]{CoreConstants.DASH_CHAR}, false, 0, 6, null));
        if (list != null) {
            return list.size() < 2 ? new Locale((String) list.get(0)) : new Locale((String) list.get(0), (String) list.get(1));
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final String m14343b(Date date, Logger2 log, Localization localization, DateFormatStrategy strategy) {
        Object next;
        Intrinsics3.m34267g(date, "<this>");
        Intrinsics3.m34267g(log, "log");
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(strategy, "strategy");
        List listM28627p = Collections4.m28627p(localization.m3187a().m3185c(), localization.m3187a().getLanguage());
        Iterator it = listM28627p.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!LocalizationExtensions.m3190b().contains((String) next));
        String str = (String) next;
        Tuples tuplesM27680a = str == null ? Tuples3.m27680a(_Collections.m28214l0(listM28627p), new GeneralDatePrettyPrinter()) : Tuples3.m27680a(str, new AsianDatePrettyPrinter());
        String str2 = (String) tuplesM27680a.m27664a();
        DatePrettyPrinter datePrettyPrinter = (DatePrettyPrinter) tuplesM27680a.m27665b();
        Locale localeM14342a = m14342a(str2);
        if (localeM14342a == null) {
            localeM14342a = localization.m3187a().getLocale().getPlatformLocale();
        }
        return datePrettyPrinter.mo14340a(date, log, localeM14342a, strategy);
    }
}
