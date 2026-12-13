.class public final LX3/e$a;
.super Lkotlin/jvm/internal/r;
.source "DefaultSnackBuilder.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX3/e;->B(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIBB;Lcom/google/android/material/snackbar/Snackbar;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u0002\"\u0010\u0008\u0000\u0010\u0001 \u0001*\u0008\u0012\u0004\u0012\u00028\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "LX3/e;",
        "B",
        "Lm6/E;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LX3/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LX3/e<",
            "TB;>;"
        }
    .end annotation
.end field

.field public final synthetic i:Lcom/google/android/material/snackbar/Snackbar;


# direct methods
.method public constructor <init>(LX3/e;Lcom/google/android/material/snackbar/Snackbar;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LX3/e<",
            "+TB;>;",
            "Lcom/google/android/material/snackbar/Snackbar;",
            ")V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LX3/e$a;->e:LX3/e;

    .line 2
    .line 3
    iput-object p2, p0, LX3/e$a;->i:Lcom/google/android/material/snackbar/Snackbar;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX3/e$a;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 1

    .line 2
    iget-object v0, p0, LX3/e$a;->e:LX3/e;

    invoke-static {v0}, LX3/e;->y(LX3/e;)LB6/a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, LB6/a;->invoke()Ljava/lang/Object;

    .line 3
    :cond_0
    iget-object v0, p0, LX3/e$a;->i:Lcom/google/android/material/snackbar/Snackbar;

    invoke-virtual {v0}, Lcom/google/android/material/snackbar/Snackbar;->dismiss()V

    return-void
.end method
