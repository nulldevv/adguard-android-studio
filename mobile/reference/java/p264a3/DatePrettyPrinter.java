package p264a3;

import java.util.Date;
import java.util.Locale;
import kotlin.Logger2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: a3.d, reason: use source file name */
/* JADX INFO: compiled from: DatePrettyPrinter.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"La3/d;", "", "Ljava/util/Date;", "date", "LC3/n;", "log", "Ljava/util/Locale;", "locale", "La3/b;", "strategy", "", "a", "(Ljava/util/Date;LC3/n;Ljava/util/Locale;La3/b;)Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface DatePrettyPrinter {
    /* JADX INFO: renamed from: a */
    String mo14340a(Date date, Logger2 log, Locale locale, DateFormatStrategy strategy);
}
