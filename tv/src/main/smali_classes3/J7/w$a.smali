.class public abstract enum LJ7/w$a;
.super Ljava/lang/Enum;
.source "IntersectionType.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ7/w;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LJ7/w$a$a;,
        LJ7/w$a$b;,
        LJ7/w$a$c;,
        LJ7/w$a$d;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LJ7/w$a;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $ENTRIES:Lu6/a;

.field private static final synthetic $VALUES:[LJ7/w$a;

.field public static final enum ACCEPT_NULL:LJ7/w$a;

.field public static final enum NOT_NULL:LJ7/w$a;

.field public static final enum START:LJ7/w$a;

.field public static final enum UNKNOWN:LJ7/w$a;


# direct methods
.method private static final synthetic $values()[LJ7/w$a;
    .locals 4

    .line 1
    sget-object v0, LJ7/w$a;->START:LJ7/w$a;

    .line 2
    .line 3
    sget-object v1, LJ7/w$a;->ACCEPT_NULL:LJ7/w$a;

    .line 4
    .line 5
    sget-object v2, LJ7/w$a;->UNKNOWN:LJ7/w$a;

    .line 6
    .line 7
    sget-object v3, LJ7/w$a;->NOT_NULL:LJ7/w$a;

    .line 8
    .line 9
    filled-new-array {v0, v1, v2, v3}, [LJ7/w$a;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LJ7/w$a$c;

    .line 2
    .line 3
    const-string v1, "START"

    .line 4
    .line 5
    const/4 v2, 0x0

    .line 6
    invoke-direct {v0, v1, v2}, LJ7/w$a$c;-><init>(Ljava/lang/String;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, LJ7/w$a;->START:LJ7/w$a;

    .line 10
    .line 11
    new-instance v0, LJ7/w$a$a;

    .line 12
    .line 13
    const-string v1, "ACCEPT_NULL"

    .line 14
    .line 15
    const/4 v2, 0x1

    .line 16
    invoke-direct {v0, v1, v2}, LJ7/w$a$a;-><init>(Ljava/lang/String;I)V

    .line 17
    .line 18
    .line 19
    sput-object v0, LJ7/w$a;->ACCEPT_NULL:LJ7/w$a;

    .line 20
    .line 21
    new-instance v0, LJ7/w$a$d;

    .line 22
    .line 23
    const-string v1, "UNKNOWN"

    .line 24
    .line 25
    const/4 v2, 0x2

    .line 26
    invoke-direct {v0, v1, v2}, LJ7/w$a$d;-><init>(Ljava/lang/String;I)V

    .line 27
    .line 28
    .line 29
    sput-object v0, LJ7/w$a;->UNKNOWN:LJ7/w$a;

    .line 30
    .line 31
    new-instance v0, LJ7/w$a$b;

    .line 32
    .line 33
    const-string v1, "NOT_NULL"

    .line 34
    .line 35
    const/4 v2, 0x3

    .line 36
    invoke-direct {v0, v1, v2}, LJ7/w$a$b;-><init>(Ljava/lang/String;I)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LJ7/w$a;->NOT_NULL:LJ7/w$a;

    .line 40
    .line 41
    invoke-static {}, LJ7/w$a;->$values()[LJ7/w$a;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, LJ7/w$a;->$VALUES:[LJ7/w$a;

    .line 46
    .line 47
    invoke-static {v0}, Lu6/b;->a([Ljava/lang/Enum;)Lu6/a;

    .line 48
    .line 49
    .line 50
    move-result-object v0

    .line 51
    sput-object v0, LJ7/w$a;->$ENTRIES:Lu6/a;

    .line 52
    .line 53
    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 2
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ILkotlin/jvm/internal/h;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, LJ7/w$a;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LJ7/w$a;
    .locals 1

    .line 1
    const-class v0, LJ7/w$a;

    .line 2
    .line 3
    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    check-cast p0, LJ7/w$a;

    .line 8
    .line 9
    return-object p0
.end method

.method public static values()[LJ7/w$a;
    .locals 1

    .line 1
    sget-object v0, LJ7/w$a;->$VALUES:[LJ7/w$a;

    .line 2
    .line 3
    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, [LJ7/w$a;

    .line 8
    .line 9
    return-object v0
.end method


# virtual methods
.method public abstract combine(LI7/w0;)LJ7/w$a;
.end method

.method public final getResultNullability(LI7/w0;)LJ7/w$a;
    .locals 1

    .line 1
    const-string v0, "<this>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/p;->f(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, LI7/G;->K0()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-eqz v0, :cond_0

    .line 11
    .line 12
    sget-object p1, LJ7/w$a;->ACCEPT_NULL:LJ7/w$a;

    .line 13
    .line 14
    goto :goto_0

    .line 15
    :cond_0
    instance-of v0, p1, LI7/p;

    .line 16
    .line 17
    if-eqz v0, :cond_1

    .line 18
    .line 19
    move-object v0, p1

    .line 20
    check-cast v0, LI7/p;

    .line 21
    .line 22
    invoke-virtual {v0}, LI7/p;->V0()LI7/O;

    .line 23
    .line 24
    .line 25
    move-result-object v0

    .line 26
    instance-of v0, v0, LI7/X;

    .line 27
    .line 28
    if-eqz v0, :cond_1

    .line 29
    .line 30
    sget-object p1, LJ7/w$a;->NOT_NULL:LJ7/w$a;

    .line 31
    .line 32
    goto :goto_0

    .line 33
    :cond_1
    instance-of v0, p1, LI7/X;

    .line 34
    .line 35
    if-eqz v0, :cond_2

    .line 36
    .line 37
    sget-object p1, LJ7/w$a;->UNKNOWN:LJ7/w$a;

    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    sget-object v0, LJ7/o;->a:LJ7/o;

    .line 41
    .line 42
    invoke-virtual {v0, p1}, LJ7/o;->a(LI7/w0;)Z

    .line 43
    .line 44
    .line 45
    move-result p1

    .line 46
    if-eqz p1, :cond_3

    .line 47
    .line 48
    sget-object p1, LJ7/w$a;->NOT_NULL:LJ7/w$a;

    .line 49
    .line 50
    goto :goto_0

    .line 51
    :cond_3
    sget-object p1, LJ7/w$a;->UNKNOWN:LJ7/w$a;

    .line 52
    .line 53
    :goto_0
    return-object p1
.end method
