.class public final Lb2/p$d$a;
.super Lkotlin/jvm/internal/r;
.source "TvDialogPurchaseViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/p$d;->invoke()V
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
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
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
.field public final synthetic e:Lb2/p;


# direct methods
.method public constructor <init>(Lb2/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/p$d$a;->e:Lb2/p;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb2/p$d$a;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lb2/p$d$a;->e:Lb2/p;

    invoke-static {v0}, Lb2/p;->b(Lb2/p;)LE0/a;

    move-result-object v1

    sget-object v2, LE0/a$a$b$b;->a:LE0/a$a$b$b;

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v1, v2, v3, v4, v3}, LE0/a$b;->a(LE0/a;LE0/a$a;LE0/a$e;ILjava/lang/Object;)LH0/i;

    move-result-object v1

    invoke-static {v0, v1}, Lb2/p;->d(Lb2/p;LH0/i;)V

    .line 3
    iget-object v0, p0, Lb2/p$d$a;->e:Lb2/p;

    invoke-static {v0}, Lb2/p;->a(Lb2/p;)Lp2/G;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    .line 4
    :cond_0
    iget-object v0, p0, Lb2/p$d$a;->e:Lb2/p;

    invoke-static {v0}, Lb2/p;->e(Lb2/p;)V

    return-void
.end method
