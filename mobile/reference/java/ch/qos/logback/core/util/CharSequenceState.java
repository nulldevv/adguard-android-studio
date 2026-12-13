package ch.qos.logback.core.util;

/* JADX INFO: loaded from: classes.dex */
class CharSequenceState {

    /* JADX INFO: renamed from: c */
    final char f14950c;
    int occurrences = 1;

    public CharSequenceState(char c10) {
        this.f14950c = c10;
    }

    public void incrementOccurrences() {
        this.occurrences++;
    }
}
