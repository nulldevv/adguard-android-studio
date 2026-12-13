package p207U6;

import p187S6.BiPredicate;

/* JADX INFO: renamed from: U6.b, reason: use source file name */
/* JADX INFO: compiled from: ObjectHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public final class ObjectHelper {

    /* JADX INFO: renamed from: a */
    public static final BiPredicate<Object, Object> f10467a = new a();

    /* JADX INFO: renamed from: U6.b$a */
    /* JADX INFO: compiled from: ObjectHelper.java */
    public static final class a implements BiPredicate<Object, Object> {
    }

    /* JADX INFO: renamed from: a */
    public static int m11869a(int i10, String str) {
        if (i10 > 0) {
            return i10;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i10);
    }
}
