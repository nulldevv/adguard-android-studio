package androidx.core.view.inputmethod;

/** R8$$SyntheticClass */
public final class a implements androidx.core.view.inputmethod.InputConnectionCompat$OnCommitContentListener {
    public final android.view.View a;

    public a(android.view.View view) {
        this.a = view;
    }

    public final boolean onCommitContent(androidx.core.view.inputmethod.InputContentInfoCompat inputContentInfoCompat, int value, android.os.Bundle bundle) {
        android.view.View view = this.a;
        return androidx.core.view.inputmethod.InputConnectionCompat.a(view, inputContentInfoCompat, value, bundle);
    }
}
