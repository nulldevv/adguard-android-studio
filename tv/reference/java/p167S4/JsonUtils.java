package p167S4;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import java.util.ArrayList;
import java.util.List;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.s, reason: use source file name */
/* JADX INFO: compiled from: JsonUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class JsonUtils {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f5315a = JsonReader.a.m6366a("x", "y");

    /* JADX INFO: renamed from: S4.s$a */
    /* JADX INFO: compiled from: JsonUtils.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5316a;

        static {
            int[] iArr = new int[JsonReader.b.values().length];
            f5316a = iArr;
            try {
                iArr[JsonReader.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5316a[JsonReader.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5316a[JsonReader.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static PointF m6105a(JsonReader jsonReader, float f9) {
        jsonReader.mo6358i();
        float fMo6352O = (float) jsonReader.mo6352O();
        float fMo6352O2 = (float) jsonReader.mo6352O();
        while (jsonReader.mo6350J() != JsonReader.b.END_ARRAY) {
            jsonReader.mo6365w();
        }
        jsonReader.mo6361m();
        return new PointF(fMo6352O * f9, fMo6352O2 * f9);
    }

    /* JADX INFO: renamed from: b */
    public static PointF m6106b(JsonReader jsonReader, float f9) {
        float fMo6352O = (float) jsonReader.mo6352O();
        float fMo6352O2 = (float) jsonReader.mo6352O();
        while (jsonReader.mo6362o()) {
            jsonReader.mo6365w();
        }
        return new PointF(fMo6352O * f9, fMo6352O2 * f9);
    }

    /* JADX INFO: renamed from: c */
    public static PointF m6107c(JsonReader jsonReader, float f9) {
        jsonReader.mo6360l();
        float fM6111g = 0.0f;
        float fM6111g2 = 0.0f;
        while (jsonReader.mo6362o()) {
            int iMo6353S = jsonReader.mo6353S(f5315a);
            if (iMo6353S == 0) {
                fM6111g = m6111g(jsonReader);
            } else if (iMo6353S != 1) {
                jsonReader.mo6354T();
                jsonReader.mo6365w();
            } else {
                fM6111g2 = m6111g(jsonReader);
            }
        }
        jsonReader.mo6359j();
        return new PointF(fM6111g * f9, fM6111g2 * f9);
    }

    @ColorInt
    /* JADX INFO: renamed from: d */
    public static int m6108d(JsonReader jsonReader) {
        jsonReader.mo6358i();
        int iMo6352O = (int) (jsonReader.mo6352O() * 255.0d);
        int iMo6352O2 = (int) (jsonReader.mo6352O() * 255.0d);
        int iMo6352O3 = (int) (jsonReader.mo6352O() * 255.0d);
        while (jsonReader.mo6362o()) {
            jsonReader.mo6365w();
        }
        jsonReader.mo6361m();
        return Color.argb(255, iMo6352O, iMo6352O2, iMo6352O3);
    }

    /* JADX INFO: renamed from: e */
    public static PointF m6109e(JsonReader jsonReader, float f9) {
        int i9 = a.f5316a[jsonReader.mo6350J().ordinal()];
        if (i9 == 1) {
            return m6106b(jsonReader, f9);
        }
        if (i9 == 2) {
            return m6105a(jsonReader, f9);
        }
        if (i9 == 3) {
            return m6107c(jsonReader, f9);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.mo6350J());
    }

    /* JADX INFO: renamed from: f */
    public static List<PointF> m6110f(JsonReader jsonReader, float f9) {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo6358i();
        while (jsonReader.mo6350J() == JsonReader.b.BEGIN_ARRAY) {
            jsonReader.mo6358i();
            arrayList.add(m6109e(jsonReader, f9));
            jsonReader.mo6361m();
        }
        jsonReader.mo6361m();
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static float m6111g(JsonReader jsonReader) {
        JsonReader.b bVarMo6350J = jsonReader.mo6350J();
        int i9 = a.f5316a[bVarMo6350J.ordinal()];
        if (i9 == 1) {
            return (float) jsonReader.mo6352O();
        }
        if (i9 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarMo6350J);
        }
        jsonReader.mo6358i();
        float fMo6352O = (float) jsonReader.mo6352O();
        while (jsonReader.mo6362o()) {
            jsonReader.mo6365w();
        }
        jsonReader.mo6361m();
        return fMo6352O;
    }
}
