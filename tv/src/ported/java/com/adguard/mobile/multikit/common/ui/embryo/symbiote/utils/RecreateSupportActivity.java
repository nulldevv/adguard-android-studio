package com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils;

/** RecreateSupportActivity.kt */
public final class RecreateSupportActivity extends android.app.Activity {
    public static final com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a i;
    public final m6.g e;

    static {
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a item = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public RecreateSupportActivity() {
        super();
        y2.d item = y2.d.a;
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$f item2 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$f((String) null);
        m6.g item3 = m6.h.a((B6.a) item2);
        this.e = item3;
    }

    public static final p2.e a(com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity recreateSupportActivity) {
        return recreateSupportActivity.b();
    }

    public final p2.e b() {
        m6.g item = this.e;
        Object object = item.getValue();
        return (p2.e) object;
    }

    public void onBackPressed() {

    }

    public void onCreate(android.os.Bundle bundle) {
        p2.e item = this.b();
        y2.d item2 = y2.d.a;
        Class type = p2.M.class;
        kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
        Object object = item2.f((Object) kClass, (String) null);
        p2.M item3 = (p2.M) object;
        p2.O item4 = item3.getBackground();
        Class type2 = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b.class;
        kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
        kotlin.reflect.KClass[] array = new kotlin.reflect.KClass[1];
        array[0] = kClass2;
        Object object2 = p2.g.b(item, item4, 1000L, array, (String) null, true, false, (kotlin.jvm.functions.Function1) null, (B6.a) null, 464, (Object) null);
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b item5 = (com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$b) object2;
        if (item5 != null) {
            android.view.Window window = this.getWindow();
            if (window != null) {
                int value = item5.b();
                window.setNavigationBarColor(value);
                android.view.Window window2 = this.getWindow();
                if (window2 != null) {
                    int value2 = item5.b();
                    window2.setStatusBarColor(value2);
                    android.view.Window window3 = this.getWindow();
                    if (window3 == null) {
                        super.onCreate(bundle);
                        android.widget.ImageView imageView = new android.widget.ImageView((android.content.Context) this);
                        android.graphics.Bitmap bitmap = item5.a();
                        imageView.setImageBitmap(bitmap);
                        android.view.Window window4 = this.getWindow();
                        android.view.View view = window4.getDecorView();
                        kotlin.jvm.internal.p.d((Object) view, "null cannot be cast to non-null type android.view.ViewGroup");
                        android.view.ViewGroup viewGroup = (android.view.ViewGroup) view;
                        android.view.ViewGroup.LayoutParams layoutParams = new android.view.ViewGroup.LayoutParams(-1, -1);
                        viewGroup.addView((android.view.View) imageView, layoutParams);
                        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e item6 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e(this);
                        T3.e.b((android.view.View) imageView, (kotlin.jvm.functions.Function1) item6);
                        return;
                    }
                    int value3 = item5.b();
                    android.graphics.drawable.ColorDrawable colorDrawable = new android.graphics.drawable.ColorDrawable(value3);
                    window3.setBackgroundDrawable((android.graphics.drawable.Drawable) colorDrawable);
                    super.onCreate(bundle);
                    android.widget.ImageView imageView2 = new android.widget.ImageView((android.content.Context) this);
                    android.graphics.Bitmap bitmap2 = item5.a();
                    imageView2.setImageBitmap(bitmap2);
                    android.view.Window window5 = this.getWindow();
                    android.view.View view2 = window5.getDecorView();
                    kotlin.jvm.internal.p.d((Object) view2, "null cannot be cast to non-null type android.view.ViewGroup");
                    android.view.ViewGroup viewGroup2 = (android.view.ViewGroup) view2;
                    android.view.ViewGroup.LayoutParams layoutParams2 = new android.view.ViewGroup.LayoutParams(-1, -1);
                    viewGroup2.addView((android.view.View) imageView2, layoutParams2);
                    com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e item7 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e(this);
                    T3.e.b((android.view.View) imageView2, (kotlin.jvm.functions.Function1) item7);
                    return;
                }
                android.view.Window window6 = this.getWindow();
                if (window6 == null) {
                    super.onCreate(bundle);
                    android.widget.ImageView imageView3 = new android.widget.ImageView((android.content.Context) this);
                    android.graphics.Bitmap bitmap3 = item5.a();
                    imageView3.setImageBitmap(bitmap3);
                    android.view.Window window7 = this.getWindow();
                    android.view.View view3 = window7.getDecorView();
                    kotlin.jvm.internal.p.d((Object) view3, "null cannot be cast to non-null type android.view.ViewGroup");
                    android.view.ViewGroup viewGroup3 = (android.view.ViewGroup) view3;
                    android.view.ViewGroup.LayoutParams layoutParams3 = new android.view.ViewGroup.LayoutParams(-1, -1);
                    viewGroup3.addView((android.view.View) imageView3, layoutParams3);
                    com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e item8 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e(this);
                    T3.e.b((android.view.View) imageView3, (kotlin.jvm.functions.Function1) item8);
                    return;
                }
                int value4 = item5.b();
                android.graphics.drawable.ColorDrawable colorDrawable2 = new android.graphics.drawable.ColorDrawable(value4);
                window6.setBackgroundDrawable((android.graphics.drawable.Drawable) colorDrawable2);
                super.onCreate(bundle);
                android.widget.ImageView imageView4 = new android.widget.ImageView((android.content.Context) this);
                android.graphics.Bitmap bitmap4 = item5.a();
                imageView4.setImageBitmap(bitmap4);
                android.view.Window window8 = this.getWindow();
                android.view.View view4 = window8.getDecorView();
                kotlin.jvm.internal.p.d((Object) view4, "null cannot be cast to non-null type android.view.ViewGroup");
                android.view.ViewGroup viewGroup4 = (android.view.ViewGroup) view4;
                android.view.ViewGroup.LayoutParams layoutParams4 = new android.view.ViewGroup.LayoutParams(-1, -1);
                viewGroup4.addView((android.view.View) imageView4, layoutParams4);
                com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e item9 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e(this);
                T3.e.b((android.view.View) imageView4, (kotlin.jvm.functions.Function1) item9);
                return;
            }
            android.view.Window window9 = this.getWindow();
            if (window9 != null) {
                int value5 = item5.b();
                window9.setStatusBarColor(value5);
                android.view.Window window10 = this.getWindow();
                if (window10 == null) {
                    super.onCreate(bundle);
                    android.widget.ImageView imageView5 = new android.widget.ImageView((android.content.Context) this);
                    android.graphics.Bitmap bitmap5 = item5.a();
                    imageView5.setImageBitmap(bitmap5);
                    android.view.Window window11 = this.getWindow();
                    android.view.View view5 = window11.getDecorView();
                    kotlin.jvm.internal.p.d((Object) view5, "null cannot be cast to non-null type android.view.ViewGroup");
                    android.view.ViewGroup viewGroup5 = (android.view.ViewGroup) view5;
                    android.view.ViewGroup.LayoutParams layoutParams5 = new android.view.ViewGroup.LayoutParams(-1, -1);
                    viewGroup5.addView((android.view.View) imageView5, layoutParams5);
                    com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e item10 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e(this);
                    T3.e.b((android.view.View) imageView5, (kotlin.jvm.functions.Function1) item10);
                    return;
                }
                int value6 = item5.b();
                android.graphics.drawable.ColorDrawable colorDrawable3 = new android.graphics.drawable.ColorDrawable(value6);
                window10.setBackgroundDrawable((android.graphics.drawable.Drawable) colorDrawable3);
                super.onCreate(bundle);
                android.widget.ImageView imageView6 = new android.widget.ImageView((android.content.Context) this);
                android.graphics.Bitmap bitmap6 = item5.a();
                imageView6.setImageBitmap(bitmap6);
                android.view.Window window12 = this.getWindow();
                android.view.View view6 = window12.getDecorView();
                kotlin.jvm.internal.p.d((Object) view6, "null cannot be cast to non-null type android.view.ViewGroup");
                android.view.ViewGroup viewGroup6 = (android.view.ViewGroup) view6;
                android.view.ViewGroup.LayoutParams layoutParams6 = new android.view.ViewGroup.LayoutParams(-1, -1);
                viewGroup6.addView((android.view.View) imageView6, layoutParams6);
                com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e item11 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e(this);
                T3.e.b((android.view.View) imageView6, (kotlin.jvm.functions.Function1) item11);
                return;
            }
            android.view.Window window13 = this.getWindow();
            if (window13 == null) {
                super.onCreate(bundle);
                android.widget.ImageView imageView7 = new android.widget.ImageView((android.content.Context) this);
                android.graphics.Bitmap bitmap7 = item5.a();
                imageView7.setImageBitmap(bitmap7);
                android.view.Window window14 = this.getWindow();
                android.view.View view7 = window14.getDecorView();
                kotlin.jvm.internal.p.d((Object) view7, "null cannot be cast to non-null type android.view.ViewGroup");
                android.view.ViewGroup viewGroup7 = (android.view.ViewGroup) view7;
                android.view.ViewGroup.LayoutParams layoutParams7 = new android.view.ViewGroup.LayoutParams(-1, -1);
                viewGroup7.addView((android.view.View) imageView7, layoutParams7);
                com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e item12 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e(this);
                T3.e.b((android.view.View) imageView7, (kotlin.jvm.functions.Function1) item12);
                return;
            }
            int value7 = item5.b();
            android.graphics.drawable.ColorDrawable colorDrawable4 = new android.graphics.drawable.ColorDrawable(value7);
            window13.setBackgroundDrawable((android.graphics.drawable.Drawable) colorDrawable4);
            super.onCreate(bundle);
            android.widget.ImageView imageView8 = new android.widget.ImageView((android.content.Context) this);
            android.graphics.Bitmap bitmap8 = item5.a();
            imageView8.setImageBitmap(bitmap8);
            android.view.Window window15 = this.getWindow();
            android.view.View view8 = window15.getDecorView();
            kotlin.jvm.internal.p.d((Object) view8, "null cannot be cast to non-null type android.view.ViewGroup");
            android.view.ViewGroup viewGroup8 = (android.view.ViewGroup) view8;
            android.view.ViewGroup.LayoutParams layoutParams8 = new android.view.ViewGroup.LayoutParams(-1, -1);
            viewGroup8.addView((android.view.View) imageView8, layoutParams8);
            com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e item13 = new com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$e(this);
            T3.e.b((android.view.View) imageView8, (kotlin.jvm.functions.Function1) item13);
            return;
        }
        p2.e item14 = this.b();
        com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$c item15 = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$c.a;
        Class type3 = com.adguard.mobile.multikit.common.ui.embryo.symbiote.utils.RecreateSupportActivity$c.class;
        kotlin.reflect.KClass kClass3 = kotlin.jvm.internal.G.b(type3);
        item14.b((Object) kClass3, (Object) item15);
        super.onCreate(bundle);
        this.finish();
    }
}
