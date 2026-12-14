package u3;

/** R8$$SyntheticClass */
public final class d implements com.adguard.mobile.multikit.common.storage.zip.ProgressCallback {
    public final kotlin.jvm.functions.Function1 a;

    public d(kotlin.jvm.functions.Function1 function1) {
        this.a = function1;
    }

    public final void onProgress(double value) {
        kotlin.jvm.functions.Function1 function1 = this.a;
        u3.e.c(function1, value);
    }
}
