.class public final LJ7/f$a;
.super LJ7/f;
.source "KotlinTypePreparator.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ7/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field public static final a:LJ7/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LJ7/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, LJ7/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LJ7/f$a;->a:LJ7/f$a;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LJ7/f;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
