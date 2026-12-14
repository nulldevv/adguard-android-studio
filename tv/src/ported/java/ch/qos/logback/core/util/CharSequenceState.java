package ch.qos.logback.core.util;

class CharSequenceState {
    final char c;
    int occurrences;

    public CharSequenceState(char value) {
        this.c = value;
        this.occurrences = 1;
    }

    public void incrementOccurrences() {
        int value = this.occurrences;
        int value2 = (value + 1);
        this.occurrences = value2;
    }
}
