package androidx.appcompat.view;

/** ActionMode.java */
public interface ActionMode$Callback {
    boolean onActionItemClicked(androidx.appcompat.view.ActionMode actionMode, android.view.MenuItem menuItem);

    boolean onCreateActionMode(androidx.appcompat.view.ActionMode actionMode, android.view.Menu menu);

    void onDestroyActionMode(androidx.appcompat.view.ActionMode actionMode);

    boolean onPrepareActionMode(androidx.appcompat.view.ActionMode actionMode, android.view.Menu menu);
}
