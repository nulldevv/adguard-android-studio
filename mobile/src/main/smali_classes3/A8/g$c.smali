.class public final LA8/g$c;
.super Lkotlin/jvm/internal/r;
.source "AbstractTypeConstructor.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA8/g;-><init>(Lz8/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LA8/g$b;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LA8/g;


# direct methods
.method public constructor <init>(LA8/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA8/g$c;->e:LA8/g;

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
.method public final a()LA8/g$b;
    .locals 2

    .line 1
    new-instance v0, LA8/g$b;

    .line 2
    .line 3
    iget-object v1, p0, LA8/g$c;->e:LA8/g;

    .line 4
    .line 5
    invoke-virtual {v1}, LA8/g;->h()Ljava/util/Collection;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-direct {v0, v1}, LA8/g$b;-><init>(Ljava/util/Collection;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/g$c;->a()LA8/g$b;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
