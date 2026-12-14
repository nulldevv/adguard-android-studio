package androidx.core.view;

/** DragAndDropPermissionsCompat.java */
class DragAndDropPermissionsCompat$Api24Impl {
    private DragAndDropPermissionsCompat$Api24Impl() {}

    public static void release(android.view.DragAndDropPermissions dragAndDropPermissions) {
        dragAndDropPermissions.release();
    }

    public static android.view.DragAndDropPermissions requestDragAndDropPermissions(android.app.Activity activity, android.view.DragEvent dragEvent) {
        return activity.requestDragAndDropPermissions(dragEvent);
    }
}
