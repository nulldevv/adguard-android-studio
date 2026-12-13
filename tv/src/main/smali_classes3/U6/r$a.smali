.class public final LU6/r$a;
.super Lkotlin/jvm/internal/r;
.source "LazyPackageViewDescriptorImpl.kt"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU6/r;-><init>(LU6/x;Lq7/c;LH7/n;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/r;",
        "LB6/a<",
        "Ljava/lang/Boolean;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LU6/r;


# direct methods
.method public constructor <init>(LU6/r;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/r$a;->e:LU6/r;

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
.method public final invoke()Ljava/lang/Boolean;
    .locals 2

    .line 2
    iget-object v0, p0, LU6/r$a;->e:LU6/r;

    invoke-virtual {v0}, LU6/r;->H0()LU6/x;

    move-result-object v0

    invoke-virtual {v0}, LU6/x;->N0()LR6/M;

    move-result-object v0

    iget-object v1, p0, LU6/r$a;->e:LU6/r;

    invoke-virtual {v1}, LU6/r;->d()Lq7/c;

    move-result-object v1

    invoke-static {v0, v1}, LR6/O;->b(LR6/M;Lq7/c;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/r$a;->invoke()Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method
