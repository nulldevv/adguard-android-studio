.class public final LN0/g$F0;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN0/g;->b(Ly4/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lr2/i;",
        "Lm6/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lr2/i;",
        "it",
        "Lm6/E;",
        "a",
        "(Lr2/i;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LN0/g;

.field public final synthetic i:Lkotlin/jvm/internal/F;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/F<",
            "Li0/e;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LN0/g;Lkotlin/jvm/internal/F;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LN0/g;",
            "Lkotlin/jvm/internal/F<",
            "Li0/e;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LN0/g$F0;->e:LN0/g;

    .line 2
    .line 3
    iput-object p2, p0, LN0/g$F0;->i:Lkotlin/jvm/internal/F;

    .line 4
    .line 5
    const/4 p1, 0x1

    .line 6
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final a(Lr2/i;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LN0/g$F0;->e:LN0/g;

    .line 7
    .line 8
    iget-object v0, p0, LN0/g$F0;->i:Lkotlin/jvm/internal/F;

    .line 9
    .line 10
    iget-object v0, v0, Lkotlin/jvm/internal/F;->e:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Li0/e;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {p1, v0, v1}, LN0/g;->k(LN0/g;Li0/e;Z)LN0/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1, v0}, LN0/g;->V(LN0/g;LN0/a;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lr2/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LN0/g$F0;->a(Lr2/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Lm6/E;->a:Lm6/E;

    .line 7
    .line 8
    return-object p1
.end method
