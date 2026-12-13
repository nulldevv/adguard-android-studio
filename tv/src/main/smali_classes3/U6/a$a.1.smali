.class public LU6/a$a;
.super Ljava/lang/Object;
.source "AbstractClassDescriptor.java"

# interfaces
.implements LB6/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU6/a;-><init>(LH7/n;Lq7/f;)V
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
.field public final synthetic e:LU6/a;


# direct methods
.method public constructor <init>(LU6/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/a$a;->e:LU6/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()LI7/O;
    .locals 3

    .line 1
    iget-object v0, p0, LU6/a$a;->e:LU6/a;

    .line 2
    .line 3
    invoke-virtual {v0}, LU6/a;->B0()LB7/h;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    new-instance v2, LU6/a$a$a;

    .line 8
    .line 9
    invoke-direct {v2, p0}, LU6/a$a$a;-><init>(LU6/a$a;)V

    .line 10
    .line 11
    .line 12
    invoke-static {v0, v1, v2}, LI7/t0;->v(LR6/h;LB7/h;Lkotlin/jvm/functions/Function1;)LI7/O;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/a$a;->a()LI7/O;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
