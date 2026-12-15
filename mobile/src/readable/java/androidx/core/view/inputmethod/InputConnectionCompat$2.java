package androidx.core.view.inputmethod;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener;

/** InputConnectionCompat.java */
class InputConnectionCompat$2 extends InputConnectionWrapper {
    final InputConnectionCompat$OnCommitContentListener val$listener;

    public InputConnectionCompat$2(InputConnection inputConnection, boolean flag, InputConnectionCompat$OnCommitContentListener val$listener) {
        super(inputConnection, flag);
        this.val$listener = val$listener;
    }

    public boolean performPrivateCommand(String text, Bundle bundle) {
        return InputConnectionCompat.handlePerformPrivateCommand(text, bundle, this.val$listener) ? true : super.performPrivateCommand(text, bundle);
    }
}
