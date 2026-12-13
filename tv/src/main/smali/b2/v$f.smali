.class public final Lb2/v$f;
.super Lkotlin/jvm/internal/r;
.source "TvDnsProtectionViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/v;->k(Z)V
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
.field public final synthetic e:Lb2/v;

.field public final synthetic i:Z


# direct methods
.method public constructor <init>(Lb2/v;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/v$f;->e:Lb2/v;

    .line 2
    .line 3
    iput-boolean p2, p0, Lb2/v$f;->i:Z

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
    invoke-virtual {p0}, Lb2/v$f;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 3

    .line 2
    iget-object v0, p0, Lb2/v$f;->e:Lb2/v;

    invoke-static {v0}, Lb2/v;->b(Lb2/v;)Lw/b;

    move-result-object v0

    const/4 v1, 0x1

    invoke-interface {v0, v1}, Lw/b;->u0(I)Lg1/b;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lb2/v$f;->e:Lb2/v;

    iget-boolean v2, p0, Lb2/v$f;->i:Z

    .line 3
    invoke-static {v1}, Lb2/v;->b(Lb2/v;)Lw/b;

    move-result-object v1

    invoke-interface {v1, v0, v2}, Lw/b;->F1(Lg1/b;Z)V

    :cond_0
    return-void
.end method
