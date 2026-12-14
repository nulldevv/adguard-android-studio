package z6;

/** BalloonPersistence.kt */
public final class h {
    public static volatile z6.h a;
    public static android.content.SharedPreferences b;
    public static final z6.h$a c;

    static {
        z6.h$a item = new z6.h$a((kotlin.jvm.internal.h) null);
        c = item;
    }

    public h() {}

    public static final z6.h a() {
        return z6.h.a;
    }

    public static final void b(z6.h item) {
        z6.h.a = item;
    }

    public static final void c(android.content.SharedPreferences sharedPreferences) {
        z6.h.b = sharedPreferences;
    }

    public final int d(String text) {
        android.content.SharedPreferences sharedPreferences = z6.h.b;
        if (sharedPreferences != null) {
            z6.h$a item = z6.h.c;
            String text2 = item.b(text);
            return sharedPreferences.getInt(text2, 0);
        }
        kotlin.jvm.internal.p.x("sharedPreferenceManager");
        z6.h$a item2 = z6.h.c;
        String text3 = item2.b(text);
        return sharedPreferences.getInt(text3, 0);
    }

    public final void e(String text, int value) {
        android.content.SharedPreferences sharedPreferences = z6.h.b;
        if (sharedPreferences != null) {
            android.content.SharedPreferences.Editor editor = sharedPreferences.edit();
            z6.h$a item = z6.h.c;
            String text2 = item.b(text);
            android.content.SharedPreferences.Editor editor2 = editor.putInt(text2, value);
            editor2.apply();
            return;
        }
        kotlin.jvm.internal.p.x("sharedPreferenceManager");
        android.content.SharedPreferences.Editor editor3 = sharedPreferences.edit();
        z6.h$a item2 = z6.h.c;
        String text3 = item2.b(text);
        android.content.SharedPreferences.Editor editor4 = editor3.putInt(text3, value);
        editor4.apply();
    }

    public final void f(String name) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        int value = this.d(name);
        int value2 = (value + 1);
        this.e(name, value2);
    }

    public final boolean g(String name, int value) {
        kotlin.jvm.internal.p.g((Object) name, "name");
        int value2 = this.d(name);
        if (value2 >= value) {
            return false;
        }
        return true;
    }
}
