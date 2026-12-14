package v2;

/** PrivateBrowserDialog.kt */
public final class p$c extends v2.p {
    public final android.webkit.WebView a;
    public final String b;
    public final String c;
    public final android.webkit.JsResult d;

    public p$c(android.webkit.WebView webView, String text, String text2, android.webkit.JsResult jsResult) {
        super((kotlin.jvm.internal.h) null);
        this.a = webView;
        this.b = text;
        this.c = text2;
        this.d = jsResult;
    }

    public final String a() {
        return this.c;
    }

    public final android.webkit.JsResult b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final android.webkit.WebView d() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof v2.p$c;
            if (flag) {
                v2.p$c item = (v2.p$c) object;
                android.webkit.WebView webView = this.a;
                android.webkit.WebView webView2 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.b((Object) webView, (Object) webView2);
                if (flag2) {
                    String text = this.b;
                    String text2 = item.b;
                    boolean flag3 = kotlin.jvm.internal.p.b((Object) text, (Object) text2);
                    if (flag3) {
                        String text3 = this.c;
                        String text4 = item.c;
                        boolean flag4 = kotlin.jvm.internal.p.b((Object) text3, (Object) text4);
                        if (flag4) {
                            android.webkit.JsResult jsResult = this.d;
                            android.webkit.JsResult jsResult2 = item.d;
                            boolean flag5 = kotlin.jvm.internal.p.b((Object) jsResult, (Object) jsResult2);
                            if (flag5) {
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        android.webkit.WebView webView = this.a;
        if (webView != null) {
            int value = webView.hashCode();
            int value2 = (value * 31);
            String text = this.b;
            if (text != null) {
                int value3 = text.hashCode();
                int value4 = (value2 + value3);
                int value5 = (value4 * 31);
                String text2 = this.c;
                if (text2 != null) {
                    int value6 = text2.hashCode();
                    int value7 = (value5 + value6);
                    int value8 = (value7 * 31);
                    android.webkit.JsResult jsResult = this.d;
                    if (jsResult != null) {
                        int value9 = jsResult.hashCode();
                        return (value8 + value9);
                    }
                    return (value8 + 0);
                }
                int value10 = (value5 + 0);
                int value11 = (value10 * 31);
                android.webkit.JsResult jsResult2 = this.d;
                if (jsResult2 != null) {
                    int value12 = jsResult2.hashCode();
                    return (value11 + value12);
                }
                return (value11 + 0);
            }
            int value13 = (value2 + 0);
            int value14 = (value13 * 31);
            String text3 = this.c;
            if (text3 != null) {
                int value15 = text3.hashCode();
                int value16 = (value14 + value15);
                int value17 = (value16 * 31);
                android.webkit.JsResult jsResult3 = this.d;
                if (jsResult3 != null) {
                    int value18 = jsResult3.hashCode();
                    return (value17 + value18);
                }
                return (value17 + 0);
            }
            int value19 = (value14 + 0);
            int value20 = (value19 * 31);
            android.webkit.JsResult jsResult4 = this.d;
            if (jsResult4 != null) {
                int value21 = jsResult4.hashCode();
                return (value20 + value21);
            }
            return (value20 + 0);
        }
        int value22 = (0 * 31);
        String text4 = this.b;
        if (text4 != null) {
            int value23 = text4.hashCode();
            int value24 = (value22 + value23);
            int value25 = (value24 * 31);
            String text5 = this.c;
            if (text5 != null) {
                int value26 = text5.hashCode();
                int value27 = (value25 + value26);
                int value28 = (value27 * 31);
                android.webkit.JsResult jsResult5 = this.d;
                if (jsResult5 != null) {
                    int value29 = jsResult5.hashCode();
                    return (value28 + value29);
                }
                return (value28 + 0);
            }
            int value30 = (value25 + 0);
            int value31 = (value30 * 31);
            android.webkit.JsResult jsResult6 = this.d;
            if (jsResult6 != null) {
                int value32 = jsResult6.hashCode();
                return (value31 + value32);
            }
            return (value31 + 0);
        }
        int value33 = (value22 + 0);
        int value34 = (value33 * 31);
        String text6 = this.c;
        if (text6 != null) {
            int value35 = text6.hashCode();
            int value36 = (value34 + value35);
            int value37 = (value36 * 31);
            android.webkit.JsResult jsResult7 = this.d;
            if (jsResult7 != null) {
                int value38 = jsResult7.hashCode();
                return (value37 + value38);
            }
            return (value37 + 0);
        }
        int value39 = (value34 + 0);
        int value40 = (value39 * 31);
        android.webkit.JsResult jsResult8 = this.d;
        if (jsResult8 != null) {
            int value41 = jsResult8.hashCode();
            return (value40 + value41);
        }
        return (value40 + 0);
    }

    public String toString() {
        android.webkit.WebView webView = this.a;
        String text = this.b;
        String text2 = this.c;
        android.webkit.JsResult jsResult = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("JsBeforeUnload(view=");
        stringBuilder.append((Object) webView);
        stringBuilder.append(", url=");
        stringBuilder.append(text);
        stringBuilder.append(", jsMessage=");
        stringBuilder.append(text2);
        stringBuilder.append(", result=");
        stringBuilder.append((Object) jsResult);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
