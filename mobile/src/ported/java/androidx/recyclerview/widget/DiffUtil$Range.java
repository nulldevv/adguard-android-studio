package androidx.recyclerview.widget;

/** DiffUtil.java */
class DiffUtil$Range {
    int newListEnd;
    int newListStart;
    int oldListEnd;
    int oldListStart;

    public DiffUtil$Range() {}

    public DiffUtil$Range(int value, int value2, int value3, int value4) {
        this.oldListStart = value;
        this.oldListEnd = value2;
        this.newListStart = value3;
        this.newListEnd = value4;
    }
}
