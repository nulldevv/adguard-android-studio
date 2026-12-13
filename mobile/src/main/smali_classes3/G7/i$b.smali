.class public final LG7/i$b;
.super Lkotlin/jvm/internal/r;
.source "PrimitiveType.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LG7/i;-><init>(Ljava/lang/String;ILjava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "Li8/c;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LG7/i;


# direct methods
.method public constructor <init>(LG7/i;)V
    .locals 0

    .line 1
    iput-object p1, p0, LG7/i$b;->e:LG7/i;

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
.method public final a()Li8/c;
    .locals 2

    .line 1
    sget-object v0, LG7/k;->y:Li8/c;

    .line 2
    .line 3
    iget-object v1, p0, LG7/i$b;->e:LG7/i;

    .line 4
    .line 5
    invoke-virtual {v1}, LG7/i;->getArrayTypeName()Li8/f;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, v1}, Li8/c;->c(Li8/f;)Li8/c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    const-string v1, "child(...)"

    .line 14
    .line 15
    invoke-static {v0, v1}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LG7/i$b;->a()Li8/c;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
