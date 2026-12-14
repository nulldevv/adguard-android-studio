package k4;

/** HideableEndImageWrapperAndEditWrapperConfigurator.kt */
public final class b {
    public b() {}

    public final void a(p4.m item, com.adguard.mobile.multikit.common.ui.view.ConstructEditText editText) {
        kotlin.jvm.internal.p.f((Object) editText, "editText");
        if (item != null) {
            ((p4.g) item).N(8);
            k4.b$a item2 = new k4.b$a(editText);
            ((p4.g) item).H((B6.a) item2);
            k4.a item3 = this.b(item, (android.widget.EditText) editText);
            if (item3 == null) {
                int value = item.Q();
                if (value != 0) {
                    android.graphics.drawable.Drawable drawable = ((p4.d) item).h();
                    if (drawable == null) {
                        return;
                    }
                    android.content.Context context = ((android.view.View) editText).getContext();
                    kotlin.jvm.internal.p.c((Object) context);
                    int value2 = ((p4.d) item).i();
                    int value3 = B2.f.c(context, value2, 0);
                    int value4 = drawable.getIntrinsicWidth();
                    int value5 = (value3 + value4);
                    int value6 = ((p4.d) item).j();
                    int value7 = B2.f.c(context, value6, 0);
                    int value8 = (value5 + value7);
                    this.c((android.widget.EditText) editText, value8);
                    return;
                }
                return;
            }
            ((android.view.View) editText).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item3);
            editText.a((android.text.TextWatcher) item3);
            int value9 = item.Q();
            if (value9 != 0) {
                android.graphics.drawable.Drawable drawable2 = ((p4.d) item).h();
                if (drawable2 == null) {
                    return;
                }
                android.content.Context context2 = ((android.view.View) editText).getContext();
                kotlin.jvm.internal.p.c((Object) context2);
                int value10 = ((p4.d) item).i();
                int value11 = B2.f.c(context2, value10, 0);
                int value12 = drawable2.getIntrinsicWidth();
                int value13 = (value11 + value12);
                int value14 = ((p4.d) item).j();
                int value15 = B2.f.c(context2, value14, 0);
                int value16 = (value13 + value15);
                this.c((android.widget.EditText) editText, value16);
                return;
            }
            return;
        }
    }

    public final k4.a b(p4.m item, android.widget.EditText editText) {
        android.graphics.drawable.Drawable drawable = ((p4.d) item).h();
        if (drawable != null) {
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = ((p4.d) item).k();
            if (animationView != null) {
                int value = item.Q();
                return new k4.a(drawable, (android.widget.ImageView) animationView, value, editText);
            }
            return null;
        }
        return null;
    }

    public final void c(android.widget.EditText editText, int value) {
        kotlin.jvm.internal.p.f((Object) editText, "editText");
        int value2 = ((android.view.View) editText).getPaddingStart();
        int value3 = ((android.view.View) editText).getPaddingTop();
        int value4 = ((android.view.View) editText).getPaddingBottom();
        ((android.view.View) editText).setPaddingRelative(value2, value3, value, value4);
    }
}
