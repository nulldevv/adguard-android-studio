.class public final LB8/l$a;
.super Ljava/lang/Object;
.source "NewKotlinTypeChecker.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LB8/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final synthetic a:LB8/l$a;

.field public static final b:LB8/m;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, LB8/l$a;

    .line 2
    .line 3
    invoke-direct {v0}, LB8/l$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LB8/l$a;->a:LB8/l$a;

    .line 7
    .line 8
    new-instance v0, LB8/m;

    .line 9
    .line 10
    sget-object v1, LB8/g$a;->a:LB8/g$a;

    .line 11
    .line 12
    const/4 v2, 0x0

    .line 13
    const/4 v3, 0x2

    .line 14
    invoke-direct {v0, v1, v2, v3, v2}, LB8/m;-><init>(LB8/g;LB8/f;ILkotlin/jvm/internal/h;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, LB8/l$a;->b:LB8/m;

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
.method public final a()LB8/m;
    .locals 1

    .line 1
    sget-object v0, LB8/l$a;->b:LB8/m;

    .line 2
    .line 3
    return-object v0
.end method
