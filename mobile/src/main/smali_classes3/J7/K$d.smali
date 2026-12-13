.class public final LJ7/K$d;
.super Lkotlin/jvm/internal/r;
.source "NotFoundClasses.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LJ7/K;-><init>(Lz8/n;LJ7/H;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Li8/c;",
        "LJ7/L;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LJ7/K;


# direct methods
.method public constructor <init>(LJ7/K;)V
    .locals 0

    .line 1
    iput-object p1, p0, LJ7/K$d;->e:LJ7/K;

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a(Li8/c;)LJ7/L;
    .locals 2

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LM7/m;

    .line 7
    .line 8
    iget-object v1, p0, LJ7/K$d;->e:LJ7/K;

    .line 9
    .line 10
    invoke-static {v1}, LJ7/K;->a(LJ7/K;)LJ7/H;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1, p1}, LM7/m;-><init>(LJ7/H;Li8/c;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Li8/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LJ7/K$d;->a(Li8/c;)LJ7/L;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
