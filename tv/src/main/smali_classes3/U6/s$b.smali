.class public LU6/s$b;
.super Ljava/lang/Object;
.source "LazySubstitutingClassDescriptor.java"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LU6/s;->x0()LR6/i0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lkotlin/jvm/functions/Function1<",
        "LI7/O;",
        "LI7/O;",
        ">;"
    }
.end annotation


# instance fields
.field public final synthetic e:LU6/s;


# direct methods
.method public constructor <init>(LU6/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, LU6/s$b;->e:LU6/s;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LI7/O;)LI7/O;
    .locals 1

    .line 1
    iget-object v0, p0, LU6/s$b;->e:LU6/s;

    .line 2
    .line 3
    invoke-static {v0, p1}, LU6/s;->G0(LU6/s;LI7/O;)LI7/O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LI7/O;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, LU6/s$b;->a(LI7/O;)LI7/O;

    .line 4
    .line 5
    .line 6
    move-result-object p1

    .line 7
    return-object p1
.end method
