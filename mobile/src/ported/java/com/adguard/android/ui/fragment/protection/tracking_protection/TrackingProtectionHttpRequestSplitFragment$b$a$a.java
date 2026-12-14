package com.adguard.android.ui.fragment.protection.tracking_protection;
import e.l;
import N8.o;

/** InputExtensions.kt */
public final class TrackingProtectionHttpRequestSplitFragment$b$a$a implements android.text.TextWatcher {
    public final com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT e;
    public final kotlin.jvm.functions.Function1 i;
    public final android.util.Range j;

    public TrackingProtectionHttpRequestSplitFragment$b$a$a(com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT, kotlin.jvm.functions.Function1 function1, android.util.Range range) {
        this.e = constructLEIT;
        this.i = function1;
        this.j = range;
    }

    public void afterTextChanged(android.text.Editable editable) {
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT = this.e;
        String text = constructLEIT.getTrimmedText();
        if (text == null) {
            kotlin.jvm.functions.Function1 function1 = this.i;
            function1.invoke((Object) null);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT2 = this.e;
            if (0 != 0) {
                constructLEIT2.v();
                return;
            }
            android.content.Context context = ((android.view.View) constructLEIT2).getContext();
            int value = l.eC;
            android.util.Range range = this.j;
            Comparable comparable = range.getLower();
            android.util.Range range2 = this.j;
            Comparable comparable2 = range2.getUpper();
            Object[] array = new Object[] {comparable, comparable2};
            String text2 = context.getString(value, array);
            kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
            constructLEIT2.z((CharSequence) text2, 1);
            return;
        }
        Integer integer = o.m(text);
        if (integer == null) {
            kotlin.jvm.functions.Function1 function12 = this.i;
            function12.invoke((Object) null);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT3 = this.e;
            if (0 != 0) {
                constructLEIT3.v();
                return;
            }
            android.content.Context context2 = ((android.view.View) constructLEIT3).getContext();
            int value2 = l.eC;
            android.util.Range range3 = this.j;
            Comparable comparable3 = range3.getLower();
            android.util.Range range4 = this.j;
            Comparable comparable4 = range4.getUpper();
            Object[] array2 = new Object[] {comparable3, comparable4};
            String text3 = context2.getString(value2, array2);
            kotlin.jvm.internal.p.f((Object) text3, "getString(...)");
            constructLEIT3.z((CharSequence) text3, 1);
            return;
        }
        int value3 = ((Number) integer).intValue();
        android.util.Range range5 = this.j;
        Integer integer2 = Integer.valueOf(value3);
        boolean flag = range5.contains((Comparable) integer2);
        if (!flag) {
            kotlin.jvm.functions.Function1 function13 = this.i;
            function13.invoke((Object) null);
            com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT4 = this.e;
            if (0 != 0) {
                constructLEIT4.v();
                return;
            }
            android.content.Context context3 = ((android.view.View) constructLEIT4).getContext();
            int value4 = l.eC;
            android.util.Range range6 = this.j;
            Comparable comparable5 = range6.getLower();
            android.util.Range range7 = this.j;
            Comparable comparable6 = range7.getUpper();
            Object[] array3 = new Object[] {comparable5, comparable6};
            String text4 = context3.getString(value4, array3);
            kotlin.jvm.internal.p.f((Object) text4, "getString(...)");
            constructLEIT4.z((CharSequence) text4, 1);
            return;
        }
        kotlin.jvm.functions.Function1 function14 = this.i;
        function14.invoke((Object) integer);
        com.adguard.mobile.multikit.common.ui.view.construct.ConstructLEIT constructLEIT5 = this.e;
        if (integer != null) {
            constructLEIT5.v();
            return;
        }
        android.content.Context context4 = ((android.view.View) constructLEIT5).getContext();
        int value5 = l.eC;
        android.util.Range range8 = this.j;
        Comparable comparable7 = range8.getLower();
        android.util.Range range9 = this.j;
        Comparable comparable8 = range9.getUpper();
        Object[] array4 = new Object[] {comparable7, comparable8};
        String text5 = context4.getString(value5, array4);
        kotlin.jvm.internal.p.f((Object) text5, "getString(...)");
        constructLEIT5.z((CharSequence) text5, 1);
    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }
}
