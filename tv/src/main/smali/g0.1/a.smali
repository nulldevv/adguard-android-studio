.class public abstract Lg0/a;
.super Ljava/lang/Object;
.source "BaseTimelineTerminal.kt"

# interfaces
.implements Lg0/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lg0/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\r\u0008&\u0018\u0000 \u00102\u00020\u0001:\u0001\u0008B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u0008\u0010\t\u001a\u0004\u0008\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004\u00a2\u0006\u000c\n\u0004\u0008\u000c\u0010\r\u001a\u0004\u0008\u000e\u0010\u000f\u00a8\u0006\u0011"
    }
    d2 = {
        "Lg0/a;",
        "Lg0/b;",
        "",
        "id",
        "Lq3/n;",
        "point",
        "<init>",
        "(ILq3/n;)V",
        "a",
        "I",
        "getId",
        "()I",
        "b",
        "Lq3/n;",
        "getPoint",
        "()Lq3/n;",
        "c",
        "base_tvRelease"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
.end annotation


# static fields
.field public static final c:Lg0/a$a;

.field public static final d:LF2/n;


# instance fields
.field public final a:I

.field public final b:Lq3/n;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lg0/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lg0/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lg0/a;->c:Lg0/a$a;

    .line 8
    .line 9
    sget-object v0, LF2/q;->a:LF2/q;

    .line 10
    .line 11
    const-class v1, Lg0/b;

    .line 12
    .line 13
    invoke-static {v1}, Lkotlin/jvm/internal/G;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 14
    .line 15
    .line 16
    move-result-object v1

    .line 17
    invoke-virtual {v0, v1}, LF2/q;->b(Lkotlin/reflect/KClass;)LF2/n;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lg0/a;->d:LF2/n;

    .line 22
    .line 23
    return-void
.end method

.method public constructor <init>(ILq3/n;)V
    .locals 1

    .line 1
    const-string v0, "point"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput p1, p0, Lg0/a;->a:I

    .line 10
    .line 11
    iput-object p2, p0, Lg0/a;->b:Lq3/n;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public getId()I
    .locals 1

    .line 1
    iget v0, p0, Lg0/a;->a:I

    .line 2
    .line 3
    return v0
.end method
