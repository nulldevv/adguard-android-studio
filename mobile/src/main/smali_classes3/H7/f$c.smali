.class public final LH7/f$c;
.super LH7/f;
.source "FunctionTypeKind.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LH7/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c"
.end annotation


# static fields
.field public static final e:LH7/f$c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LH7/f$c;

    .line 2
    .line 3
    invoke-direct {v0}, LH7/f$c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH7/f$c;->e:LH7/f$c;

    .line 7
    .line 8
    return-void
.end method

.method public constructor <init>()V
    .locals 4

    .line 1
    sget-object v0, LG7/k;->v:Li8/c;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    const/4 v2, 0x0

    .line 5
    const-string v3, "KSuspendFunction"

    .line 6
    .line 7
    invoke-direct {p0, v0, v3, v1, v2}, LH7/f;-><init>(Li8/c;Ljava/lang/String;ZLi8/b;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
