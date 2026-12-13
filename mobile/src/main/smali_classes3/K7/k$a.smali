.class public final LK7/k$a;
.super Lkotlin/jvm/internal/r;
.source "Annotations.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LK7/k;->f(Li8/c;)LK7/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LK7/g;",
        "LK7/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Li8/c;


# direct methods
.method public constructor <init>(Li8/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LK7/k$a;->e:Li8/c;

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
.method public final a(LK7/g;)LK7/c;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->g(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LK7/k$a;->e:Li8/c;

    .line 7
    .line 8
    invoke-interface {p1, v0}, LK7/g;->f(Li8/c;)LK7/c;

    .line 9
    .line 10
    .line 11
    move-result-object p1

    .line 12
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LK7/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LK7/k$a;->a(LK7/g;)LK7/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
