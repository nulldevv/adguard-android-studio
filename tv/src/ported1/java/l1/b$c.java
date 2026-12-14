package l1;

/** FirewallNotificationReceiver.kt */
public final class b$c extends kotlin.jvm.internal.r implements B6.a {
    public final android.content.Intent e;
    public final l1.b i;

    public b$c(android.content.Intent intent, l1.b item) {
        super(0);
        this.e = intent;
        this.i = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        android.content.Intent intent = this.e;
        int value = intent.getIntExtra("uid", 0);
        Integer integer = Integer.valueOf(value);
        int value2 = ((Number) integer).intValue();
        if (value2 == 0) {
            if (0 == 0) {
                return;
            }
            int value3 = ((Integer) 0).intValue();
            android.content.Intent intent2 = this.e;
            String text = intent2.getStringExtra("package name");
            if (text != null) {
                F2.n item = l1.b.b();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Receive request \'add app ");
                stringBuilder.append(text);
                stringBuilder.append(" with uid ");
                stringBuilder.append(value3);
                stringBuilder.append(" to the mute app\'");
                String text2 = stringBuilder.toString();
                item.debug(text2);
                l1.b item2 = this.i;
                F.x item3 = l1.b.a(item2);
                item3.d1(value3, false);
                l1.b item4 = this.i;
                F.x item5 = l1.b.a(item4);
                item5.l1(value3);
                return;
            }
            return;
        }
        if (integer == null) {
            return;
        }
        int value4 = integer.intValue();
        android.content.Intent intent3 = this.e;
        String text3 = intent3.getStringExtra("package name");
        if (text3 != null) {
            F2.n item6 = l1.b.b();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Receive request \'add app ");
            stringBuilder2.append(text3);
            stringBuilder2.append(" with uid ");
            stringBuilder2.append(value4);
            stringBuilder2.append(" to the mute app\'");
            String text4 = stringBuilder2.toString();
            item6.debug(text4);
            l1.b item7 = this.i;
            F.x item8 = l1.b.a(item7);
            item8.d1(value4, false);
            l1.b item9 = this.i;
            F.x item10 = l1.b.a(item9);
            item10.l1(value4);
            return;
        }
    }
}
