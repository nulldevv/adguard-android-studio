package p382n2;

import android.os.Build;
import android.util.Pair;
import java.util.HashMap;
import java.util.List;
import p197V7.Strings2;
import p376m6.Tuples3;
import p386n6.Collections5;
import p386n6.Maps2;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: n2.b, reason: use source file name */
/* JADX INFO: compiled from: DeviceName.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0011\b\u0086\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, m19802d2 = {"Ln2/b;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "a", "NEXUS_6P", "NEXUS_5X", "NEXUS_9", "PIXEL", "PIXEL_C", "PIXEL_XL", "ONE_PLUS_2", "ONE_PLUS_3", "Zenfone_2", "Zenfone_5", "Zenfone_6", "OTHER", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final List<String> problematicManufacturers = Collections5.m22328p("oneplus", "samsung", "huawei", "xiaomi", "meizu", "asus", "wiko", "oppo");
    private static final HashMap<String, List<String>> problematicManufacturersWithPowerSavers = Maps2.m21988j(Tuples3.m21624a("nokia", Collections5.m22328p("com.evenwell.powersaving.g3", "com.evenwell.emm")));
    private static final HashMap<String, Pair<String, List<String>>> problematicManufacturersWithModels = Maps2.m21988j(Tuples3.m21624a("nokia", new Pair("00WW_3_180", Collections5.m22328p("TA-1049", "TA-1061", "TA-1063", "TA-1075", "TA-1081", "TA-1088"))));

    /* JADX INFO: renamed from: n2.b$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DeviceName.kt */
    @Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0080\u0001\u0010\u0013\u001an\u0012\u0004\u0012\u00020\b\u0012,\u0012*\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\b0\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b \u0011*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\f0\u00100\u000fj6\u0012\u0004\u0012\u00020\b\u0012,\u0012*\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\b0\b\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\b \u0011*\n\u0012\u0004\u0012\u00020\b\u0018\u00010\f0\f0\u0010`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R<\u0010\u0015\u001a*\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f0\u000fj\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0014¨\u0006\u0016"}, m19802d2 = {"Ln2/b$a;", "", "<init>", "()V", "", "b", "()Z", "isInfinix", "", "a", "()Ljava/lang/String;", "deviceInformation", "", "problematicManufacturers", "Ljava/util/List;", "Ljava/util/HashMap;", "Landroid/util/Pair;", "kotlin.jvm.PlatformType", "Lkotlin/collections/HashMap;", "problematicManufacturersWithModels", "Ljava/util/HashMap;", "problematicManufacturersWithPowerSavers", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final String m21839a() {
            return "manufacturer=" + Build.MANUFACTURER + " model=" + Build.MODEL + " brand=" + Build.BRAND + " version=" + Build.VERSION.RELEASE + " security_patch=" + Build.VERSION.SECURITY_PATCH;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m21840b() {
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.m19858e(MANUFACTURER, "MANUFACTURER");
            return Strings2.m7160N(MANUFACTURER, "infinix", true);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static EnumEntries<DeviceName> getEntries() {
        return $ENTRIES;
    }
}
