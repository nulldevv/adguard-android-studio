package androidx.core.graphics;

/** Shader.kt */
public final class ShaderKt {
    private ShaderKt() {}

    public static final void transform(android.graphics.Shader shader, kotlin.jvm.functions.Function1 function1) {
        android.graphics.Matrix matrix = new android.graphics.Matrix();
        shader.getLocalMatrix(matrix);
        function1.invoke((Object) matrix);
        shader.setLocalMatrix(matrix);
    }
}
