.class public LP4/l;
.super Ljava/lang/Object;
.source "Repeater.java"

# interfaces
.implements LP4/c;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LO4/b;

.field public final c:LO4/b;

.field public final d:LO4/l;

.field public final e:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LO4/b;LO4/b;LO4/l;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP4/l;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LP4/l;->b:LO4/b;

    .line 7
    .line 8
    iput-object p3, p0, LP4/l;->c:LO4/b;

    .line 9
    .line 10
    iput-object p4, p0, LP4/l;->d:LO4/l;

    .line 11
    .line 12
    iput-boolean p5, p0, LP4/l;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/lottie/D;LQ4/b;)LK4/c;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    new-instance v0, LK4/p;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, LK4/p;-><init>(Lcom/airbnb/lottie/D;LQ4/b;LP4/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b()LO4/b;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/l;->b:LO4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/l;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LO4/b;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/l;->c:LO4/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LO4/l;
    .locals 1

    .line 1
    iget-object v0, p0, LP4/l;->d:LO4/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LP4/l;->e:Z

    .line 2
    .line 3
    return v0
.end method
