.class public abstract Lo8/f;
.super Ljava/lang/Object;
.source "BlockStart.java"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static c()Lo8/f;
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    return-object v0
.end method

.method public static varargs d([Lo8/d;)Lo8/f;
    .locals 1

    .line 1
    new-instance v0, Lj8/d;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lj8/d;-><init>([Lo8/d;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public abstract a(I)Lo8/f;
.end method

.method public abstract b(I)Lo8/f;
.end method

.method public abstract e()Lo8/f;
.end method
