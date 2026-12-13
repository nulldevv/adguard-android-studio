package p267c8;

import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p197V7.StringNumberConversions;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: c8.I */
/* JADX INFO: compiled from: SystemProps.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"", "propertyName", "", "defaultValue", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Z)Z", "", "minValue", "maxValue", "a", "(Ljava/lang/String;III)I", "", "b", "(Ljava/lang/String;JJJ)J", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "kotlinx-coroutines-core"}, m19803k = 5, m19804mv = {1, 8, 0}, m19807xs = "kotlinx/coroutines/internal/SystemPropsKt")
public final /* synthetic */ class C3487I {
    /* JADX INFO: renamed from: a */
    public static final int m10328a(String str, int i9, int i10, int i11) {
        return (int) C3485G.m10320c(str, i9, i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public static final long m10329b(String str, long j9, long j10, long j11) {
        String strM10321d = C3485G.m10321d(str);
        if (strM10321d == null) {
            return j9;
        }
        Long lM7122o = StringNumberConversions.m7122o(strM10321d);
        if (lM7122o == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strM10321d + CoreConstants.SINGLE_QUOTE_CHAR).toString());
        }
        long jLongValue = lM7122o.longValue();
        if (j10 <= jLongValue && jLongValue <= j11) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j10 + CallerDataConverter.DEFAULT_RANGE_DELIMITER + j11 + ", but is '" + jLongValue + CoreConstants.SINGLE_QUOTE_CHAR).toString());
    }

    /* JADX INFO: renamed from: c */
    public static final String m10330c(String str, String str2) {
        String strM10321d = C3485G.m10321d(str);
        return strM10321d == null ? str2 : strM10321d;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m10331d(String str, boolean z9) {
        String strM10321d = C3485G.m10321d(str);
        return strM10321d != null ? Boolean.parseBoolean(strM10321d) : z9;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m10332e(String str, int i9, int i10, int i11, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            i10 = 1;
        }
        if ((i12 & 8) != 0) {
            i11 = Integer.MAX_VALUE;
        }
        return C3485G.m10319b(str, i9, i10, i11);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m10333f(String str, long j9, long j10, long j11, int i9, Object obj) {
        if ((i9 & 4) != 0) {
            j10 = 1;
        }
        long j12 = j10;
        if ((i9 & 8) != 0) {
            j11 = LocationRequestCompat.PASSIVE_INTERVAL;
        }
        return C3485G.m10320c(str, j9, j12, j11);
    }
}
