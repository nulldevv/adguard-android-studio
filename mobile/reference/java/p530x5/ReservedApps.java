package p530x5;

import androidx.core.view.InputDeviceCompat;
import androidx.core.view.PointerIconCompat;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.HashMap;
import java.util.Map;
import p323e7.Tuples3;
import p334f7.Maps2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: x5.q, reason: use source file name */
/* JADX INFO: compiled from: ReservedApps.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0011\u001a\u001e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u000fj\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0004`\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J+\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u0013*\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0016R \u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0019"}, m34209d2 = {"Lx5/q;", "", "<init>", "()V", "", "packageName", "", "a", "(Ljava/lang/String;)Z", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/String;)I", "uid", "c", "(I)Ljava/lang/String;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "b", "()Ljava/util/HashMap;", "", "e", "(Ljava/util/Map;)Ljava/util/Map;", "Ljava/util/Map;", "UIDS", "PACKAGES", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ReservedApps {

    /* JADX INFO: renamed from: a */
    public static final ReservedApps f41794a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Map<Integer, String> UIDS;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Map<String, Integer> PACKAGES;

    static {
        ReservedApps reservedApps = new ReservedApps();
        f41794a = reservedApps;
        HashMap<Integer, String> mapM39925b = reservedApps.m39925b();
        UIDS = mapM39925b;
        PACKAGES = reservedApps.m39928e(mapM39925b);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m39924a(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        return PACKAGES.containsKey(packageName);
    }

    /* JADX INFO: renamed from: b */
    public final HashMap<Integer, String> m39925b() {
        return Maps2.m28280j(Tuples3.m27680a(0, "root"), Tuples3.m27680a(1000, "system"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_CONTEXT_MENU), "radio"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_HAND), "bluetooth"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_HELP), "graphics"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_WAIT), "input"), Tuples3.m27680a(1005, "audio"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_CELL), "camera"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_CROSSHAIR), "log"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_TEXT), "compass"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_VERTICAL_TEXT), "mount"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_ALIAS), "wifi"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_COPY), "adb"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_NO_DROP), "install"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_ALL_SCROLL), "media"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW), "dhcp"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_VERTICAL_DOUBLE_ARROW), "external_storage"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_TOP_RIGHT_DIAGONAL_DOUBLE_ARROW), "vpn"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_TOP_LEFT_DIAGONAL_DOUBLE_ARROW), "keystore"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_ZOOM_IN), "usb_devices"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_ZOOM_OUT), "drm"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_GRAB), "available"), Tuples3.m27680a(Integer.valueOf(PointerIconCompat.TYPE_GRABBING), "gps"), Tuples3.m27680a(1022, "deprecated"), Tuples3.m27680a(1023, "internal_media_storage"), Tuples3.m27680a(1024, "mtp_usb"), Tuples3.m27680a(Integer.valueOf(InputDeviceCompat.SOURCE_GAMEPAD), "deprecated"), Tuples3.m27680a(1026, "drm_rpc"), Tuples3.m27680a(1027, "nfc"), Tuples3.m27680a(1028, "sdcard_r"), Tuples3.m27680a(1029, "clat"), Tuples3.m27680a(1030, "loop_radio"), Tuples3.m27680a(1031, "mediadrm"), Tuples3.m27680a(1032, "package_info"), Tuples3.m27680a(1033, "sdcard_pics"), Tuples3.m27680a(1034, "sdcard_av"), Tuples3.m27680a(1035, "sdcard_all"), Tuples3.m27680a(1036, "logd"), Tuples3.m27680a(1037, "shared_relro"), Tuples3.m27680a(1038, "dbus"), Tuples3.m27680a(1039, "tlsdate"), Tuples3.m27680a(1040, "mediaex"), Tuples3.m27680a(1041, "audioserver"), Tuples3.m27680a(1042, "metrics_coll"), Tuples3.m27680a(1043, "metricsd"), Tuples3.m27680a(1044, "webserv"), Tuples3.m27680a(1045, "debuggerd"), Tuples3.m27680a(1046, "mediacodec"), Tuples3.m27680a(1047, "cameraserver"), Tuples3.m27680a(1048, "firewall"), Tuples3.m27680a(1049, "trunks"), Tuples3.m27680a(1050, "nvram"), Tuples3.m27680a(1051, "dns"), Tuples3.m27680a(1052, "dns_tether"), Tuples3.m27680a(1053, "webview_zygote"), Tuples3.m27680a(1054, "vehicle_network"), Tuples3.m27680a(1055, "media_audio"), Tuples3.m27680a(1056, "media_video"), Tuples3.m27680a(1057, "media_image"), Tuples3.m27680a(1058, "tombstoned"), Tuples3.m27680a(1059, "media_obbx"), Tuples3.m27680a(1060, "ese"), Tuples3.m27680a(1061, "ota_update"), Tuples3.m27680a(1062, "automotive_evs"), Tuples3.m27680a(1063, "lowpan"), Tuples3.m27680a(1064, "hsm"), Tuples3.m27680a(1065, "reserved_disk"), Tuples3.m27680a(1066, "statsd"), Tuples3.m27680a(1067, "incidentd"), Tuples3.m27680a(1068, "secure_element"), Tuples3.m27680a(1069, "lmkd"), Tuples3.m27680a(1070, "llkd"), Tuples3.m27680a(1071, "iorapd"), Tuples3.m27680a(1072, "gpu_service"), Tuples3.m27680a(1073, "network_stack"), Tuples3.m27680a(1074, "gsid"), Tuples3.m27680a(1075, "fsverity_cert"), Tuples3.m27680a(1076, "cred_store"), Tuples3.m27680a(1077, "external_storage"), Tuples3.m27680a(1078, "ext_data_rw"), Tuples3.m27680a(1079, "ext_obb_rw"), Tuples3.m27680a(1080, "context_hub"), Tuples3.m27680a(1081, "virtualization_service"), Tuples3.m27680a(1082, "artd"), Tuples3.m27680a(1083, "uwb"), Tuples3.m27680a(1084, "thread_network"), Tuples3.m27680a(1085, "diced"), Tuples3.m27680a(1086, "dmesg"), Tuples3.m27680a(1087, "jc_weaver"), Tuples3.m27680a(1088, "jc_strongbox"), Tuples3.m27680a(1089, "jc_identitycred"), Tuples3.m27680a(1090, "sdk_sandbox"), Tuples3.m27680a(1091, "security_log_writer"), Tuples3.m27680a(1092, "prng_seeder"), Tuples3.m27680a(1093, "uprobe_stats"), Tuples3.m27680a(1094, "cros_ec"), Tuples3.m27680a(1095, "mmd"), Tuples3.m27680a(1096, "update_engine_log"), Tuples3.m27680a(2000, "shell"), Tuples3.m27680a(2001, "cache"), Tuples3.m27680a(2002, "diag"), Tuples3.m27680a(2900, "oem_reserved_start"), Tuples3.m27680a(2999, "oem_reserved_stop"), Tuples3.m27680a(3001, "net_bt_admin"), Tuples3.m27680a(3002, "net_bt"), Tuples3.m27680a(3003, "af_inet"), Tuples3.m27680a(3004, "net_raw"), Tuples3.m27680a(3005, "net_admin"), Tuples3.m27680a(3006, "net_bw_stats"), Tuples3.m27680a(3007, "net_bw_acct"), Tuples3.m27680a(3008, "net_bt_stack"), Tuples3.m27680a(3009, "readproc"), Tuples3.m27680a(3010, "wakelock"), Tuples3.m27680a(3011, "uhid"), Tuples3.m27680a(3012, "read_trace_fs"), Tuples3.m27680a(3013, "virtual_machine"), Tuples3.m27680a(Integer.valueOf(Level.TRACE_INT), "oem_reserved_2_start"), Tuples3.m27680a(5999, "oem_reserved_2_stop"), Tuples3.m27680a(6000, "system_reserved_start"), Tuples3.m27680a(6499, "system_reserved_stop"), Tuples3.m27680a(6500, "odm_reserved_start"), Tuples3.m27680a(6999, "odm_reserved_stop"), Tuples3.m27680a(7000, "product_reserved_start"), Tuples3.m27680a(7499, "product_reserved_stop"), Tuples3.m27680a(7500, "system_ext_reserved_start"), Tuples3.m27680a(7999, "system_ext_reserved_stop"));
    }

    /* JADX INFO: renamed from: c */
    public final String m39926c(int uid) {
        return UIDS.get(Integer.valueOf(uid));
    }

    /* JADX INFO: renamed from: d */
    public final int m39927d(String packageName) {
        Intrinsics3.m34267g(packageName, "packageName");
        Integer num = PACKAGES.get(packageName);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    /* JADX INFO: renamed from: e */
    public final Map<String, Integer> m39928e(Map<Integer, String> map) {
        HashMap map2 = new HashMap(map.size());
        for (Map.Entry<Integer, String> entry : map.entrySet()) {
            map2.put(entry.getValue(), Integer.valueOf(entry.getKey().intValue()));
        }
        return map2;
    }
}
