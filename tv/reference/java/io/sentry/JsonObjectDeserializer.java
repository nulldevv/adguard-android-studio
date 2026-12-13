package io.sentry;

import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: io.sentry.m0, reason: use source file name */
/* JADX INFO: compiled from: JsonObjectDeserializer.java */
/* JADX INFO: loaded from: classes2.dex */
public final class JsonObjectDeserializer {

    /* JADX INFO: renamed from: a */
    public final ArrayList<c> f15534a = new ArrayList<>();

    /* JADX INFO: renamed from: io.sentry.m0$a */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f15535a;

        static {
            int[] iArr = new int[JsonToken2.values().length];
            f15535a = iArr;
            try {
                iArr[JsonToken2.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15535a[JsonToken2.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15535a[JsonToken2.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15535a[JsonToken2.END_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15535a[JsonToken2.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f15535a[JsonToken2.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f15535a[JsonToken2.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f15535a[JsonToken2.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f15535a[JsonToken2.NULL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f15535a[JsonToken2.END_DOCUMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.m0$b */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        Object mo17563a();
    }

    /* JADX INFO: renamed from: io.sentry.m0$c */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public interface c {
        Object getValue();
    }

    /* JADX INFO: renamed from: io.sentry.m0$f */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public static final class f implements c {

        /* JADX INFO: renamed from: a */
        public final String f15538a;

        public f(String str) {
            this.f15538a = str;
        }

        @Override // io.sentry.JsonObjectDeserializer.c
        public Object getValue() {
            return this.f15538a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.m0$g */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public static final class g implements c {

        /* JADX INFO: renamed from: a */
        public final Object f15539a;

        public g(Object obj) {
            this.f15539a = obj;
        }

        @Override // io.sentry.JsonObjectDeserializer.c
        public Object getValue() {
            return this.f15539a;
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Object m17664l(JsonObjectReader jsonObjectReader) {
        return Boolean.valueOf(jsonObjectReader.m17701o());
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m17665m() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Object m17666e(JsonObjectReader jsonObjectReader) {
        m17673o(jsonObjectReader);
        c cVarM17667f = m17667f();
        if (cVarM17667f != null) {
            return cVarM17667f.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final c m17667f() {
        if (this.f15534a.isEmpty()) {
            return null;
        }
        ArrayList<c> arrayList = this.f15534a;
        return arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m17668g() {
        if (m17670i()) {
            return true;
        }
        c cVarM17667f = m17667f();
        m17674p();
        if (!(m17667f() instanceof f)) {
            if (!(m17667f() instanceof d)) {
                return false;
            }
            d dVar = (d) m17667f();
            if (cVarM17667f == null || dVar == null) {
                return false;
            }
            dVar.f15536a.add(cVarM17667f.getValue());
            return false;
        }
        f fVar = (f) m17667f();
        m17674p();
        e eVar = (e) m17667f();
        if (fVar == null || cVarM17667f == null || eVar == null) {
            return false;
        }
        eVar.f15537a.put(fVar.f15538a, cVarM17667f.getValue());
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m17669h(b bVar) {
        Object objMo17563a = bVar.mo17563a();
        if (m17667f() == null && objMo17563a != null) {
            m17675q(new g(objMo17563a));
            return true;
        }
        if (m17667f() instanceof f) {
            f fVar = (f) m17667f();
            m17674p();
            ((e) m17667f()).f15537a.put(fVar.f15538a, objMo17563a);
            return false;
        }
        if (!(m17667f() instanceof d)) {
            return false;
        }
        ((d) m17667f()).f15536a.add(objMo17563a);
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m17670i() {
        return this.f15534a.size() == 1;
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final Object m17671k(JsonObjectReader jsonObjectReader) {
        try {
            try {
                return Integer.valueOf(jsonObjectReader.mo16106e0());
            } catch (Exception unused) {
                return Double.valueOf(jsonObjectReader.mo16099O());
            }
        } catch (Exception unused2) {
            return Long.valueOf(jsonObjectReader.mo16116x0());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: o */
    public final void m17673o(final JsonObjectReader jsonObjectReader) {
        boolean zM17668g;
        a aVar = null;
        switch (a.f15535a[jsonObjectReader.peek().ordinal()]) {
            case 1:
                jsonObjectReader.m17698f();
                m17675q(new d(aVar));
                m17673o(jsonObjectReader);
            case 2:
                jsonObjectReader.m17699i();
                zM17668g = m17668g();
                break;
            case 3:
                jsonObjectReader.mo16110l();
                m17675q(new e(aVar));
                m17673o(jsonObjectReader);
            case 4:
                jsonObjectReader.mo16109j();
                zM17668g = m17668g();
                break;
            case 5:
                m17675q(new f(jsonObjectReader.mo16104Z()));
                m17673o(jsonObjectReader);
            case 6:
                zM17668g = m17669h(new b() { // from class: io.sentry.i0
                    @Override // io.sentry.JsonObjectDeserializer.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo17563a() {
                        return jsonObjectReader.mo16113q();
                    }
                });
                break;
            case 7:
                zM17668g = m17669h(new b() { // from class: io.sentry.j0
                    @Override // io.sentry.JsonObjectDeserializer.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo17563a() {
                        return this.f15508a.m17671k(jsonObjectReader);
                    }
                });
                break;
            case 8:
                zM17668g = m17669h(new b() { // from class: io.sentry.k0
                    @Override // io.sentry.JsonObjectDeserializer.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo17563a() {
                        return JsonObjectDeserializer.m17664l(jsonObjectReader);
                    }
                });
                break;
            case 9:
                jsonObjectReader.m17702u();
                zM17668g = m17669h(new b() { // from class: io.sentry.l0
                    @Override // io.sentry.JsonObjectDeserializer.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo17563a() {
                        return JsonObjectDeserializer.m17665m();
                    }
                });
                break;
            case 10:
                return;
            default:
                m17673o(jsonObjectReader);
        }
        if (zM17668g) {
            return;
        }
        m17673o(jsonObjectReader);
    }

    /* JADX INFO: renamed from: p */
    public final void m17674p() {
        if (this.f15534a.isEmpty()) {
            return;
        }
        ArrayList<c> arrayList = this.f15534a;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: q */
    public final void m17675q(c cVar) {
        this.f15534a.add(cVar);
    }

    /* JADX INFO: renamed from: io.sentry.m0$d */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public static final class d implements c {

        /* JADX INFO: renamed from: a */
        public final ArrayList<Object> f15536a;

        public d() {
            this.f15536a = new ArrayList<>();
        }

        @Override // io.sentry.JsonObjectDeserializer.c
        public Object getValue() {
            return this.f15536a;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.sentry.m0$e */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public static final class e implements c {

        /* JADX INFO: renamed from: a */
        public final HashMap<String, Object> f15537a;

        public e() {
            this.f15537a = new HashMap<>();
        }

        @Override // io.sentry.JsonObjectDeserializer.c
        public Object getValue() {
            return this.f15537a;
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }
}
