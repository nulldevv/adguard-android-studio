package p309g;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p289e.C5315j;
import p376m6.NoWhenBranchMatchedException;
import p444t4.Tuple2;
import p464v4.InformationQuantityUnit;
import p474w4.NumberDegreeUnit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: g.i, reason: use source file name */
/* JADX INFO: compiled from: TupleDoubleDataUnitExtensions.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a%\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\b\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\b\u0010\u0007\u001a%\u0010\n\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\n\u0010\u0007\u001a-\u0010\f\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0001¢\u0006\u0004\b\f\u0010\r\u001a%\u0010\u000e\u001a\u00020\u0005*\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00002\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u0007¨\u0006\u000f"}, m19802d2 = {"Lt4/v;", "", "Lw4/e;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "b", "(Lt4/v;Landroid/content/Context;)Ljava/lang/String;", "e", "Lv4/c;", "a", "threshold", "c", "(Lt4/v;Landroid/content/Context;D)Ljava/lang/String;", DateTokenConverter.CONVERTER_KEY, "base_tvRelease"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class TupleDoubleDataUnitExtensions {

    /* JADX INFO: renamed from: g.i$a */
    /* JADX INFO: compiled from: TupleDoubleDataUnitExtensions.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f13282a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f13283b;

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
            f13282a = iArr;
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
            f13283b = iArr2;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final String m15003a(Tuple2<Double, InformationQuantityUnit> tuple2, Context context) {
        Intrinsics.m19859f(tuple2, "<this>");
        Intrinsics.m19859f(context, "context");
        switch (a.f13283b[tuple2.m24766d().ordinal()]) {
            case 1:
                String string = context.getString(C5315j.f12780t4, tuple2.m24765c());
                Intrinsics.m19858e(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(C5315j.f12804x4, tuple2.m24765c());
                Intrinsics.m19858e(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(C5315j.f12816z4, tuple2.m24765c());
                Intrinsics.m19858e(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(C5315j.f12786u4, tuple2.m24765c());
                Intrinsics.m19858e(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(C5315j.f12537D4, tuple2.m24765c());
                Intrinsics.m19858e(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = context.getString(C5315j.f12525B4, tuple2.m24765c());
                Intrinsics.m19858e(string6, "getString(...)");
                return string6;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: b */
    public static final String m15004b(Tuple2<Double, NumberDegreeUnit> tuple2, Context context) {
        Intrinsics.m19859f(tuple2, "<this>");
        Intrinsics.m19859f(context, "context");
        switch (a.f13282a[tuple2.m24766d().ordinal()]) {
            case 1:
                String string = context.getString(C5315j.f12747o1, tuple2.m24765c());
                Intrinsics.m19858e(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(C5315j.f12609P4, tuple2.m24765c());
                Intrinsics.m19858e(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(C5315j.f12597N4, tuple2.m24765c());
                Intrinsics.m19858e(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(C5315j.f12567I4, tuple2.m24765c());
                Intrinsics.m19858e(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(C5315j.f12573J4, tuple2.m24765c());
                Intrinsics.m19858e(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = context.getString(C5315j.f12585L4, tuple2.m24765c());
                Intrinsics.m19858e(string6, "getString(...)");
                return string6;
            case 7:
                String string7 = context.getString(C5315j.f12555G4, tuple2.m24765c());
                Intrinsics.m19858e(string7, "getString(...)");
                return string7;
            case 8:
                String string8 = context.getString(C5315j.f12549F4, tuple2.m24765c());
                Intrinsics.m19858e(string8, "getString(...)");
                return string8;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m15005c(Tuple2<Double, InformationQuantityUnit> tuple2, Context context, double d9) {
        Intrinsics.m19859f(tuple2, "<this>");
        Intrinsics.m19859f(context, "context");
        switch (a.f13283b[tuple2.m24766d().ordinal()]) {
            case 1:
                String string = context.getString(tuple2.m24765c().doubleValue() >= d9 ? C5315j.f12780t4 : C5315j.f12774s4, tuple2.m24765c());
                Intrinsics.m19856c(string);
                return string;
            case 2:
                String string2 = context.getString(tuple2.m24765c().doubleValue() >= d9 ? C5315j.f12804x4 : C5315j.f12798w4, tuple2.m24765c());
                Intrinsics.m19856c(string2);
                return string2;
            case 3:
                String string3 = context.getString(tuple2.m24765c().doubleValue() >= d9 ? C5315j.f12816z4 : C5315j.f12810y4, tuple2.m24765c());
                Intrinsics.m19856c(string3);
                return string3;
            case 4:
                String string4 = context.getString(tuple2.m24765c().doubleValue() >= d9 ? C5315j.f12792v4 : C5315j.f12786u4, tuple2.m24765c());
                Intrinsics.m19856c(string4);
                return string4;
            case 5:
                String string5 = context.getString(tuple2.m24765c().doubleValue() >= d9 ? C5315j.f12537D4 : C5315j.f12531C4, tuple2.m24765c());
                Intrinsics.m19856c(string5);
                return string5;
            case 6:
                String string6 = context.getString(tuple2.m24765c().doubleValue() >= d9 ? C5315j.f12525B4 : C5315j.f12519A4, tuple2.m24765c());
                Intrinsics.m19856c(string6);
                return string6;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final String m15006d(Tuple2<Double, InformationQuantityUnit> tuple2, Context context) {
        Intrinsics.m19859f(tuple2, "<this>");
        Intrinsics.m19859f(context, "context");
        return m15005c(tuple2, context, 10.0d);
    }

    /* JADX INFO: renamed from: e */
    public static final String m15007e(Tuple2<Double, NumberDegreeUnit> tuple2, Context context) {
        Intrinsics.m19859f(tuple2, "<this>");
        Intrinsics.m19859f(context, "context");
        switch (a.f13282a[tuple2.m24766d().ordinal()]) {
            case 1:
                String string = context.getString(C5315j.f12747o1, tuple2.m24765c());
                Intrinsics.m19858e(string, "getString(...)");
                return string;
            case 2:
                String string2 = context.getString(C5315j.f12615Q4, tuple2.m24765c());
                Intrinsics.m19858e(string2, "getString(...)");
                return string2;
            case 3:
                String string3 = context.getString(C5315j.f12603O4, tuple2.m24765c());
                Intrinsics.m19858e(string3, "getString(...)");
                return string3;
            case 4:
                String string4 = context.getString(C5315j.f12567I4, tuple2.m24765c());
                Intrinsics.m19858e(string4, "getString(...)");
                return string4;
            case 5:
                String string5 = context.getString(C5315j.f12579K4, tuple2.m24765c());
                Intrinsics.m19858e(string5, "getString(...)");
                return string5;
            case 6:
                String string6 = context.getString(C5315j.f12591M4, tuple2.m24765c());
                Intrinsics.m19858e(string6, "getString(...)");
                return string6;
            case 7:
                String string7 = context.getString(C5315j.f12561H4, tuple2.m24765c());
                Intrinsics.m19858e(string7, "getString(...)");
                return string7;
            case 8:
                String string8 = context.getString(C5315j.f12543E4, tuple2.m24765c());
                Intrinsics.m19858e(string8, "getString(...)");
                return string8;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
