package p253Z2;

import java.util.Iterator;
import java.util.Set;
import p006A5.AsianNumberDegreeConverter;
import p006A5.HindiNumberDegreeConverter;
import p006A5.NumberDegreeConverter;
import p006A5.NumberDegreeSchema;
import p006A5.NumberDegreeUnit;
import p056F5.Localization;
import p323e7.NoWhenBranchMatchedException;
import p334f7.Collections4;
import p334f7.Sets2;
import p334f7.SetsJVM;
import p334f7._Collections;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p540y5.DataConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: Z2.a, reason: use source file name */
/* JADX INFO: compiled from: DataConverters.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\n\u000eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u000f¨\u0006\u0013"}, m34209d2 = {"LZ2/a;", "", "<init>", "()V", "LF5/f;", "localization", "LZ2/a$a;", "strategy", "Ly5/b;", "LA5/e;", "a", "(LF5/f;LZ2/a$a;)Ly5/b;", "", "", "b", "Ljava/util/Set;", "asianLocales", "c", "hindiLocales", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DataConverters {

    /* JADX INFO: renamed from: a */
    public static final DataConverters f12628a = new DataConverters();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Set<String> asianLocales = Sets2.m28326i("ko-KO", "ko", "zh-rCN", "zh-rTW", "zh-rHK", "zh", "ja");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Set<String> hindiLocales = SetsJVM.m28320c("hi");

    /* JADX INFO: renamed from: Z2.a$a */
    /* JADX INFO: compiled from: DataConverters.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"LZ2/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "SinceZeroOrLess", "SinceMillions", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        SinceZeroOrLess,
        SinceMillions;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: Z2.a$b */
    /* JADX INFO: compiled from: DataConverters.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m34209d2 = {"LZ2/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "General", "Asian", "Hindi", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        General,
        Asian,
        Hindi;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: Z2.a$c */
    /* JADX INFO: compiled from: DataConverters.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f12631a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f12632b;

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
            f12631a = iArr;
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
            f12632b = iArr2;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ DataConverter m13956b(DataConverters dataConverters, Localization localization, a aVar, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            aVar = a.SinceZeroOrLess;
        }
        return dataConverters.m13957a(localization, aVar);
    }

    /* JADX INFO: renamed from: a */
    public final DataConverter<NumberDegreeUnit> m13957a(Localization localization, a strategy) {
        b bVar;
        Intrinsics3.m34267g(localization, "localization");
        Intrinsics3.m34267g(strategy, "strategy");
        Set setM28326i = Sets2.m28326i(localization.m3187a().getLanguage(), localization.m3187a().m3185c());
        Set setM28202d1 = _Collections.m28202d1(asianLocales);
        Iterator it = setM28326i.iterator();
        while (true) {
            if (!it.hasNext()) {
                Set setM28202d2 = _Collections.m28202d1(hindiLocales);
                Iterator it2 = setM28326i.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        bVar = b.General;
                        break;
                    }
                    if (setM28202d2.contains(it2.next())) {
                        bVar = b.Hindi;
                        break;
                    }
                }
            } else if (setM28202d1.contains(it.next())) {
                bVar = b.Asian;
                break;
            }
        }
        int i10 = c.f12632b[bVar.ordinal()];
        if (i10 == 1) {
            int i11 = c.f12631a[strategy.ordinal()];
            if (i11 == 1) {
                return new AsianNumberDegreeConverter();
            }
            if (i11 == 2) {
                return new AsianNumberDegreeConverter(Collections4.m28627p(NumberDegreeSchema.l.f241b, NumberDegreeSchema.g.f236b, NumberDegreeSchema.d.f233b, NumberDegreeSchema.b.f231b), NumberDegreeUnit.Units);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i10 == 2) {
            int i12 = c.f12631a[strategy.ordinal()];
            if (i12 == 1) {
                return new HindiNumberDegreeConverter();
            }
            if (i12 == 2) {
                return new HindiNumberDegreeConverter(Collections4.m28627p(NumberDegreeSchema.l.f241b, NumberDegreeSchema.g.f236b, NumberDegreeSchema.i.f238b, NumberDegreeSchema.h.f237b), NumberDegreeUnit.Units);
            }
            throw new NoWhenBranchMatchedException();
        }
        if (i10 != 3) {
            throw new NoWhenBranchMatchedException();
        }
        int i13 = c.f12631a[strategy.ordinal()];
        if (i13 == 1) {
            return new NumberDegreeConverter();
        }
        if (i13 == 2) {
            return new NumberDegreeConverter(Collections4.m28627p(NumberDegreeSchema.l.f241b, NumberDegreeSchema.g.f236b, NumberDegreeSchema.c.f232b), NumberDegreeUnit.Units);
        }
        throw new NoWhenBranchMatchedException();
    }
}
