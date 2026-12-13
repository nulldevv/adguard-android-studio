package androidx.preference;

import ch.qos.logback.core.joran.action.Action;
import java.util.Iterator;
import p025C6.KMarkers;
import p188U7.Sequence2;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.preference.PreferenceGroupKt, reason: use source file name */
/* JADX INFO: compiled from: PreferenceGroup.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a(\u0010\u0005\u001a\u0004\u0018\u00018\u0000\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001c\u0010\u0005\u001a\u00020\u0000*\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0086\u0002¢\u0006\u0004\b\u0005\u0010\t\u001a\u001c\u0010\f\u001a\u00020\u000b*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\u000f\u001a\u00020\u000e*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u001c\u0010\u0011\u001a\u00020\u000e*\u00020\u00022\u0006\u0010\n\u001a\u00020\u0000H\u0086\n¢\u0006\u0004\b\u0011\u0010\u0010\u001a\u0014\u0010\u0012\u001a\u00020\u000b*\u00020\u0002H\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0014\u0010\u0014\u001a\u00020\u000b*\u00020\u0002H\u0086\b¢\u0006\u0004\b\u0014\u0010\u0013\u001a+\u0010\u0017\u001a\u00020\u000e*\u00020\u00022\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\u0015H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a1\u0010\u001a\u001a\u00020\u000e*\u00020\u00022\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u000e0\u0019H\u0086\bø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001a\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00000\u001c*\u00020\u0002H\u0086\u0002¢\u0006\u0004\b\u001d\u0010\u001e\"\u0016\u0010!\u001a\u00020\u0007*\u00020\u00028Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001b\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00000\"*\u00020\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010$\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006&"}, m19802d2 = {"Landroidx/preference/Preference;", "T", "Landroidx/preference/PreferenceGroup;", "", Action.KEY_ATTRIBUTE, "get", "(Landroidx/preference/PreferenceGroup;Ljava/lang/CharSequence;)Landroidx/preference/Preference;", "", "index", "(Landroidx/preference/PreferenceGroup;I)Landroidx/preference/Preference;", "preference", "", "contains", "(Landroidx/preference/PreferenceGroup;Landroidx/preference/Preference;)Z", "Lm6/E;", "plusAssign", "(Landroidx/preference/PreferenceGroup;Landroidx/preference/Preference;)V", "minusAssign", "isEmpty", "(Landroidx/preference/PreferenceGroup;)Z", "isNotEmpty", "Lkotlin/Function1;", "action", "forEach", "(Landroidx/preference/PreferenceGroup;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "forEachIndexed", "(Landroidx/preference/PreferenceGroup;Lkotlin/jvm/functions/Function2;)V", "", "iterator", "(Landroidx/preference/PreferenceGroup;)Ljava/util/Iterator;", "getSize", "(Landroidx/preference/PreferenceGroup;)I", "size", "LU7/h;", "getChildren", "(Landroidx/preference/PreferenceGroup;)LU7/h;", "children", "preference-ktx_release"}, m19803k = 2, m19804mv = {1, 6, 0})
public final class PreferenceGroup2 {

    /* JADX INFO: renamed from: androidx.preference.PreferenceGroupKt$iterator$1 */
    /* JADX INFO: compiled from: PreferenceGroup.kt */
    @Metadata(m19801d1 = {"\u0000%\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"androidx/preference/PreferenceGroupKt$iterator$1", "", "Landroidx/preference/Preference;", "", "hasNext", "()Z", "next", "()Landroidx/preference/Preference;", "Lm6/E;", "remove", "()V", "", "index", "I", "preference-ktx_release"}, m19803k = 1, m19804mv = {1, 6, 0})
    public static final class C29721 implements Iterator<Preference>, KMarkers {
        final /* synthetic */ PreferenceGroup $this_iterator;
        private int index;

        public C29721(PreferenceGroup preferenceGroup) {
            this.$this_iterator = preferenceGroup;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.$this_iterator.getPreferenceCount();
        }

        @Override // java.util.Iterator
        public void remove() {
            PreferenceGroup preferenceGroup = this.$this_iterator;
            int i9 = this.index - 1;
            this.index = i9;
            preferenceGroup.removePreference(preferenceGroup.getPreference(i9));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public Preference next() {
            PreferenceGroup preferenceGroup = this.$this_iterator;
            int i9 = this.index;
            this.index = i9 + 1;
            Preference preference = preferenceGroup.getPreference(i9);
            Intrinsics.m19858e(preference, "getPreference(index++)");
            return preference;
        }
    }

    public static final boolean contains(PreferenceGroup preferenceGroup, Preference preference) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        Intrinsics.m19859f(preference, "preference");
        int preferenceCount = preferenceGroup.getPreferenceCount();
        int i9 = 0;
        while (i9 < preferenceCount) {
            int i10 = i9 + 1;
            if (Intrinsics.m19854a(preferenceGroup.getPreference(i9), preference)) {
                return true;
            }
            i9 = i10;
        }
        return false;
    }

    public static final void forEach(PreferenceGroup preferenceGroup, Function1<? super Preference, Unit> action) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        Intrinsics.m19859f(action, "action");
        int preferenceCount = preferenceGroup.getPreferenceCount();
        for (int i9 = 0; i9 < preferenceCount; i9++) {
            action.invoke(get(preferenceGroup, i9));
        }
    }

    public static final void forEachIndexed(PreferenceGroup preferenceGroup, Function2<? super Integer, ? super Preference, Unit> action) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        Intrinsics.m19859f(action, "action");
        int preferenceCount = preferenceGroup.getPreferenceCount();
        for (int i9 = 0; i9 < preferenceCount; i9++) {
            action.mo26418invoke(Integer.valueOf(i9), get(preferenceGroup, i9));
        }
    }

    public static final <T extends Preference> T get(PreferenceGroup preferenceGroup, CharSequence key) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        Intrinsics.m19859f(key, "key");
        return (T) preferenceGroup.findPreference(key);
    }

    public static final Sequence2<Preference> getChildren(final PreferenceGroup preferenceGroup) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        return new Sequence2<Preference>() { // from class: androidx.preference.PreferenceGroupKt$children$1
            @Override // p188U7.Sequence2
            public Iterator<Preference> iterator() {
                return PreferenceGroup2.iterator(preferenceGroup);
            }
        };
    }

    public static final int getSize(PreferenceGroup preferenceGroup) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        return preferenceGroup.getPreferenceCount();
    }

    public static final boolean isEmpty(PreferenceGroup preferenceGroup) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        return preferenceGroup.getPreferenceCount() == 0;
    }

    public static final boolean isNotEmpty(PreferenceGroup preferenceGroup) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        return preferenceGroup.getPreferenceCount() != 0;
    }

    public static final Iterator<Preference> iterator(PreferenceGroup preferenceGroup) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        return new C29721(preferenceGroup);
    }

    public static final void minusAssign(PreferenceGroup preferenceGroup, Preference preference) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        Intrinsics.m19859f(preference, "preference");
        preferenceGroup.removePreference(preference);
    }

    public static final void plusAssign(PreferenceGroup preferenceGroup, Preference preference) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        Intrinsics.m19859f(preference, "preference");
        preferenceGroup.addPreference(preference);
    }

    public static final Preference get(PreferenceGroup preferenceGroup, int i9) {
        Intrinsics.m19859f(preferenceGroup, "<this>");
        Preference preference = preferenceGroup.getPreference(i9);
        Intrinsics.m19858e(preference, "getPreference(index)");
        return preference;
    }
}
