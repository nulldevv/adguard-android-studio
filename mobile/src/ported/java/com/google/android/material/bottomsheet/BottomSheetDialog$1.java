package com.google.android.material.bottomsheet;

/** BottomSheetDialog.java */
class BottomSheetDialog$1 implements androidx.core.view.OnApplyWindowInsetsListener {
    final com.google.android.material.bottomsheet.BottomSheetDialog this$0;

    public BottomSheetDialog$1(com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog) {
        this.this$0 = bottomSheetDialog;
    }

    public androidx.core.view.WindowInsetsCompat onApplyWindowInsets(android.view.View view, androidx.core.view.WindowInsetsCompat windowInsetsCompat) {
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog = this.this$0;
        com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback edgeToEdgeCallback = com.google.android.material.bottomsheet.BottomSheetDialog.access$000(bottomSheetDialog);
        if (edgeToEdgeCallback == null) {
            if (windowInsetsCompat == null) {
                return windowInsetsCompat;
            }
            com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog2 = this.this$0;
            android.widget.FrameLayout frameLayout = com.google.android.material.bottomsheet.BottomSheetDialog.access$200(bottomSheetDialog2);
            com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback edgeToEdgeCallback2 = new com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback((android.view.View) frameLayout, windowInsetsCompat, (com.google.android.material.bottomsheet.BottomSheetDialog$1) null);
            com.google.android.material.bottomsheet.BottomSheetDialog.access$002(bottomSheetDialog2, edgeToEdgeCallback2);
            com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog3 = this.this$0;
            com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback edgeToEdgeCallback3 = com.google.android.material.bottomsheet.BottomSheetDialog.access$000(bottomSheetDialog3);
            com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog4 = this.this$0;
            android.view.Window window = ((android.app.Dialog) bottomSheetDialog4).getWindow();
            edgeToEdgeCallback3.setWindow(window);
            com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog5 = this.this$0;
            com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior = com.google.android.material.bottomsheet.BottomSheetDialog.access$100(bottomSheetDialog5);
            com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog6 = this.this$0;
            com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback edgeToEdgeCallback4 = com.google.android.material.bottomsheet.BottomSheetDialog.access$000(bottomSheetDialog6);
            bottomSheetBehavior.addBottomSheetCallback((com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) edgeToEdgeCallback4);
            return windowInsetsCompat;
        }
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog7 = this.this$0;
        com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior2 = com.google.android.material.bottomsheet.BottomSheetDialog.access$100(bottomSheetDialog7);
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog8 = this.this$0;
        com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback edgeToEdgeCallback5 = com.google.android.material.bottomsheet.BottomSheetDialog.access$000(bottomSheetDialog8);
        bottomSheetBehavior2.removeBottomSheetCallback((com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) edgeToEdgeCallback5);
        if (windowInsetsCompat == null) {
            return windowInsetsCompat;
        }
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog9 = this.this$0;
        android.widget.FrameLayout frameLayout2 = com.google.android.material.bottomsheet.BottomSheetDialog.access$200(bottomSheetDialog9);
        com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback edgeToEdgeCallback6 = new com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback((android.view.View) frameLayout2, windowInsetsCompat, (com.google.android.material.bottomsheet.BottomSheetDialog$1) null);
        com.google.android.material.bottomsheet.BottomSheetDialog.access$002(bottomSheetDialog9, edgeToEdgeCallback6);
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog10 = this.this$0;
        com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback edgeToEdgeCallback7 = com.google.android.material.bottomsheet.BottomSheetDialog.access$000(bottomSheetDialog10);
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog11 = this.this$0;
        android.view.Window window2 = ((android.app.Dialog) bottomSheetDialog11).getWindow();
        edgeToEdgeCallback7.setWindow(window2);
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog12 = this.this$0;
        com.google.android.material.bottomsheet.BottomSheetBehavior bottomSheetBehavior3 = com.google.android.material.bottomsheet.BottomSheetDialog.access$100(bottomSheetDialog12);
        com.google.android.material.bottomsheet.BottomSheetDialog bottomSheetDialog13 = this.this$0;
        com.google.android.material.bottomsheet.BottomSheetDialog$EdgeToEdgeCallback edgeToEdgeCallback8 = com.google.android.material.bottomsheet.BottomSheetDialog.access$000(bottomSheetDialog13);
        bottomSheetBehavior3.addBottomSheetCallback((com.google.android.material.bottomsheet.BottomSheetBehavior$BottomSheetCallback) edgeToEdgeCallback8);
        return windowInsetsCompat;
    }
}
