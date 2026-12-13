package p302f2;

import java.util.Date;
import java.util.Locale;
import p509F2.Logger2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: f2.d, reason: use source file name */
/* JADX INFO: compiled from: DatePrettyPrinter.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Lf2/d;", "", "Ljava/util/Date;", "date", "LF2/n;", "log", "Ljava/util/Locale;", "locale", "Lf2/b;", "strategy", "", "a", "(Ljava/util/Date;LF2/n;Ljava/util/Locale;Lf2/b;)Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface DatePrettyPrinter {
    /* JADX INFO: renamed from: a */
    String mo14816a(Date date, Logger2 log, Locale locale, DateFormatStrategy strategy);
}
