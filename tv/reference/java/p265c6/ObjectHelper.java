package p265c6;

import p241a6.BiPredicate;

/* JADX INFO: renamed from: c6.b, reason: use source file name */
/* JADX INFO: compiled from: ObjectHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public final class ObjectHelper {

    /* JADX INFO: renamed from: a */
    public static final BiPredicate<Object, Object> f8544a = new a();

    /* JADX INFO: renamed from: c6.b$a */
    /* JADX INFO: compiled from: ObjectHelper.java */
    public static final class a implements BiPredicate<Object, Object> {
    }

    /* JADX INFO: renamed from: a */
    public static int m10291a(int i9, String str) {
        if (i9 > 0) {
            return i9;
        }
        throw new IllegalArgumentException(str + " > 0 required but it was " + i9);
    }
}
