package p483t2;

import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.model.filter.FilterGroup;
import p315e.C7989e;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: t2.b, reason: use source file name */
/* JADX INFO: compiled from: FilterGroupExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0006\u0010\u0003¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/model/filter/FilterGroup;", "", "a", "(Lcom/adguard/android/model/filter/FilterGroup;)I", "c", "b", DateTokenConverter.CONVERTER_KEY, "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class FilterGroupExtensions {

    /* JADX INFO: renamed from: t2.b$a */
    /* JADX INFO: compiled from: FilterGroupExtensions.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f39844a;

        static {
            int[] iArr = new int[FilterGroup.values().length];
            try {
                iArr[FilterGroup.Ads.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FilterGroup.Privacy.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FilterGroup.Social.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FilterGroup.Annoyances.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FilterGroup.Security.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FilterGroup.Language.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FilterGroup.Other.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FilterGroup.Custom.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            f39844a = iArr;
        }
    }

    @DrawableRes
    /* JADX INFO: renamed from: a */
    public static final int m38039a(FilterGroup filterGroup) {
        Intrinsics3.m34267g(filterGroup, "<this>");
        switch (a.f39844a[filterGroup.ordinal()]) {
            case 1:
                return C7989e.f27455f;
            case 2:
                return C7989e.f27443c2;
            case 3:
                return C7989e.f27345G2;
            case 4:
                return C7989e.f27426Z;
            case 5:
                return C7989e.f27480k;
            case 6:
                return C7989e.f27557z1;
            case 7:
                return C7989e.f27335E2;
            case 8:
                return C7989e.f27498n2;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @StringRes
    /* JADX INFO: renamed from: b */
    public static final int m38040b(FilterGroup filterGroup) {
        Intrinsics3.m34267g(filterGroup, "<this>");
        switch (a.f39844a[filterGroup.ordinal()]) {
            case 1:
                return C7996l.f30114l8;
            case 2:
                return C7996l.f30587w8;
            case 3:
                return C7996l.f28544A8;
            case 4:
                return C7996l.f30200n8;
            case 5:
                return C7996l.f30673y8;
            case 6:
                return C7996l.f30415s8;
            case 7:
                return C7996l.f30501u8;
            case 8:
                return C7996l.f30286p8;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @StringRes
    /* JADX INFO: renamed from: c */
    public static final int m38041c(FilterGroup filterGroup) {
        Intrinsics3.m34267g(filterGroup, "<this>");
        switch (a.f39844a[filterGroup.ordinal()]) {
            case 1:
                return C7996l.f30071k8;
            case 2:
                return C7996l.f30544v8;
            case 3:
                return C7996l.f30716z8;
            case 4:
                return C7996l.f30157m8;
            case 5:
                return C7996l.f30630x8;
            case 6:
                return C7996l.f30372r8;
            case 7:
                return C7996l.f30458t8;
            case 8:
                return C7996l.f30243o8;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @DrawableRes
    /* JADX INFO: renamed from: d */
    public static final int m38042d(FilterGroup filterGroup) {
        Intrinsics3.m34267g(filterGroup, "<this>");
        switch (a.f39844a[filterGroup.ordinal()]) {
            case 1:
                return C7989e.f27465h;
            case 2:
                return C7989e.f27448d2;
            case 3:
                return C7989e.f27355I2;
            case 4:
                return C7989e.f27436b0;
            case 5:
                return C7989e.f27505p;
            case 6:
                return C7989e.f27319B1;
            case 7:
                return C7989e.f27340F2;
            case 8:
                return C7989e.f27503o2;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }
}
