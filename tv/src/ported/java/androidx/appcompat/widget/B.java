package androidx.appcompat.widget;

/** R8$$SyntheticClass */
public final class B implements Runnable {
    public final androidx.appcompat.widget.TooltipCompatHandler e;

    public B(androidx.appcompat.widget.TooltipCompatHandler tooltipCompatHandler) {
        this.e = tooltipCompatHandler;
    }

    public final void run() {
        androidx.appcompat.widget.TooltipCompatHandler tooltipCompatHandler = this.e;
        tooltipCompatHandler.hide();
    }
}
