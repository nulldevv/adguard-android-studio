.class public final LJ7/l$a;
.super Ljava/lang/Object;
.source "NewKotlinTypeChecker.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ7/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:LJ7/l$a;

.field public static final b:LJ7/m;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LJ7/l$a;

    .line 2
    .line 3
    invoke-direct {v0}, LJ7/l$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ7/l$a;->a:LJ7/l$a;

    .line 7
    .line 8
    new-instance v0, LJ7/m;

    .line 9
    .line 10
    sget-object v1, LJ7/g$a;->a:LJ7/g$a;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x2

    .line 14
    invoke-direct {v0, v1, v2, v3, v2}, LJ7/m;-><init>(LJ7/g;LJ7/f;ILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LJ7/l$a;->b:LJ7/m;

    .line 18
    .line 19
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a()LJ7/m;
    .locals 1

    .line 1
    sget-object v0, LJ7/l$a;->b:LJ7/m;

    .line 2
    .line 3
    return-object v0
.end method
