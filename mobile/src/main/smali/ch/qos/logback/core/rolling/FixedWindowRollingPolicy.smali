.class public Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;
.super Lch/qos/logback/core/rolling/RollingPolicyBase;


# static fields
.field static final FNP_NOT_SET:Ljava/lang/String; = "The \"FileNamePattern\" property must be set before using FixedWindowRollingPolicy. "

.field private static MAX_WINDOW_SIZE:I = 0x14

.field static final PRUDENT_MODE_UNSUPPORTED:Ljava/lang/String; = "See also http://logback.qos.ch/codes.html#tbr_fnp_prudent_unsupported"

.field static final SEE_PARENT_FN_NOT_SET:Ljava/lang/String; = "Please refer to http://logback.qos.ch/codes.html#fwrp_parentFileName_not_set"

.field public static final ZIP_ENTRY_DATE_PATTERN:Ljava/lang/String; = "yyyy-MM-dd_HHmm"


# instance fields
.field compressor:Lch/qos/logback/core/rolling/helper/Compressor;

.field maxIndex:I

.field minIndex:I

.field util:Lch/qos/logback/core/rolling/helper/RenameUtil;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lch/qos/logback/core/rolling/RollingPolicyBase;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Lch/qos/logback/core/rolling/helper/RenameUtil;

    .line 5
    .line 6
    invoke-direct {v0}, Lch/qos/logback/core/rolling/helper/RenameUtil;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->util:Lch/qos/logback/core/rolling/helper/RenameUtil;

    .line 10
    .line 11
    const/4 v0, 0x1

    .line 12
    iput v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 13
    .line 14
    const/4 v0, 0x7

    .line 15
    iput v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 16
    .line 17
    return-void
.end method

