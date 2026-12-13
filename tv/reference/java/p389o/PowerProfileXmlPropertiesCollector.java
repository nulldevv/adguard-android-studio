package p389o;

import android.content.Context;
import android.content.res.XmlResourceParser;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p034D6.MathJVM;
import p197V7.StringNumberConversionsJVM2;
import p197V7.StringsJVM;
import p376m6.Tuples;
import p376m6.Unit;
import p506z6.AutoCloseableJVM;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: o.c, reason: use source file name */
/* JADX INFO: compiled from: PowerProfileXmlPropertiesCollector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000 (2\u00020\u0001:\u0002-\u001eB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ;\u0010\u0013\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001a\u001a\u00020\b*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00020\b*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ5\u0010\u001e\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJC\u0010\"\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J5\u0010&\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J+\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\fH\u0002¢\u0006\u0004\b(\u0010)J5\u0010-\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010.J;\u00100\u001a\u00020\u0004*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010/\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u00102R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00103R\u0016\u00105\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00104R\u0016\u00106\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00104R\u0016\u00107\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u00104R\u0016\u00108\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00104¨\u00069"}, m19802d2 = {"Lo/c;", "Lo/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "powerProfileId", "<init>", "(Landroid/content/Context;I)V", "Lm6/E;", "h", "()V", "l", "", "", "", "", "Lo/c$b;", "cpuClusters", "defaultValue", "e", "(Ljava/util/Map;[Lo/c$b;D)D", "", "k", "(Landroid/content/Context;I)Ljava/util/Map;", "Lorg/xmlpull/v1/XmlPullParser;", "parser", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/Map;Lorg/xmlpull/v1/XmlPullParser;)V", "j", "propertyName", "b", "(Ljava/util/Map;Ljava/lang/String;D)D", "cluster", "step", DateTokenConverter.CONVERTER_KEY, "(Ljava/util/Map;[Lo/c$b;II)D", "type", "level", "c", "(Ljava/util/Map;Ljava/lang/String;I)D", "g", "(Ljava/util/Map;)[Lo/c$b;", "array", "powerPrefix", "speedPrefix", "a", "(I[Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lo/c$b;", "index", "f", "(Ljava/util/Map;[Lo/c$b;I)I", "Landroid/content/Context;", "I", "D", "parsedBatteryCapacity", "parsedCpuActive", "parsedRadioActive", "parsedWifiActive", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PowerProfileXmlPropertiesCollector implements PowerProfilePropertiesCollector {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f18903h = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PowerProfilePropertiesCollector.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final int powerProfileId;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public double parsedBatteryCapacity;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public double parsedCpuActive;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public double parsedRadioActive;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public double parsedWifiActive;

    /* JADX INFO: renamed from: o.c$b */
    /* JADX INFO: compiled from: PowerProfileXmlPropertiesCollector.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m19802d2 = {"Lo/c$b;", "", "", "timeKey", "powerKey", "", "numCpus", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "I", "getNumCpus", "()I", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String timeKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String powerKey;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int numCpus;

        public b(String timeKey, String powerKey, int i9) {
            Intrinsics.m19859f(timeKey, "timeKey");
            Intrinsics.m19859f(powerKey, "powerKey");
            this.timeKey = timeKey;
            this.powerKey = powerKey;
            this.numCpus = i9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getPowerKey() {
            return this.powerKey;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getTimeKey() {
            return this.timeKey;
        }
    }

    public PowerProfileXmlPropertiesCollector(Context context, int i9) {
        Intrinsics.m19859f(context, "context");
        this.context = context;
        this.powerProfileId = i9;
        m22433h();
    }

    /* JADX INFO: renamed from: a */
    public final b m22426a(int cluster, Double[] array, String powerPrefix, String speedPrefix) {
        return new b(speedPrefix + cluster, powerPrefix + cluster, MathJVM.m811c(array[cluster].doubleValue()));
    }

    /* JADX INFO: renamed from: b */
    public final double m22427b(Map<String, Double[]> map, String str, double d9) {
        try {
            Double[] dArr = map.get(str);
            if (dArr == null) {
                return d9;
            }
            Double d10 = null;
            if (dArr.length == 0) {
                dArr = null;
            }
            if (dArr == null) {
                return d9;
            }
            Double d11 = dArr[0];
            double dDoubleValue = d11.doubleValue();
            if (dDoubleValue > 10.0d || StringsJVM.m7142x(str, "wifi.active", true) || StringsJVM.m7142x(str, "cpu.active", true)) {
                d10 = d11;
            } else {
                f18903h.info("Using default value for " + str + " instead of " + dDoubleValue);
            }
            return d10 != null ? d10.doubleValue() : d9;
        } catch (Exception e9) {
            f18903h.warn("Cannot execute getAveragePower(" + str + ")\n", e9);
            return d9;
        }
    }

    /* JADX INFO: renamed from: c */
    public final double m22428c(Map<String, Double[]> map, String str, int i9) {
        Double[] dArr = map.get(str);
        if (dArr == null || dArr.length == 0 || i9 < 0) {
            return 0.0d;
        }
        if (dArr.length == 1) {
            return dArr[0].doubleValue();
        }
        return dArr.length > i9 ? dArr[i9].doubleValue() : dArr[dArr.length - 1].doubleValue();
    }

    /* JADX INFO: renamed from: d */
    public final double m22429d(Map<String, Double[]> map, b[] bVarArr, int i9, int i10) {
        if (i9 < 0 || i9 >= bVarArr.length) {
            return 0.0d;
        }
        return m22428c(map, bVarArr[i9].getPowerKey(), i10);
    }

    /* JADX INFO: renamed from: e */
    public final double m22430e(Map<String, Double[]> map, b[] bVarArr, double d9) {
        try {
            int iM22431f = m22431f(map, bVarArr, 0);
            int iM812d = 1;
            if (iM22431f != 1) {
                iM812d = MathJVM.m812d((iM22431f * 1.0f) / 2);
            }
            double dM22429d = m22429d(map, bVarArr, 0, iM812d);
            return dM22429d <= 0.0d ? d9 : dM22429d;
        } catch (Exception e9) {
            f18903h.warn("Cannot get cpu.active value\n", e9);
            return d9;
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m22431f(Map<String, Double[]> map, b[] bVarArr, int i9) {
        Double[] dArr = map.get(bVarArr[i9].getTimeKey());
        if (dArr == null) {
            return 1;
        }
        int length = dArr.length;
        f18903h.debug("getNumSpeedStepsInCpuCluster: " + length);
        return length;
    }

    /* JADX INFO: renamed from: g */
    public final b[] m22432g(Map<String, Double[]> map) {
        Tuples tuples = map.keySet().contains("cpu.speeds.cluster") ? new Tuples("cpu.active.cluster", "cpu.speeds.cluster") : new Tuples("cpu.core_power.cluster", "cpu.core_speeds.cluster");
        String str = (String) tuples.m21608a();
        String str2 = (String) tuples.m21609b();
        Double[] dArr = map.get("cpu.clusters.cores");
        if (dArr != null) {
            if (dArr.length == 0) {
                dArr = null;
            }
            if (dArr != null) {
                int length = dArr.length;
                b[] bVarArr = new b[length];
                for (int i9 = 0; i9 < length; i9++) {
                    bVarArr[i9] = m22426a(i9, dArr, str, str2);
                }
                return bVarArr;
            }
        }
        return new b[]{new b("cpu.speeds", "cpu.active", 1)};
    }

    /* JADX INFO: renamed from: h */
    public final void m22433h() {
        double dM22427b;
        double d9;
        double dM22427b2;
        Logger2 logger2 = f18903h;
        logger2.info("Initializing PowerProfileXmlHandler");
        Map<String, Double[]> mapM22436k = m22436k(this.context, this.powerProfileId);
        if (mapM22436k == null) {
            m22437l();
            return;
        }
        if (!mapM22436k.containsKey("battery.capacity")) {
            m22437l();
            return;
        }
        this.parsedBatteryCapacity = m22427b(mapM22436k, "battery.capacity", 2000.0d);
        this.parsedRadioActive = m22427b(mapM22436k, "radio.active", 300.0d);
        if (mapM22436k.containsKey("wifi.active")) {
            dM22427b = m22427b(mapM22436k, "wifi.active", 31.0d);
        } else {
            dM22427b = (m22427b(mapM22436k, "wifi.controller.rx", 31.0d) * 0.9d) + (m22427b(mapM22436k, "wifi.controller.tx", 31.0d) * 0.1d);
        }
        this.parsedWifiActive = dM22427b;
        double dM22427b3 = m22427b(mapM22436k, "cpu.suspend", 0.0d);
        double dM22427b4 = m22427b(mapM22436k, "cpu.active", 0.0d);
        if (!mapM22436k.containsKey("cpu.active.cluster0")) {
            if (mapM22436k.containsKey("cpu.core_power.cluster0")) {
                dM22427b2 = m22427b(mapM22436k, "cpu.core_power.cluster0", 0.0d);
            } else {
                double d10 = dM22427b3 + dM22427b4;
                d9 = d10 <= 1.0d ? 100.0d : d10;
            }
            double dM22430e = m22430e(mapM22436k, m22432g(mapM22436k), d9);
            this.parsedCpuActive = dM22430e;
            logger2.info("battery.capacity=" + this.parsedBatteryCapacity + " cpu.active=" + dM22430e + " wifi.active=" + this.parsedWifiActive + " radio.active=" + this.parsedRadioActive);
        }
        dM22427b2 = m22427b(mapM22436k, "cpu.active.cluster0", 0.0d);
        d9 = dM22427b2 + dM22427b3 + dM22427b4;
        double dM22430e2 = m22430e(mapM22436k, m22432g(mapM22436k), d9);
        this.parsedCpuActive = dM22430e2;
        logger2.info("battery.capacity=" + this.parsedBatteryCapacity + " cpu.active=" + dM22430e2 + " wifi.active=" + this.parsedWifiActive + " radio.active=" + this.parsedRadioActive);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    public final void m22434i(Map<String, Double[]> map, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        double dDoubleValue;
        ArrayList arrayList = new ArrayList();
        String attributeValue = xmlPullParser.getAttributeValue(null, Action.NAME_ATTRIBUTE);
        xmlPullParser.next();
        while (StringsJVM.m7142x(xmlPullParser.getName(), "value", true)) {
            if (xmlPullParser.getEventType() != 2) {
                xmlPullParser.next();
            } else {
                if (xmlPullParser.next() == 4) {
                    String text = xmlPullParser.getText();
                    Intrinsics.m19856c(text);
                    Double dM7117j = StringNumberConversionsJVM2.m7117j(text);
                    if (dM7117j != null) {
                        dDoubleValue = dM7117j.doubleValue();
                    } else {
                        f18903h.info("Unexpected power profile value for " + attributeValue + ": " + text);
                        dDoubleValue = -1.0d;
                    }
                    arrayList.add(Double.valueOf(dDoubleValue));
                }
                xmlPullParser.next();
            }
        }
        xmlPullParser.require(3, "", "array");
        Intrinsics.m19856c(attributeValue);
        map.put(attributeValue, arrayList.toArray(new Double[0]));
    }

    /* JADX INFO: renamed from: j */
    public final void m22435j(Map<String, Double[]> map, XmlPullParser xmlPullParser) {
        double dDoubleValue;
        String attributeValue = xmlPullParser.getAttributeValue(null, Action.NAME_ATTRIBUTE);
        if (xmlPullParser.next() == 4) {
            String text = xmlPullParser.getText();
            Intrinsics.m19856c(text);
            Double dM7117j = StringNumberConversionsJVM2.m7117j(text);
            if (dM7117j != null) {
                dDoubleValue = dM7117j.doubleValue();
            } else {
                f18903h.info("Unexpected power profile value for " + attributeValue + ": " + text);
                dDoubleValue = -1.0d;
            }
            Intrinsics.m19856c(attributeValue);
            map.put(attributeValue, new Double[]{Double.valueOf(dDoubleValue)});
        }
    }

    /* JADX INFO: renamed from: k */
    public final Map<String, Double[]> m22436k(Context context, int powerProfileId) {
        try {
            HashMap map = new HashMap();
            XmlResourceParser xml = context.getResources().getXml(powerProfileId);
            try {
                if (powerProfileId <= 0) {
                    f18903h.info("Power profile resource was not found");
                    AutoCloseableJVM.m26383a(xml, null);
                } else {
                    while (xml.next() != 1) {
                        if (xml.getEventType() == 2) {
                            String name = xml.getName();
                            if (name == null) {
                                break;
                            }
                            Intrinsics.m19856c(name);
                            if (Intrinsics.m19854a(name, "item")) {
                                Intrinsics.m19856c(xml);
                                m22435j(map, xml);
                            } else if (Intrinsics.m19854a(name, "array")) {
                                Intrinsics.m19856c(xml);
                                m22434i(map, xml);
                            }
                        }
                    }
                    Unit unit = Unit.f18551a;
                    AutoCloseableJVM.m26383a(xml, null);
                }
                return map;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m26383a(xml, th);
                    throw th2;
                }
            }
        } catch (Exception e9) {
            f18903h.info("Exception while parsing xml \n", e9);
            return null;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m22437l() {
        this.parsedBatteryCapacity = 2000.0d;
        this.parsedRadioActive = 300.0d;
        this.parsedWifiActive = 31.0d;
        this.parsedCpuActive = 100.0d;
    }
}
