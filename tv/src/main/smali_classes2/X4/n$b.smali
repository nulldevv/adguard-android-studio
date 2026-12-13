.class public final LX4/n$b;
.super Ljava/lang/Object;
.source "KeysetHandle.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LX4/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field public final a:LX4/g;

.field public final b:LX4/k;

.field public final c:I

.field public final d:Z


# direct methods
.method public constructor <init>(LX4/g;LX4/k;IZ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LX4/n$b;->a:LX4/g;

    .line 4
    iput-object p2, p0, LX4/n$b;->b:LX4/k;

    .line 5
    iput p3, p0, LX4/n$b;->c:I

    .line 6
    iput-boolean p4, p0, LX4/n$b;->d:Z

    return-void
.end method

.method public synthetic constructor <init>(LX4/g;LX4/k;IZLX4/n$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, LX4/n$b;-><init>(LX4/g;LX4/k;IZ)V

    return-void
.end method


# virtual methods
.method public a()LX4/g;
    .locals 1

    .line 1
    iget-object v0, p0, LX4/n$b;->a:LX4/g;

    .line 2
    .line 3
    return-object v0
.end method
