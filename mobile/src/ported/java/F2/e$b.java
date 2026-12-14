package F2;

/** PauseCountdownTicker.kt */
public final class e$b implements Runnable {
    public final F2.e e;

    public e$b(F2.e item) {
        this.e = item;
    }

    public void run() {
        F2.e item = this.e;
        boolean flag = F2.e.d(item);
        if (flag) {
            F2.e item2 = this.e;
            long value = F2.e.a(item2);
            long value2 = android.os.SystemClock.elapsedRealtime();
            long value3 = (value - value2);
            int value4 = Long.compare(value3, 0L);
            if (value4 > 0) {
                double value5 = (double) value3;
                double value6 = (value5 / 1000.0d);
                double value7 = Math.ceil(value6);
                int value8 = (int) value7;
                F2.e item3 = this.e;
                kotlin.jvm.functions.Function1 function1 = F2.e.c(item3);
                int value9 = (value8 / 60);
                Integer integer = Integer.valueOf(value9);
                int value10 = (value8 % 60);
                Integer integer2 = Integer.valueOf(value10);
                Object[] array = new Object[] {integer, integer2};
                Object[] array2 = java.util.Arrays.copyOf(array, 2);
                String text = String.format("%d:%02d", array2);
                kotlin.jvm.internal.p.f((Object) text, "format(...)");
                function1.invoke((Object) text);
                F2.e item4 = this.e;
                android.os.Handler handler = F2.e.b(item4);
                handler.postDelayed((Runnable) this, 1000L);
                return;
            }
            F2.e item5 = this.e;
            kotlin.jvm.functions.Function1 function12 = F2.e.c(item5);
            function12.invoke((Object) "0:00");
            F2.e item6 = this.e;
            item6.f();
            return;
        }
    }
}
