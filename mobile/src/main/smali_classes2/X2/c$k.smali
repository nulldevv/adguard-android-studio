.class public final LX2/c$k;
.super Lkotlin/jvm/internal/r;
.source "UserRulesViewModel.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LX2/c;->t(Ljava/lang/String;)LX2/c$c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LX2/c$c;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0001\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LX2/c$c;",
        "a",
        "()LX2/c$c;"
    }
    k = 0x3
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# instance fields
.field public final synthetic e:LX2/c;

.field public final synthetic i:Ljava/lang/String;


# direct methods
.method public constructor <init>(LX2/c;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, LX2/c$k;->e:LX2/c;

    .line 2
    .line 3
    iput-object p2, p0, LX2/c$k;->i:Ljava/lang/String;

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
.method public final a()LX2/c$c;
    .locals 5

    .line 1
    iget-object v0, p0, LX2/c$k;->e:LX2/c;

    .line 2
    .line 3
    iget-object v1, p0, LX2/c$k;->i:Ljava/lang/String;

    .line 4
    .line 5
    invoke-static {v0}, LX2/c;->g(LX2/c;)Lcom/adguard/android/management/filtering/a;

    .line 6
    .line 7
    .line 8
    move-result-object v2

    .line 9
    invoke-interface {v2}, Lcom/adguard/android/management/filtering/a;->a()Ljava/util/List;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    new-instance v3, LX2/c$k$a;

    .line 14
    .line 15
    iget-object v4, p0, LX2/c$k;->e:LX2/c;

    .line 16
    .line 17
    invoke-direct {v3, v4}, LX2/c$k$a;-><init>(LX2/c;)V

    .line 18
    .line 19
    .line 20
    invoke-static {v0, v1, v2, v3}, LX2/c;->c(LX2/c;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;)LX2/c$c;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LX2/c$k;->a()LX2/c$c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
