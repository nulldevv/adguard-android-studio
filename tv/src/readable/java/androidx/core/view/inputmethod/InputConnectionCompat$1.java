package androidx.core.view.inputmethod;

import android.os.Bundle;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.view.inputmethod.InputContentInfo;
import androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener;

/** InputConnectionCompat.java */
class InputConnectionCompat$1 extends InputConnectionWrapper {
    final InputConnectionCompat$OnCommitContentListener val$listener;

    public InputConnectionCompat$1(InputConnection inputConnection, boolean flag, InputConnectionCompat$OnCommitContentListener val$listener) {
        super(inputConnection, flag);
        this.val$listener = val$listener;
    }

    public boolean commitContent(InputContentInfo inputContentInfo, int number, Bundle bundle) {
        return this.val$listener.onCommitContent(InputContentInfoCompat.wrap(inputContentInfo), number, bundle) ? true : super.commitContent(inputContentInfo, number, bundle);
    }
}
