.class public final LR6/K$d;
.super Lkotlin/jvm/internal/r;
.source "NotFoundClasses.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LR6/K;-><init>(LH7/n;LR6/H;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "Lq7/c;",
        "LR6/L;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LR6/K;


# direct methods
.method public constructor <init>(LR6/K;)V
    .locals 0

    .line 1
    iput-object p1, p0, LR6/K$d;->e:LR6/K;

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
.method public final a(Lq7/c;)LR6/L;
    .locals 2

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, LU6/m;

    .line 7
    .line 8
    iget-object v1, p0, LR6/K$d;->e:LR6/K;

    .line 9
    .line 10
    invoke-static {v1}, LR6/K;->a(LR6/K;)LR6/H;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1, p1}, LU6/m;-><init>(LR6/H;Lq7/c;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lq7/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LR6/K$d;->a(Lq7/c;)LR6/L;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
