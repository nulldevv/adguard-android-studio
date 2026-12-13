.class public final LA8/J$a;
.super Lkotlin/jvm/internal/r;
.source "SpecialTypes.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LA8/J;->Q0(LB8/g;)LA8/J;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LA8/G;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LB8/g;

.field public final synthetic i:LA8/J;


# direct methods
.method public constructor <init>(LB8/g;LA8/J;)V
    .locals 0

    .line 1
    iput-object p1, p0, LA8/J$a;->e:LB8/g;

    .line 2
    .line 3
    iput-object p2, p0, LA8/J$a;->i:LA8/J;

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
.method public final a()LA8/G;
    .locals 2

    .line 1
    iget-object v0, p0, LA8/J$a;->e:LB8/g;

    .line 2
    .line 3
    iget-object v1, p0, LA8/J$a;->i:LA8/J;

    .line 4
    .line 5
    invoke-static {v1}, LA8/J;->P0(LA8/J;)Lt7/a;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-interface {v1}, Lt7/a;->invoke()Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    check-cast v1, LE8/i;

    .line 14
    .line 15
    invoke-virtual {v0, v1}, LB8/g;->h(LE8/i;)LA8/G;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LA8/J$a;->a()LA8/G;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
