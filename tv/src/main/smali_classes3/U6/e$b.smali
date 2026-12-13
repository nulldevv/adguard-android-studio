.class public LU6/e$b;
.super Ljava/lang/Object;
.source "AbstractTypeParameterDescriptor.java"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU6/e;-><init>(LH7/n;LR6/m;LS6/g;Lq7/f;LI7/x0;ZILR6/b0;LR6/e0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "LB6/a<",
        "LI7/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:Lq7/f;

.field public final synthetic i:LU6/e;


# direct methods
.method public constructor <init>(LU6/e;Lq7/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/e$b;->i:LU6/e;

    .line 2
    .line 3
    iput-object p2, p0, LU6/e$b;->e:Lq7/f;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a()LI7/O;
    .locals 5

    .line 1
    sget-object v0, LI7/d0;->i:LI7/d0$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LI7/d0$a;->i()LI7/d0;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, LU6/e$b;->i:LU6/e;

    .line 8
    .line 9
    invoke-virtual {v1}, LU6/e;->h()LI7/h0;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    new-instance v3, LB7/g;

    .line 18
    .line 19
    new-instance v4, LU6/e$b$a;

    .line 20
    .line 21
    invoke-direct {v4, p0}, LU6/e$b$a;-><init>(LU6/e$b;)V

    .line 22
    .line 23
    .line 24
    invoke-direct {v3, v4}, LB7/g;-><init>(LB6/a;)V

    .line 25
    .line 26
    .line 27
    const/4 v4, 0x0

    .line 28
    invoke-static {v0, v1, v2, v4, v3}, LI7/H;->k(LI7/d0;LI7/h0;Ljava/util/List;ZLB7/h;)LI7/O;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/e$b;->a()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
