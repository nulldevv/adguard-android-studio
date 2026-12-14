package androidx.activity.result;

/** R8$$SyntheticClass */
public final class a implements androidx.activity.result.ActivityResultCallback {
    public final kotlin.jvm.functions.Function1 a;

    public a(kotlin.jvm.functions.Function1 function1) {
        this.a = function1;
    }

    public final void onActivityResult(Object object) {
        kotlin.jvm.functions.Function1 function1 = this.a;
        androidx.activity.result.ActivityResultCallerKt.a(function1, object);
    }
}
