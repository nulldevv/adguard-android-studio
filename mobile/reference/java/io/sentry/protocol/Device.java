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
/* JADX INFO: loaded from: classes3.dex */
public final class Device implements JsonSerializable3 {

    /* JADX INFO: renamed from: A */
    public Long f35484A;

    /* JADX INFO: renamed from: B */
    public Integer f35485B;

    /* JADX INFO: renamed from: C */
    public Integer f35486C;

    /* JADX INFO: renamed from: D */
    public Float f35487D;

    /* JADX INFO: renamed from: E */
    public Integer f35488E;

    /* JADX INFO: renamed from: F */
    public Date f35489F;

    /* JADX INFO: renamed from: G */
    public TimeZone f35490G;

    /* JADX INFO: renamed from: H */
    public String f35491H;

    /* JADX INFO: renamed from: I */
    @Deprecated
    public String f35492I;

    /* JADX INFO: renamed from: J */
    public String f35493J;

    /* JADX INFO: renamed from: K */
    public String f35494K;

    /* JADX INFO: renamed from: L */
    public Float f35495L;

    /* JADX INFO: renamed from: M */
    public Integer f35496M;

    /* JADX INFO: renamed from: N */
    public Double f35497N;

    /* JADX INFO: renamed from: O */
    public String f35498O;

    /* JADX INFO: renamed from: P */
    public Map<String, Object> f35499P;

    /* JADX INFO: renamed from: e */
    public String f35500e;

    /* JADX INFO: renamed from: i */
    public String f35501i;

    /* JADX INFO: renamed from: j */
    public String f35502j;

    /* JADX INFO: renamed from: k */
    public String f35503k;

    /* JADX INFO: renamed from: l */
    public String f35504l;

    /* JADX INFO: renamed from: m */
    public String f35505m;

    /* JADX INFO: renamed from: n */
    public String[] f35506n;

    /* JADX INFO: renamed from: o */
    public Float f35507o;

    /* JADX INFO: renamed from: p */
    public Boolean f35508p;

    /* JADX INFO: renamed from: q */
    public Boolean f35509q;

    /* JADX INFO: renamed from: r */
    public b f35510r;

    /* JADX INFO: renamed from: s */
    public Boolean f35511s;

    /* JADX INFO: renamed from: t */
    public Long f35512t;

    /* JADX INFO: renamed from: u */
    public Long f35513u;

    /* JADX INFO: renamed from: v */
    public Long f35514v;

    /* JADX INFO: renamed from: w */
    public Boolean f35515w;

    /* JADX INFO: renamed from: x */
    public Long f35516x;

    /* JADX INFO: renamed from: y */
    public Long f35517y;

    /* JADX INFO: renamed from: z */
    public Long f35518z;

