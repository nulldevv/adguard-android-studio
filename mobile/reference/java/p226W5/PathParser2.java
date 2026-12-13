package p226W5;

import android.graphics.PointF;
import p236X5.JsonReader;

/* JADX INFO: renamed from: W5.A, reason: use source file name */
/* JADX INFO: compiled from: PathParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class PathParser2 implements ValueParser<PointF> {

    /* JADX INFO: renamed from: a */
    public static final PathParser2 f11746a = new PathParser2();

    @Override // p226W5.ValueParser
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public PointF mo13037a(JsonReader jsonReader, float f10) {
        return JsonUtils.m13101e(jsonReader, f10);
    }
}
