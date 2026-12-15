package androidx.core.text;

import androidx.core.text.PrecomputedTextCompat$Params;
import androidx.core.text.PrecomputedTextCompat$PrecomputedTextFutureTask$PrecomputedTextCallback;
import java.util.concurrent.FutureTask;

/** PrecomputedTextCompat.java */
class PrecomputedTextCompat$PrecomputedTextFutureTask extends FutureTask {
    public PrecomputedTextCompat$PrecomputedTextFutureTask(PrecomputedTextCompat$Params params, CharSequence charSequence) {
        super(new PrecomputedTextCompat$PrecomputedTextFutureTask$PrecomputedTextCallback(params, charSequence));
    }
}
