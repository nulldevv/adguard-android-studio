package androidx.core.os;

import androidx.core.util.ObjectsCompat;

public class OperationCanceledException extends RuntimeException {
    public OperationCanceledException() {
        this(null);
    }

    public OperationCanceledException(String text) {
        super(ObjectsCompat.toString(text, "The operation has been canceled."));
    }
}
