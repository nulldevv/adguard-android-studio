.class public final LI2/f$k$a;
.super Lkotlin/jvm/internal/r;
.source "AddFilterRuleViewModel.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI2/f$k;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LI2/f$a;",
        "LI2/f$a;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LI2/f$a;",
        "config",
        "a",
        "(LI2/f$a;)LI2/f$a;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LI2/f;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LI2/f;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI2/f$k$a;->e:LI2/f;

    .line 2
    .line 3
    iput-object p2, p0, LI2/f$k$a;->i:Ljava/lang/String;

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
.method public final a(LI2/f$a;)LI2/f$a;
    .locals 12

    .line 1
    const-string v0, "config"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LI2/f$k$a;->e:LI2/f;

    .line 7
    .line 8
    iget-object v1, p0, LI2/f$k$a;->i:Ljava/lang/String;

    .line 9
    .line 10
    invoke-static {v0, v1}, LI2/f;->n(LI2/f;Ljava/lang/String;)LI2/f$b;

    .line 11
    .line 12
    .line 13
    move-result-object v9

    .line 14
    iget-object v0, p0, LI2/f$k$a;->e:LI2/f;

    .line 15
    .line 16
    iget-object v1, p0, LI2/f$k$a;->i:Ljava/lang/String;

    .line 17
    .line 18
    invoke-static {v0, v1}, LI2/f;->u(LI2/f;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const/16 v10, 0x3f

    .line 22
    .line 23
    const/4 v11, 0x0

    .line 24
    const/4 v3, 0x0

    .line 25
    const/4 v4, 0x0

    .line 26
    const/4 v5, 0x0

    .line 27
    const/4 v6, 0x0

    .line 28
    const/4 v7, 0x0

    .line 29
    const/4 v8, 0x0

    .line 30
    move-object v2, p1

    .line 31
    invoke-static/range {v2 .. v11}, LI2/f$a;->b(LI2/f$a;LT2/k;LC5/a;LT2/j;Ljava/util/Set;Ljava/util/List;Ljava/util/List;LI2/f$b;ILjava/lang/Object;)LI2/f$a;

    .line 32
    .line 33
    .line 34
    move-result-object p1

    .line 35
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI2/f$a;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LI2/f$k$a;->a(LI2/f$a;)LI2/f$a;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
