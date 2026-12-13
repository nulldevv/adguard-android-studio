.class public final LU6/x$b;
.super Lkotlin/jvm/internal/r;
.source "ModuleDescriptorImpl.kt"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU6/x;-><init>(Lq7/f;LH7/n;LO6/h;Lr7/a;Ljava/util/Map;Lq7/f;)V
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
        "LR6/Q;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LU6/x;


# direct methods
.method public constructor <init>(LU6/x;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/x$b;->e:LU6/x;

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
.method public final a(Lq7/c;)LR6/Q;
    .locals 3

    .line 1
    const-string v0, "fqName"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, LU6/x$b;->e:LU6/x;

    .line 7
    .line 8
    invoke-static {v0}, LU6/x;->I0(LU6/x;)LU6/A;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iget-object v1, p0, LU6/x$b;->e:LU6/x;

    .line 13
    .line 14
    invoke-static {v1}, LU6/x;->J0(LU6/x;)LH7/n;

    .line 15
    .line 16
    .line 17
    move-result-object v2

    .line 18
    invoke-interface {v0, v1, p1, v2}, LU6/A;->a(LU6/x;Lq7/c;LH7/n;)LR6/Q;

    .line 19
    .line 20
    .line 21
    move-result-object p1

    .line 22
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lq7/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU6/x$b;->a(Lq7/c;)LR6/Q;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
