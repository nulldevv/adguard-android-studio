package ch.qos.logback.core.util;

/* JADX INFO: loaded from: classes.dex */
class CharSequenceState {

    /* JADX INFO: renamed from: c */
    final char f8647c;
    int occurrences = 1;

    public CharSequenceState(char c9) {
        this.f8647c = c9;
    }

    public void incrementOccurrences() {
        this.occurrences++;
    }
}
