.class public final Lb2/t$k;
.super Lkotlin/jvm/internal/r;
.source "TvDialogUpdatesViewModel.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lb2/t;->o(Ljava/lang/String;Ljava/lang/String;)V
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
.field public final synthetic e:Lb2/t;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lb2/t;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lb2/t$k;->e:Lb2/t;

    .line 2
    .line 3
    iput-object p2, p0, Lb2/t$k;->i:Ljava/lang/String;

    .line 4
    .line 5
    iput-object p3, p0, Lb2/t$k;->j:Ljava/lang/String;

    .line 6
    .line 7
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lb2/t$k;->invoke()V

    sget-object v0, Lm6/E;->a:Lm6/E;

    return-object v0
.end method

.method public final invoke()V
    .locals 5

    .line 2
    iget-object v0, p0, Lb2/t$k;->e:Lb2/t;

    invoke-static {v0}, Lb2/t;->a(Lb2/t;)Li/d;

    move-result-object v0

    iget-object v1, p0, Lb2/t$k;->i:Ljava/lang/String;

    iget-object v2, p0, Lb2/t$k;->j:Ljava/lang/String;

    new-instance v3, Lb2/t$k$a;

    iget-object v4, p0, Lb2/t$k;->e:Lb2/t;

    invoke-direct {v3, v4}, Lb2/t$k$a;-><init>(Lb2/t;)V

    const/4 v4, 0x1

    invoke-virtual {v0, v1, v2, v4, v3}, Li/d;->j2(Ljava/lang/String;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V

    return-void
.end method
