package o4;

/** SwitchTextIconSyncWrapper.kt */
public final class m extends o4.n {
    public static final o4.m$a D;
    public android.graphics.drawable.Drawable A;
    public kotlin.jvm.functions.Function1 B;
    public final B6.a C;
    public final CharSequence u;
    public final CharSequence v;
    public CharSequence w;
    public final kotlin.jvm.functions.Function1 x;
    public android.graphics.drawable.Drawable y;
    public android.graphics.drawable.Drawable z;

    static {
        o4.m$a item = new o4.m$a((kotlin.jvm.internal.h) null);
        D = item;
    }

    public m(boolean flag, String text, int value, int value2, int value3, int value4, int value5, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, kotlin.jvm.functions.Function1 function1, android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2, android.graphics.drawable.Drawable drawable3, kotlin.jvm.functions.Function1 function12, kotlin.jvm.functions.Function1 function13, B6.a item) {
        super(flag, text, value, value2, value3, value4, value5, function13, item);
        this.u = charSequence;
        this.v = charSequence2;
        this.w = charSequence3;
        this.x = function1;
        this.y = drawable;
        this.z = drawable2;
        this.A = drawable3;
        this.B = function12;
        this.C = item;
        boolean flag2 = this.isChecked();
        this.y(flag2);
        boolean flag3 = this.isChecked();
        this.x(flag3);
    }

    public m(boolean flag, String text, int value, int value2, int value3, int value4, int value5, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, kotlin.jvm.functions.Function1 function1, android.graphics.drawable.Drawable drawable, android.graphics.drawable.Drawable drawable2, android.graphics.drawable.Drawable drawable3, kotlin.jvm.functions.Function1 function12, kotlin.jvm.functions.Function1 function13, B6.a item, kotlin.jvm.internal.h item2) {
        this(flag, text, value, value2, value3, value4, value5, charSequence, charSequence2, charSequence3, function1, drawable, drawable2, drawable3, function12, function13, item);
    }

    public static void r(o4.m item, android.widget.CompoundButton compoundButton, boolean flag) {
        o4.m.w(item, compoundButton, flag);
    }

    public static final void w(o4.m item, android.widget.CompoundButton compoundButton, boolean flag) {
        kotlin.jvm.internal.p.f((Object) item, "this$0");
        kotlin.jvm.internal.p.f((Object) compoundButton, "<anonymous parameter 0>");
        item.y(flag);
        item.x(flag);
        kotlin.jvm.functions.Function1 function1 = ((o4.n) item).c();
        if (function1 == null) {
            return;
        }
        Boolean item2 = Boolean.valueOf(flag);
        function1.invoke((Object) item2);
    }

    public void h(boolean flag) {
        super.h(flag);
        this.y(flag);
        boolean flag2 = this.isChecked();
        this.x(flag2);
    }

    public void j(com.adguard.mobile.multikit.common.ui.view.ConstructSwitch constructSwitch) {
        kotlin.jvm.internal.p.f((Object) constructSwitch, "<this>");
        o4.l item = new o4.l(this);
        ((android.widget.CompoundButton) constructSwitch).setOnCheckedChangeListener((android.widget.CompoundButton.OnCheckedChangeListener) item);
    }

    public final void s(android.graphics.drawable.Drawable drawable) {
        this.y = drawable;
    }

    public void setChecked(boolean flag) {
        super.setChecked(flag);
        this.y(flag);
        boolean flag2 = this.isChecked();
        this.x(flag2);
    }

    public final void t(android.graphics.drawable.Drawable drawable) {
        this.A = drawable;
    }

    public void toggle() {
        super.toggle();
        boolean flag = this.isChecked();
        this.y(flag);
        boolean flag2 = this.isChecked();
        this.x(flag2);
    }

    public final void u(CharSequence charSequence) {
        this.w = charSequence;
    }

    public final void v(android.graphics.drawable.Drawable drawable) {
        this.z = drawable;
    }

    public final void x(boolean flag) {
        android.graphics.drawable.Drawable drawable = this.A;
        if (drawable == null) {
            android.graphics.drawable.Drawable drawable2 = this.y;
            if (drawable2 != null) {
                android.graphics.drawable.Drawable drawable3 = this.z;
                if (drawable3 != null) {
                    kotlin.jvm.functions.Function1 function1 = this.B;
                    if (!flag) {
                        function1.invoke((Object) drawable3);
                        return;
                    }
                    function1.invoke((Object) drawable2);
                    return;
                }
                return;
            }
            return;
        }
    }

    public final void y(boolean flag) {
        CharSequence charSequence = this.w;
        if (charSequence == null) {
            kotlin.jvm.functions.Function1 function1 = this.x;
            if (!flag) {
                CharSequence charSequence2 = this.v;
                function1.invoke((Object) charSequence2);
                return;
            }
            CharSequence charSequence3 = this.u;
            function1.invoke((Object) charSequence3);
            return;
        }
        int value = charSequence.length();
        if (value != 0) {
            return;
        }
        kotlin.jvm.functions.Function1 function12 = this.x;
        if (!flag) {
            CharSequence charSequence4 = this.v;
            function12.invoke((Object) charSequence4);
            return;
        }
        CharSequence charSequence5 = this.u;
        function12.invoke((Object) charSequence5);
    }
}
