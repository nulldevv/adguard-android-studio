package p385k3;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: k3.a, reason: use source file name */
/* JADX INFO: compiled from: AndroidVersion.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\r\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0011\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0013\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0015\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\u0019\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\u001b\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0010R\u0011\u0010\u001d\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0011\u0010\u001f\u001a\u00020\u000e8G¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u0010¨\u0006 "}, m34209d2 = {"Lk3/a;", "", "<init>", "()V", "", "a", "()I", "currentCode", "", "b", "()Ljava/lang/String;", "currentName", "c", "currentNameInBrackets", "", DateTokenConverter.CONVERTER_KEY, "()Z", "isAndroidP", "f", "isAndroidR", "e", "isAndroidQOrNewer", "g", "isAndroidROrNewer", "h", "isAndroidSOrNewer", IntegerTokenConverter.CONVERTER_KEY, "isAndroidTOrNewer", "j", "isAndroidUOrNewer", "k", "isAndroidVOrNewer", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AndroidVersion {

    /* JADX INFO: renamed from: a */
    public static final AndroidVersion f36465a = new AndroidVersion();

    /* JADX INFO: renamed from: a */
    public final int m33744a() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX INFO: renamed from: b */
    public final String m33745b() {
        switch (m33744a()) {
            case 24:
                return "Android 7 Nougat";
            case 25:
                return "Android 7.1 Nougat";
            case 26:
                return "Android 8 Oreo";
            case 27:
                return "Android 8.1 Oreo";
            case 28:
                return "Android 9 Pie";
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS /* 29 */:
                return "Android 10 Quince Tart";
            case 30:
                return "Android 11 Red Velvet Cake";
            case ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT /* 31 */:
                return "Android 12 Snow Cone";
            case 32:
                return "Android 12.1 Snow Cone";
            case 33:
                return "Android 13 Tiramisu";
            case 34:
                return "Android 14 Upside Down Cake";
            case 35:
                return "Android 15 Vanilla Ice Cream";
            case 36:
                return "Android 16 Baklava";
            default:
                return Build.VERSION.RELEASE + " (API " + m33744a() + ")";
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m33746c() {
        return "[" + m33745b() + "]";
    }

    /* JADX INFO: renamed from: d */
    public final boolean m33747d() {
        return m33744a() == 28;
    }

    @ChecksSdkIntAtLeast(api = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_HORIZONTAL_BIAS)
    /* JADX INFO: renamed from: e */
    public final boolean m33748e() {
        return m33744a() >= 29;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m33749f() {
        return m33744a() == 30;
    }

    @ChecksSdkIntAtLeast(api = 30)
    /* JADX INFO: renamed from: g */
    public final boolean m33750g() {
        return m33744a() >= 30;
    }

    @ChecksSdkIntAtLeast(api = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_WIDTH_DEFAULT)
    /* JADX INFO: renamed from: h */
    public final boolean m33751h() {
        return m33744a() >= 31;
    }

    @ChecksSdkIntAtLeast(api = 33)
    /* JADX INFO: renamed from: i */
    public final boolean m33752i() {
        return m33744a() >= 33;
    }

    @ChecksSdkIntAtLeast(api = 34)
    /* JADX INFO: renamed from: j */
    public final boolean m33753j() {
        return m33744a() >= 34;
    }

    @ChecksSdkIntAtLeast(api = 35)
    /* JADX INFO: renamed from: k */
    public final boolean m33754k() {
        return m33744a() >= 35;
    }
}
