package q4;

/** BottomTextWrapper.kt */
public final class b$a implements android.text.TextWatcher {
    public final q4.b e;

    public b$a(q4.b item) {
        this.e = item;
    }

    public void afterTextChanged(android.text.Editable editable) {

    }

    public void beforeTextChanged(CharSequence charSequence, int value, int value2, int value3) {

    }

    public void onTextChanged(CharSequence charSequence, int value, int value2, int value3) {
        q4.b item = this.e;
        int value4 = q4.b.c(item);
        if (value4 == 1) {
            q4.b item2 = this.e;
            int value5 = q4.b.b(item2);
            if (value5 == 1) {
                q4.b item3 = this.e;
                java.util.HashMap hashMap = q4.b.a(item3);
                Integer integer = Integer.valueOf(0);
                Object object = hashMap.get((Object) integer);
                CharSequence charSequence2 = (CharSequence) object;
                if (charSequence2 == null) {
                    q4.b item4 = this.e;
                    item4.f();
                    return;
                }
                q4.b item5 = this.e;
                item5.l(charSequence2, 0);
                return;
            }
            return;
        }
        if (value4 == 2) {
            if (charSequence == null) {
                q4.b item6 = this.e;
                java.util.HashMap hashMap2 = q4.b.a(item6);
                Integer integer2 = Integer.valueOf(0);
                Object object2 = hashMap2.get((Object) integer2);
                CharSequence charSequence3 = (CharSequence) object2;
                if (charSequence3 == null) {
                    q4.b item7 = this.e;
                    item7.f();
                    return;
                }
                q4.b item8 = this.e;
                item8.l(charSequence3, 0);
                return;
            }
            boolean flag = V7.o.y(charSequence);
            if (!flag) {
                return;
            }
            q4.b item9 = this.e;
            java.util.HashMap hashMap3 = q4.b.a(item9);
            Integer integer3 = Integer.valueOf(0);
            Object object3 = hashMap3.get((Object) integer3);
            CharSequence charSequence4 = (CharSequence) object3;
            if (charSequence4 == null) {
                q4.b item10 = this.e;
                item10.f();
                return;
            }
            q4.b item11 = this.e;
            item11.l(charSequence4, 0);
            return;
        }
    }
}
