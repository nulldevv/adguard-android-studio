package q5;

/** HideableEndImageWrapperAndEditWrapperConfigurator.kt */
public final class b {
    public b() {}

    public final void a(u5.m item, com.adguard.mobile.multikit.common.ui.view.ConstructEditText editText) {
        kotlin.jvm.internal.p.g((Object) editText, "editText");
        if (item != null) {
            ((u5.g) item).setEndIconVisibility(8);
            q5.b$a item2 = new q5.b$a(editText);
            ((u5.g) item).N((t7.a) item2);
            q5.a item3 = this.b(item, (android.widget.EditText) editText);
            if (item3 == null) {
                int value = item.V();
                if (value != 0) {
                    android.graphics.drawable.Drawable drawable = ((u5.d) item).n();
                    if (drawable == null) {
                        return;
                    }
                    android.content.Context context = ((android.view.View) editText).getContext();
                    kotlin.jvm.internal.p.d((Object) context);
                    int value2 = ((u5.d) item).o();
                    int value3 = y3.f.c(context, value2, 0);
                    int value4 = drawable.getIntrinsicWidth();
                    int value5 = (value3 + value4);
                    int value6 = ((u5.d) item).p();
                    int value7 = y3.f.c(context, value6, 0);
                    int value8 = (value5 + value7);
                    this.c((android.widget.EditText) editText, value8);
                    return;
                }
                return;
            }
            ((android.view.View) editText).setOnFocusChangeListener((android.view.View.OnFocusChangeListener) item3);
            editText.a((android.text.TextWatcher) item3);
            int value9 = item.V();
            if (value9 != 0) {
                android.graphics.drawable.Drawable drawable2 = ((u5.d) item).n();
                if (drawable2 == null) {
                    return;
                }
                android.content.Context context2 = ((android.view.View) editText).getContext();
                kotlin.jvm.internal.p.d((Object) context2);
                int value10 = ((u5.d) item).o();
                int value11 = y3.f.c(context2, value10, 0);
                int value12 = drawable2.getIntrinsicWidth();
                int value13 = (value11 + value12);
                int value14 = ((u5.d) item).p();
                int value15 = y3.f.c(context2, value14, 0);
                int value16 = (value13 + value15);
                this.c((android.widget.EditText) editText, value16);
                return;
            }
            return;
        }
    }

    public final q5.a b(u5.m item, android.widget.EditText editText) {
        android.graphics.drawable.Drawable drawable = ((u5.d) item).n();
        if (drawable != null) {
            com.adguard.mobile.multikit.common.ui.view.AnimationView animationView = ((u5.d) item).q();
            if (animationView != null) {
                int value = item.V();
                return new q5.a(drawable, (android.widget.ImageView) animationView, value, editText);
            }
            return null;
        }
        return null;
    }

    public final void c(android.widget.EditText editText, int value) {
        kotlin.jvm.internal.p.g((Object) editText, "editText");
        int value2 = ((android.view.View) editText).getPaddingStart();
        int value3 = ((android.view.View) editText).getPaddingTop();
        int value4 = ((android.view.View) editText).getPaddingBottom();
        ((android.view.View) editText).setPaddingRelative(value2, value3, value, value4);
    }
}
