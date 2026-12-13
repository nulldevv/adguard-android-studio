.class public abstract LB4/a;
.super Ljava/lang/Object;
.source "ActInflater.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LB4/a$a;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008&\u0018\u0000 \u00102\u00020\u0001:\u0001\u000eB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\'\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u0002H&\u00a2\u0006\u0004\u0008\u000c\u0010\rR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\u000c\n\u0004\u0008\u000e\u0010\u000f\u001a\u0004\u0008\u0010\u0010\u0011R\u001c\u0010\u0014\u001a\u00020\u00028&@&X\u00a6\u000e\u00a2\u0006\u000c\u001a\u0004\u0008\u0012\u0010\u0011\"\u0004\u0008\u0013\u0010\u0005\u00a8\u0006\u0015"
    }
    d2 = {
        "LB4/a;",
        "",
        "",
        "id",
        "<init>",
        "(I)V",
        "Landroid/view/ViewGroup;",
        "rootView",
        "Ly4/p;",
        "dialog",
        "minHeight",
        "Le7/E;",
        "e",
        "(Landroid/view/ViewGroup;Ly4/p;I)V",
        "a",
        "I",
        "b",
        "()I",
        "d",
        "setLayoutId",
        "layoutId",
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
.field public static final b:LB4/a$a;

.field public static final c:LC3/a;


# instance fields
.field public final a:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LB4/a$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LB4/a$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LB4/a;->b:LB4/a$a;

    .line 8
    .line 9
    new-instance v0, LC3/a;

    .line 10
    .line 11
    sget-object v1, LC3/q;->a:LC3/q;

    .line 12
    .line 13
    const-class v2, LB4/a;

    .line 14
    .line 15
    invoke-static {v2}, Lkotlin/jvm/internal/H;->b(Ljava/lang/Class;)Lkotlin/reflect/KClass;

    .line 16
    .line 17
    .line 18
    move-result-object v2

    .line 19
    invoke-virtual {v1, v2}, LC3/q;->b(Lkotlin/reflect/KClass;)LC3/n;

    .line 20
    .line 21
    .line 22
    move-result-object v1

    .line 23
    invoke-direct {v0, v1}, LC3/a;-><init>(LC3/n;)V

    .line 24
    .line 25
    .line 26
    sput-object v0, LB4/a;->c:LC3/a;

    .line 27
    .line 28
    return-void
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LB4/a;->a:I

    .line 5
    .line 6
    return-void
.end method

.method public static final synthetic a()LC3/a;
    .locals 1

    .line 1
    sget-object v0, LB4/a;->c:LC3/a;

    .line 2
    .line 3
    return-object v0
.end method

.method public static final c()LC3/a;
    .locals 1

    .line 1
    sget-object v0, LB4/a;->b:LB4/a$a;

    .line 2
    .line 3
    invoke-virtual {v0}, LB4/a$a;->a()LC3/a;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method


# virtual methods
.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, LB4/a;->a:I

    .line 2
    .line 3
    return v0
.end method

.method public abstract d()I
.end method

.method public abstract e(Landroid/view/ViewGroup;Ly4/p;I)V
.end method
