.class public final synthetic La5/d;
.super Ljava/lang/Object;
.source "R8$$SyntheticClass"

# interfaces
.implements Landroid/view/View$OnClickListener;


# instance fields
.field public final synthetic e:La5/e;

.field public final synthetic i:Lcom/google/android/material/snackbar/Snackbar;


# direct methods
.method public synthetic constructor <init>(La5/e;Lcom/google/android/material/snackbar/Snackbar;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, La5/d;->e:La5/e;

    .line 5
    .line 6
    iput-object p2, p0, La5/d;->i:Lcom/google/android/material/snackbar/Snackbar;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final onClick(Landroid/view/View;)V
    .locals 2

    .line 1
    iget-object v0, p0, La5/d;->e:La5/e;

    .line 2
    .line 3
    iget-object v1, p0, La5/d;->i:Lcom/google/android/material/snackbar/Snackbar;

    .line 4
    .line 5
    invoke-static {v0, v1, p1}, La5/e;->B(La5/e;Lcom/google/android/material/snackbar/Snackbar;Landroid/view/View;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method
