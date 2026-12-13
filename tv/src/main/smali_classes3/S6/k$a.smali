.class public final LS6/k$a;
.super Lkotlin/jvm/internal/r;
.source "Annotations.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LS6/k;->f(Lq7/c;)LS6/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lkotlin/jvm/functions/Function1<",
        "LS6/g;",
        "LS6/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lq7/c;


# direct methods
.method public constructor <init>(Lq7/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LS6/k$a;->e:Lq7/c;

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
.method public final a(LS6/g;)LS6/c;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LS6/k$a;->e:Lq7/c;

    .line 7
    .line 8
    invoke-interface {p1, v0}, LS6/g;->f(Lq7/c;)LS6/c;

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
    check-cast p1, LS6/g;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LS6/k$a;->a(LS6/g;)LS6/c;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
