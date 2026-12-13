package p513w;

import android.os.Build;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Locale;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w.a, reason: use source file name */
/* JADX INFO: compiled from: DeviceManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0002\u0005\u0007B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\r\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\u0005\u0010\f¨\u0006\u000e"}, m34209d2 = {"Lw/a;", "", "<init>", "()V", "Lw/a$b;", "a", "Lw/a$b;", "b", "()Lw/a$b;", "deviceBrand", "Lw/a$a;", "Lw/a$a;", "()Lw/a$a;", "androidVersion", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DeviceManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final b deviceBrand;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final a androidVersion;

    /* JADX INFO: renamed from: w.a$a */
    /* JADX INFO: compiled from: DeviceManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m34209d2 = {"Lw/a$a;", "", "<init>", "(Ljava/lang/String;I)V", "Android_9", "Android_10", "Android_11", "Android_12", "Android_13", "Android_14", "Android_15", "Other", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum a {
        Android_9,
        Android_10,
        Android_11,
        Android_12,
        Android_13,
        Android_14,
        Android_15,
        Other;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: w.a$b */
    /* JADX INFO: compiled from: DeviceManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, m34209d2 = {"Lw/a$b;", "", "<init>", "(Ljava/lang/String;I)V", "Google", "Honor", "Huawei", "Motorola", "OnePlus", "Oppo", "Realme", "Samsung", "Sony", "Vivo", "Xiaomi", "Other", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum b {
        Google,
        Honor,
        Huawei,
        Motorola,
        OnePlus,
        Oppo,
        Realme,
        Samsung,
        Sony,
        Vivo,
        Xiaomi,
        Other;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:38:0x008d  */
    /* JADX WARN: Code duplicated, block: B:53:0x00bc  */
    public DeviceManager() {
        b bVar;
        a aVar;
        String BRAND = Build.BRAND;
        Intrinsics3.m34266f(BRAND, "BRAND");
        String lowerCase = BRAND.toLowerCase(Locale.ROOT);
        Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
        switch (lowerCase) {
            case "oneplus":
                bVar = b.OnePlus;
                break;
            case "google":
                bVar = b.Google;
                break;
            case "huawei":
                bVar = b.Huawei;
                break;
            case "realme":
                bVar = b.Realme;
                break;
            case "xiaomi":
                bVar = b.Xiaomi;
                break;
            case "motorola":
                bVar = b.Motorola;
                break;
            case "oppo":
                bVar = b.Oppo;
                break;
            case "poco":
                bVar = b.Xiaomi;
                break;
            case "sony":
                bVar = b.Sony;
                break;
            case "vivo":
                bVar = b.Vivo;
                break;
            case "honor":
                bVar = b.Honor;
                break;
            case "redmi":
                bVar = b.Xiaomi;
                break;
            case "samsung":
                bVar = b.Samsung;
                break;
            default:
                bVar = b.Other;
                break;
        }
        this.deviceBrand = bVar;
        switch (Build.VERSION.SDK_INT) {
            case 28:
                aVar = a.Android_9;
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                aVar = a.Android_10;
                break;
            case 30:
                aVar = a.Android_11;
                break;
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
            case 32:
                aVar = a.Android_12;
                break;
            case 33:
                aVar = a.Android_13;
                break;
            case 34:
                aVar = a.Android_14;
                break;
            case 35:
                aVar = a.Android_15;
                break;
            default:
                aVar = a.Other;
                break;
        }
        this.androidVersion = aVar;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final a getAndroidVersion() {
        return this.androidVersion;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final b getDeviceBrand() {
        return this.deviceBrand;
    }
}
