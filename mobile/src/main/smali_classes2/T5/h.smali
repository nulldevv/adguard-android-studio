.class public LT5/h;
.super Ljava/lang/Object;
.source "Mask.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LT5/h$a;
    }
.end annotation


# instance fields
.field public final a:LT5/h$a;

.field public final b:LS5/h;

.field public final c:LS5/d;

.field public final d:Z


# direct methods
.method public constructor <init>(LT5/h$a;LS5/h;LS5/d;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LT5/h;->a:LT5/h$a;

    .line 5
    .line 6
    iput-object p2, p0, LT5/h;->b:LS5/h;

    .line 7
    .line 8
    iput-object p3, p0, LT5/h;->c:LS5/d;

    .line 9
    .line 10
    iput-boolean p4, p0, LT5/h;->d:Z

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()LT5/h$a;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/h;->a:LT5/h$a;

    .line 2
    .line 3
    return-object v0
.end method

.method public b()LS5/h;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/h;->b:LS5/h;

    .line 2
    .line 3
    return-object v0
.end method

.method public c()LS5/d;
    .locals 1

    .line 1
    iget-object v0, p0, LT5/h;->c:LS5/d;

    .line 2
    .line 3
    return-object v0
.end method

.method public d()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, LT5/h;->d:Z

    .line 2
    .line 3
    return v0
.end method
