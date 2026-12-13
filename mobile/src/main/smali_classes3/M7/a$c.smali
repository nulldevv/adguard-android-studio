.class public LM7/a$c;
.super Ljava/lang/Object;
.source "AbstractClassDescriptor.java"

# interfaces
.implements Lt7/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LM7/a;-><init>(Lz8/n;Li8/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lt7/a<",
        "LJ7/Y;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LM7/a;


# direct methods
.method public constructor <init>(LM7/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, LM7/a$c;->e:LM7/a;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()LJ7/Y;
    .locals 2

    .line 1
    new-instance v0, LM7/q;

    .line 2
    .line 3
    iget-object v1, p0, LM7/a$c;->e:LM7/a;

    .line 4
    .line 5
    invoke-direct {v0, v1}, LM7/q;-><init>(LJ7/e;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, LM7/a$c;->a()LJ7/Y;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method
