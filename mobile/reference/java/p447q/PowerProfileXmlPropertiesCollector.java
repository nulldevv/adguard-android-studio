package p447q;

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
import kotlin.Logger2;
import kotlin.LoggerFactory;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p139N8.StringNumberConversionsJVM2;
import p139N8.StringsJVM;
import p323e7.Tuples;
import p323e7.Unit;
import p466r7.AutoCloseableJVM;
import p510v7.MathJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: q.c, reason: use source file name */
/* JADX INFO: compiled from: PowerProfileXmlPropertiesCollector.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0011\n\u0002\u0010\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b*\u0018\u0000 &2\u00020\u0001:\u000224B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ;\u0010\u0013\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0013\u0010\u0014J3\u0010\u0016\u001a\u0016\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e\u0018\u00010\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J-\u0010\u001a\u001a\u00020\b*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\u001c\u001a\u00020\b*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\u00152\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ5\u0010\u001e\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJC\u0010\"\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\"\u0010#J5\u0010&\u001a\u00020\u000f*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\u0006\u0010$\u001a\u00020\r2\u0006\u0010%\u001a\u00020\u0004H\u0002¢\u0006\u0004\b&\u0010'J+\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\fH\u0002¢\u0006\u0004\b(\u0010)J5\u0010-\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u00042\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010+\u001a\u00020\r2\u0006\u0010,\u001a\u00020\rH\u0002¢\u0006\u0004\b-\u0010.J;\u00100\u001a\u00020\u0004*\u0014\u0012\u0004\u0012\u00020\r\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000e2\u0006\u0010/\u001a\u00020\u0004H\u0002¢\u0006\u0004\b0\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u00107R\u0016\u0010;\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u00107R\u0016\u0010<\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u00107R\u0014\u0010>\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b2\u0010=R\u0014\u0010?\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b4\u0010=R\u0014\u0010@\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b9\u0010=R\u0014\u0010A\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b6\u0010=¨\u0006B"}, m34209d2 = {"Lq/c;", "Lq/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "powerProfileId", "<init>", "(Landroid/content/Context;I)V", "Le7/E;", "l", "()V", "p", "", "", "", "", "Lq/c$b;", "cpuClusters", "defaultValue", IntegerTokenConverter.CONVERTER_KEY, "(Ljava/util/Map;[Lq/c$b;D)D", "", "o", "(Landroid/content/Context;I)Ljava/util/Map;", "Lorg/xmlpull/v1/XmlPullParser;", "parser", "m", "(Ljava/util/Map;Lorg/xmlpull/v1/XmlPullParser;)V", "n", "propertyName", "f", "(Ljava/util/Map;Ljava/lang/String;D)D", "cluster", "step", "h", "(Ljava/util/Map;[Lq/c$b;II)D", "type", "level", "g", "(Ljava/util/Map;Ljava/lang/String;I)D", "k", "(Ljava/util/Map;)[Lq/c$b;", "array", "powerPrefix", "speedPrefix", "e", "(I[Ljava/lang/Double;Ljava/lang/String;Ljava/lang/String;)Lq/c$b;", "index", "j", "(Ljava/util/Map;[Lq/c$b;I)I", "a", "Landroid/content/Context;", "b", "I", "c", "D", "parsedBatteryCapacity", DateTokenConverter.CONVERTER_KEY, "parsedCpuActive", "parsedRadioActive", "parsedWifiActive", "()D", "batteryCapacity", "cpuActive", "radioActive", "wifiActive", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PowerProfileXmlPropertiesCollector implements PowerProfilePropertiesCollector {

    /* JADX INFO: renamed from: h */
    public static final Logger2 f39168h = LoggerFactory.f756a.m1215b(Reflection.m34216b(PowerProfilePropertiesCollector.class));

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

    /* JADX INFO: renamed from: q.c$b */
    /* JADX INFO: compiled from: PowerProfileXmlPropertiesCollector.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\n\u001a\u0004\b\t\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lq/c$b;", "", "", "timeKey", "powerKey", "", "numCpus", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "a", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "c", "I", "getNumCpus", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String timeKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String powerKey;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int numCpus;

        public b(String timeKey, String powerKey, int i10) {
            Intrinsics3.m34267g(timeKey, "timeKey");
            Intrinsics3.m34267g(powerKey, "powerKey");
            this.timeKey = timeKey;
            this.powerKey = powerKey;
            this.numCpus = i10;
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

    public PowerProfileXmlPropertiesCollector(Context context, int i10) {
        Intrinsics3.m34267g(context, "context");
        this.context = context;
        this.powerProfileId = i10;
        m37324l();
    }

    @Override // p447q.PowerProfilePropertiesCollector
    /* JADX INFO: renamed from: a, reason: from getter */
    public double getParsedBatteryCapacity() {
        return this.parsedBatteryCapacity;
    }

    @Override // p447q.PowerProfilePropertiesCollector
    /* JADX INFO: renamed from: b, reason: from getter */
    public double getParsedCpuActive() {
        return this.parsedCpuActive;
    }

    @Override // p447q.PowerProfilePropertiesCollector
    /* JADX INFO: renamed from: c, reason: from getter */
    public double getParsedWifiActive() {
        return this.parsedWifiActive;
    }

    @Override // p447q.PowerProfilePropertiesCollector
    /* JADX INFO: renamed from: d, reason: from getter */
    public double getParsedRadioActive() {
        return this.parsedRadioActive;
    }

    /* JADX INFO: renamed from: e */
    public final b m37317e(int cluster, Double[] array, String powerPrefix, String speedPrefix) {
        return new b(speedPrefix + cluster, powerPrefix + cluster, MathJVM.m39426c(array[cluster].doubleValue()));
    }

    /* JADX INFO: renamed from: f */
    public final double m37318f(Map<String, Double[]> map, String str, double d10) {
        try {
            Double[] dArr = map.get(str);
            if (dArr == null) {
                return d10;
            }
            Double d11 = null;
            if (dArr.length == 0) {
                dArr = null;
            }
            if (dArr == null) {
                return d10;
            }
            Double d12 = dArr[0];
            double dDoubleValue = d12.doubleValue();
            if (dDoubleValue > 10.0d || StringsJVM.m8996x(str, "wifi.active", true) || StringsJVM.m8996x(str, "cpu.active", true)) {
                d11 = d12;
            } else {
                f39168h.info("Using default value for " + str + " instead of " + dDoubleValue);
            }
            return d11 != null ? d11.doubleValue() : d10;
        } catch (Exception e10) {
            f39168h.warn("Cannot execute getAveragePower(" + str + ")\n", e10);
            return d10;
        }
    }

    /* JADX INFO: renamed from: g */
    public final double m37319g(Map<String, Double[]> map, String str, int i10) {
        Double[] dArr = map.get(str);
        if (dArr == null || dArr.length == 0 || i10 < 0) {
            return 0.0d;
        }
        if (dArr.length == 1) {
            return dArr[0].doubleValue();
        }
        return dArr.length > i10 ? dArr[i10].doubleValue() : dArr[dArr.length - 1].doubleValue();
    }

    /* JADX INFO: renamed from: h */
    public final double m37320h(Map<String, Double[]> map, b[] bVarArr, int i10, int i11) {
        if (i10 < 0 || i10 >= bVarArr.length) {
            return 0.0d;
        }
        return m37319g(map, bVarArr[i10].getPowerKey(), i11);
    }

    /* JADX INFO: renamed from: i */
    public final double m37321i(Map<String, Double[]> map, b[] bVarArr, double d10) {
        try {
            int iM37322j = m37322j(map, bVarArr, 0);
            int iM39427d = 1;
            if (iM37322j != 1) {
                iM39427d = MathJVM.m39427d((iM37322j * 1.0f) / 2);
            }
            double dM37320h = m37320h(map, bVarArr, 0, iM39427d);
            return dM37320h <= 0.0d ? d10 : dM37320h;
        } catch (Exception e10) {
            f39168h.warn("Cannot get cpu.active value\n", e10);
            return d10;
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m37322j(Map<String, Double[]> map, b[] bVarArr, int i10) {
        Double[] dArr = map.get(bVarArr[i10].getTimeKey());
        if (dArr == null) {
            return 1;
        }
        int length = dArr.length;
        f39168h.debug("getNumSpeedStepsInCpuCluster: " + length);
        return length;
    }

    /* JADX INFO: renamed from: k */
    public final b[] m37323k(Map<String, Double[]> map) {
        Tuples tuples = map.keySet().contains("cpu.speeds.cluster") ? new Tuples("cpu.active.cluster", "cpu.speeds.cluster") : new Tuples("cpu.core_power.cluster", "cpu.core_speeds.cluster");
        String str = (String) tuples.m27664a();
        String str2 = (String) tuples.m27665b();
        Double[] dArr = map.get("cpu.clusters.cores");
        if (dArr != null) {
            if (dArr.length == 0) {
                dArr = null;
            }
            if (dArr != null) {
                int length = dArr.length;
                b[] bVarArr = new b[length];
                for (int i10 = 0; i10 < length; i10++) {
                    bVarArr[i10] = m37317e(i10, dArr, str, str2);
                }
                return bVarArr;
            }
        }
        return new b[]{new b("cpu.speeds", "cpu.active", 1)};
    }

    /* JADX INFO: renamed from: l */
    public final void m37324l() {
        double dM37318f;
        double d10;
        double dM37318f2;
        Logger2 logger2 = f39168h;
        logger2.info("Initializing PowerProfileXmlHandler");
        Map<String, Double[]> mapM37327o = m37327o(this.context, this.powerProfileId);
        if (mapM37327o == null) {
            m37328p();
            return;
        }
        if (!mapM37327o.containsKey("battery.capacity")) {
            m37328p();
            return;
        }
        this.parsedBatteryCapacity = m37318f(mapM37327o, "battery.capacity", 2000.0d);
        this.parsedRadioActive = m37318f(mapM37327o, "radio.active", 300.0d);
        if (mapM37327o.containsKey("wifi.active")) {
            dM37318f = m37318f(mapM37327o, "wifi.active", 31.0d);
        } else {
            dM37318f = (m37318f(mapM37327o, "wifi.controller.rx", 31.0d) * 0.9d) + (m37318f(mapM37327o, "wifi.controller.tx", 31.0d) * 0.1d);
        }
        this.parsedWifiActive = dM37318f;
        double dM37318f3 = m37318f(mapM37327o, "cpu.suspend", 0.0d);
        double dM37318f4 = m37318f(mapM37327o, "cpu.active", 0.0d);
        if (!mapM37327o.containsKey("cpu.active.cluster0")) {
            if (mapM37327o.containsKey("cpu.core_power.cluster0")) {
                dM37318f2 = m37318f(mapM37327o, "cpu.core_power.cluster0", 0.0d);
            } else {
                double d11 = dM37318f3 + dM37318f4;
                d10 = d11 <= 1.0d ? 100.0d : d11;
            }
            double dM37321i = m37321i(mapM37327o, m37323k(mapM37327o), d10);
            this.parsedCpuActive = dM37321i;
            logger2.info("battery.capacity=" + this.parsedBatteryCapacity + " cpu.active=" + dM37321i + " wifi.active=" + this.parsedWifiActive + " radio.active=" + this.parsedRadioActive);
        }
        dM37318f2 = m37318f(mapM37327o, "cpu.active.cluster0", 0.0d);
        d10 = dM37318f2 + dM37318f3 + dM37318f4;
        double dM37321i2 = m37321i(mapM37327o, m37323k(mapM37327o), d10);
        this.parsedCpuActive = dM37321i2;
        logger2.info("battery.capacity=" + this.parsedBatteryCapacity + " cpu.active=" + dM37321i2 + " wifi.active=" + this.parsedWifiActive + " radio.active=" + this.parsedRadioActive);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: m */
    public final void m37325m(Map<String, Double[]> map, XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        double dDoubleValue;
        ArrayList arrayList = new ArrayList();
        String attributeValue = xmlPullParser.getAttributeValue(null, Action.NAME_ATTRIBUTE);
        xmlPullParser.next();
        while (StringsJVM.m8996x(xmlPullParser.getName(), "value", true)) {
            if (xmlPullParser.getEventType() != 2) {
                xmlPullParser.next();
            } else {
                if (xmlPullParser.next() == 4) {
                    String text = xmlPullParser.getText();
                    Intrinsics3.m34264d(text);
                    Double dM8971j = StringNumberConversionsJVM2.m8971j(text);
                    if (dM8971j != null) {
                        dDoubleValue = dM8971j.doubleValue();
                    } else {
                        f39168h.info("Unexpected power profile value for " + attributeValue + ": " + text);
                        dDoubleValue = -1.0d;
                    }
                    arrayList.add(Double.valueOf(dDoubleValue));
                }
                xmlPullParser.next();
            }
        }
        xmlPullParser.require(3, "", "array");
        Intrinsics3.m34264d(attributeValue);
        map.put(attributeValue, arrayList.toArray(new Double[0]));
    }

    /* JADX INFO: renamed from: n */
    public final void m37326n(Map<String, Double[]> map, XmlPullParser xmlPullParser) {
        double dDoubleValue;
        String attributeValue = xmlPullParser.getAttributeValue(null, Action.NAME_ATTRIBUTE);
        if (xmlPullParser.next() == 4) {
            String text = xmlPullParser.getText();
            Intrinsics3.m34264d(text);
            Double dM8971j = StringNumberConversionsJVM2.m8971j(text);
            if (dM8971j != null) {
                dDoubleValue = dM8971j.doubleValue();
            } else {
                f39168h.info("Unexpected power profile value for " + attributeValue + ": " + text);
                dDoubleValue = -1.0d;
            }
            Intrinsics3.m34264d(attributeValue);
            map.put(attributeValue, new Double[]{Double.valueOf(dDoubleValue)});
        }
    }

    /* JADX INFO: renamed from: o */
    public final Map<String, Double[]> m37327o(Context context, int powerProfileId) {
        try {
            HashMap map = new HashMap();
            XmlResourceParser xml = context.getResources().getXml(powerProfileId);
            try {
                if (powerProfileId <= 0) {
                    f39168h.info("Power profile resource was not found");
                    AutoCloseableJVM.m37778a(xml, null);
                } else {
                    while (xml.next() != 1) {
                        if (xml.getEventType() == 2) {
                            String name = xml.getName();
                            if (name == null) {
                                break;
                            }
                            Intrinsics3.m34264d(name);
                            if (Intrinsics3.m34262b(name, "item")) {
                                Intrinsics3.m34264d(xml);
                                m37326n(map, xml);
                            } else if (Intrinsics3.m34262b(name, "array")) {
                                Intrinsics3.m34264d(xml);
                                m37325m(map, xml);
                            }
                        }
                    }
                    Unit unit = Unit.f31232a;
                    AutoCloseableJVM.m37778a(xml, null);
                }
                return map;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AutoCloseableJVM.m37778a(xml, th);
                    throw th2;
                }
            }
        } catch (Exception e10) {
            f39168h.info("Exception while parsing xml \n", e10);
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    public final void m37328p() {
        this.parsedBatteryCapacity = 2000.0d;
        this.parsedRadioActive = 300.0d;
        this.parsedWifiActive = 31.0d;
        this.parsedCpuActive = 100.0d;
    }
}
