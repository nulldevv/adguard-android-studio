package p060G5;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p197V7.StringNumberConversions;
import p197V7.StringNumberConversionsJVM2;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: G5.f, reason: use source file name */
/* JADX INFO: compiled from: TimeCodeParser.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\r\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\u000e"}, m19802d2 = {"LG5/f;", "", "<init>", "()V", "", "timeParam", "", "a", "(Ljava/lang/String;)F", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "b", "Ljava/util/regex/Pattern;", "durationPattern", "core_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TimeCodeParser {

    /* JADX INFO: renamed from: a */
    public static final TimeCodeParser f1499a = new TimeCodeParser();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Pattern durationPattern = Pattern.compile("(?:(\\d+)h)?(?:(\\d+)m)?(?:(\\d+)s)?");

    /* JADX INFO: renamed from: a */
    public final float m1755a(String timeParam) {
        Long lM7122o;
        Long lM7122o2;
        Long lM7122o3;
        if (timeParam == null) {
            return 0.0f;
        }
        Float fM7118k = StringNumberConversionsJVM2.m7118k(timeParam);
        if (fM7118k != null) {
            return fM7118k.floatValue();
        }
        Matcher matcher = durationPattern.matcher(timeParam);
        if (!matcher.matches()) {
            return 0.0f;
        }
        String strGroup = matcher.group(1);
        long jLongValue = 0;
        long jLongValue2 = (strGroup == null || (lM7122o3 = StringNumberConversions.m7122o(strGroup)) == null) ? 0L : lM7122o3.longValue();
        String strGroup2 = matcher.group(2);
        long jLongValue3 = (strGroup2 == null || (lM7122o2 = StringNumberConversions.m7122o(strGroup2)) == null) ? 0L : lM7122o2.longValue();
        String strGroup3 = matcher.group(3);
        if (strGroup3 != null && (lM7122o = StringNumberConversions.m7122o(strGroup3)) != null) {
            jLongValue = lM7122o.longValue();
        }
        return (jLongValue2 * 3600) + (jLongValue3 * 60) + jLongValue;
    }
}
