package androidx.loader.content;

/** ModernAsyncTask.java */
class ModernAsyncTask$4 {
    private ModernAsyncTask$4() {}

    static final int[] $SwitchMap$androidx$loader$content$ModernAsyncTask$Status;

    static {
        int[] caseByOrdinal = new int[ModernAsyncTask$Status.values().length];
        $SwitchMap$androidx$loader$content$ModernAsyncTask$Status = caseByOrdinal;

        try {
            caseByOrdinal[ModernAsyncTask$Status.RUNNING.ordinal()] = 1;
        } catch (NoSuchFieldError noSuchFieldError) {
        }

        try {
            $SwitchMap$androidx$loader$content$ModernAsyncTask$Status[ModernAsyncTask$Status.FINISHED.ordinal()] = 2;
        } catch (NoSuchFieldError noSuchFieldError2) {
        }
    }
}
