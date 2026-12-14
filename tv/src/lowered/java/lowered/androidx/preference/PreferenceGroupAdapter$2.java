package lowered.androidx.preference;

/** androidx.preference.PreferenceGroupAdapter$2 */
public final class PreferenceGroupAdapter$2 {
    /** Landroidx/preference/PreferenceGroupAdapter; */
    public Object this$0;
    /** Landroidx/preference/PreferenceManager$PreferenceComparisonCallback; */
    public Object val$comparisonCallback;
    /** Ljava/util/List; */
    public Object val$oldVisibleList;
    /** Ljava/util/List; */
    public Object val$visiblePreferenceList;

    /** <init>(Landroidx/preference/PreferenceGroupAdapter;Ljava/util/List;Ljava/util/List;Landroidx/preference/PreferenceManager$PreferenceComparisonCallback;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        ((api.androidx.preference.PreferenceGroupAdapter$2) self).this$0 = arg1;
        ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$oldVisibleList = arg2;
        ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$visiblePreferenceList = arg3;
        ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$comparisonCallback = arg4;
        ((api.androidx.recyclerview.widget.DiffUtil$Callback) self).$init();
        return;
    }

    /** areContentsTheSame(II)Z */
    public static int areContentsTheSame(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        o0 = ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$comparisonCallback;
        o1 = ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$oldVisibleList;
        oA1 = ((api.java.util.List) o1).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.preference.Preference.class);
        o1 = ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$visiblePreferenceList;
        oA2 = ((api.java.util.List) o1).get(arg2);
        oA2 = bridge.Runtime.cast(oA2, api.androidx.preference.Preference.class);
        arg1 = ((api.androidx.preference.PreferenceManager$PreferenceComparisonCallback) o0).arePreferenceContentsTheSame(oA1, oA2);
        return arg1;
    }

    /** areItemsTheSame(II)Z */
    public static int areItemsTheSame(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null, oA2 = null;
        o0 = ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$comparisonCallback;
        o1 = ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$oldVisibleList;
        oA1 = ((api.java.util.List) o1).get(arg1);
        oA1 = bridge.Runtime.cast(oA1, api.androidx.preference.Preference.class);
        o1 = ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$visiblePreferenceList;
        oA2 = ((api.java.util.List) o1).get(arg2);
        oA2 = bridge.Runtime.cast(oA2, api.androidx.preference.Preference.class);
        arg1 = ((api.androidx.preference.PreferenceManager$PreferenceComparisonCallback) o0).arePreferenceItemsTheSame(oA1, oA2);
        return arg1;
    }

    /** getNewListSize()I */
    public static int getNewListSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$visiblePreferenceList;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** getOldListSize()I */
    public static int getOldListSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.preference.PreferenceGroupAdapter$2) self).val$oldVisibleList;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }
}
