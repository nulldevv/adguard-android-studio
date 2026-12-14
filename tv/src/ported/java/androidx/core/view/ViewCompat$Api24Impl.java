package androidx.core.view;

/** ViewCompat.java */
class ViewCompat$Api24Impl {
    private ViewCompat$Api24Impl() {}

    public static void cancelDragAndDrop(android.view.View view) {
        view.cancelDragAndDrop();
    }

    public static void dispatchFinishTemporaryDetach(android.view.View view) {
        view.dispatchFinishTemporaryDetach();
    }

    public static void dispatchStartTemporaryDetach(android.view.View view) {
        view.dispatchStartTemporaryDetach();
    }

    public static void setPointerIcon(android.view.View view, android.view.PointerIcon pointerIcon) {
        view.setPointerIcon(pointerIcon);
    }

    public static boolean startDragAndDrop(android.view.View view, android.content.ClipData clipData, android.view.View.DragShadowBuilder dragShadowBuilder, Object object, int value) {
        return view.startDragAndDrop(clipData, dragShadowBuilder, object, value);
    }

    public static void updateDragShadow(android.view.View view, android.view.View.DragShadowBuilder dragShadowBuilder) {
        view.updateDragShadow(dragShadowBuilder);
    }
}
