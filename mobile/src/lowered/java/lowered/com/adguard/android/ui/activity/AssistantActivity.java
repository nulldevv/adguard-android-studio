package lowered.com.adguard.android.ui.activity;

/** AssistantActivity.kt (com.adguard.android.ui.activity.AssistantActivity) */
public final class AssistantActivity {
    /** Lcom/adguard/android/ui/activity/AssistantActivity$a; */
    public static Object w;
    /** LC3/a; */
    public static Object x;
    public static int y;
    /** Le7/g; */
    public Object v;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.adguard.android.ui.activity.AssistantActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.android.ui.activity.AssistantActivity$a) o0).$init(o1);
        api.com.adguard.android.ui.activity.AssistantActivity.w = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.android.ui.activity.AssistantActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.android.ui.activity.AssistantActivity.x = o0;
        i0 = api.e.b.a;
        api.com.adguard.android.ui.activity.AssistantActivity.y = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        i0 = api.e.i.a;
        i1 = 0;
        o1 = null;
        i2 = 2;
        i3 = 0;
        o3 = null;
        ((api.Z4.NavigationFragmentActivity) self).$init(i0, i1, i2, o3);
        o0 = api.com.adguard.android.ui.activity.AssistantActivity$b.$allocate();
        ((api.com.adguard.android.ui.activity.AssistantActivity$b) o0).$init(o3);
        o1 = api.androidx.lifecycle.ViewModelLazy.$allocate();
        o2 = api.I2.AssistantViewModel.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o4 = api.com.adguard.android.ui.activity.AssistantActivity$c.$allocate();
        ((api.com.adguard.android.ui.activity.AssistantActivity$c) o4).$init(self);
        o5 = api.com.adguard.android.ui.activity.AssistantActivity$d.$allocate();
        ((api.com.adguard.android.ui.activity.AssistantActivity$d) o5).$init(o3, self);
        ((api.androidx.lifecycle.ViewModelLazy) o1).$init(o2, o4, o0, o5);
        ((api.com.adguard.android.ui.activity.AssistantActivity) self).v = o1;
        return;
    }

    /** R()Z */
    public static int R(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.content.Context) self).getApplicationContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = api.com.adguard.android.ui.activity.AssistantActivity.y;
                    i3 = 1;
                    i1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.util.TypedValue) o0).data;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setTheme(i0);
                    return i3;
                case 2:
                    o0 = api.com.adguard.android.ui.activity.AssistantActivity.x;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Can\'t resolve the ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " attribute, finish and return";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** onCreate(Landroid/os/Bundle;)V */
    public static void onCreate(Object self, Object savedInstanceState) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.android.app.Activity) self).requestWindowFeature(i0);
        ((api.T4.SymbioticActivity) self).onCreate(savedInstanceState);
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
                    iA1 = ((api.com.adguard.android.ui.activity.AssistantActivity) self).R();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).finish();
                    return;
                case 2:
                    iA1 = api.e.g.b;
                    ((api.T4.SymbioticActivity) self).setContentView(iA1);
                    iA1 = api.e.f.P6;
                    savedInstanceState = api.androidx.navigation.ActivityKt.findNavController(self, iA1);
                    o0 = ((api.androidx.navigation.NavController) savedInstanceState).getNavInflater();
                    i1 = api.e.i.a;
                    o0 = ((api.androidx.navigation.NavInflater) o0).inflate(i1);
                    o1 = ((api.android.app.Activity) self).getIntent();
                    o1 = ((api.android.content.Intent) o1).getExtras();
                    ((api.androidx.navigation.NavController) savedInstanceState).setGraph(o0, o1);
                    return;
            }
        }
    }
}
