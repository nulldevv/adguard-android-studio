package p483t2;

import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.util.FileSize;
import p315e.C7996l;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t2.c, reason: use source file name */
/* JADX INFO: compiled from: Traffic.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u000e2\u00020\u0001:\u0002\b\u000bB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000f"}, m34209d2 = {"Lt2/c;", "", "", "traffic", "Lt2/c$b;", "unit", "<init>", "(DLt2/c$b;)V", "a", "D", "()D", "b", "Lt2/c$b;", "()Lt2/c$b;", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class Traffic {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final double traffic;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final b unit;

    /* JADX INFO: renamed from: t2.c$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Traffic.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\n\u001a\u00020\t*\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\f\u001a\u00020\t*\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u0013\u0010\r\u001a\u00020\t*\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000b¨\u0006\u000e"}, m34209d2 = {"Lt2/c$a;", "", "<init>", "()V", "", "traffic", "Lt2/c;", DateTokenConverter.CONVERTER_KEY, "(J)Lt2/c;", "", "b", "(J)D", "c", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final double m38045a(long j10) {
            return j10 / ((double) BasicMeasure.EXACTLY);
        }

        /* JADX INFO: renamed from: b */
        public final double m38046b(long j10) {
            return j10 / ((double) 1024);
        }

        /* JADX INFO: renamed from: c */
        public final double m38047c(long j10) {
            return j10 / ((double) 1048576);
        }

        @JvmPlatformAnnotations
        /* JADX INFO: renamed from: d */
        public final Traffic m38048d(long traffic) {
            double dM38045a;
            b bVar;
            if (traffic <= 0) {
                bVar = b.KB;
                dM38045a = 0.0d;
            } else if (traffic < FileSize.KB_COEFFICIENT) {
                bVar = b.KB;
                dM38045a = 1.0d;
            } else if (traffic < FileSize.MB_COEFFICIENT) {
                dM38045a = m38046b(traffic);
                bVar = b.KB;
            } else if (traffic < FileSize.GB_COEFFICIENT) {
                dM38045a = m38047c(traffic);
                bVar = b.MB;
            } else {
                dM38045a = m38045a(traffic);
                bVar = b.GB;
            }
            return new Traffic(dM38045a, bVar);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: renamed from: t2.c$b */
    /* JADX INFO: compiled from: Traffic.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0013\b\u0002\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m34209d2 = {"Lt2/c$b;", "", "", "placeholderId", "<init>", "(Ljava/lang/String;II)V", "I", "getPlaceholderId", "()I", "KB", "MB", "GB", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        KB(C7996l.f30248oD),
        MB(C7996l.f30291pD),
        GB(C7996l.f30205nD);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        private final int placeholderId;

        b(int i10) {
            this.placeholderId = i10;
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public final int getPlaceholderId() {
            return this.placeholderId;
        }
    }

    public Traffic(double d10, b unit) {
        Intrinsics3.m34267g(unit, "unit");
        this.traffic = d10;
        this.unit = unit;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final double getTraffic() {
        return this.traffic;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getUnit() {
        return this.unit;
    }
}
