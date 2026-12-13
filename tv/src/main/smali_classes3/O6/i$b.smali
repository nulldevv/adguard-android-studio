.class public final LO6/i$b;
.super Lkotlin/jvm/internal/r;
.source "PrimitiveType.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LO6/i;-><init>(Ljava/lang/String;ILjava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Lq7/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LO6/i;


# direct methods
.method public constructor <init>(LO6/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LO6/i$b;->e:LO6/i;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    invoke-direct {p0, p1}, Lkotlin/jvm/internal/r;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final a()Lq7/c;
    .locals 2

    .line 1
    sget-object v0, LO6/k;->y:Lq7/c;

    .line 2
    .line 3
    iget-object v1, p0, LO6/i$b;->e:LO6/i;

    .line 4
    .line 5
    invoke-virtual {v1}, LO6/i;->getArrayTypeName()Lq7/f;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Lq7/c;->c(Lq7/f;)Lq7/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "child(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LO6/i$b;->a()Lq7/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
