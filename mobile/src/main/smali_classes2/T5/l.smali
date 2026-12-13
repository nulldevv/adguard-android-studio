.class public LT5/l;
.super Ljava/lang/Object;
.source "Repeater.java"

# interfaces
.implements LT5/c;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LS5/b;

.field public final c:LS5/b;

.field public final d:LS5/l;

.field public final e:Z


# direct methods
.method public constructor <init>(Ljava/lang/String;LS5/b;LS5/b;LS5/l;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT5/l;->a:Ljava/lang/String;

    .line 5
    .line 6
    iput-object p2, p0, LT5/l;->b:LS5/b;

    .line 7
    .line 8
    iput-object p3, p0, LT5/l;->c:LS5/b;

    .line 9
    .line 10
    iput-object p4, p0, LT5/l;->d:LS5/l;

    .line 11
    .line 12
    iput-boolean p5, p0, LT5/l;->e:Z

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a(Lcom/airbnb/lottie/D;LU5/b;)LO5/c;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    .line 1
    new-instance v0, LO5/p;

    .line 2
    .line 3
    invoke-direct {v0, p1, p2, p0}, LO5/p;-><init>(Lcom/airbnb/lottie/D;LU5/b;LT5/l;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public b()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/l;->b:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/l;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()LS5/b;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/l;->c:LS5/b;

    .line 2
    .line 3
    return-object v0
.end method

.method public e()LS5/l;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/l;->d:LS5/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public f()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LT5/l;->e:Z

    .line 2
    .line 3
    return v0
.end method
