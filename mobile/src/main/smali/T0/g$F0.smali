.class public final LT0/g$F0;
.super Lkotlin/jvm/internal/r;
.source "ProtectionManager.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LT0/g;->a(LC5/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lo3/i;",
        "Le7/E;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Lo3/i;",
        "it",
        "Le7/E;",
        "a",
        "(Lo3/i;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LT0/g;

.field public final synthetic i:Lkotlin/jvm/internal/G;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/internal/G<",
            "Ln0/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LT0/g;Lkotlin/jvm/internal/G;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LT0/g;",
            "Lkotlin/jvm/internal/G<",
            "Ln0/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, LT0/g$F0;->e:LT0/g;

    .line 2
    .line 3
    iput-object p2, p0, LT0/g$F0;->i:Lkotlin/jvm/internal/G;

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
.method public final a(Lo3/i;)V
    .locals 2

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p1, p0, LT0/g$F0;->e:LT0/g;

    .line 7
    .line 8
    iget-object v0, p0, LT0/g$F0;->i:Lkotlin/jvm/internal/G;

    .line 9
    .line 10
    iget-object v0, v0, Lkotlin/jvm/internal/G;->e:Ljava/lang/Object;

    .line 11
    .line 12
    check-cast v0, Ln0/d;

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    invoke-static {p1, v0, v1}, LT0/g;->k(LT0/g;Ln0/d;Z)LT0/a;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1, v0}, LT0/g;->V(LT0/g;LT0/a;)V

    .line 20
    .line 21
    .line 22
    return-void
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lo3/i;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LT0/g$F0;->a(Lo3/i;)V

    .line 4
    .line 5
    .line 6
    sget-object p1, Le7/E;->a:Le7/E;

    .line 7
    .line 8
    return-object p1
.end method
