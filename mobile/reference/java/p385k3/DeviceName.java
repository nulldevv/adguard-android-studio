package p385k3;

import android.os.Build;
import android.util.Pair;
import java.util.HashMap;
import java.util.List;
import p139N8.Strings2;
import p323e7.Tuples3;
import p334f7.Collections4;
import p334f7.Maps2;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: k3.b, reason: use source file name */
/* JADX INFO: compiled from: DeviceName.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m34209d2 = {"Lk3/b;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "NEXUS_6P", "NEXUS_5X", "NEXUS_9", "PIXEL", "PIXEL_C", "PIXEL_XL", "ONE_PLUS_2", "ONE_PLUS_3", "Zenfone_2", "Zenfone_5", "Zenfone_6", "OTHER", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public enum DeviceName {
    NEXUS_6P,
    NEXUS_5X,
    NEXUS_9,
    PIXEL,
    PIXEL_C,
    PIXEL_XL,
    ONE_PLUS_2,
    ONE_PLUS_3,
    Zenfone_2,
    Zenfone_5,
    Zenfone_6,
    OTHER;

    private static DeviceName currentDevice;
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> problematicManufacturers = Collections4.m28627p("oneplus", "samsung", "huawei", "xiaomi", "meizu", "asus", "wiko", "oppo");
    private static final HashMap<String, List<String>> problematicManufacturersWithPowerSavers = Maps2.m28280j(Tuples3.m27680a("nokia", Collections4.m28627p("com.evenwell.powersaving.g3", "com.evenwell.emm")));
    private static final HashMap<String, Pair<String, List<String>>> problematicManufacturersWithModels = Maps2.m28280j(Tuples3.m27680a("nokia", new Pair("00WW_3_180", Collections4.m28627p("TA-1049", "TA-1061", "TA-1063", "TA-1075", "TA-1081", "TA-1088"))));

    /* JADX INFO: renamed from: k3.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceName.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\r\u001a\u00020\n8F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0080\u0001\u0010\u0015\u001an\u0012\u0004\u0012\u00020\n\u0012,\u0012*\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\n0\n\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\n \u0013*\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e0\u000e0\u00120\u0011j6\u0012\u0004\u0012\u00020\n\u0012,\u0012*\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\n0\n\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\n \u0013*\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u000e0\u000e0\u0012`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R<\u0010\u0017\u001a*\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e0\u0011j\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u000e`\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"Lk3/b$a;", "", "<init>", "()V", "", "c", "()Z", "isXiaomi", "b", "isInfinix", "", "a", "()Ljava/lang/String;", "deviceInformation", "", "problematicManufacturers", "Ljava/util/List;", "Ljava/util/HashMap;", "Landroid/util/Pair;", "kotlin.jvm.PlatformType", "Lkotlin/collections/HashMap;", "problematicManufacturersWithModels", "Ljava/util/HashMap;", "problematicManufacturersWithPowerSavers", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final String m33755a() {
            return "manufacturer=" + Build.MANUFACTURER + " model=" + Build.MODEL + " brand=" + Build.BRAND + " version=" + Build.VERSION.RELEASE + " security_patch=" + Build.VERSION.SECURITY_PATCH;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m33756b() {
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics3.m34266f(MANUFACTURER, "MANUFACTURER");
            return Strings2.m9014N(MANUFACTURER, "infinix", true);
        }

        /* JADX INFO: renamed from: c */
        public final boolean m33757c() {
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics3.m34266f(MANUFACTURER, "MANUFACTURER");
            return Strings2.m9014N(MANUFACTURER, "xiaomi", true);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static EnumEntries<DeviceName> getEntries() {
        return $ENTRIES;
    }
}
