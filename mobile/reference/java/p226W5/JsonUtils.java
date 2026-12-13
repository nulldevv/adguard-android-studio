package p226W5;

import android.graphics.Color;
import android.graphics.PointF;
import androidx.annotation.ColorInt;
import java.util.ArrayList;
import java.util.List;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.s, reason: use source file name */
/* JADX INFO: compiled from: JsonUtils.java */
/* JADX INFO: loaded from: classes2.dex */
public class JsonUtils {

    /* JADX INFO: renamed from: a */
    public static final JsonReader.a f11796a = JsonReader.a.m13549a("x", "y");

    /* JADX INFO: renamed from: W5.s$a */
    /* JADX INFO: compiled from: JsonUtils.java */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f11797a;

        static {
            int[] iArr = new int[JsonReader.b.values().length];
            f11797a = iArr;
            try {
                iArr[JsonReader.b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11797a[JsonReader.b.BEGIN_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11797a[JsonReader.b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static PointF m13097a(JsonReader jsonReader, float f10) {
        jsonReader.mo13540i();
        float fMo13535O = (float) jsonReader.mo13535O();
        float fMo13535O2 = (float) jsonReader.mo13535O();
        while (jsonReader.mo13533K() != JsonReader.b.END_ARRAY) {
            jsonReader.mo13548x();
        }
        jsonReader.mo13544n();
        return new PointF(fMo13535O * f10, fMo13535O2 * f10);
    }

    /* JADX INFO: renamed from: b */
    public static PointF m13098b(JsonReader jsonReader, float f10) {
        float fMo13535O = (float) jsonReader.mo13535O();
        float fMo13535O2 = (float) jsonReader.mo13535O();
        while (jsonReader.mo13545p()) {
            jsonReader.mo13548x();
        }
        return new PointF(fMo13535O * f10, fMo13535O2 * f10);
    }

    /* JADX INFO: renamed from: c */
    public static PointF m13099c(JsonReader jsonReader, float f10) {
        jsonReader.mo13543m();
        float fM13103g = 0.0f;
        float fM13103g2 = 0.0f;
        while (jsonReader.mo13545p()) {
            int iMo13536R = jsonReader.mo13536R(f11796a);
            if (iMo13536R == 0) {
                fM13103g = m13103g(jsonReader);
            } else if (iMo13536R != 1) {
                jsonReader.mo13537X();
                jsonReader.mo13548x();
            } else {
                fM13103g2 = m13103g(jsonReader);
            }
        }
        jsonReader.mo13541k();
        return new PointF(fM13103g * f10, fM13103g2 * f10);
    }

    @ColorInt
    /* JADX INFO: renamed from: d */
    public static int m13100d(JsonReader jsonReader) {
        jsonReader.mo13540i();
        int iMo13535O = (int) (jsonReader.mo13535O() * 255.0d);
        int iMo13535O2 = (int) (jsonReader.mo13535O() * 255.0d);
        int iMo13535O3 = (int) (jsonReader.mo13535O() * 255.0d);
        while (jsonReader.mo13545p()) {
            jsonReader.mo13548x();
        }
        jsonReader.mo13544n();
        return Color.argb(255, iMo13535O, iMo13535O2, iMo13535O3);
    }

    /* JADX INFO: renamed from: e */
    public static PointF m13101e(JsonReader jsonReader, float f10) {
        int i10 = a.f11797a[jsonReader.mo13533K().ordinal()];
        if (i10 == 1) {
            return m13098b(jsonReader, f10);
        }
        if (i10 == 2) {
            return m13097a(jsonReader, f10);
        }
        if (i10 == 3) {
            return m13099c(jsonReader, f10);
        }
        throw new IllegalArgumentException("Unknown point starts with " + jsonReader.mo13533K());
    }

    /* JADX INFO: renamed from: f */
    public static List<PointF> m13102f(JsonReader jsonReader, float f10) {
        ArrayList arrayList = new ArrayList();
        jsonReader.mo13540i();
        while (jsonReader.mo13533K() == JsonReader.b.BEGIN_ARRAY) {
            jsonReader.mo13540i();
            arrayList.add(m13101e(jsonReader, f10));
            jsonReader.mo13544n();
        }
        jsonReader.mo13544n();
        return arrayList;
    }

    /* JADX INFO: renamed from: g */
    public static float m13103g(JsonReader jsonReader) {
        JsonReader.b bVarMo13533K = jsonReader.mo13533K();
        int i10 = a.f11797a[bVarMo13533K.ordinal()];
        if (i10 == 1) {
            return (float) jsonReader.mo13535O();
        }
        if (i10 != 2) {
            throw new IllegalArgumentException("Unknown value for token of type " + bVarMo13533K);
        }
        jsonReader.mo13540i();
        float fMo13535O = (float) jsonReader.mo13535O();
        while (jsonReader.mo13545p()) {
            jsonReader.mo13548x();
        }
        jsonReader.mo13544n();
        return fMo13535O;
    }
}
