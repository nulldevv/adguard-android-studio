package p337g;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p006A5.NumberDegreeUnit;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p530x5.Tuple2;
import p550z5.InformationQuantityUnit;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: g.q, reason: use source file name */
/* JADX INFO: compiled from: TupleDoubleDataUnitExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a%\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\n\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u0007\u001a-\u0010\f\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u000e\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u0007\u001a%\u0010\u000f\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0007¨\u0006\u0010"}, m34209d2 = {"Lx5/w;", "", "LA5/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "b", "(Lx5/w;Landroid/content/Context;)Ljava/lang/String;", "f", "Lz5/c;", "a", "threshold", "c", "(Lx5/w;Landroid/content/Context;D)Ljava/lang/String;", "e", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class TupleDoubleDataUnitExtensions {

    /* JADX INFO: renamed from: g.q$a */
    /* JADX INFO: compiled from: TupleDoubleDataUnitExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f32019a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f32020b;

        static {
            int[] iArr = new int[NumberDegreeUnit.values().length];
            try {
                iArr[NumberDegreeUnit.Units.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[NumberDegreeUnit.Thousands.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[NumberDegreeUnit.TenThousands.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[NumberDegreeUnit.HundredThousands.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[NumberDegreeUnit.Millions.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[NumberDegreeUnit.TenMillions.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[NumberDegreeUnit.HundredMillions.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[NumberDegreeUnit.Billions.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f32019a = iArr;
            int[] iArr2 = new int[InformationQuantityUnit.values().length];
            try {
                iArr2[InformationQuantityUnit.Bytes.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[InformationQuantityUnit.Kilobytes.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[InformationQuantityUnit.Megabytes.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[InformationQuantityUnit.Gigabytes.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[InformationQuantityUnit.Terabytes.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[InformationQuantityUnit.Petabytes.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            f32020b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m28757a(Tuple2<Double, InformationQuantityUnit> tuple2, Context context) {
        Intrinsics3.m34267g(tuple2, "<this>");
        Intrinsics3.m34267g(context, "context");
        switch (a.f32020b[tuple2.m39961d().ordinal()]) {
            case 1:
                String string = context.getString(C7996l.f28549AD, tuple2.m39960c());
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(C7996l.f28721ED, tuple2.m39960c());
                Intrinsics3.m34266f(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(C7996l.f28807GD, tuple2.m39960c());
                Intrinsics3.m34266f(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(C7996l.f28592BD, tuple2.m39960c());
                Intrinsics3.m34266f(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(C7996l.f28976KD, tuple2.m39960c());
                Intrinsics3.m34266f(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = context.getString(C7996l.f28892ID, tuple2.m39960c());
                Intrinsics3.m34266f(string6, "getString(...)");
                return string6;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m28758b(Tuple2<Double, NumberDegreeUnit> tuple2, Context context) {
        Intrinsics3.m34267g(tuple2, "<this>");
        Intrinsics3.m34267g(context, "context");
        switch (a.f32019a[tuple2.m39961d().ordinal()]) {
            case 1:
                String string = context.getString(C7996l.f30300pg, tuple2.m39960c());
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(C7996l.f29480WD, tuple2.m39960c());
                Intrinsics3.m34266f(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(C7996l.f29396UD, tuple2.m39960c());
                Intrinsics3.m34266f(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(C7996l.f29186PD, tuple2.m39960c());
                Intrinsics3.m34266f(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(C7996l.f29228QD, tuple2.m39960c());
                Intrinsics3.m34266f(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = context.getString(C7996l.f29312SD, tuple2.m39960c());
                Intrinsics3.m34266f(string6, "getString(...)");
                return string6;
            case 7:
                String string7 = context.getString(C7996l.f29102ND, tuple2.m39960c());
                Intrinsics3.m34266f(string7, "getString(...)");
                return string7;
            case 8:
                String string8 = context.getString(C7996l.f29060MD, tuple2.m39960c());
                Intrinsics3.m34266f(string8, "getString(...)");
                return string8;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m28759c(Tuple2<Double, InformationQuantityUnit> tuple2, Context context, double d10) {
        Intrinsics3.m34267g(tuple2, "<this>");
        Intrinsics3.m34267g(context, "context");
        switch (a.f32020b[tuple2.m39961d().ordinal()]) {
            case 1:
                String string = context.getString(tuple2.m39960c().doubleValue() >= d10 ? C7996l.f28549AD : C7996l.f30721zD, tuple2.m39960c());
                Intrinsics3.m34264d(string);
                return string;
            case 2:
                String string2 = context.getString(tuple2.m39960c().doubleValue() >= d10 ? C7996l.f28721ED : C7996l.f28678DD, tuple2.m39960c());
                Intrinsics3.m34264d(string2);
                return string2;
            case 3:
                String string3 = context.getString(tuple2.m39960c().doubleValue() >= d10 ? C7996l.f28807GD : C7996l.f28764FD, tuple2.m39960c());
                Intrinsics3.m34264d(string3);
                return string3;
            case 4:
                String string4 = context.getString(tuple2.m39960c().doubleValue() >= d10 ? C7996l.f28635CD : C7996l.f28592BD, tuple2.m39960c());
                Intrinsics3.m34264d(string4);
                return string4;
            case 5:
                String string5 = context.getString(tuple2.m39960c().doubleValue() >= d10 ? C7996l.f28976KD : C7996l.f28934JD, tuple2.m39960c());
                Intrinsics3.m34264d(string5);
                return string5;
            case 6:
                String string6 = context.getString(tuple2.m39960c().doubleValue() >= d10 ? C7996l.f28892ID : C7996l.f28850HD, tuple2.m39960c());
                Intrinsics3.m34264d(string6);
                return string6;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m28760d(Tuple2<Double, InformationQuantityUnit> tuple2, Context context) {
        Intrinsics3.m34267g(tuple2, "<this>");
        Intrinsics3.m34267g(context, "context");
        return m28759c(tuple2, context, 10.0d);
    }

    /* JADX INFO: renamed from: e */
    public static final String m28761e(Tuple2<Double, InformationQuantityUnit> tuple2, Context context) {
        Intrinsics3.m34267g(tuple2, "<this>");
        Intrinsics3.m34267g(context, "context");
        return m28759c(tuple2, context, 100.0d);
    }

    /* JADX INFO: renamed from: f */
    public static final String m28762f(Tuple2<Double, NumberDegreeUnit> tuple2, Context context) {
        Intrinsics3.m34267g(tuple2, "<this>");
        Intrinsics3.m34267g(context, "context");
        switch (a.f32019a[tuple2.m39961d().ordinal()]) {
            case 1:
                String string = context.getString(C7996l.f30300pg, tuple2.m39960c());
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(C7996l.f29522XD, tuple2.m39960c());
                Intrinsics3.m34266f(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(C7996l.f29438VD, tuple2.m39960c());
                Intrinsics3.m34266f(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(C7996l.f29186PD, tuple2.m39960c());
                Intrinsics3.m34266f(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(C7996l.f29270RD, tuple2.m39960c());
                Intrinsics3.m34266f(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = context.getString(C7996l.f29354TD, tuple2.m39960c());
                Intrinsics3.m34266f(string6, "getString(...)");
                return string6;
            case 7:
                String string7 = context.getString(C7996l.f29144OD, tuple2.m39960c());
                Intrinsics3.m34266f(string7, "getString(...)");
                return string7;
            case 8:
                String string8 = context.getString(C7996l.f29018LD, tuple2.m39960c());
                Intrinsics3.m34266f(string8, "getString(...)");
                return string8;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
