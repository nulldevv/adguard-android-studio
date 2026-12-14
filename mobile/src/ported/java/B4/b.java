package B4;

/** CustomActInflater.kt */
public final class b extends B4.a {
    public String d;
    public int e;
    public kotlin.jvm.functions.Function2 f;

    public b(int value) {
        super(value);
    }

    public int d() {
        return this.e;
    }

    public void e(android.view.ViewGroup rootView, y4.p dialog, int value) {
        kotlin.jvm.internal.p.g((Object) rootView, "rootView");
        kotlin.jvm.internal.p.g((Object) dialog, "dialog");
        C3.a item = B4.a.c();
        String text = this.f();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Starting custom ");
        stringBuilder.append(text);
        stringBuilder.append(" act inflating");
        String text2 = stringBuilder.toString();
        item.debug(text2);
        android.content.Context context = ((android.view.View) rootView).getContext();
        androidx.core.widget.NestedScrollView nestedScrollView = new androidx.core.widget.NestedScrollView(context);
        if (value <= 0) {
            androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams = new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams(-1, -1);
            layoutParams.topToTop = 0;
            layoutParams.bottomToBottom = 0;
            layoutParams.startToStart = 0;
            layoutParams.endToEnd = 0;
            e7.E item2 = e7.E.a;
            rootView.addView((android.view.View) nestedScrollView, (android.view.ViewGroup.LayoutParams) layoutParams);
            android.content.Context context2 = ((android.view.View) rootView).getContext();
            android.view.LayoutInflater layoutInflater = android.view.LayoutInflater.from(context2);
            int value2 = this.d();
            android.view.View view = layoutInflater.inflate(value2, (android.view.ViewGroup) nestedScrollView, true);
            kotlin.jvm.functions.Function2 function2 = this.f;
            if (function2 == null) {
                C3.a item3 = B4.a.c();
                String text3 = this.f();
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Custom act ");
                stringBuilder2.append(text3);
                stringBuilder2.append(" has been inflated successfully");
                String text4 = stringBuilder2.toString();
                item3.debug(text4);
                return;
            }
            kotlin.jvm.internal.p.e((Object) view, "null cannot be cast to non-null type android.view.ViewGroup");
            android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
            android.view.View view2 = viewGroup.getChildAt(0);
            kotlin.jvm.internal.p.f((Object) view2, "getChildAt(...)");
            function2.invoke((Object) view2, (Object) dialog);
            C3.a item4 = B4.a.c();
            String text5 = this.f();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append("Custom act ");
            stringBuilder3.append(text5);
            stringBuilder3.append(" has been inflated successfully");
            String text6 = stringBuilder3.toString();
            item4.debug(text6);
            return;
        }
        nestedScrollView.setFillViewport(true);
        ((android.view.View) nestedScrollView).setMinimumHeight(value);
        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams2 = new androidx.constraintlayout.widget.ConstraintLayout$LayoutParams(-1, -1);
        layoutParams2.topToTop = 0;
        layoutParams2.bottomToBottom = 0;
        layoutParams2.startToStart = 0;
        layoutParams2.endToEnd = 0;
        e7.E item5 = e7.E.a;
        rootView.addView((android.view.View) nestedScrollView, (android.view.ViewGroup.LayoutParams) layoutParams2);
        android.content.Context context3 = ((android.view.View) rootView).getContext();
        android.view.LayoutInflater layoutInflater2 = android.view.LayoutInflater.from(context3);
        int value3 = this.d();
        android.view.View view3 = layoutInflater2.inflate(value3, (android.view.ViewGroup) nestedScrollView, true);
        kotlin.jvm.functions.Function2 function22 = this.f;
        if (function22 == null) {
            C3.a item6 = B4.a.c();
            String text7 = this.f();
            StringBuilder stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Custom act ");
            stringBuilder4.append(text7);
            stringBuilder4.append(" has been inflated successfully");
            String text8 = stringBuilder4.toString();
            item6.debug(text8);
            return;
        }
        kotlin.jvm.internal.p.e((Object) view3, "null cannot be cast to non-null type android.view.ViewGroup");
        android.view.ViewGroup viewGroup2 = (android.view.ViewGroup) view3;
        android.view.View view4 = viewGroup2.getChildAt(0);
        kotlin.jvm.internal.p.f((Object) view4, "getChildAt(...)");
        function22.invoke((Object) view4, (Object) dialog);
        C3.a item7 = B4.a.c();
        String text9 = this.f();
        StringBuilder stringBuilder5 = new StringBuilder();
        stringBuilder5.append("Custom act ");
        stringBuilder5.append(text9);
        stringBuilder5.append(" has been inflated successfully");
        String text10 = stringBuilder5.toString();
        item7.debug(text10);
    }

    public String f() {
        return this.d;
    }

    public void g(int value) {
        this.e = value;
    }

    public void h(String text) {
        this.d = text;
    }

    public final void i(String name, int value, kotlin.jvm.functions.Function2 inflaterPayload) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        kotlin.jvm.internal.p.g((Object) inflaterPayload, "inflaterPayload");
        this.h(name);
        this.g(value);
        this.f = inflaterPayload;
    }
}
