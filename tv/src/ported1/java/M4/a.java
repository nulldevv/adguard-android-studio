package M4;

/** FontAssetManager.java */
public class a {
    public final N4.i a;
    public final java.util.Map b;
    public final java.util.Map c;
    public final android.content.res.AssetManager d;
    public com.airbnb.lottie.a e;
    public String f;

    public a(android.graphics.drawable.Drawable.Callback callback, com.airbnb.lottie.a item) {
        N4.i item2 = new N4.i();
        this.a = item2;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.b = hashMap;
        java.util.HashMap hashMap2 = new java.util.HashMap();
        this.c = hashMap2;
        this.f = ".ttf";
        this.e = item;
        boolean flag = callback instanceof android.view.View;
        if (flag) {
            android.view.View view = (android.view.View) callback;
            android.content.Context context = view.getContext();
            android.content.res.AssetManager assetManager = context.getAssets();
            this.d = assetManager;
            return;
        }
        U4.d.c("LottieDrawable must be inside of a view for images to work.");
        this.d = null;
    }

    public final android.graphics.Typeface a(String text) {
        java.util.Map map = this.c;
        Object object = map.get((Object) text);
        android.graphics.Typeface typeface = (android.graphics.Typeface) object;
        if (typeface == null) {
            com.airbnb.lottie.a item = this.e;
            if (item == null) {
                com.airbnb.lottie.a item2 = this.e;
                if (item2 == null) {
                    if (0 != 0) {
                        java.util.Map map2 = this.c;
                        map2.put((Object) text, (Object) null);
                        return null;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("fonts/");
                    stringBuilder.append(text);
                    String text2 = this.f;
                    stringBuilder.append(text2);
                    String text3 = stringBuilder.toString();
                    android.content.res.AssetManager assetManager = this.d;
                    android.graphics.Typeface typeface2 = android.graphics.Typeface.createFromAsset(assetManager, text3);
                    java.util.Map map3 = this.c;
                    map3.put((Object) text, (Object) typeface2);
                    return typeface2;
                }
                if (0 != 0) {
                    if (0 != 0) {
                        java.util.Map map4 = this.c;
                        map4.put((Object) text, (Object) null);
                        return null;
                    }
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("fonts/");
                    stringBuilder2.append(text);
                    String text4 = this.f;
                    stringBuilder2.append(text4);
                    String text5 = stringBuilder2.toString();
                    android.content.res.AssetManager assetManager2 = this.d;
                    android.graphics.Typeface typeface3 = android.graphics.Typeface.createFromAsset(assetManager2, text5);
                    java.util.Map map5 = this.c;
                    map5.put((Object) text, (Object) typeface3);
                    return typeface3;
                }
                String text6 = item2.b(text);
                if (text6 == null) {
                    if (0 != 0) {
                        java.util.Map map6 = this.c;
                        map6.put((Object) text, (Object) null);
                        return null;
                    }
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("fonts/");
                    stringBuilder3.append(text);
                    String text7 = this.f;
                    stringBuilder3.append(text7);
                    String text8 = stringBuilder3.toString();
                    android.content.res.AssetManager assetManager3 = this.d;
                    android.graphics.Typeface typeface4 = android.graphics.Typeface.createFromAsset(assetManager3, text8);
                    java.util.Map map7 = this.c;
                    map7.put((Object) text, (Object) typeface4);
                    return typeface4;
                }
                android.content.res.AssetManager assetManager4 = this.d;
                android.graphics.Typeface typeface5 = android.graphics.Typeface.createFromAsset(assetManager4, text6);
                if (typeface5 != null) {
                    java.util.Map map8 = this.c;
                    map8.put((Object) text, (Object) typeface5);
                    return typeface5;
                }
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("fonts/");
                stringBuilder4.append(text);
                String text9 = this.f;
                stringBuilder4.append(text9);
                String text10 = stringBuilder4.toString();
                android.content.res.AssetManager assetManager5 = this.d;
                android.graphics.Typeface typeface6 = android.graphics.Typeface.createFromAsset(assetManager5, text10);
                java.util.Map map9 = this.c;
                map9.put((Object) text, (Object) typeface6);
                return typeface6;
            }
            android.graphics.Typeface typeface7 = item.a(text);
            com.airbnb.lottie.a item3 = this.e;
            if (item3 == null) {
                if (typeface7 != null) {
                    java.util.Map map10 = this.c;
                    map10.put((Object) text, (Object) typeface7);
                    return typeface7;
                }
                StringBuilder stringBuilder5 = new StringBuilder();
                stringBuilder5.append("fonts/");
                stringBuilder5.append(text);
                String text11 = this.f;
                stringBuilder5.append(text11);
                String text12 = stringBuilder5.toString();
                android.content.res.AssetManager assetManager6 = this.d;
                android.graphics.Typeface typeface8 = android.graphics.Typeface.createFromAsset(assetManager6, text12);
                java.util.Map map11 = this.c;
                map11.put((Object) text, (Object) typeface8);
                return typeface8;
            }
            if (typeface7 != null) {
                if (typeface7 != null) {
                    java.util.Map map12 = this.c;
                    map12.put((Object) text, (Object) typeface7);
                    return typeface7;
                }
                StringBuilder stringBuilder6 = new StringBuilder();
                stringBuilder6.append("fonts/");
                stringBuilder6.append(text);
                String text13 = this.f;
                stringBuilder6.append(text13);
                String text14 = stringBuilder6.toString();
                android.content.res.AssetManager assetManager7 = this.d;
                android.graphics.Typeface typeface9 = android.graphics.Typeface.createFromAsset(assetManager7, text14);
                java.util.Map map13 = this.c;
                map13.put((Object) text, (Object) typeface9);
                return typeface9;
            }
            String text15 = item3.b(text);
            if (text15 == null) {
                if (typeface7 != null) {
                    java.util.Map map14 = this.c;
                    map14.put((Object) text, (Object) typeface7);
                    return typeface7;
                }
                StringBuilder stringBuilder7 = new StringBuilder();
                stringBuilder7.append("fonts/");
                stringBuilder7.append(text);
                String text16 = this.f;
                stringBuilder7.append(text16);
                String text17 = stringBuilder7.toString();
                android.content.res.AssetManager assetManager8 = this.d;
                android.graphics.Typeface typeface10 = android.graphics.Typeface.createFromAsset(assetManager8, text17);
                java.util.Map map15 = this.c;
                map15.put((Object) text, (Object) typeface10);
                return typeface10;
            }
            android.content.res.AssetManager assetManager9 = this.d;
            android.graphics.Typeface typeface11 = android.graphics.Typeface.createFromAsset(assetManager9, text15);
            if (typeface11 != null) {
                java.util.Map map16 = this.c;
                map16.put((Object) text, (Object) typeface11);
                return typeface11;
            }
            StringBuilder stringBuilder8 = new StringBuilder();
            stringBuilder8.append("fonts/");
            stringBuilder8.append(text);
            String text18 = this.f;
            stringBuilder8.append(text18);
            String text19 = stringBuilder8.toString();
            android.content.res.AssetManager assetManager10 = this.d;
            android.graphics.Typeface typeface12 = android.graphics.Typeface.createFromAsset(assetManager10, text19);
            java.util.Map map17 = this.c;
            map17.put((Object) text, (Object) typeface12);
            return typeface12;
        }
        return typeface;
    }

    public android.graphics.Typeface b(String text, String text2) {
        N4.i item = this.a;
        item.b((Object) text, (Object) text2);
        java.util.Map map = this.b;
        N4.i item2 = this.a;
        Object object = map.get((Object) item2);
        android.graphics.Typeface typeface = (android.graphics.Typeface) object;
        if (typeface == null) {
            android.graphics.Typeface typeface2 = this.a(text);
            android.graphics.Typeface typeface3 = this.d(typeface2, text2);
            java.util.Map map2 = this.b;
            N4.i item3 = this.a;
            map2.put((Object) item3, (Object) typeface3);
            return typeface3;
        }
        return typeface;
    }

    public void c(com.airbnb.lottie.a item) {
        this.e = item;
    }

    public final android.graphics.Typeface d(android.graphics.Typeface typeface, String text) {
        boolean flag = text.contains((CharSequence) "Italic");
        boolean flag2 = text.contains((CharSequence) "Bold");
        if (!flag) {
            if (!flag) {
                if (!flag2) {
                    int value = typeface.getStyle();
                    if (value != 0) {
                        return android.graphics.Typeface.create(typeface, 0);
                    }
                    return typeface;
                }
                int value2 = typeface.getStyle();
                if (value2 != 1) {
                    return android.graphics.Typeface.create(typeface, 1);
                }
                return typeface;
            }
            int value3 = typeface.getStyle();
            if (value3 != 2) {
                return android.graphics.Typeface.create(typeface, 2);
            }
            return typeface;
        }
        if (!flag2) {
            if (!flag) {
                if (!flag2) {
                    int value4 = typeface.getStyle();
                    if (value4 != 0) {
                        return android.graphics.Typeface.create(typeface, 0);
                    }
                    return typeface;
                }
                int value5 = typeface.getStyle();
                if (value5 != 1) {
                    return android.graphics.Typeface.create(typeface, 1);
                }
                return typeface;
            }
            int value6 = typeface.getStyle();
            if (value6 != 2) {
                return android.graphics.Typeface.create(typeface, 2);
            }
            return typeface;
        }
        int value7 = typeface.getStyle();
        if (value7 != 3) {
            return android.graphics.Typeface.create(typeface, 3);
        }
        return typeface;
    }
}
