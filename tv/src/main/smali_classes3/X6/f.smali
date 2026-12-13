.class public abstract LX6/f;
.super Ljava/lang/Object;
.source "ReflectJavaAnnotationArguments.kt"

# interfaces
.implements Lh7/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LX6/f$a;
    }
.end annotation


# static fields
.field public static final b:LX6/f$a;


# instance fields
.field public final a:Lq7/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LX6/f$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, LX6/f$a;-><init>(Lkotlin/jvm/internal/h;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, LX6/f;->b:LX6/f$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lq7/f;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, LX6/f;->a:Lq7/f;

    return-void
.end method

.method public synthetic constructor <init>(Lq7/f;Lkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, LX6/f;-><init>(Lq7/f;)V

    return-void
.end method


# virtual methods
.method public getName()Lq7/f;
    .locals 1

    .line 1
    iget-object v0, p0, LX6/f;->a:Lq7/f;

    .line 2
    .line 3
    return-object v0
.end method
