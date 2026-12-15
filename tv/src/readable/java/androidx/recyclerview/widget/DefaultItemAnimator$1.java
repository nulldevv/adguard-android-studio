package androidx.recyclerview.widget;

import androidx.recyclerview.widget.DefaultItemAnimator$MoveInfo;
import java.util.ArrayList;

/** DefaultItemAnimator.java */
class DefaultItemAnimator$1 implements Runnable {
    final DefaultItemAnimator this$0;
    final ArrayList val$moves;

    public DefaultItemAnimator$1(DefaultItemAnimator this$0, ArrayList val$moves) {
        this.this$0 = this$0;
        this.val$moves = val$moves;
    }

    public void run() {
        for (Object elementOfvar2 : this.val$moves) {
            DefaultItemAnimator$MoveInfo moveInfo = (DefaultItemAnimator$MoveInfo) elementOfvar2;
            this.this$0.animateMoveImpl(moveInfo.holder, moveInfo.fromX, moveInfo.fromY, moveInfo.toX, moveInfo.toY);
        }

        this.val$moves.clear();
        this.this$0.mMovesList.remove(this.val$moves);
    }
}
