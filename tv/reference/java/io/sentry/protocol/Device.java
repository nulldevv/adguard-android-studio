package io.sentry.protocol;

import androidx.browser.customtabs.CustomTabsCallback;
import ch.qos.logback.core.joran.action.Action;
import io.sentry.ILogger;
import io.sentry.JsonDeserializer2;
import io.sentry.JsonSerializable3;
import io.sentry.ObjectReader2;
import io.sentry.ObjectWriter2;
import io.sentry.util.CollectionUtils;
import io.sentry.util.Objects;
import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: io.sentry.protocol.e, reason: use source file name */
/* JADX INFO: compiled from: Device.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Device implements JsonSerializable3 {

    /* JADX INFO: renamed from: A */
    public Long f15632A;

    /* JADX INFO: renamed from: B */
    public Integer f15633B;

    /* JADX INFO: renamed from: C */
    public Integer f15634C;

    /* JADX INFO: renamed from: D */
    public Float f15635D;

    /* JADX INFO: renamed from: E */
    public Integer f15636E;

    /* JADX INFO: renamed from: F */
    public Date f15637F;

    /* JADX INFO: renamed from: G */
    public TimeZone f15638G;

    /* JADX INFO: renamed from: H */
    public String f15639H;

    /* JADX INFO: renamed from: I */
    @Deprecated
    public String f15640I;

    /* JADX INFO: renamed from: J */
    public String f15641J;

    /* JADX INFO: renamed from: K */
    public String f15642K;

    /* JADX INFO: renamed from: L */
    public Float f15643L;

    /* JADX INFO: renamed from: M */
    public Integer f15644M;

    /* JADX INFO: renamed from: N */
    public Double f15645N;

    /* JADX INFO: renamed from: O */
    public String f15646O;

    /* JADX INFO: renamed from: P */
    public Map<String, Object> f15647P;

    /* JADX INFO: renamed from: e */
    public String f15648e;

    /* JADX INFO: renamed from: i */
    public String f15649i;

    /* JADX INFO: renamed from: j */
    public String f15650j;

    /* JADX INFO: renamed from: k */
    public String f15651k;

    /* JADX INFO: renamed from: l */
    public String f15652l;

    /* JADX INFO: renamed from: m */
    public String f15653m;

    /* JADX INFO: renamed from: n */
    public String[] f15654n;

    /* JADX INFO: renamed from: o */
    public Float f15655o;

    /* JADX INFO: renamed from: p */
    public Boolean f15656p;

    /* JADX INFO: renamed from: q */
    public Boolean f15657q;

    /* JADX INFO: renamed from: r */
    public b f15658r;

    /* JADX INFO: renamed from: s */
    public Boolean f15659s;

    /* JADX INFO: renamed from: t */
    public Long f15660t;

    /* JADX INFO: renamed from: u */
    public Long f15661u;

    /* JADX INFO: renamed from: v */
    public Long f15662v;

    /* JADX INFO: renamed from: w */
    public Boolean f15663w;

    /* JADX INFO: renamed from: x */
    public Long f15664x;

    /* JADX INFO: renamed from: y */
    public Long f15665y;

    /* JADX INFO: renamed from: z */
    public Long f15666z;

    /* JADX INFO: renamed from: io.sentry.protocol.e$a */
    /* JADX INFO: compiled from: Device.java */
    public static final class a implements JsonDeserializer2<Device> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Device mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo16110l();
            Device device = new Device();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo16104Z = objectReader2.mo16104Z();
                strMo16104Z.hashCode();
                switch (strMo16104Z) {
                    case "timezone":
                        device.f15638G = objectReader2.mo16097L(iLogger);
                        break;
                    case "boot_time":
                        if (objectReader2.peek() != JsonToken2.STRING) {
                            break;
                        } else {
                            device.f15637F = objectReader2.mo16105d0(iLogger);
                            break;
                        }
                        break;
                    case "simulator":
                        device.f15659s = objectReader2.mo16108i0();
                        break;
                    case "manufacturer":
                        device.f15649i = objectReader2.mo16100P();
                        break;
                    case "language":
                        device.f15640I = objectReader2.mo16100P();
                        break;
                    case "processor_count":
                        device.f15644M = objectReader2.mo16117y();
                        break;
                    case "orientation":
                        device.f15658r = (b) objectReader2.mo16112p0(iLogger, new b.a());
                        break;
                    case "battery_temperature":
                        device.f15643L = objectReader2.mo16111n0();
                        break;
                    case "family":
                        device.f15651k = objectReader2.mo16100P();
                        break;
                    case "locale":
                        device.f15641J = objectReader2.mo16100P();
                        break;
                    case "online":
                        device.f15657q = objectReader2.mo16108i0();
                        break;
                    case "battery_level":
                        device.f15655o = objectReader2.mo16111n0();
                        break;
                    case "model_id":
                        device.f15653m = objectReader2.mo16100P();
                        break;
                    case "screen_density":
                        device.f15635D = objectReader2.mo16111n0();
                        break;
                    case "screen_dpi":
                        device.f15636E = objectReader2.mo16117y();
                        break;
                    case "free_memory":
                        device.f15661u = objectReader2.mo16096D();
                        break;
                    case "id":
                        device.f15639H = objectReader2.mo16100P();
                        break;
                    case "name":
                        device.f15648e = objectReader2.mo16100P();
                        break;
                    case "low_memory":
                        device.f15663w = objectReader2.mo16108i0();
                        break;
                    case "archs":
                        List list = (List) objectReader2.mo16115w0();
                        if (list == null) {
                            break;
                        } else {
                            String[] strArr = new String[list.size()];
                            list.toArray(strArr);
                            device.f15654n = strArr;
                            break;
                        }
                        break;
                    case "brand":
                        device.f15650j = objectReader2.mo16100P();
                        break;
                    case "model":
                        device.f15652l = objectReader2.mo16100P();
                        break;
                    case "cpu_description":
                        device.f15646O = objectReader2.mo16100P();
                        break;
                    case "processor_frequency":
                        device.f15645N = objectReader2.mo16103Y();
                        break;
                    case "connection_type":
                        device.f15642K = objectReader2.mo16100P();
                        break;
                    case "screen_width_pixels":
                        device.f15633B = objectReader2.mo16117y();
                        break;
                    case "external_storage_size":
                        device.f15666z = objectReader2.mo16096D();
                        break;
                    case "storage_size":
                        device.f15664x = objectReader2.mo16096D();
                        break;
                    case "usable_memory":
                        device.f15662v = objectReader2.mo16096D();
                        break;
                    case "memory_size":
                        device.f15660t = objectReader2.mo16096D();
                        break;
                    case "charging":
                        device.f15656p = objectReader2.mo16108i0();
                        break;
                    case "external_free_storage":
                        device.f15632A = objectReader2.mo16096D();
                        break;
                    case "free_storage":
                        device.f15665y = objectReader2.mo16096D();
                        break;
                    case "screen_height_pixels":
                        device.f15634C = objectReader2.mo16117y();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo16102V(iLogger, concurrentHashMap, strMo16104Z);
                        break;
                }
            }
            device.m17891s0(concurrentHashMap);
            objectReader2.mo16109j();
            return device;
        }
    }

    /* JADX INFO: renamed from: io.sentry.protocol.e$b */
    /* JADX INFO: compiled from: Device.java */
    public enum b implements JsonSerializable3 {
        PORTRAIT,
        LANDSCAPE;

        /* JADX INFO: renamed from: io.sentry.protocol.e$b$a */
        /* JADX INFO: compiled from: Device.java */
        public static final class a implements JsonDeserializer2<b> {
            @Override // io.sentry.JsonDeserializer2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo15893a(ObjectReader2 objectReader2, ILogger iLogger) {
                return b.valueOf(objectReader2.mo16113q().toUpperCase(Locale.ROOT));
            }
        }

        @Override // io.sentry.JsonSerializable3
        public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo16122c(toString().toLowerCase(Locale.ROOT));
        }
    }

    public Device() {
    }

    /* JADX INFO: renamed from: I */
    public String m17855I() {
        return this.f15642K;
    }

    /* JADX INFO: renamed from: J */
    public String m17856J() {
        return this.f15639H;
    }

    /* JADX INFO: renamed from: K */
    public String m17857K() {
        return this.f15640I;
    }

    /* JADX INFO: renamed from: L */
    public String m17858L() {
        return this.f15641J;
    }

    /* JADX INFO: renamed from: M */
    public void m17859M(String[] strArr) {
        this.f15654n = strArr;
    }

    /* JADX INFO: renamed from: N */
    public void m17860N(Float f9) {
        this.f15655o = f9;
    }

    /* JADX INFO: renamed from: O */
    public void m17861O(Float f9) {
        this.f15643L = f9;
    }

    /* JADX INFO: renamed from: P */
    public void m17862P(Date date) {
        this.f15637F = date;
    }

    /* JADX INFO: renamed from: Q */
    public void m17863Q(String str) {
        this.f15650j = str;
    }

    /* JADX INFO: renamed from: R */
    public void m17864R(Boolean bool) {
        this.f15656p = bool;
    }

    /* JADX INFO: renamed from: S */
    public void m17865S(String str) {
        this.f15642K = str;
    }

    /* JADX INFO: renamed from: T */
    public void m17866T(Long l9) {
        this.f15632A = l9;
    }

    /* JADX INFO: renamed from: U */
    public void m17867U(Long l9) {
        this.f15666z = l9;
    }

    /* JADX INFO: renamed from: V */
    public void m17868V(String str) {
        this.f15651k = str;
    }

    /* JADX INFO: renamed from: W */
    public void m17869W(Long l9) {
        this.f15661u = l9;
    }

    /* JADX INFO: renamed from: X */
    public void m17870X(Long l9) {
        this.f15665y = l9;
    }

    /* JADX INFO: renamed from: Y */
    public void m17871Y(String str) {
        this.f15639H = str;
    }

    /* JADX INFO: renamed from: Z */
    public void m17872Z(String str) {
        this.f15640I = str;
    }

    /* JADX INFO: renamed from: a0 */
    public void m17873a0(String str) {
        this.f15641J = str;
    }

    /* JADX INFO: renamed from: b0 */
    public void m17874b0(Boolean bool) {
        this.f15663w = bool;
    }

    /* JADX INFO: renamed from: c0 */
    public void m17875c0(String str) {
        this.f15649i = str;
    }

    /* JADX INFO: renamed from: d0 */
    public void m17876d0(Long l9) {
        this.f15660t = l9;
    }

    /* JADX INFO: renamed from: e0 */
    public void m17877e0(String str) {
        this.f15652l = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Device.class != obj.getClass()) {
            return false;
        }
        Device device = (Device) obj;
        return Objects.m18572a(this.f15648e, device.f15648e) && Objects.m18572a(this.f15649i, device.f15649i) && Objects.m18572a(this.f15650j, device.f15650j) && Objects.m18572a(this.f15651k, device.f15651k) && Objects.m18572a(this.f15652l, device.f15652l) && Objects.m18572a(this.f15653m, device.f15653m) && Arrays.equals(this.f15654n, device.f15654n) && Objects.m18572a(this.f15655o, device.f15655o) && Objects.m18572a(this.f15656p, device.f15656p) && Objects.m18572a(this.f15657q, device.f15657q) && this.f15658r == device.f15658r && Objects.m18572a(this.f15659s, device.f15659s) && Objects.m18572a(this.f15660t, device.f15660t) && Objects.m18572a(this.f15661u, device.f15661u) && Objects.m18572a(this.f15662v, device.f15662v) && Objects.m18572a(this.f15663w, device.f15663w) && Objects.m18572a(this.f15664x, device.f15664x) && Objects.m18572a(this.f15665y, device.f15665y) && Objects.m18572a(this.f15666z, device.f15666z) && Objects.m18572a(this.f15632A, device.f15632A) && Objects.m18572a(this.f15633B, device.f15633B) && Objects.m18572a(this.f15634C, device.f15634C) && Objects.m18572a(this.f15635D, device.f15635D) && Objects.m18572a(this.f15636E, device.f15636E) && Objects.m18572a(this.f15637F, device.f15637F) && Objects.m18572a(this.f15639H, device.f15639H) && Objects.m18572a(this.f15640I, device.f15640I) && Objects.m18572a(this.f15641J, device.f15641J) && Objects.m18572a(this.f15642K, device.f15642K) && Objects.m18572a(this.f15643L, device.f15643L) && Objects.m18572a(this.f15644M, device.f15644M) && Objects.m18572a(this.f15645N, device.f15645N) && Objects.m18572a(this.f15646O, device.f15646O);
    }

    /* JADX INFO: renamed from: f0 */
    public void m17878f0(String str) {
        this.f15653m = str;
    }

    /* JADX INFO: renamed from: g0 */
    public void m17879g0(String str) {
        this.f15648e = str;
    }

    /* JADX INFO: renamed from: h0 */
    public void m17880h0(Boolean bool) {
        this.f15657q = bool;
    }

    public int hashCode() {
        return (Objects.m18573b(this.f15648e, this.f15649i, this.f15650j, this.f15651k, this.f15652l, this.f15653m, this.f15655o, this.f15656p, this.f15657q, this.f15658r, this.f15659s, this.f15660t, this.f15661u, this.f15662v, this.f15663w, this.f15664x, this.f15665y, this.f15666z, this.f15632A, this.f15633B, this.f15634C, this.f15635D, this.f15636E, this.f15637F, this.f15638G, this.f15639H, this.f15640I, this.f15641J, this.f15642K, this.f15643L, this.f15644M, this.f15645N, this.f15646O) * 31) + Arrays.hashCode(this.f15654n);
    }

    /* JADX INFO: renamed from: i0 */
    public void m17881i0(b bVar) {
        this.f15658r = bVar;
    }

    /* JADX INFO: renamed from: j0 */
    public void m17882j0(Integer num) {
        this.f15644M = num;
    }

    /* JADX INFO: renamed from: k0 */
    public void m17883k0(Double d9) {
        this.f15645N = d9;
    }

    /* JADX INFO: renamed from: l0 */
    public void m17884l0(Float f9) {
        this.f15635D = f9;
    }

    /* JADX INFO: renamed from: m0 */
    public void m17885m0(Integer num) {
        this.f15636E = num;
    }

    /* JADX INFO: renamed from: n0 */
    public void m17886n0(Integer num) {
        this.f15634C = num;
    }

    /* JADX INFO: renamed from: o0 */
    public void m17887o0(Integer num) {
        this.f15633B = num;
    }

    /* JADX INFO: renamed from: p0 */
    public void m17888p0(Boolean bool) {
        this.f15659s = bool;
    }

    /* JADX INFO: renamed from: q0 */
    public void m17889q0(Long l9) {
        this.f15664x = l9;
    }

    /* JADX INFO: renamed from: r0 */
    public void m17890r0(TimeZone timeZone) {
        this.f15638G = timeZone;
    }

    /* JADX INFO: renamed from: s0 */
    public void m17891s0(Map<String, Object> map) {
        this.f15647P = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo16131l();
        if (this.f15648e != null) {
            objectWriter2.mo16133n(Action.NAME_ATTRIBUTE).mo16122c(this.f15648e);
        }
        if (this.f15649i != null) {
            objectWriter2.mo16133n("manufacturer").mo16122c(this.f15649i);
        }
        if (this.f15650j != null) {
            objectWriter2.mo16133n("brand").mo16122c(this.f15650j);
        }
        if (this.f15651k != null) {
            objectWriter2.mo16133n("family").mo16122c(this.f15651k);
        }
        if (this.f15652l != null) {
            objectWriter2.mo16133n("model").mo16122c(this.f15652l);
        }
        if (this.f15653m != null) {
            objectWriter2.mo16133n("model_id").mo16122c(this.f15653m);
        }
        if (this.f15654n != null) {
            objectWriter2.mo16133n("archs").mo16126g(iLogger, this.f15654n);
        }
        if (this.f15655o != null) {
            objectWriter2.mo16133n("battery_level").mo16125f(this.f15655o);
        }
        if (this.f15656p != null) {
            objectWriter2.mo16133n("charging").mo16128i(this.f15656p);
        }
        if (this.f15657q != null) {
            objectWriter2.mo16133n(CustomTabsCallback.ONLINE_EXTRAS_KEY).mo16128i(this.f15657q);
        }
        if (this.f15658r != null) {
            objectWriter2.mo16133n("orientation").mo16126g(iLogger, this.f15658r);
        }
        if (this.f15659s != null) {
            objectWriter2.mo16133n("simulator").mo16128i(this.f15659s);
        }
        if (this.f15660t != null) {
            objectWriter2.mo16133n("memory_size").mo16125f(this.f15660t);
        }
        if (this.f15661u != null) {
            objectWriter2.mo16133n("free_memory").mo16125f(this.f15661u);
        }
        if (this.f15662v != null) {
            objectWriter2.mo16133n("usable_memory").mo16125f(this.f15662v);
        }
        if (this.f15663w != null) {
            objectWriter2.mo16133n("low_memory").mo16128i(this.f15663w);
        }
        if (this.f15664x != null) {
            objectWriter2.mo16133n("storage_size").mo16125f(this.f15664x);
        }
        if (this.f15665y != null) {
            objectWriter2.mo16133n("free_storage").mo16125f(this.f15665y);
        }
        if (this.f15666z != null) {
            objectWriter2.mo16133n("external_storage_size").mo16125f(this.f15666z);
        }
        if (this.f15632A != null) {
            objectWriter2.mo16133n("external_free_storage").mo16125f(this.f15632A);
        }
        if (this.f15633B != null) {
            objectWriter2.mo16133n("screen_width_pixels").mo16125f(this.f15633B);
        }
        if (this.f15634C != null) {
            objectWriter2.mo16133n("screen_height_pixels").mo16125f(this.f15634C);
        }
        if (this.f15635D != null) {
            objectWriter2.mo16133n("screen_density").mo16125f(this.f15635D);
        }
        if (this.f15636E != null) {
            objectWriter2.mo16133n("screen_dpi").mo16125f(this.f15636E);
        }
        if (this.f15637F != null) {
            objectWriter2.mo16133n("boot_time").mo16126g(iLogger, this.f15637F);
        }
        if (this.f15638G != null) {
            objectWriter2.mo16133n("timezone").mo16126g(iLogger, this.f15638G);
        }
        if (this.f15639H != null) {
            objectWriter2.mo16133n("id").mo16122c(this.f15639H);
        }
        if (this.f15640I != null) {
            objectWriter2.mo16133n("language").mo16122c(this.f15640I);
        }
        if (this.f15642K != null) {
            objectWriter2.mo16133n("connection_type").mo16122c(this.f15642K);
        }
        if (this.f15643L != null) {
            objectWriter2.mo16133n("battery_temperature").mo16125f(this.f15643L);
        }
        if (this.f15641J != null) {
            objectWriter2.mo16133n("locale").mo16122c(this.f15641J);
        }
        if (this.f15644M != null) {
            objectWriter2.mo16133n("processor_count").mo16125f(this.f15644M);
        }
        if (this.f15645N != null) {
            objectWriter2.mo16133n("processor_frequency").mo16125f(this.f15645N);
        }
        if (this.f15646O != null) {
            objectWriter2.mo16133n("cpu_description").mo16122c(this.f15646O);
        }
        Map<String, Object> map = this.f15647P;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo16133n(str).mo16126g(iLogger, this.f15647P.get(str));
            }
        }
        objectWriter2.mo16129j();
    }

    public Device(Device device) {
        this.f15648e = device.f15648e;
        this.f15649i = device.f15649i;
        this.f15650j = device.f15650j;
        this.f15651k = device.f15651k;
        this.f15652l = device.f15652l;
        this.f15653m = device.f15653m;
        this.f15656p = device.f15656p;
        this.f15657q = device.f15657q;
        this.f15658r = device.f15658r;
        this.f15659s = device.f15659s;
        this.f15660t = device.f15660t;
        this.f15661u = device.f15661u;
        this.f15662v = device.f15662v;
        this.f15663w = device.f15663w;
        this.f15664x = device.f15664x;
        this.f15665y = device.f15665y;
        this.f15666z = device.f15666z;
        this.f15632A = device.f15632A;
        this.f15633B = device.f15633B;
        this.f15634C = device.f15634C;
        this.f15635D = device.f15635D;
        this.f15636E = device.f15636E;
        this.f15637F = device.f15637F;
        this.f15639H = device.f15639H;
        this.f15640I = device.f15640I;
        this.f15642K = device.f15642K;
        this.f15643L = device.f15643L;
        this.f15655o = device.f15655o;
        String[] strArr = device.f15654n;
        this.f15654n = strArr != null ? (String[]) strArr.clone() : null;
        this.f15641J = device.f15641J;
        TimeZone timeZone = device.f15638G;
        this.f15638G = timeZone != null ? (TimeZone) timeZone.clone() : null;
        this.f15644M = device.f15644M;
        this.f15645N = device.f15645N;
        this.f15646O = device.f15646O;
        this.f15647P = CollectionUtils.m18526d(device.f15647P);
    }
}
