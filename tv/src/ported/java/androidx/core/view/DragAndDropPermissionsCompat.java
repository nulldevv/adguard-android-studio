package androidx.core.view;

/** DragAndDropPermissionsCompat.java */
public final class DragAndDropPermissionsCompat {
    private final android.view.DragAndDropPermissions mDragAndDropPermissions;

    private DragAndDropPermissionsCompat(android.view.DragAndDropPermissions dragAndDropPermissions) {
        this.mDragAndDropPermissions = dragAndDropPermissions;
    }

    public static androidx.core.view.DragAndDropPermissionsCompat request(android.app.Activity activity, android.view.DragEvent dragEvent) {
        android.view.DragAndDropPermissions dragAndDropPermissions = androidx.core.view.DragAndDropPermissionsCompat$Api24Impl.requestDragAndDropPermissions(activity, dragEvent);
        if (dragAndDropPermissions == null) {
            return null;
        }
        return new androidx.core.view.DragAndDropPermissionsCompat(dragAndDropPermissions);
    }

    public void release() {
        android.view.DragAndDropPermissions dragAndDropPermissions = this.mDragAndDropPermissions;
        androidx.core.view.DragAndDropPermissionsCompat$Api24Impl.release(dragAndDropPermissions);
    }
}
