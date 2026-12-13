package io.sentry;

import io.sentry.vendor.gson.stream.JsonToken2;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: io.sentry.m0, reason: use source file name */
/* JADX INFO: compiled from: JsonObjectDeserializer.java */
/* JADX INFO: loaded from: classes3.dex */
public final class JsonObjectDeserializer {

    /* JADX INFO: renamed from: a */
    public final ArrayList<c> f35386a = new ArrayList<>();

    /* JADX INFO: renamed from: io.sentry.m0$a */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f35387a;

        static {
            int[] iArr = new int[JsonToken2.values().length];
            f35387a = iArr;
            try {
                iArr[JsonToken2.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35387a[JsonToken2.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35387a[JsonToken2.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35387a[JsonToken2.END_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f35387a[JsonToken2.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f35387a[JsonToken2.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f35387a[JsonToken2.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f35387a[JsonToken2.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f35387a[JsonToken2.NULL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f35387a[JsonToken2.END_DOCUMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.m0$b */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public interface b {
        /* JADX INFO: renamed from: a */
        Object mo31743a();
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
        public final String f35390a;

        public f(String str) {
            this.f35390a = str;
        }

        @Override // io.sentry.JsonObjectDeserializer.c
        public Object getValue() {
            return this.f35390a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.m0$g */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public static final class g implements c {

        /* JADX INFO: renamed from: a */
        public final Object f35391a;

        public g(Object obj) {
            this.f35391a = obj;
        }

        @Override // io.sentry.JsonObjectDeserializer.c
        public Object getValue() {
            return this.f35391a;
        }
    }

    /* JADX INFO: renamed from: l */
    public static /* synthetic */ Object m31844l(JsonObjectReader jsonObjectReader) {
        return Boolean.valueOf(jsonObjectReader.m31881p());
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ Object m31845m() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Object m31846e(JsonObjectReader jsonObjectReader) {
        m31853o(jsonObjectReader);
        c cVarM31847f = m31847f();
        if (cVarM31847f != null) {
            return cVarM31847f.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public final c m31847f() {
        if (this.f35386a.isEmpty()) {
            return null;
        }
        ArrayList<c> arrayList = this.f35386a;
        return arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m31848g() {
        if (m31850i()) {
            return true;
        }
        c cVarM31847f = m31847f();
        m31854p();
        if (!(m31847f() instanceof f)) {
            if (!(m31847f() instanceof d)) {
                return false;
            }
            d dVar = (d) m31847f();
            if (cVarM31847f == null || dVar == null) {
                return false;
            }
            dVar.f35388a.add(cVarM31847f.getValue());
            return false;
        }
        f fVar = (f) m31847f();
        m31854p();
        e eVar = (e) m31847f();
        if (fVar == null || cVarM31847f == null || eVar == null) {
            return false;
        }
        eVar.f35389a.put(fVar.f35390a, cVarM31847f.getValue());
        return false;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m31849h(b bVar) {
        Object objMo31743a = bVar.mo31743a();
        if (m31847f() == null && objMo31743a != null) {
            m31855q(new g(objMo31743a));
            return true;
        }
        if (m31847f() instanceof f) {
            f fVar = (f) m31847f();
            m31854p();
            ((e) m31847f()).f35389a.put(fVar.f35390a, objMo31743a);
            return false;
        }
        if (!(m31847f() instanceof d)) {
            return false;
        }
        ((d) m31847f()).f35388a.add(objMo31743a);
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m31850i() {
        return this.f35386a.size() == 1;
    }

    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public final Object m31851k(JsonObjectReader jsonObjectReader) {
        try {
            try {
                return Integer.valueOf(jsonObjectReader.mo30288e0());
            } catch (Exception unused) {
                return Double.valueOf(jsonObjectReader.mo30281O());
            }
        } catch (Exception unused2) {
            return Long.valueOf(jsonObjectReader.mo30276B0());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: o */
    public final void m31853o(final JsonObjectReader jsonObjectReader) {
        boolean zM31848g;
        a aVar = null;
        switch (a.f35387a[jsonObjectReader.peek().ordinal()]) {
            case 1:
                jsonObjectReader.m31878f();
                m31855q(new d(aVar));
                m31853o(jsonObjectReader);
            case 2:
                jsonObjectReader.m31879i();
                zM31848g = m31848g();
                break;
            case 3:
                jsonObjectReader.mo30292m();
                m31855q(new e(aVar));
                m31853o(jsonObjectReader);
            case 4:
                jsonObjectReader.mo30291k();
                zM31848g = m31848g();
                break;
            case 5:
                m31855q(new f(jsonObjectReader.mo30286a0()));
                m31853o(jsonObjectReader);
            case 6:
                zM31848g = m31849h(new b() { // from class: io.sentry.i0
                    @Override // io.sentry.JsonObjectDeserializer.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo31743a() {
                        return jsonObjectReader.mo30295s();
                    }
                });
                break;
            case 7:
                zM31848g = m31849h(new b() { // from class: io.sentry.j0
                    @Override // io.sentry.JsonObjectDeserializer.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo31743a() {
                        return this.f35360a.m31851k(jsonObjectReader);
                    }
                });
                break;
            case 8:
                zM31848g = m31849h(new b() { // from class: io.sentry.k0
                    @Override // io.sentry.JsonObjectDeserializer.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo31743a() {
                        return JsonObjectDeserializer.m31844l(jsonObjectReader);
                    }
                });
                break;
            case 9:
                jsonObjectReader.m31882v();
                zM31848g = m31849h(new b() { // from class: io.sentry.l0
                    @Override // io.sentry.JsonObjectDeserializer.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo31743a() {
                        return JsonObjectDeserializer.m31845m();
                    }
                });
                break;
            case 10:
                return;
            default:
                m31853o(jsonObjectReader);
        }
        if (zM31848g) {
            return;
        }
        m31853o(jsonObjectReader);
    }

    /* JADX INFO: renamed from: p */
    public final void m31854p() {
        if (this.f35386a.isEmpty()) {
            return;
        }
        ArrayList<c> arrayList = this.f35386a;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: q */
    public final void m31855q(c cVar) {
        this.f35386a.add(cVar);
    }

    /* JADX INFO: renamed from: io.sentry.m0$d */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public static final class d implements c {

        /* JADX INFO: renamed from: a */
        public final ArrayList<Object> f35388a;

        public d() {
            this.f35388a = new ArrayList<>();
        }

        @Override // io.sentry.JsonObjectDeserializer.c
        public Object getValue() {
            return this.f35388a;
        }

        public /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.sentry.m0$e */
    /* JADX INFO: compiled from: JsonObjectDeserializer.java */
    public static final class e implements c {

        /* JADX INFO: renamed from: a */
        public final HashMap<String, Object> f35389a;

        public e() {
            this.f35389a = new HashMap<>();
        }

        @Override // io.sentry.JsonObjectDeserializer.c
        public Object getValue() {
            return this.f35389a;
        }

        public /* synthetic */ e(a aVar) {
            this();
        }
    }
}