    /* JADX INFO: renamed from: io.sentry.protocol.e$a */
    /* JADX INFO: compiled from: Device.java */
    public static final class a implements JsonDeserializer2<Device> {
        @Override // io.sentry.JsonDeserializer2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Device mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
            objectReader2.mo30292m();
            Device device = new Device();
            ConcurrentHashMap concurrentHashMap = null;
            while (objectReader2.peek() == JsonToken2.NAME) {
                String strMo30286a0 = objectReader2.mo30286a0();
                strMo30286a0.hashCode();
                switch (strMo30286a0) {
                    case "timezone":
                        device.f35490G = objectReader2.mo30279L(iLogger);
                        break;
                    case "boot_time":
                        if (objectReader2.peek() != JsonToken2.STRING) {
                            break;
                        } else {
                            device.f35489F = objectReader2.mo30287d0(iLogger);
                            break;
                        }
                        break;
                    case "simulator":
                        device.f35511s = objectReader2.mo30290h0();
                        break;
                    case "manufacturer":
                        device.f35501i = objectReader2.mo30282P();
                        break;
                    case "language":
                        device.f35492I = objectReader2.mo30282P();
                        break;
                    case "processor_count":
                        device.f35496M = objectReader2.mo30298z();
                        break;
                    case "orientation":
                        device.f35510r = (b) objectReader2.mo30294q0(iLogger, new b.a());
                        break;
                    case "battery_temperature":
                        device.f35495L = objectReader2.mo30293o0();
                        break;
                    case "family":
                        device.f35503k = objectReader2.mo30282P();
                        break;
                    case "locale":
                        device.f35493J = objectReader2.mo30282P();
                        break;
                    case "online":
                        device.f35509q = objectReader2.mo30290h0();
                        break;
                    case "battery_level":
                        device.f35507o = objectReader2.mo30293o0();
                        break;
                    case "model_id":
                        device.f35505m = objectReader2.mo30282P();
                        break;
                    case "screen_density":
                        device.f35487D = objectReader2.mo30293o0();
                        break;
                    case "screen_dpi":
                        device.f35488E = objectReader2.mo30298z();
                        break;
                    case "free_memory":
                        device.f35513u = objectReader2.mo30277F();
                        break;
                    case "id":
                        device.f35491H = objectReader2.mo30282P();
                        break;
                    case "name":
                        device.f35500e = objectReader2.mo30282P();
                        break;
                    case "low_memory":
                        device.f35515w = objectReader2.mo30290h0();
                        break;
                    case "archs":
                        List list = (List) objectReader2.mo30297y0();
                        if (list == null) {
                            break;
                        } else {
                            String[] strArr = new String[list.size()];
                            list.toArray(strArr);
                            device.f35506n = strArr;
                            break;
                        }
                        break;
                    case "brand":
                        device.f35502j = objectReader2.mo30282P();
                        break;
                    case "model":
                        device.f35504l = objectReader2.mo30282P();
                        break;
                    case "cpu_description":
                        device.f35498O = objectReader2.mo30282P();
                        break;
                    case "processor_frequency":
                        device.f35497N = objectReader2.mo30285Y();
                        break;
                    case "connection_type":
                        device.f35494K = objectReader2.mo30282P();
                        break;
                    case "screen_width_pixels":
                        device.f35485B = objectReader2.mo30298z();
                        break;
                    case "external_storage_size":
                        device.f35518z = objectReader2.mo30277F();
                        break;
                    case "storage_size":
                        device.f35516x = objectReader2.mo30277F();
                        break;
                    case "usable_memory":
                        device.f35514v = objectReader2.mo30277F();
                        break;
                    case "memory_size":
                        device.f35512t = objectReader2.mo30277F();
                        break;
                    case "charging":
                        device.f35508p = objectReader2.mo30290h0();
                        break;
                    case "external_free_storage":
                        device.f35484A = objectReader2.mo30277F();
                        break;
                    case "free_storage":
                        device.f35517y = objectReader2.mo30277F();
                        break;
                    case "screen_height_pixels":
                        device.f35486C = objectReader2.mo30298z();
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        objectReader2.mo30284T(iLogger, concurrentHashMap, strMo30286a0);
                        break;
                }
            }
            device.m32071s0(concurrentHashMap);
            objectReader2.mo30291k();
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
            public b mo30073a(ObjectReader2 objectReader2, ILogger iLogger) {
                return b.valueOf(objectReader2.mo30295s().toUpperCase(Locale.ROOT));
            }
        }