.method private transformFileNamePatternFromInt2Date(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {p1}, Lch/qos/logback/core/rolling/helper/FileFilterUtil;->slashify(Ljava/lang/String;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-static {p1}, Lch/qos/logback/core/rolling/helper/FileFilterUtil;->afterLastSlash(Ljava/lang/String;)Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    const-string v0, "%i"

    .line 10
    .line 11
    const-string v1, "%d{yyyy-MM-dd_HHmm}"

    .line 12
    .line 13
    invoke-virtual {p1, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method


# virtual methods
.method public getActiveFileName()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lch/qos/logback/core/rolling/RollingPolicyBase;->getParentsRawFileProperty()Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    return-object v0
.end method

.method public getMaxIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 2
    .line 3
    return v0
.end method

.method public getMaxWindowSize()I
    .locals 1

    .line 1
    sget v0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->MAX_WINDOW_SIZE:I

    .line 2
    .line 3
    return v0
.end method

.method public getMinIndex()I
    .locals 1

    .line 1
    iget v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 2
    .line 3
    return v0
.end method

.method public rollover()V
    .locals 6

    .line 1
    iget v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 2
    .line 3
    if-ltz v0, :cond_6

    .line 4
    .line 5
    new-instance v0, Ljava/io/File;

    .line 6
    .line 7
    iget-object v1, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 8
    .line 9
    iget v2, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 10
    .line 11
    invoke-virtual {v1, v2}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->convertInt(I)Ljava/lang/String;

    .line 12
    .line 13
    .line 14
    move-result-object v1

    .line 15
    invoke-direct {v0, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 16
    .line 17
    .line 18
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 19
    .line 20
    .line 21
    move-result v1

    .line 22
    if-eqz v1, :cond_0

    .line 23
    .line 24
    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    .line 25
    .line 26
    .line 27
    :cond_0
    iget v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 28
    .line 29
    const/4 v1, 0x1

    .line 30
    sub-int/2addr v0, v1

    .line 31
    :goto_0
    iget v2, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 32
    .line 33
    if-lt v0, v2, :cond_2

    .line 34
    .line 35
    iget-object v2, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 36
    .line 37
    invoke-virtual {v2, v0}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->convertInt(I)Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    new-instance v3, Ljava/io/File;

    .line 42
    .line 43
    invoke-direct {v3, v2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    .line 44
    .line 45
    .line 46
    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    .line 47
    .line 48
    .line 49
    move-result v3

    .line 50
    if-eqz v3, :cond_1

    .line 51
    .line 52
    iget-object v3, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->util:Lch/qos/logback/core/rolling/helper/RenameUtil;

    .line 53
    .line 54
    iget-object v4, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 55
    .line 56
    add-int/lit8 v5, v0, 0x1

    .line 57
    .line 58
    invoke-virtual {v4, v5}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->convertInt(I)Ljava/lang/String;

    .line 59
    .line 60
    .line 61
    move-result-object v4

    .line 62
    invoke-virtual {v3, v2, v4}, Lch/qos/logback/core/rolling/helper/RenameUtil;->rename(Ljava/lang/String;Ljava/lang/String;)V

    .line 63
    .line 64
    .line 65
    goto :goto_1

    .line 66
    :cond_1
    new-instance v3, Ljava/lang/StringBuilder;

    .line 67
    .line 68
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 69
    .line 70
    .line 71
    const-string v4, "Skipping roll-over for inexistent file "

    .line 72
    .line 73
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 74
    .line 75
    .line 76
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    invoke-virtual {p0, v2}, Lch/qos/logback/core/spi/ContextAwareBase;->addInfo(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    :goto_1
    add-int/lit8 v0, v0, -0x1

    .line 87
    .line 88
    goto :goto_0

    .line 89
    :cond_2
    sget-object v0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy$1;->$SwitchMap$ch$qos$logback$core$rolling$helper$CompressionMode:[I

    .line 90
    .line 91
    iget-object v2, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->compressionMode:Lch/qos/logback/core/rolling/helper/CompressionMode;

    .line 92
    .line 93
    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    .line 94
    .line 95
    .line 96
    move-result v2

    .line 97
    aget v0, v0, v2

    .line 98
    .line 99
    if-eq v0, v1, :cond_5

    .line 100
    .line 101
    const/4 v1, 0x2

    .line 102
    if-eq v0, v1, :cond_4

    .line 103
    .line 104
    const/4 v1, 0x3

    .line 105
    if-eq v0, v1, :cond_3

    .line 106
    .line 107
    goto :goto_3

    .line 108
    :cond_3
    iget-object v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->compressor:Lch/qos/logback/core/rolling/helper/Compressor;

    .line 109
    .line 110
    invoke-virtual {p0}, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->getActiveFileName()Ljava/lang/String;

    .line 111
    .line 112
    .line 113
    move-result-object v1

    .line 114
    iget-object v2, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 115
    .line 116
    iget v3, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 117
    .line 118
    invoke-virtual {v2, v3}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->convertInt(I)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object v2

    .line 122
    iget-object v3, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->zipEntryFileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 123
    .line 124
    new-instance v4, Ljava/util/Date;

    .line 125
    .line 126
    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    .line 127
    .line 128
    .line 129
    invoke-virtual {v3, v4}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->convert(Ljava/lang/Object;)Ljava/lang/String;

    .line 130
    .line 131
    .line 132
    move-result-object v3

    .line 133
    :goto_2
    invoke-virtual {v0, v1, v2, v3}, Lch/qos/logback/core/rolling/helper/Compressor;->compress(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 134
    .line 135
    .line 136
    goto :goto_3

    .line 137
    :cond_4
    iget-object v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->compressor:Lch/qos/logback/core/rolling/helper/Compressor;

    .line 138
    .line 139
    invoke-virtual {p0}, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->getActiveFileName()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object v1

    .line 143
    iget-object v2, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 144
    .line 145
    iget v3, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 146
    .line 147
    invoke-virtual {v2, v3}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->convertInt(I)Ljava/lang/String;

    .line 148
    .line 149
    .line 150
    move-result-object v2

    .line 151
    const/4 v3, 0x0

    .line 152
    goto :goto_2

    .line 153
    :cond_5
    iget-object v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->util:Lch/qos/logback/core/rolling/helper/RenameUtil;

    .line 154
    .line 155
    invoke-virtual {p0}, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->getActiveFileName()Ljava/lang/String;

    .line 156
    .line 157
    .line 158
    move-result-object v1

    .line 159
    iget-object v2, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 160
    .line 161
    iget v3, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 162
    .line 163
    invoke-virtual {v2, v3}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->convertInt(I)Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    invoke-virtual {v0, v1, v2}, Lch/qos/logback/core/rolling/helper/RenameUtil;->rename(Ljava/lang/String;Ljava/lang/String;)V

    .line 168
    .line 169
    .line 170
    :cond_6
    :goto_3
    return-void
.end method

.method public setMaxIndex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 2
    .line 3
    return-void
.end method

.method public setMinIndex(I)V
    .locals 0

    .line 1
    iput p1, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 2
    .line 3
    return-void
.end method

.method public start()V
    .locals 3

    .line 1
    iget-object v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->util:Lch/qos/logback/core/rolling/helper/RenameUtil;

    .line 2
    .line 3
    iget-object v1, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 6
    .line 7
    .line 8
    iget-object v0, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePatternStr:Ljava/lang/String;

    .line 9
    .line 10
    if-eqz v0, :cond_6

    .line 11
    .line 12
    new-instance v0, Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 13
    .line 14
    iget-object v1, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePatternStr:Ljava/lang/String;

    .line 15
    .line 16
    iget-object v2, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 17
    .line 18
    invoke-direct {v0, v1, v2}, Lch/qos/logback/core/rolling/helper/FileNamePattern;-><init>(Ljava/lang/String;Lch/qos/logback/core/Context;)V

    .line 19
    .line 20
    .line 21
    iput-object v0, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 22
    .line 23
    invoke-virtual {p0}, Lch/qos/logback/core/rolling/RollingPolicyBase;->determineCompressionMode()V

    .line 24
    .line 25
    .line 26
    invoke-virtual {p0}, Lch/qos/logback/core/rolling/RollingPolicyBase;->isParentPrudent()Z

    .line 27
    .line 28
    .line 29
    move-result v0

    .line 30
    if-nez v0, :cond_5

    .line 31
    .line 32
    invoke-virtual {p0}, Lch/qos/logback/core/rolling/RollingPolicyBase;->getParentsRawFileProperty()Ljava/lang/String;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    if-eqz v0, :cond_4

    .line 37
    .line 38
    iget v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 39
    .line 40
    iget v1, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 41
    .line 42
    if-ge v0, v1, :cond_0

    .line 43
    .line 44
    new-instance v0, Ljava/lang/StringBuilder;

    .line 45
    .line 46
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 47
    .line 48
    .line 49
    const-string v1, "MaxIndex ("

    .line 50
    .line 51
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    iget v1, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 55
    .line 56
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 57
    .line 58
    .line 59
    const-string v1, ") cannot be smaller than MinIndex ("

    .line 60
    .line 61
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 62
    .line 63
    .line 64
    iget v1, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 65
    .line 66
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 67
    .line 68
    .line 69
    const-string v1, ")."

    .line 70
    .line 71
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 72
    .line 73
    .line 74
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 75
    .line 76
    .line 77
    move-result-object v0

    .line 78
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;)V

    .line 79
    .line 80
    .line 81
    const-string v0, "Setting maxIndex to equal minIndex."

    .line 82
    .line 83
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    iget v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 87
    .line 88
    iput v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 89
    .line 90
    :cond_0
    invoke-virtual {p0}, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->getMaxWindowSize()I

    .line 91
    .line 92
    .line 93
    move-result v0

    .line 94
    iget v1, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 95
    .line 96
    iget v2, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 97
    .line 98
    sub-int/2addr v1, v2

    .line 99
    if-le v1, v0, :cond_1

    .line 100
    .line 101
    const-string v1, "Large window sizes are not allowed."

    .line 102
    .line 103
    invoke-virtual {p0, v1}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;)V

    .line 104
    .line 105
    .line 106
    iget v1, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->minIndex:I

    .line 107
    .line 108
    add-int/2addr v1, v0

    .line 109
    iput v1, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 110
    .line 111
    new-instance v0, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    const-string v1, "MaxIndex reduced to "

    .line 117
    .line 118
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 119
    .line 120
    .line 121
    iget v1, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->maxIndex:I

    .line 122
    .line 123
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 124
    .line 125
    .line 126
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addWarn(Ljava/lang/String;)V

    .line 131
    .line 132
    .line 133
    :cond_1
    iget-object v0, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 134
    .line 135
    invoke-virtual {v0}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->getIntegerTokenConverter()Lch/qos/logback/core/rolling/helper/IntegerTokenConverter;

    .line 136
    .line 137
    .line 138
    move-result-object v0

    .line 139
    if-eqz v0, :cond_3

    .line 140
    .line 141
    iget-object v0, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->compressionMode:Lch/qos/logback/core/rolling/helper/CompressionMode;

    .line 142
    .line 143
    sget-object v1, Lch/qos/logback/core/rolling/helper/CompressionMode;->ZIP:Lch/qos/logback/core/rolling/helper/CompressionMode;

    .line 144
    .line 145
    if-ne v0, v1, :cond_2

    .line 146
    .line 147
    iget-object v0, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePatternStr:Ljava/lang/String;

    .line 148
    .line 149
    invoke-direct {p0, v0}, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->transformFileNamePatternFromInt2Date(Ljava/lang/String;)Ljava/lang/String;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    new-instance v1, Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 154
    .line 155
    iget-object v2, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 156
    .line 157
    invoke-direct {v1, v0, v2}, Lch/qos/logback/core/rolling/helper/FileNamePattern;-><init>(Ljava/lang/String;Lch/qos/logback/core/Context;)V

    .line 158
    .line 159
    .line 160
    iput-object v1, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->zipEntryFileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 161
    .line 162
    :cond_2
    new-instance v0, Lch/qos/logback/core/rolling/helper/Compressor;

    .line 163
    .line 164
    iget-object v1, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->compressionMode:Lch/qos/logback/core/rolling/helper/CompressionMode;

    .line 165
    .line 166
    invoke-direct {v0, v1}, Lch/qos/logback/core/rolling/helper/Compressor;-><init>(Lch/qos/logback/core/rolling/helper/CompressionMode;)V

    .line 167
    .line 168
    .line 169
    iput-object v0, p0, Lch/qos/logback/core/rolling/FixedWindowRollingPolicy;->compressor:Lch/qos/logback/core/rolling/helper/Compressor;

    .line 170
    .line 171
    iget-object v1, p0, Lch/qos/logback/core/spi/ContextAwareBase;->context:Lch/qos/logback/core/Context;

    .line 172
    .line 173
    invoke-virtual {v0, v1}, Lch/qos/logback/core/spi/ContextAwareBase;->setContext(Lch/qos/logback/core/Context;)V

    .line 174
    .line 175
    .line 176
    invoke-super {p0}, Lch/qos/logback/core/rolling/RollingPolicyBase;->start()V

    .line 177
    .line 178
    .line 179
    return-void

    .line 180
    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 181
    .line 182
    new-instance v1, Ljava/lang/StringBuilder;

    .line 183
    .line 184
    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 185
    .line 186
    .line 187
    const-string v2, "FileNamePattern ["

    .line 188
    .line 189
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 190
    .line 191
    .line 192
    iget-object v2, p0, Lch/qos/logback/core/rolling/RollingPolicyBase;->fileNamePattern:Lch/qos/logback/core/rolling/helper/FileNamePattern;

    .line 193
    .line 194
    invoke-virtual {v2}, Lch/qos/logback/core/rolling/helper/FileNamePattern;->getPattern()Ljava/lang/String;

    .line 195
    .line 196
    .line 197
    move-result-object v2

    .line 198
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 199
    .line 200
    .line 201
    const-string v2, "] does not contain a valid IntegerToken"

    .line 202
    .line 203
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 204
    .line 205
    .line 206
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 207
    .line 208
    .line 209
    move-result-object v1

    .line 210
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 211
    .line 212
    .line 213
    throw v0

    .line 214
    :cond_4
    const-string v0, "The File name property must be set before using this rolling policy."

    .line 215
    .line 216
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 217
    .line 218
    .line 219
    const-string v0, "Please refer to http://logback.qos.ch/codes.html#fwrp_parentFileName_not_set"

    .line 220
    .line 221
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 222
    .line 223
    .line 224
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 225
    .line 226
    const-string v1, "The \"File\" option must be set."

    .line 227
    .line 228
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 229
    .line 230
    .line 231
    throw v0

    .line 232
    :cond_5
    const-string v0, "Prudent mode is not supported with FixedWindowRollingPolicy."

    .line 233
    .line 234
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 235
    .line 236
    .line 237
    const-string v0, "See also http://logback.qos.ch/codes.html#tbr_fnp_prudent_unsupported"

    .line 238
    .line 239
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 240
    .line 241
    .line 242
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 243
    .line 244
    const-string v1, "Prudent mode is not supported."

    .line 245
    .line 246
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 247
    .line 248
    .line 249
    throw v0

    .line 250
    :cond_6
    const-string v0, "The \"FileNamePattern\" property must be set before using FixedWindowRollingPolicy. "

    .line 251
    .line 252
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 253
    .line 254
    .line 255
    const-string v0, "See also http://logback.qos.ch/codes.html#tbr_fnp_not_set"

    .line 256
    .line 257
    invoke-virtual {p0, v0}, Lch/qos/logback/core/spi/ContextAwareBase;->addError(Ljava/lang/String;)V

    .line 258
    .line 259
    .line 260
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 261
    .line 262
    const-string v1, "The \"FileNamePattern\" property must be set before using FixedWindowRollingPolicy. See also http://logback.qos.ch/codes.html#tbr_fnp_not_set"

    .line 263
    .line 264
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 265
    .line 266
    .line 267
    throw v0
.end method
