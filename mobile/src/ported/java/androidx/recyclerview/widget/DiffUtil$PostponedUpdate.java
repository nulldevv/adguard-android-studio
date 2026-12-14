package androidx.recyclerview.widget;

/** DiffUtil.java */
class DiffUtil$PostponedUpdate {
    int currentPos;
    int posInOwnerList;
    boolean removal;

    public DiffUtil$PostponedUpdate(int value, int value2, boolean flag) {
        this.posInOwnerList = value;
        this.currentPos = value2;
        this.removal = flag;
    }
}
