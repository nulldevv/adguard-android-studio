package p209U8;

import androidx.core.location.LocationRequestCompat;
import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p139N8.StringNumberConversions;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: U8.I */
/* JADX INFO: compiled from: SystemProps.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u001a\u001f\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a3\u0010\t\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u000b2\b\b\u0002\u0010\u0007\u001a\u00020\u000b2\b\b\u0002\u0010\b\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"", "propertyName", "", "defaultValue", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;Z)Z", "", "minValue", "maxValue", "a", "(Ljava/lang/String;III)I", "", "b", "(Ljava/lang/String;JJJ)J", "c", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "kotlinx-coroutines-core"}, m34210k = 5, m34211mv = {1, 8, 0}, m34214xs = "kotlinx/coroutines/internal/SystemPropsKt")
public final /* synthetic */ class C2201I {
    /* JADX INFO: renamed from: a */
    public static final int m11906a(String str, int i10, int i11, int i12) {
        return (int) C2199G.m11898c(str, i10, i11, i12);
    }

    /* JADX INFO: renamed from: b */
    public static final long m11907b(String str, long j10, long j11, long j12) {
        String strM11899d = C2199G.m11899d(str);
        if (strM11899d == null) {
            return j10;
        }
        Long lM8976o = StringNumberConversions.m8976o(strM11899d);
        if (lM8976o == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + strM11899d + CoreConstants.SINGLE_QUOTE_CHAR).toString());
        }
        long jLongValue = lM8976o.longValue();
        if (j11 <= jLongValue && jLongValue <= j12) {
            return jLongValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j11 + CallerDataConverter.DEFAULT_RANGE_DELIMITER + j12 + ", but is '" + jLongValue + CoreConstants.SINGLE_QUOTE_CHAR).toString());
    }

    /* JADX INFO: renamed from: c */
    public static final String m11908c(String str, String str2) {
        String strM11899d = C2199G.m11899d(str);
        return strM11899d == null ? str2 : strM11899d;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m11909d(String str, boolean z9) {
        String strM11899d = C2199G.m11899d(str);
        return strM11899d != null ? Boolean.parseBoolean(strM11899d) : z9;
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ int m11910e(String str, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 4) != 0) {
            i11 = 1;
        }
        if ((i13 & 8) != 0) {
            i12 = Integer.MAX_VALUE;
        }
        return C2199G.m11897b(str, i10, i11, i12);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ long m11911f(String str, long j10, long j11, long j12, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            j11 = 1;
        }
        long j13 = j11;
        if ((i10 & 8) != 0) {
            j12 = LocationRequestCompat.PASSIVE_INTERVAL;
        }
        return C2199G.m11898c(str, j10, j13, j12);
    }
}
