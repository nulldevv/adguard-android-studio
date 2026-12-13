.class public LU6/a$c;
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
        "LR6/Y;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LU6/a;


# direct methods
.method public constructor <init>(LU6/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/a$c;->e:LU6/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()LR6/Y;
    .locals 2

    .line 1
    new-instance v0, LU6/q;

    .line 2
    .line 3
    iget-object v1, p0, LU6/a$c;->e:LU6/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LU6/q;-><init>(LR6/e;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LU6/a$c;->a()LR6/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
