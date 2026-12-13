package p167S4;

import android.graphics.PointF;
import p176T4.JsonReader;

/* JADX INFO: renamed from: S4.A, reason: use source file name */
/* JADX INFO: compiled from: PathParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class PathParser2 implements ValueParser<PointF> {

    /* JADX INFO: renamed from: a */
    public static final PathParser2 f5265a = new PathParser2();

    @Override // p167S4.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo6045a(JsonReader jsonReader, float f9) {
        return JsonUtils.m6109e(jsonReader, f9);
    }
}
