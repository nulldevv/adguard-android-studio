package p292e2;

import java.util.Iterator;
import java.util.Set;
import p014B4.Localization;
import p376m6.NoWhenBranchMatchedException;
import p386n6.Collections5;
import p386n6.Sets2;
import p386n6.SetsJVM;
import p386n6._Collections;
import p454u4.DataConverter;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p474w4.AsianNumberDegreeConverter;
import p474w4.HindiNumberDegreeConverter;
import p474w4.NumberDegreeConverter;
import p474w4.NumberDegreeSchema;
import p474w4.NumberDegreeUnit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: e2.a, reason: use source file name */
/* JADX INFO: compiled from: DataConverters.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\n\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, m19802d2 = {"Le2/a;", "", "<init>", "()V", "LB4/f;", "localization", "Le2/a$a;", "strategy", "Lu4/b;", "Lw4/e;", "a", "(LB4/f;Le2/a$a;)Lu4/b;", "", "", "b", "Ljava/util/Set;", "asianLocales", "c", "hindiLocales", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DataConverters {

    /* JADX INFO: renamed from: a */
    public static final DataConverters f12864a = new DataConverters();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Set<String> asianLocales = Sets2.m22034i("ko-KO", "ko", "zh-rCN", "zh-rTW", "zh-rHK", "zh", "ja");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Set<String> hindiLocales = SetsJVM.m22028c("hi");

    /* JADX INFO: renamed from: e2.a$a */
    /* JADX INFO: compiled from: DataConverters.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"Le2/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "SinceZeroOrLess", "SinceMillions", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum a {
        SinceZeroOrLess,
        SinceMillions;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: e2.a$b */
    /* JADX INFO: compiled from: DataConverters.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m19802d2 = {"Le2/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "General", "Asian", "Hindi", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum b {
        General,
        Asian,
        Hindi;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: e2.a$c */
    /* JADX INFO: compiled from: DataConverters.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12867a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f12868b;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.SinceZeroOrLess.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.SinceMillions.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12867a = iArr;
            int[] iArr2 = new int[b.values().length];
            try {
                iArr2[b.Asian.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[b.Hindi.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[b.General.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f12868b = iArr2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ DataConverter m14482b(DataConverters dataConverters, Localization localization, a aVar, int i9, Object obj) {
        if ((i9 & 2) != 0) {
            aVar = a.SinceZeroOrLess;
        }
        return dataConverters.m14483a(localization, aVar);
    }

    /* JADX INFO: renamed from: a */
    public final DataConverter<NumberDegreeUnit> m14483a(Localization localization, a strategy) {
        b bVar;
        Intrinsics.m19859f(localization, "localization");
        Intrinsics.m19859f(strategy, "strategy");
        Set setM22034i = Sets2.m22034i(localization.m369a().getLanguage(), localization.m369a().m368c());
        Set setM21910d1 = _Collections.m21910d1(asianLocales);
        Iterator it = setM22034i.iterator();
        while (true) {
            if (!it.hasNext()) {
                Set setM21910d2 = _Collections.m21910d1(hindiLocales);
                Iterator it2 = setM22034i.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        bVar = b.General;
                        break;
                    }
                    if (setM21910d2.contains(it2.next())) {
                        bVar = b.Hindi;
                        break;
                    }
                }
            } else if (setM21910d1.contains(it.next())) {
                bVar = b.Asian;
                break;
            }
        }
        int i9 = c.f12868b[bVar.ordinal()];
        if (i9 == 1) {
            int i10 = c.f12867a[strategy.ordinal()];
            if (i10 == 1) {
                return new AsianNumberDegreeConverter();
            }
            if (i10 == 2) {
                return new AsianNumberDegreeConverter(Collections5.m22328p(NumberDegreeSchema.l.f21287b, NumberDegreeSchema.g.f21282b, NumberDegreeSchema.d.f21279b, NumberDegreeSchema.b.f21277b), NumberDegreeUnit.Units);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i9 == 2) {
            int i11 = c.f12867a[strategy.ordinal()];
            if (i11 == 1) {
                return new HindiNumberDegreeConverter();
            }
            if (i11 == 2) {
                return new HindiNumberDegreeConverter(Collections5.m22328p(NumberDegreeSchema.l.f21287b, NumberDegreeSchema.g.f21282b, NumberDegreeSchema.i.f21284b, NumberDegreeSchema.h.f21283b), NumberDegreeUnit.Units);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i9 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i12 = c.f12867a[strategy.ordinal()];
        if (i12 == 1) {
            return new NumberDegreeConverter();
        }
        if (i12 == 2) {
            return new NumberDegreeConverter(Collections5.m22328p(NumberDegreeSchema.l.f21287b, NumberDegreeSchema.g.f21282b, NumberDegreeSchema.c.f21278b), NumberDegreeUnit.Units);
        }
        throw new NoWhenBranchMatchedException();
    }
}
