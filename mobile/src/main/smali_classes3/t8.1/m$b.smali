.class public final Lt8/m$b;
.super Lkotlin/jvm/internal/r;
.source "SubstitutingScope.kt"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lt8/m;-><init>(Lt8/h;LA8/q0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "Lt7/a<",
        "LA8/q0;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LA8/q0;


# direct methods
.method public constructor <init>(LA8/q0;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lt8/m$b;->e:LA8/q0;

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
.method public final a()LA8/q0;
    .locals 1

    .line 1
    iget-object v0, p0, Lt8/m$b;->e:LA8/q0;

    .line 2
    .line 3
    invoke-virtual {v0}, LA8/q0;->j()LA8/o0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    invoke-virtual {v0}, LA8/o0;->c()LA8/q0;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lt8/m$b;->a()LA8/q0;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
