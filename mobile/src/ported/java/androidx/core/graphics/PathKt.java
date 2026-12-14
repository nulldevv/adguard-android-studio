package androidx.core.graphics;

/** Path.kt */
public final class PathKt {
    private PathKt() {}

    public static final android.graphics.Path and(android.graphics.Path path, android.graphics.Path path2) {
        android.graphics.Path path3 = new android.graphics.Path();
        android.graphics.Path.Op item = android.graphics.Path.Op.INTERSECT;
        path3.op(path, path2, item);
        return path3;
    }

    public static final Iterable flatten(android.graphics.Path path, float value) {
        java.util.Collection collection = androidx.core.graphics.PathUtils.flatten(path, value);
        return collection;
    }

    public static Iterable flatten$default(android.graphics.Path path, float value, int value2, Object object) {
        int value3 = (value2 & 1);
        if (value3 == 0) {
            return androidx.core.graphics.PathKt.flatten(path, value);
        }
        return androidx.core.graphics.PathKt.flatten(path, 0.5f);
    }

    public static final android.graphics.Path minus(android.graphics.Path path, android.graphics.Path path2) {
        android.graphics.Path path3 = new android.graphics.Path(path);
        android.graphics.Path.Op item = android.graphics.Path.Op.DIFFERENCE;
        path3.op(path2, item);
        return path3;
    }

    public static final android.graphics.Path or(android.graphics.Path path, android.graphics.Path path2) {
        android.graphics.Path path3 = new android.graphics.Path(path);
        android.graphics.Path.Op item = android.graphics.Path.Op.UNION;
        path3.op(path2, item);
        return path3;
    }

    public static final android.graphics.Path plus(android.graphics.Path path, android.graphics.Path path2) {
        android.graphics.Path path3 = new android.graphics.Path(path);
        android.graphics.Path.Op item = android.graphics.Path.Op.UNION;
        path3.op(path2, item);
        return path3;
    }

    public static final android.graphics.Path xor(android.graphics.Path path, android.graphics.Path path2) {
        android.graphics.Path path3 = new android.graphics.Path(path);
        android.graphics.Path.Op item = android.graphics.Path.Op.XOR;
        path3.op(path2, item);
        return path3;
    }
}
