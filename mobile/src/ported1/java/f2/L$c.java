package f2;

/** TabFragment.kt */
public final class L$c implements android.view.View.OnTouchListener, android.view.View.OnLongClickListener {
    public final android.graphics.Point e;
    public final f2.L i;

    public L$c(f2.L item) {
        this.i = item;
        android.graphics.Point point = new android.graphics.Point(0, 0);
        this.e = point;
    }

    public final void a(android.view.View view, String text, int value, int value2) {
        f2.L item = this.i;
        androidx.fragment.app.FragmentActivity fragmentActivity = ((androidx.fragment.app.Fragment) item).getActivity();
        if (fragmentActivity != null) {
            f2.L item2 = this.i;
            f2.L$c$a item3 = new f2.L$c$a(item2, text, view, fragmentActivity);
            M4.d item4 = M4.f.a(view, (kotlin.jvm.functions.Function1) item3);
            item4.b(value, value2);
            return;
        }
    }

    public boolean onLongClick(android.view.View view) {
        boolean flag = view instanceof android.webkit.WebView;
        if (!flag) {
            if (0 != 0) {
                android.webkit.WebView webView = (android.webkit.WebView) view;
                android.webkit.WebView.HitTestResult hitTestResult = webView.getHitTestResult();
                kotlin.jvm.internal.p.f((Object) hitTestResult, "getHitTestResult(...)");
                int value = hitTestResult.getType();
                if (value == 7) {
                    String text = hitTestResult.getExtra();
                    boolean flag2 = android.webkit.URLUtil.isValidUrl(text);
                    String text2 = hitTestResult.getExtra();
                    if (1 == 0) {
                        return false;
                    }
                    if (text2 == null) {
                        return false;
                    }
                    if (!flag2) {
                        return false;
                    }
                    android.graphics.Point point = this.e;
                    int value2 = point.x;
                    int value3 = point.y;
                    this.a(view, text2, value2, value3);
                    return true;
                }
                int value4 = hitTestResult.getType();
                if (value4 != 8) {
                    String text3 = hitTestResult.getExtra();
                    boolean flag3 = android.webkit.URLUtil.isValidUrl(text3);
                    String text4 = hitTestResult.getExtra();
                    if (0 == 0) {
                        return false;
                    }
                    if (text4 == null) {
                        return false;
                    }
                    if (!flag3) {
                        return false;
                    }
                    android.graphics.Point point2 = this.e;
                    int value5 = point2.x;
                    int value6 = point2.y;
                    this.a(view, text4, value5, value6);
                    return true;
                }
                String text5 = hitTestResult.getExtra();
                boolean flag4 = android.webkit.URLUtil.isValidUrl(text5);
                String text6 = hitTestResult.getExtra();
                if (1 == 0) {
                    return false;
                }
                if (text6 == null) {
                    return false;
                }
                if (!flag4) {
                    return false;
                }
                android.graphics.Point point3 = this.e;
                int value7 = point3.x;
                int value8 = point3.y;
                this.a(view, text6, value7, value8);
                return true;
            }
            return false;
        }
        android.webkit.WebView webView2 = (android.webkit.WebView) view;
        if (webView2 != null) {
            android.webkit.WebView webView3 = (android.webkit.WebView) view;
            android.webkit.WebView.HitTestResult hitTestResult2 = webView3.getHitTestResult();
            kotlin.jvm.internal.p.f((Object) hitTestResult2, "getHitTestResult(...)");
            int value9 = hitTestResult2.getType();
            if (value9 == 7) {
                String text7 = hitTestResult2.getExtra();
                boolean flag5 = android.webkit.URLUtil.isValidUrl(text7);
                String text8 = hitTestResult2.getExtra();
                if (1 == 0) {
                    return false;
                }
                if (text8 == null) {
                    return false;
                }
                if (!flag5) {
                    return false;
                }
                android.graphics.Point point4 = this.e;
                int value10 = point4.x;
                int value11 = point4.y;
                this.a(view, text8, value10, value11);
                return true;
            }
            int value12 = hitTestResult2.getType();
            if (value12 != 8) {
                String text9 = hitTestResult2.getExtra();
                boolean flag6 = android.webkit.URLUtil.isValidUrl(text9);
                String text10 = hitTestResult2.getExtra();
                if (0 == 0) {
                    return false;
                }
                if (text10 == null) {
                    return false;
                }
                if (!flag6) {
                    return false;
                }
                android.graphics.Point point5 = this.e;
                int value13 = point5.x;
                int value14 = point5.y;
                this.a(view, text10, value13, value14);
                return true;
            }
            String text11 = hitTestResult2.getExtra();
            boolean flag7 = android.webkit.URLUtil.isValidUrl(text11);
            String text12 = hitTestResult2.getExtra();
            if (1 == 0) {
                return false;
            }
            if (text12 == null) {
                return false;
            }
            if (!flag7) {
                return false;
            }
            android.graphics.Point point6 = this.e;
            int value15 = point6.x;
            int value16 = point6.y;
            this.a(view, text12, value15, value16);
            return true;
        }
        return false;
    }

    public boolean onTouch(android.view.View view, android.view.MotionEvent motionEvent) {
        if (motionEvent == null) {
            return false;
        }
        int value = motionEvent.getAction();
        if (value != 0) {
            return false;
        }
        android.graphics.Point point = this.e;
        float value2 = motionEvent.getX();
        int value3 = (int) value2;
        float value4 = motionEvent.getY();
        int value5 = (int) value4;
        point.set(value3, value5);
        return false;
    }
}
