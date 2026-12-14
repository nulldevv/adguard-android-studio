package M4;

/** PopupRecyclerImpl.kt */
public final class c implements M4.d {
    public final android.widget.PopupWindow a;
    public final int b;
    public final android.view.View c;
    public final android.view.View d;

    public c(android.widget.PopupWindow popupWindow, int value, android.view.View anchor, android.view.View layout) {
        kotlin.jvm.internal.p.g((Object) popupWindow, "popupWindow");
        kotlin.jvm.internal.p.g((Object) anchor, "anchor");
        kotlin.jvm.internal.p.g((Object) layout, "layout");
        this.a = popupWindow;
        this.b = value;
        this.c = anchor;
        this.d = layout;
    }

    public void a(int value, int value2) {
        this.c();
        android.widget.PopupWindow popupWindow = this.a;
        android.view.View view = this.c;
        android.view.View view2 = this.d;
        int value3 = view2.getMeasuredHeight();
        int value4 = (value2 - value3);
        android.view.View view3 = this.c;
        int value5 = view3.getHeight();
        int value6 = (value4 - value5);
        int value7 = this.b;
        popupWindow.showAsDropDown(view, value, value6, value7);
    }

    public void b(int value, int value2) {
        android.view.View view = this.c;
        int value3 = view.getHeight();
        int value4 = (value3 - value2);
        android.view.View view2 = this.d;
        int value5 = view2.getMeasuredHeight();
        int value6 = (value4 - value5);
        if (value6 >= 0) {
            android.view.View view3 = this.c;
            int value7 = view3.getHeight();
            int value8 = (value2 - value7);
            this.c();
            android.widget.PopupWindow popupWindow = this.a;
            android.view.View view4 = this.c;
            popupWindow.showAsDropDown(view4, value, value8, 0);
            return;
        }
        android.view.View view5 = this.d;
        int value9 = view5.getMeasuredHeight();
        int value10 = -value9;
        this.c();
        android.widget.PopupWindow popupWindow2 = this.a;
        android.view.View view6 = this.c;
        popupWindow2.showAsDropDown(view6, value, value10, 0);
    }

    public final void c() {
        android.widget.PopupWindow popupWindow = this.a;
        android.view.View view = popupWindow.getContentView();
        kotlin.jvm.internal.p.f((Object) view, "getContentView(...)");
        W4.r.c(view);
        android.widget.PopupWindow popupWindow2 = this.a;
        android.view.View view2 = popupWindow2.getContentView();
        view2.setAlpha(1.0f);
    }
}
