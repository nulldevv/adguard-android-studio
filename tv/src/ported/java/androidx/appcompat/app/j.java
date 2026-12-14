package androidx.appcompat.app;

/** R8$$SyntheticClass */
public final class j implements androidx.core.view.KeyEventDispatcher$Component {
    public final androidx.appcompat.app.AppCompatDialog e;

    public j(androidx.appcompat.app.AppCompatDialog appCompatDialog) {
        this.e = appCompatDialog;
    }

    public final boolean superDispatchKeyEvent(android.view.KeyEvent keyEvent) {
        androidx.appcompat.app.AppCompatDialog appCompatDialog = this.e;
        return appCompatDialog.superDispatchKeyEvent(keyEvent);
    }
}
