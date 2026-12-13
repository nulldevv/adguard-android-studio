package p570o2;

import androidx.annotation.StringRes;
import com.adguard.android.storage.AutoUpdatePeriod;
import com.adguard.android.storage.UpdateChannel;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: o2.P0, reason: use source file name */
/* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0002*\u00020\u0006H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/storage/UpdateChannel;", "channel", "", "c", "(Lcom/adguard/android/storage/UpdateChannel;)I", "b", "Lcom/adguard/android/storage/AutoUpdatePeriod;", "a", "(Lcom/adguard/android/storage/AutoUpdatePeriod;)I", "base_mobileRelease"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class UpdatesSettingsCatalog2 {

    /* JADX INFO: renamed from: o2.P0$a */
    /* JADX INFO: compiled from: UpdatesSettingsCatalog.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37989a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f37990b;

        static {
            int[] iArr = new int[UpdateChannel.values().length];
            try {
                iArr[UpdateChannel.Release.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UpdateChannel.Beta.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UpdateChannel.Nightly.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37989a = iArr;
            int[] iArr2 = new int[AutoUpdatePeriod.values().length];
            try {
                iArr2[AutoUpdatePeriod.Hour.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[AutoUpdatePeriod.ThreeHours.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[AutoUpdatePeriod.SixHours.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[AutoUpdatePeriod.TwelveHours.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[AutoUpdatePeriod.Day.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[AutoUpdatePeriod.TwoDays.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            f37990b = iArr2;
        }
    }

    @StringRes
    /* JADX INFO: renamed from: a */
    public static final int m35714a(AutoUpdatePeriod autoUpdatePeriod) {
        Intrinsics3.m34267g(autoUpdatePeriod, "<this>");
        switch (a.f37990b[autoUpdatePeriod.ordinal()]) {
            case 1:
                return C7996l.f28755F4;
            case 2:
                return C7996l.f28883I4;
            case 3:
                return C7996l.f28841H4;
            case 4:
                return C7996l.f28925J4;
            case 5:
                return C7996l.f28798G4;
            case 6:
                return C7996l.f28967K4;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @StringRes
    /* JADX INFO: renamed from: b */
    public static final int m35715b(UpdateChannel channel) {
        Intrinsics3.m34267g(channel, "channel");
        int i10 = a.f37989a[channel.ordinal()];
        if (i10 == 1) {
            return C7996l.f29345T4;
        }
        if (i10 == 2) {
            return C7996l.f29261R4;
        }
        if (i10 == 3) {
            return C7996l.f29303S4;
        }
        throw new NoWhenBranchMatchedException();
    }

    @StringRes
    /* JADX INFO: renamed from: c */
    public static final int m35716c(UpdateChannel channel) {
        Intrinsics3.m34267g(channel, "channel");
        int i10 = a.f37989a[channel.ordinal()];
        if (i10 == 1) {
            return C7996l.f29471W4;
        }
        if (i10 == 2) {
            return C7996l.f29219Q4;
        }
        if (i10 == 3) {
            return C7996l.f29429V4;
        }
        throw new NoWhenBranchMatchedException();
    }
}
