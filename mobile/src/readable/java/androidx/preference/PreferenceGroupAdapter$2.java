package androidx.preference;

import androidx.preference.PreferenceManager$PreferenceComparisonCallback;
import androidx.recyclerview.widget.DiffUtil$Callback;
import java.util.List;

/** PreferenceGroupAdapter.java */
class PreferenceGroupAdapter$2 extends DiffUtil$Callback {
    final PreferenceGroupAdapter this$0;
    final PreferenceManager$PreferenceComparisonCallback val$comparisonCallback;
    final List val$oldVisibleList;
    final List val$visiblePreferenceList;

    public PreferenceGroupAdapter$2(PreferenceGroupAdapter this$0, List val$oldVisibleList, List val$visiblePreferenceList, PreferenceManager$PreferenceComparisonCallback val$comparisonCallback) {
        this.this$0 = this$0;
        this.val$oldVisibleList = val$oldVisibleList;
        this.val$visiblePreferenceList = val$visiblePreferenceList;
        this.val$comparisonCallback = val$comparisonCallback;
    }

    public boolean areContentsTheSame(int number, int number2) {
        return this.val$comparisonCallback
            .arePreferenceContentsTheSame((Preference)this.val$oldVisibleList.get(number), (Preference)this.val$visiblePreferenceList.get(number2));
    }

    public boolean areItemsTheSame(int number, int number2) {
        return this.val$comparisonCallback
            .arePreferenceItemsTheSame((Preference)this.val$oldVisibleList.get(number), (Preference)this.val$visiblePreferenceList.get(number2));
    }

    public int getNewListSize() {
        return this.val$visiblePreferenceList.size();
    }

    public int getOldListSize() {
        return this.val$oldVisibleList.size();
    }
}
