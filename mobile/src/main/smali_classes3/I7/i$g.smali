.class public final LI7/i$g;
.super Lkotlin/jvm/internal/r;
.source "JvmBuiltInsCustomizer.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LI7/i;->m(LJ7/e;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LJ7/e;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LW7/f;

.field public final synthetic i:LJ7/e;


# direct methods
.method public constructor <init>(LW7/f;LJ7/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, LI7/i$g;->e:LW7/f;

    .line 2
    .line 3
    iput-object p2, p0, LI7/i$g;->i:LJ7/e;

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
.method public final a()LJ7/e;
    .locals 3

    .line 1
    iget-object v0, p0, LI7/i$g;->e:LW7/f;

    .line 2
    .line 3
    sget-object v1, LT7/g;->a:LT7/g;

    .line 4
    .line 5
    const-string v2, "EMPTY"

    .line 6
    .line 7
    invoke-static {v1, v2}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    iget-object v2, p0, LI7/i$g;->i:LJ7/e;

    .line 11
    .line 12
    invoke-virtual {v0, v1, v2}, LW7/f;->K0(LT7/g;LJ7/e;)LW7/f;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LI7/i$g;->a()LJ7/e;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