        @Override // io.sentry.JsonSerializable3
        public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
            objectWriter2.mo30302c(toString().toLowerCase(Locale.ROOT));
        }
    }

    public Device() {
    }

    /* JADX INFO: renamed from: I */
    public String m32035I() {
        return this.f35494K;
    }

    /* JADX INFO: renamed from: J */
    public String m32036J() {
        return this.f35491H;
    }

    /* JADX INFO: renamed from: K */
    public String m32037K() {
        return this.f35492I;
    }

    /* JADX INFO: renamed from: L */
    public String m32038L() {
        return this.f35493J;
    }

    /* JADX INFO: renamed from: M */
    public void m32039M(String[] strArr) {
        this.f35506n = strArr;
    }

    /* JADX INFO: renamed from: N */
    public void m32040N(Float f10) {
        this.f35507o = f10;
    }

    /* JADX INFO: renamed from: O */
    public void m32041O(Float f10) {
        this.f35495L = f10;
    }

    /* JADX INFO: renamed from: P */
    public void m32042P(Date date) {
        this.f35489F = date;
    }

    /* JADX INFO: renamed from: Q */
    public void m32043Q(String str) {
        this.f35502j = str;
    }

    /* JADX INFO: renamed from: R */
    public void m32044R(Boolean bool) {
        this.f35508p = bool;
    }

    /* JADX INFO: renamed from: S */
    public void m32045S(String str) {
        this.f35494K = str;
    }

    /* JADX INFO: renamed from: T */
    public void m32046T(Long l10) {
        this.f35484A = l10;
    }

    /* JADX INFO: renamed from: U */
    public void m32047U(Long l10) {
        this.f35518z = l10;
    }

    /* JADX INFO: renamed from: V */
    public void m32048V(String str) {
        this.f35503k = str;
    }

    /* JADX INFO: renamed from: W */
    public void m32049W(Long l10) {
        this.f35513u = l10;
    }

    /* JADX INFO: renamed from: X */
    public void m32050X(Long l10) {
        this.f35517y = l10;
    }

    /* JADX INFO: renamed from: Y */
    public void m32051Y(String str) {
        this.f35491H = str;
    }

    /* JADX INFO: renamed from: Z */
    public void m32052Z(String str) {
        this.f35492I = str;
    }

    /* JADX INFO: renamed from: a0 */
    public void m32053a0(String str) {
        this.f35493J = str;
    }

    /* JADX INFO: renamed from: b0 */
    public void m32054b0(Boolean bool) {
        this.f35515w = bool;
    }

    /* JADX INFO: renamed from: c0 */
    public void m32055c0(String str) {
        this.f35501i = str;
    }

    /* JADX INFO: renamed from: d0 */
    public void m32056d0(Long l10) {
        this.f35512t = l10;
    }

    /* JADX INFO: renamed from: e0 */
    public void m32057e0(String str) {
        this.f35504l = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || Device.class != obj.getClass()) {
            return false;
        }
        Device device = (Device) obj;
        return Objects.m32752a(this.f35500e, device.f35500e) && Objects.m32752a(this.f35501i, device.f35501i) && Objects.m32752a(this.f35502j, device.f35502j) && Objects.m32752a(this.f35503k, device.f35503k) && Objects.m32752a(this.f35504l, device.f35504l) && Objects.m32752a(this.f35505m, device.f35505m) && Arrays.equals(this.f35506n, device.f35506n) && Objects.m32752a(this.f35507o, device.f35507o) && Objects.m32752a(this.f35508p, device.f35508p) && Objects.m32752a(this.f35509q, device.f35509q) && this.f35510r == device.f35510r && Objects.m32752a(this.f35511s, device.f35511s) && Objects.m32752a(this.f35512t, device.f35512t) && Objects.m32752a(this.f35513u, device.f35513u) && Objects.m32752a(this.f35514v, device.f35514v) && Objects.m32752a(this.f35515w, device.f35515w) && Objects.m32752a(this.f35516x, device.f35516x) && Objects.m32752a(this.f35517y, device.f35517y) && Objects.m32752a(this.f35518z, device.f35518z) && Objects.m32752a(this.f35484A, device.f35484A) && Objects.m32752a(this.f35485B, device.f35485B) && Objects.m32752a(this.f35486C, device.f35486C) && Objects.m32752a(this.f35487D, device.f35487D) && Objects.m32752a(this.f35488E, device.f35488E) && Objects.m32752a(this.f35489F, device.f35489F) && Objects.m32752a(this.f35491H, device.f35491H) && Objects.m32752a(this.f35492I, device.f35492I) && Objects.m32752a(this.f35493J, device.f35493J) && Objects.m32752a(this.f35494K, device.f35494K) && Objects.m32752a(this.f35495L, device.f35495L) && Objects.m32752a(this.f35496M, device.f35496M) && Objects.m32752a(this.f35497N, device.f35497N) && Objects.m32752a(this.f35498O, device.f35498O);
    }

    /* JADX INFO: renamed from: f0 */
    public void m32058f0(String str) {
        this.f35505m = str;
    }

    /* JADX INFO: renamed from: g0 */
    public void m32059g0(String str) {
        this.f35500e = str;
    }

    /* JADX INFO: renamed from: h0 */
    public void m32060h0(Boolean bool) {
        this.f35509q = bool;
    }

    public int hashCode() {
        return (Objects.m32753b(this.f35500e, this.f35501i, this.f35502j, this.f35503k, this.f35504l, this.f35505m, this.f35507o, this.f35508p, this.f35509q, this.f35510r, this.f35511s, this.f35512t, this.f35513u, this.f35514v, this.f35515w, this.f35516x, this.f35517y, this.f35518z, this.f35484A, this.f35485B, this.f35486C, this.f35487D, this.f35488E, this.f35489F, this.f35490G, this.f35491H, this.f35492I, this.f35493J, this.f35494K, this.f35495L, this.f35496M, this.f35497N, this.f35498O) * 31) + Arrays.hashCode(this.f35506n);
    }

    /* JADX INFO: renamed from: i0 */
    public void m32061i0(b bVar) {
        this.f35510r = bVar;
    }

    /* JADX INFO: renamed from: j0 */
    public void m32062j0(Integer num) {
        this.f35496M = num;
    }

    /* JADX INFO: renamed from: k0 */
    public void m32063k0(Double d10) {
        this.f35497N = d10;
    }

    /* JADX INFO: renamed from: l0 */
    public void m32064l0(Float f10) {
        this.f35487D = f10;
    }

    /* JADX INFO: renamed from: m0 */
    public void m32065m0(Integer num) {
        this.f35488E = num;
    }

    /* JADX INFO: renamed from: n0 */
    public void m32066n0(Integer num) {
        this.f35486C = num;
    }

    /* JADX INFO: renamed from: o0 */
    public void m32067o0(Integer num) {
        this.f35485B = num;
    }

    /* JADX INFO: renamed from: p0 */
    public void m32068p0(Boolean bool) {
        this.f35511s = bool;
    }

    /* JADX INFO: renamed from: q0 */
    public void m32069q0(Long l10) {
        this.f35516x = l10;
    }

    /* JADX INFO: renamed from: r0 */
    public void m32070r0(TimeZone timeZone) {
        this.f35490G = timeZone;
    }

    /* JADX INFO: renamed from: s0 */
    public void m32071s0(Map<String, Object> map) {
        this.f35499P = map;
    }

    @Override // io.sentry.JsonSerializable3
    public void serialize(ObjectWriter2 objectWriter2, ILogger iLogger) {
        objectWriter2.mo30312m();
        if (this.f35500e != null) {
            objectWriter2.mo30313n(Action.NAME_ATTRIBUTE).mo30302c(this.f35500e);
        }
        if (this.f35501i != null) {
            objectWriter2.mo30313n("manufacturer").mo30302c(this.f35501i);
        }
        if (this.f35502j != null) {
            objectWriter2.mo30313n("brand").mo30302c(this.f35502j);
        }
        if (this.f35503k != null) {
            objectWriter2.mo30313n("family").mo30302c(this.f35503k);
        }
        if (this.f35504l != null) {
            objectWriter2.mo30313n("model").mo30302c(this.f35504l);
        }
        if (this.f35505m != null) {
            objectWriter2.mo30313n("model_id").mo30302c(this.f35505m);
        }
        if (this.f35506n != null) {
            objectWriter2.mo30313n("archs").mo30306g(iLogger, this.f35506n);
        }
        if (this.f35507o != null) {
            objectWriter2.mo30313n("battery_level").mo30305f(this.f35507o);
        }
        if (this.f35508p != null) {
            objectWriter2.mo30313n("charging").mo30308i(this.f35508p);
        }
        if (this.f35509q != null) {
            objectWriter2.mo30313n(CustomTabsCallback.ONLINE_EXTRAS_KEY).mo30308i(this.f35509q);
        }
        if (this.f35510r != null) {
            objectWriter2.mo30313n("orientation").mo30306g(iLogger, this.f35510r);
        }
        if (this.f35511s != null) {
            objectWriter2.mo30313n("simulator").mo30308i(this.f35511s);
        }
        if (this.f35512t != null) {
            objectWriter2.mo30313n("memory_size").mo30305f(this.f35512t);
        }
        if (this.f35513u != null) {
            objectWriter2.mo30313n("free_memory").mo30305f(this.f35513u);
        }
        if (this.f35514v != null) {
            objectWriter2.mo30313n("usable_memory").mo30305f(this.f35514v);
        }
        if (this.f35515w != null) {
            objectWriter2.mo30313n("low_memory").mo30308i(this.f35515w);
        }
        if (this.f35516x != null) {
            objectWriter2.mo30313n("storage_size").mo30305f(this.f35516x);
        }
        if (this.f35517y != null) {
            objectWriter2.mo30313n("free_storage").mo30305f(this.f35517y);
        }
        if (this.f35518z != null) {
            objectWriter2.mo30313n("external_storage_size").mo30305f(this.f35518z);
        }
        if (this.f35484A != null) {
            objectWriter2.mo30313n("external_free_storage").mo30305f(this.f35484A);
        }
        if (this.f35485B != null) {
            objectWriter2.mo30313n("screen_width_pixels").mo30305f(this.f35485B);
        }
        if (this.f35486C != null) {
            objectWriter2.mo30313n("screen_height_pixels").mo30305f(this.f35486C);
        }
        if (this.f35487D != null) {
            objectWriter2.mo30313n("screen_density").mo30305f(this.f35487D);
        }
        if (this.f35488E != null) {
            objectWriter2.mo30313n("screen_dpi").mo30305f(this.f35488E);
        }
        if (this.f35489F != null) {
            objectWriter2.mo30313n("boot_time").mo30306g(iLogger, this.f35489F);
        }
        if (this.f35490G != null) {
            objectWriter2.mo30313n("timezone").mo30306g(iLogger, this.f35490G);
        }
        if (this.f35491H != null) {
            objectWriter2.mo30313n("id").mo30302c(this.f35491H);
        }
        if (this.f35492I != null) {
            objectWriter2.mo30313n("language").mo30302c(this.f35492I);
        }
        if (this.f35494K != null) {
            objectWriter2.mo30313n("connection_type").mo30302c(this.f35494K);
        }
        if (this.f35495L != null) {
            objectWriter2.mo30313n("battery_temperature").mo30305f(this.f35495L);
        }
        if (this.f35493J != null) {
            objectWriter2.mo30313n("locale").mo30302c(this.f35493J);
        }
        if (this.f35496M != null) {
            objectWriter2.mo30313n("processor_count").mo30305f(this.f35496M);
        }
        if (this.f35497N != null) {
            objectWriter2.mo30313n("processor_frequency").mo30305f(this.f35497N);
        }
        if (this.f35498O != null) {
            objectWriter2.mo30313n("cpu_description").mo30302c(this.f35498O);
        }
        Map<String, Object> map = this.f35499P;
        if (map != null) {
            for (String str : map.keySet()) {
                objectWriter2.mo30313n(str).mo30306g(iLogger, this.f35499P.get(str));
            }
        }
        objectWriter2.mo30310k();
    }

    public Device(Device device) {
        this.f35500e = device.f35500e;
        this.f35501i = device.f35501i;
        this.f35502j = device.f35502j;
        this.f35503k = device.f35503k;
        this.f35504l = device.f35504l;
        this.f35505m = device.f35505m;
        this.f35508p = device.f35508p;
        this.f35509q = device.f35509q;
        this.f35510r = device.f35510r;
        this.f35511s = device.f35511s;
        this.f35512t = device.f35512t;
        this.f35513u = device.f35513u;
        this.f35514v = device.f35514v;
        this.f35515w = device.f35515w;
        this.f35516x = device.f35516x;
        this.f35517y = device.f35517y;
        this.f35518z = device.f35518z;
        this.f35484A = device.f35484A;
        this.f35485B = device.f35485B;
        this.f35486C = device.f35486C;
        this.f35487D = device.f35487D;
        this.f35488E = device.f35488E;
        this.f35489F = device.f35489F;
        this.f35491H = device.f35491H;
        this.f35492I = device.f35492I;
        this.f35494K = device.f35494K;
        this.f35495L = device.f35495L;
        this.f35507o = device.f35507o;
        String[] strArr = device.f35506n;
        this.f35506n = strArr != null ? (String[]) strArr.clone() : null;
        this.f35493J = device.f35493J;
        TimeZone timeZone = device.f35490G;
        this.f35490G = timeZone != null ? (TimeZone) timeZone.clone() : null;
        this.f35496M = device.f35496M;
        this.f35497N = device.f35497N;
        this.f35498O = device.f35498O;
        this.f35499P = CollectionUtils.m32706d(device.f35499P);
    }
}
