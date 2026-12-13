package p531x6;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p139N8.StringNumberConversions;
import p139N8.StringNumberConversionsJVM2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: x6.f, reason: use source file name */
/* JADX INFO: compiled from: TimeCodeParser.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\r\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lx6/f;", "", "<init>", "()V", "", "timeParam", "", "a", "(Ljava/lang/String;)F", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "b", "Ljava/util/regex/Pattern;", "durationPattern", "core_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TimeCodeParser {

    /* JADX INFO: renamed from: a */
    public static final TimeCodeParser f41826a = new TimeCodeParser();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Pattern durationPattern = Pattern.compile("(?:(\\d+)h)?(?:(\\d+)m)?(?:(\\d+)s)?");

    /* JADX INFO: renamed from: a */
    public final float m39986a(String timeParam) {
        Long lM8976o;
        Long lM8976o2;
        Long lM8976o3;
        if (timeParam == null) {
            return 0.0f;
        }
        Float fM8972k = StringNumberConversionsJVM2.m8972k(timeParam);
        if (fM8972k != null) {
            return fM8972k.floatValue();
        }
        Matcher matcher = durationPattern.matcher(timeParam);
        if (!matcher.matches()) {
            return 0.0f;
        }
        String strGroup = matcher.group(1);
        long jLongValue = 0;
        long jLongValue2 = (strGroup == null || (lM8976o3 = StringNumberConversions.m8976o(strGroup)) == null) ? 0L : lM8976o3.longValue();
        String strGroup2 = matcher.group(2);
        long jLongValue3 = (strGroup2 == null || (lM8976o2 = StringNumberConversions.m8976o(strGroup2)) == null) ? 0L : lM8976o2.longValue();
        String strGroup3 = matcher.group(3);
        if (strGroup3 != null && (lM8976o = StringNumberConversions.m8976o(strGroup3)) != null) {
            jLongValue = lM8976o.longValue();
        }
        return (jLongValue2 * 3600) + (jLongValue3 * 60) + jLongValue;
    }
}
