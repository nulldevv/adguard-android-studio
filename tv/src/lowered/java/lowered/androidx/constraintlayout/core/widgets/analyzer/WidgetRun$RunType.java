package lowered.androidx.constraintlayout.core.widgets.analyzer;

/** WidgetRun.java (androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType) */
public final class WidgetRun$RunType {
    /** [Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun$RunType; */
    public static Object[] $VALUES;
    /** Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun$RunType; */
    public static Object CENTER;
    /** Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun$RunType; */
    public static Object END;
    /** Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun$RunType; */
    public static Object NONE;
    /** Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun$RunType; */
    public static Object START;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.$allocate();
        o1 = "NONE";
        i2 = 0;
        o2 = null;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType) o0).$init(o1, i2);
        api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.NONE = o0;
        o1 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.$allocate();
        o2 = "START";
        i3 = 1;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType) o1).$init(o2, i3);
        api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.START = o1;
        o2 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.$allocate();
        o3 = "END";
        i4 = 2;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType) o2).$init(o3, i4);
        api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.END = o2;
        o3 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.$allocate();
        o4 = "CENTER";
        i5 = 3;
        ((api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType) o3).$init(o4, i5);
        api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.CENTER = o3;
        o0 = new api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType[] {(api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType) o0, (api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType) o1, (api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType) o2, (api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType) o3};
        api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.$VALUES = o0;
        return;
    }

    /** <init>(Ljava/lang/String;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        ((api.java.lang.Enum) self).$init(arg1, arg2);
        return;
    }

    /** valueOf(Ljava/lang/String;)Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun$RunType; */
    public static Object valueOf(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.class;
        arg1 = api.java.lang.Enum.valueOf(o0, arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.class);
        return arg1;
    }

    /** values()[Landroidx/constraintlayout/core/widgets/analyzer/WidgetRun$RunType; */
    public static Object values() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType.$VALUES;
        o0 = ((api.arrays.api_androidx_constraintlayout_core_widgets_analyzer_WidgetRun$RunType$1) o0).$clone();
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.widgets.analyzer.WidgetRun$RunType[].class);
        return o0;
    }
}
