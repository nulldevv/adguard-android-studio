.class public final Lq3/l;
.super Ljava/lang/Object;
.source "PreferencesHansel.kt"

# interfaces
.implements Lq3/f;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq3/l$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0018\u0000 \u00152\u00020\u0001:\u0001\u000bB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0008\u0008\u0002\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010\u0012R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0014\u00a8\u0006\u0016"
    }
    d2 = {
        "Lq3/l;",
        "Lq3/f;",
        "Lq3/g;",
        "adapterFactory",
        "Lr3/c;",
        "prefsInfo",
        "",
        "crumbKey",
        "<init>",
        "(Lq3/g;Lr3/c;Ljava/lang/String;)V",
        "",
        "a",
        "()Ljava/lang/Integer;",
        "pointId",
        "Lm6/E;",
        "b",
        "(I)V",
        "Lq3/g;",
        "Lr3/c;",
        "c",
        "Ljava/lang/String;",
        "d",
        "common_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final d:Lq3/l$a;


# instance fields
.field public final a:Lq3/g;

.field public final b:Lr3/c;

.field public final c:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lq3/l$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lq3/l$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lq3/l;->d:Lq3/l$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lq3/g;Lr3/c;Ljava/lang/String;)V
    .locals 1

    const-string v0, "adapterFactory"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "prefsInfo"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "crumbKey"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lq3/l;->a:Lq3/g;

    .line 3
    iput-object p2, p0, Lq3/l;->b:Lr3/c;

    .line 4
    iput-object p3, p0, Lq3/l;->c:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lq3/g;Lr3/c;Ljava/lang/String;ILkotlin/jvm/internal/h;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 5
    const-string p3, "point_id"

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lq3/l;-><init>(Lq3/g;Lr3/c;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Integer;
    .locals 3

    .line 1
    iget-object v0, p0, Lq3/l;->a:Lq3/g;

    .line 2
    .line 3
    iget-object v1, p0, Lq3/l;->b:Lr3/c;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lq3/g;->a(Lr3/c;)Lr3/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lh3/d;

    .line 10
    .line 11
    iget-object v2, p0, Lq3/l;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {v1, v2}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    const/4 v2, 0x0

    .line 17
    invoke-interface {v0, v1, v2}, Lr3/b;->p(Lh3/c;Ljava/lang/Integer;)Ljava/lang/Integer;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    return-object v0
.end method

.method public b(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lq3/l;->a:Lq3/g;

    .line 2
    .line 3
    iget-object v1, p0, Lq3/l;->b:Lr3/c;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Lq3/g;->a(Lr3/c;)Lr3/b;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Lh3/d;

    .line 10
    .line 11
    iget-object v2, p0, Lq3/l;->c:Ljava/lang/String;

    .line 12
    .line 13
    invoke-direct {v1, v2}, Lh3/d;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 17
    .line 18
    .line 19
    move-result-object p1

    .line 20
    invoke-interface {v0, v1, p1}, Lr3/b;->n(Lh3/c;Ljava/lang/Integer;)V

    .line 21
    .line 22
    .line 23
    return-void
.end method
