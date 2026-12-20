package com.icq.wd.service;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import androidx.compose.runtime.ComposerImplKt;
import androidx.compose.runtime.ComposerKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.media3.extractor.ts.PsExtractor;
import androidx.media3.extractor.ts.TsExtractor;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: BallStyleRenderer.kt */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\u0014\n\u0002\b/\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JX\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\b\b\u0002\u0010&\u001a\u00020\"2\b\b\u0002\u0010'\u001a\u00020\"2\n\b\u0002\u0010(\u001a\u0004\u0018\u00010)J2\u0010*\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\b\b\u0002\u0010-\u001a\u00020,H\u0002J\u0010\u0010.\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"H\u0002J\u0017\u0010/\u001a\u0004\u0018\u00010,2\u0006\u0010\u001f\u001a\u00020 H\u0002¢\u0006\u0002\u00100JJ\u00101\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010'\u001a\u00020\"2\b\b\u0002\u00102\u001a\u00020\"H\u0002J\\\u00103\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u00104\u001a\u00020\"2\u0006\u00105\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u00106\u001a\u0002072\b\u00108\u001a\u0004\u0018\u0001092\b\b\u0002\u0010:\u001a\u00020,H\u0002JH\u0010;\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u00104\u001a\u00020\"2\u0006\u00105\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010<\u001a\u00020,2\u0006\u0010=\u001a\u00020,H\u0002J@\u0010>\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u00104\u001a\u00020\"2\u0006\u0010?\u001a\u00020\"2\u0006\u0010@\u001a\u00020\"2\u0006\u0010<\u001a\u00020,H\u0002JX\u0010A\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u00104\u001a\u00020\"2\u0006\u0010?\u001a\u00020\"2\u0006\u0010<\u001a\u00020,2\u0006\u0010B\u001a\u00020,H\u0002Jl\u0010C\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010D\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010E\u001a\u00020,2\u0006\u0010F\u001a\u00020,2\u0006\u0010G\u001a\u00020,2\u0006\u0010H\u001a\u00020\"2\b\b\u0002\u0010:\u001a\u00020,H\u0002J8\u0010I\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010<\u001a\u00020,2\u0006\u0010J\u001a\u00020\"H\u0002JZ\u0010K\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010L\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010M\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010N\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010O\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JR\u0010P\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010Q\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010R\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010S\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002J(\u0010T\u001a\u00020\"2\u0006\u0010U\u001a\u00020\"2\u0006\u0010V\u001a\u00020\"2\u0006\u0010W\u001a\u00020\"2\u0006\u0010X\u001a\u00020\"H\u0002JZ\u0010Y\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010Z\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010[\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010\\\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010]\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010^\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010_\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010`\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010a\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JR\u0010b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JR\u0010c\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010d\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010e\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010f\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002JZ\u0010g\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010+\u001a\u00020,2\u0006\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\"2\u0006\u0010'\u001a\u00020\"2\b\u0010(\u001a\u0004\u0018\u00010)H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006h"}, d2 = {"Lcom/icq/wd/service/BallStyleRenderer;", "", "<init>", "()V", "fill", "Landroid/graphics/Paint;", "stroke", "plain", "bitmapPaint", "shA", "Landroid/graphics/Shader;", "shAKey", "", "shB", "shBKey", "shC", "shCKey", "shD", "shDKey", "path1", "Landroid/graphics/Path;", "path1Key", "path2", "path2Key", "rectF", "Landroid/graphics/RectF;", "tmpPath", "draw", "", "canvas", "Landroid/graphics/Canvas;", TtmlNode.TAG_STYLE, "Lcom/icq/wd/service/BallStyle;", "cx", "", "cy", "r", "logoDeg", "spinDeg", "glowAlpha", "avatar", "Landroid/graphics/Bitmap;", "ck", "sizeKey", "", "extra", "glowScaleOf", "glowRgb", "(Lcom/icq/wd/service/BallStyle;)Ljava/lang/Integer;", "drawGlow", "extraScale", "conicRing", "radius", "widthPx", "colors", "", "stops", "", "keyExtra", "dashedRing", TtmlNode.ATTR_TTS_COLOR, "count", "orbitDot", "angleDeg", "dotR", "drawOrbitGlyph", "kind", "logoBadge", "logoR", "top", "bottom", "rimColor", "rimWidth", "rim", "widthR", "drawGoldGlass", "drawGoldMetal", "drawNeonPurple", "drawCyber", "drawFrost", "drawPixel", "drawHexagon", "drawDiamond", "drawTriangle", "dist", "x1", "y1", "x2", "y2", "drawPaw", "drawPlanet", "drawFlame", "drawHeart", "drawStar", "drawBolt", "drawDonut", "drawSun", "drawMoon", "drawTarget", "drawCarbon", "drawHolo", "drawMagma", "drawAurora", "drawDragon", "app"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class BallStyleRenderer {
    public static final int $stable = 8;
    private final Paint bitmapPaint;
    private final Paint fill = new Paint(1);
    private final Path path1;
    private long path1Key;
    private final Path path2;
    private long path2Key;
    private final Paint plain;
    private final RectF rectF;
    private Shader shA;
    private long shAKey;
    private Shader shB;
    private long shBKey;
    private Shader shC;
    private long shCKey;
    private Shader shD;
    private long shDKey;
    private final Paint stroke;
    private final Path tmpPath;

    /* compiled from: BallStyleRenderer.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[BallStyle.values().length];
            try {
                iArr[BallStyle.GOLD_GLASS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[BallStyle.GOLD_METAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[BallStyle.NEON_PURPLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[BallStyle.CYBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[BallStyle.FROST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[BallStyle.PIXEL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[BallStyle.HEXAGON.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[BallStyle.DIAMOND.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[BallStyle.TRIANGLE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[BallStyle.PAW.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[BallStyle.PLANET.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[BallStyle.FLAME.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[BallStyle.HEART.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[BallStyle.STAR.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[BallStyle.BOLT.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[BallStyle.DONUT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[BallStyle.SUN.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[BallStyle.MOON.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[BallStyle.TARGET.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[BallStyle.CARBON.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[BallStyle.HOLO.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[BallStyle.MAGMA.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[BallStyle.AURORA.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[BallStyle.DRAGON.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public BallStyleRenderer() {
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        this.stroke = paint;
        this.plain = new Paint();
        Paint paint2 = new Paint(1);
        paint2.setFilterBitmap(true);
        this.bitmapPaint = paint2;
        this.shAKey = Long.MIN_VALUE;
        this.shBKey = Long.MIN_VALUE;
        this.shCKey = Long.MIN_VALUE;
        this.shDKey = Long.MIN_VALUE;
        this.path1 = new Path();
        this.path1Key = Long.MIN_VALUE;
        this.path2 = new Path();
        this.path2Key = Long.MIN_VALUE;
        this.rectF = new RectF();
        this.tmpPath = new Path();
    }

    public static /* synthetic */ void draw$default(BallStyleRenderer ballStyleRenderer, Canvas canvas, BallStyle ballStyle, float f, float f2, float f3, float f4, float f5, float f6, Bitmap bitmap, int i, Object obj) {
        if ((i & 32) != 0) {
            f4 = 0.0f;
        }
        if ((i & 64) != 0) {
            f5 = 0.0f;
        }
        if ((i & 128) != 0) {
            f6 = 0.6f;
        }
        if ((i & 256) != 0) {
            bitmap = null;
        }
        ballStyleRenderer.draw(canvas, ballStyle, f, f2, f3, f4, f5, f6, bitmap);
    }

    public final void draw(Canvas canvas, BallStyle style, float cx, float cy, float r, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(style, "style");
        if (r <= 0.0f) {
            return;
        }
        int i = (int) (2.0f * r);
        switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
                drawGoldGlass(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 2:
                drawGoldMetal(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 3:
                drawNeonPurple(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 4:
                drawCyber(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 5:
                drawFrost(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 6:
                drawPixel(canvas, style, cx, cy, r, i, logoDeg, spinDeg, avatar);
                return;
            case 7:
                drawHexagon(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 8:
                drawDiamond(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 9:
                drawTriangle(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 10:
                drawPaw(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 11:
                drawPlanet(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 12:
                drawFlame(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 13:
                drawHeart(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 14:
                drawStar(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 15:
                drawBolt(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 16:
                drawDonut(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 17:
                drawSun(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 18:
                drawMoon(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 19:
                drawTarget(canvas, style, cx, cy, r, i, logoDeg, spinDeg, avatar);
                return;
            case 20:
                drawCarbon(canvas, style, cx, cy, r, i, logoDeg, spinDeg, avatar);
                return;
            case 21:
                drawHolo(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 22:
                drawMagma(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 23:
                drawAurora(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            case 24:
                drawDragon(canvas, style, cx, cy, r, i, logoDeg, spinDeg, glowAlpha, avatar);
                return;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    static /* synthetic */ long ck$default(BallStyleRenderer ballStyleRenderer, BallStyle ballStyle, float f, float f2, int i, int i2, int i3, Object obj) {
        if ((i3 & 16) != 0) {
            i2 = 0;
        }
        return ballStyleRenderer.ck(ballStyle, f, f2, i, i2);
    }

    private final long ck(BallStyle style, float cx, float cy, int sizeKey, int extra) {
        return (style.ordinal() << 44) | ((((long) cx) & 4095) << 32) | ((((long) cy) & 4095) << 20) | ((sizeKey & 4095) << 6) | (extra & 63);
    }

    private final float glowScaleOf(float glowAlpha) {
        return ((RangesKt.coerceIn(glowAlpha - 0.4f, 0.0f, 0.4f) / 0.4f) * 0.15f) + 1.0f;
    }

    private final Integer glowRgb(BallStyle style) {
        switch (WhenMappings.$EnumSwitchMapping$0[style.ordinal()]) {
            case 1:
                return 13215820;
            case 2:
                return 15254634;
            case 3:
                return 11759103;
            case 4:
                return 2282478;
            case 5:
                return 13227744;
            case 6:
            case 19:
            case 20:
            default:
                return null;
            case 7:
                return 13215820;
            case 8:
                return 2282478;
            case 9:
                return 15254634;
            case 10:
                return 16748451;
            case 11:
                return 9141488;
            case 12:
                return 16742958;
            case 13:
                return 16735354;
            case 14:
                return 16766720;
            case 15:
                return 16768858;
            case 16:
                return 16748451;
            case 17:
                return 16763196;
            case 18:
                return 12174028;
            case 21:
                return 14723839;
            case 22:
                return 16739118;
            case 23:
                return 8251592;
            case 24:
                return 15251532;
        }
    }

    static /* synthetic */ void drawGlow$default(BallStyleRenderer ballStyleRenderer, Canvas canvas, BallStyle ballStyle, float f, float f2, float f3, int i, float f4, float f5, int i2, Object obj) {
        ballStyleRenderer.drawGlow(canvas, ballStyle, f, f2, f3, i, f4, (i2 & 128) != 0 ? 1.0f : f5);
    }

    private final void drawGlow(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float glowAlpha, float extraScale) {
        RadialGradient radialGradient;
        Integer glowRgb = glowRgb(style);
        if (glowRgb != null) {
            int intValue = glowRgb.intValue();
            int coerceIn = RangesKt.coerceIn((int) (40.0f * glowAlpha), 0, 63);
            float glowScaleOf = glowScaleOf(glowAlpha) * r * extraScale;
            long ck = ck(style, cx, cy, sizeKey, coerceIn);
            if (this.shAKey != ck || (radialGradient = (RadialGradient) this.shA) == null) {
                int coerceIn2 = RangesKt.coerceIn((int) (0.5f * glowAlpha * 255.0f), 0, 255);
                int coerceIn3 = RangesKt.coerceIn((int) (glowAlpha * 0.16f * 255.0f), 0, 255);
                int red = Color.red(intValue);
                int green = Color.green(intValue);
                int blue = Color.blue(intValue);
                radialGradient = new RadialGradient(cx, cy, glowScaleOf, new int[]{Color.argb(coerceIn2, red, green, blue), Color.argb(coerceIn3, red, green, blue), Color.argb(0, red, green, blue)}, new float[]{0.0f, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
                this.shA = radialGradient;
                this.shAKey = ck;
            }
            this.fill.setShader(radialGradient);
            canvas.drawCircle(cx, cy, glowScaleOf, this.fill);
            this.fill.setShader(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void conicRing(Canvas canvas, BallStyle style, float cx, float cy, float radius, float widthPx, float spinDeg, int[] colors, float[] stops, int keyExtra) {
        long ck = ck(style, cx, cy, (int) (2.0f * radius), keyExtra);
        if (this.shCKey != ck || this.shC == null) {
            this.shC = new SweepGradient(cx, cy, colors, stops);
            this.shCKey = ck;
        }
        int save = canvas.save();
        canvas.rotate(spinDeg, cx, cy);
        this.stroke.setShader(this.shC);
        this.stroke.setStrokeWidth(widthPx);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
        canvas.drawCircle(cx, cy, radius, this.stroke);
        this.stroke.setShader(null);
        canvas.restoreToCount(save);
    }

    private final void dashedRing(Canvas canvas, float cx, float cy, float radius, float widthPx, float spinDeg, int color, int count) {
        this.stroke.setShader(null);
        this.stroke.setColor(color);
        this.stroke.setStrokeWidth(widthPx);
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        int save = canvas.save();
        canvas.rotate(spinDeg, cx, cy);
        this.rectF.set(cx - radius, cy - radius, cx + radius, cy + radius);
        float f = 360.0f / count;
        for (int i = 0; i < count; i++) {
            canvas.drawArc(this.rectF, (i * f) + (0.18f * f), f * 0.5f, false, this.stroke);
        }
        canvas.restoreToCount(save);
    }

    private final void orbitDot(Canvas canvas, float cx, float cy, float radius, float angleDeg, float dotR, int color) {
        double radians = Math.toRadians(angleDeg);
        this.fill.setShader(null);
        this.fill.setColor(color);
        double d = radius;
        canvas.drawCircle(cx + ((float) (Math.cos(radians) * d)), cy + ((float) (d * Math.sin(radians))), dotR, this.fill);
    }

    private final void drawOrbitGlyph(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float radius, float angleDeg, int color, int kind) {
        long ck = ck(style, cx, cy, sizeKey, 3);
        if (this.path2Key != ck) {
            this.path2.reset();
            if (kind == 0) {
                float f = 0.16f * r;
                float f2 = f * 0.75f;
                this.path2.moveTo(0.0f, f2);
                float f3 = -f;
                float f4 = f * 0.05f;
                float f5 = f3 * 0.85f;
                this.path2.cubicTo(f3 * 1.1f, f4, f3 * 0.74f, f5, 0.0f, f3 * 0.26f);
                this.path2.cubicTo(f * 0.74f, f5, f * 1.1f, f4, 0.0f, f2);
                this.path2.close();
            } else {
                float f6 = 0.15f * r;
                for (int i = 0; i < 8; i++) {
                    float f7 = i % 2 == 0 ? f6 : 0.3f * f6;
                    double radians = Math.toRadians((i * 45.0d) - 90.0d);
                    double d = f7;
                    float cos = (float) (Math.cos(radians) * d);
                    float sin = (float) (d * Math.sin(radians));
                    Path path = this.path2;
                    if (i == 0) {
                        path.moveTo(cos, sin);
                    } else {
                        path.lineTo(cos, sin);
                    }
                }
                this.path2.close();
            }
            this.path2Key = ck;
        }
        double radians2 = Math.toRadians(angleDeg);
        double d2 = radius;
        float cos2 = cx + ((float) (Math.cos(radians2) * d2));
        float sin2 = cy + ((float) (d2 * Math.sin(radians2)));
        int save = canvas.save();
        canvas.translate(cos2, sin2);
        canvas.rotate(90.0f + angleDeg);
        this.fill.setShader(null);
        this.fill.setColor(color);
        canvas.drawPath(this.path2, this.fill);
        canvas.restoreToCount(save);
    }

    static /* synthetic */ void logoBadge$default(BallStyleRenderer ballStyleRenderer, Canvas canvas, BallStyle ballStyle, float f, float f2, float f3, float f4, Bitmap bitmap, int i, int i2, int i3, float f5, int i4, int i5, Object obj) {
        ballStyleRenderer.logoBadge(canvas, ballStyle, f, f2, f3, f4, bitmap, i, i2, i3, f5, (i5 & 2048) != 0 ? 2 : i4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v21, types: [android.graphics.Shader] */
    private final void logoBadge(Canvas canvas, BallStyle style, float cx, float cy, float logoR, float logoDeg, Bitmap avatar, int top, int bottom, int rimColor, float rimWidth, int keyExtra) {
        float f;
        Bitmap bitmap;
        float f2;
        LinearGradient linearGradient;
        Shader r1;
        if (logoR <= 0.0f) {
            return;
        }
        long ck = ck(style, cx, cy, (int) (2.0f * logoR), keyExtra);
        if (this.shDKey != ck || (r1 = this.shD) == null) {
            f = cx;
            bitmap = avatar;
            f2 = rimWidth;
            linearGradient = new LinearGradient(f, cy - logoR, cx, cy + logoR, new int[]{top, bottom}, (float[]) null, Shader.TileMode.CLAMP);
            this.shD = linearGradient;
            this.shDKey = ck;
        } else {
            f = cx;
            f2 = rimWidth;
            linearGradient = (LinearGradient) r1;
            bitmap = avatar;
        }
        this.fill.setShader(linearGradient);
        canvas.drawCircle(f, cy, logoR, this.fill);
        this.fill.setShader(null);
        if (bitmap != null && !bitmap.isRecycled()) {
            int save = canvas.save();
            canvas.rotate(logoDeg, f, cy);
            this.tmpPath.reset();
            float f3 = 0.94f * logoR;
            this.tmpPath.addCircle(f, cy, f3, Path.Direction.CW);
            canvas.clipPath(this.tmpPath);
            this.rectF.set(f - f3, cy - f3, f + f3, f3 + cy);
            canvas.drawBitmap(bitmap, (Rect) null, this.rectF, this.bitmapPaint);
            canvas.restoreToCount(save);
        }
        this.fill.setShader(null);
        this.fill.setColor(Color.argb(44, 255, 255, 255));
        this.rectF.set(f - (0.6f * logoR), cy - (0.8f * logoR), (0.3f * logoR) + f, cy - (0.36f * logoR));
        canvas.drawOval(this.rectF, this.fill);
        this.stroke.setShader(null);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
        this.stroke.setColor(Color.argb(150, 0, 0, 0));
        this.stroke.setStrokeWidth(0.7f * f2);
        canvas.drawCircle(f, cy, (0.35f * f2) + logoR, this.stroke);
        this.stroke.setColor(rimColor);
        this.stroke.setStrokeWidth(f2);
        canvas.drawCircle(f, cy, logoR - (0.45f * f2), this.stroke);
    }

    private final void rim(Canvas canvas, float cx, float cy, float r, int color, float widthR) {
        this.stroke.setShader(null);
        this.stroke.setColor(color);
        this.stroke.setStrokeWidth(widthR * r);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
        canvas.drawCircle(cx, cy, r - (this.stroke.getStrokeWidth() / 2.0f), this.stroke);
    }

    private final void drawGoldGlass(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        RadialGradient radialGradient;
        int saveLayer = canvas.saveLayer(0.0f, 0.0f, cx * 2.0f, cy * 2.0f, null);
        this.fill.setShader(null);
        this.fill.setColor(Color.argb(PsExtractor.VIDEO_STREAM_MASK, 13, 11, 7));
        canvas.drawCircle(cx, cy, r, this.fill);
        drawGlow$default(this, canvas, style, cx, cy, r, sizeKey, glowAlpha, 0.0f, 128, null);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (radialGradient = (RadialGradient) this.shB) == null) {
            radialGradient = new RadialGradient(cx * 0.7f, cy * 0.7f, r * 0.8f, new int[]{Color.argb(200, 255, 255, 255), Color.argb(0, 255, 255, 255)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            this.shB = radialGradient;
            this.shBKey = ck;
        }
        this.fill.setShader(radialGradient);
        canvas.drawCircle(cx, cy, r, this.fill);
        this.fill.setShader(null);
        conicRing(canvas, style, cx, cy, r * 0.9f, 0.075f * r, spinDeg, new int[]{Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(150, ComposerKt.providerKey, 168, 76), Color.argb(255, PsExtractor.VIDEO_STREAM_MASK, 208, 96), Color.argb(150, ComposerKt.providerKey, 168, 76), Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(0, ComposerKt.providerKey, 168, 76)}, new float[]{0.0f, 0.1f, 0.22f, 0.3f, 0.38f, 0.5f, 1.0f}, 1);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.62f, logoDeg, avatar, -14541550, -15922425, Color.argb(200, PsExtractor.VIDEO_STREAM_MASK, 208, 96), r * 0.045f, 0, 2048, null);
        rim(canvas, cx, cy, r, Color.argb(72, PsExtractor.VIDEO_STREAM_MASK, 208, 96), 0.048f);
        canvas.restoreToCount(saveLayer);
    }

    private final void drawGoldMetal(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        RadialGradient radialGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.1f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (radialGradient = (RadialGradient) this.shB) == null) {
            radialGradient = new RadialGradient(cx - (0.35f * r), cy - (0.4f * r), r * 1.7f, new int[]{-1, -532854, -2512581, -7707372, -3565010}, new float[]{0.0f, 0.25f, 0.5f, 0.8f, 1.0f}, Shader.TileMode.CLAMP);
            this.shB = radialGradient;
            this.shBKey = ck;
        }
        this.fill.setShader(radialGradient);
        canvas.drawCircle(cx, cy, r, this.fill);
        this.fill.setShader(null);
        conicRing(canvas, style, cx, cy, r * 0.78f, r * 0.26f, spinDeg, new int[]{Color.argb(0, 255, 255, 255), Color.argb(0, 255, 255, 255), Color.argb(70, 255, 255, 255), Color.argb(140, 255, 255, 255), Color.argb(60, 255, 255, 255), Color.argb(0, 255, 255, 255), Color.argb(0, 255, 255, 255)}, new float[]{0.0f, 0.1f, 0.22f, 0.3f, 0.38f, 0.5f, 1.0f}, 1);
        this.stroke.setShader(null);
        this.stroke.setColor(Color.argb(150, 255, 255, 255));
        float f = r * 0.09f;
        this.stroke.setStrokeWidth(f);
        float f2 = 0.82f * r;
        this.rectF.set(cx - f2, cy - f2, cx + f2, cy + f2);
        canvas.drawArc(this.rectF, 210.0f, 110.0f, false, this.stroke);
        this.stroke.setColor(Color.argb(110, 60, 40, 4));
        this.stroke.setStrokeWidth(f);
        float f3 = 0.72f * r;
        this.rectF.set(cx - f3, cy - f3, cx + f3, cy + f3);
        canvas.drawArc(this.rectF, 30.0f, 120.0f, false, this.stroke);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.62f, logoDeg, avatar, -12964336, -15265531, -995232, r * 0.045f, 0, 2048, null);
        rim(canvas, cx, cy, r, Color.argb(210, 90, 64, 10), 0.05f);
    }

    private final void drawNeonPurple(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        float f2;
        float f3;
        RadialGradient radialGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.3f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (radialGradient = (RadialGradient) this.shB) == null) {
            f = cy;
            f2 = r;
            f3 = cx;
            radialGradient = new RadialGradient(cx, cy, r, new int[]{-13955003, -15399130, -16055277}, new float[]{0.0f, 0.65f, 1.0f}, Shader.TileMode.CLAMP);
            this.shB = radialGradient;
            this.shBKey = ck;
        } else {
            f3 = cx;
            f = cy;
            f2 = r;
        }
        this.fill.setShader(radialGradient);
        canvas.drawCircle(f3, f, f2, this.fill);
        this.fill.setShader(null);
        this.stroke.setShader(null);
        this.stroke.setColor(Color.argb(90, PsExtractor.AUDIO_STREAM, 132, 252));
        this.stroke.setStrokeWidth(0.17f * f2);
        float f4 = 0.9f * f2;
        canvas.drawCircle(f3, f, f4, this.stroke);
        this.stroke.setColor(-4160260);
        float f5 = 0.085f * f2;
        this.stroke.setStrokeWidth(f5);
        canvas.drawCircle(f3, f, f4, this.stroke);
        conicRing(canvas, style, f3, f, f4, f5, spinDeg, new int[]{Color.argb(0, PsExtractor.AUDIO_STREAM, 132, 252), Color.argb(0, PsExtractor.AUDIO_STREAM, 132, 252), Color.argb(170, 233, 213, 255), Color.argb(255, 255, 255, 255), Color.argb(170, 233, 213, 255), Color.argb(0, PsExtractor.AUDIO_STREAM, 132, 252), Color.argb(0, PsExtractor.AUDIO_STREAM, 132, 252)}, new float[]{0.0f, 0.12f, 0.24f, 0.31f, 0.38f, 0.5f, 1.0f}, 1);
        this.stroke.setColor(Color.argb(200, 233, 213, 255));
        this.stroke.setStrokeWidth(0.025f * f2);
        canvas.drawCircle(f3, f, 0.68f * f2, this.stroke);
        logoBadge$default(this, canvas, style, f3, f, f2 * 0.6f, logoDeg, avatar, -13955003, -15923944, -4160260, f2 * 0.045f, 0, 2048, null);
    }

    private final void drawCyber(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.2f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(cx, cy - r, cx, cy + r, new int[]{-16111053, -16509926, -16709106}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        } else {
            f = cx;
        }
        this.fill.setShader(linearGradient);
        canvas.drawCircle(f, cy, r, this.fill);
        this.fill.setShader(null);
        conicRing(canvas, style, f, cy, r * 0.7f, r * 0.3f, spinDeg, new int[]{Color.argb(0, 34, 211, 238), Color.argb(0, 34, 211, 238), Color.argb(70, 34, 211, 238), Color.argb(190, ComposerImplKt.nodeKey, 249, 255), Color.argb(70, 34, 211, 238), Color.argb(0, 34, 211, 238), Color.argb(0, 34, 211, 238)}, new float[]{0.0f, 0.12f, 0.24f, 0.32f, 0.4f, 0.52f, 1.0f}, 1);
        float f2 = f;
        this.stroke.setShader(null);
        this.stroke.setColor(-14494738);
        this.stroke.setStrokeWidth(0.05f * r);
        float f3 = 0.93f * r;
        canvas.drawCircle(f2, cy, f3, this.stroke);
        this.stroke.setColor(-49766);
        float f4 = f2 - f3;
        float f5 = f2 + f3;
        this.rectF.set(f4, cy - f3, f5, f3 + cy);
        canvas.drawArc(this.rectF, 200.0f, 80.0f, false, this.stroke);
        this.stroke.setColor(Color.argb(210, ComposerImplKt.nodeKey, 249, 255));
        this.stroke.setStrokeWidth(0.04f * r);
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        float f6 = r * 0.76f;
        canvas.drawLine(f4, cy, f2 - f6, cy, this.stroke);
        canvas.drawLine(f5, cy, f2 + f6, cy, this.stroke);
        logoBadge$default(this, canvas, style, f2, cy, r * 0.6f, logoDeg, avatar, -16111053, -16643827, -14494738, r * 0.045f, 0, 2048, null);
    }

    private final void drawFrost(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.1f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(cx, cy - r, cx, cy + r, new int[]{-1, -1380107, -3878694}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        } else {
            f = cx;
        }
        this.fill.setShader(linearGradient);
        canvas.drawCircle(f, cy, r, this.fill);
        this.fill.setShader(null);
        conicRing(canvas, style, f, cy, r * 0.76f, r * 0.24f, spinDeg, new int[]{Color.argb(0, 255, 255, 255), Color.argb(0, 255, 255, 255), Color.argb(70, 255, 255, 255), Color.argb(150, 255, 255, 255), Color.argb(60, 255, 255, 255), Color.argb(0, 255, 255, 255), Color.argb(0, 255, 255, 255)}, new float[]{0.0f, 0.1f, 0.22f, 0.3f, 0.38f, 0.5f, 1.0f}, 1);
        this.stroke.setShader(null);
        this.stroke.setColor(Color.argb(90, 107, 122, TsExtractor.TS_STREAM_TYPE_DTS_HD));
        this.stroke.setStrokeWidth(0.08f * r);
        float f2 = 0.86f * r;
        this.rectF.set(cx - f2, cy - f2, cx + f2, cy + f2);
        canvas.drawArc(this.rectF, 30.0f, 120.0f, false, this.stroke);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.62f, logoDeg, avatar, -2234900, -4207658, Color.argb(210, 142, 155, 168), r * 0.045f, 0, 2048, null);
        rim(canvas, cx, cy, r, Color.argb(180, 142, 155, 168), 0.05f);
    }

    private final void drawPixel(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, Bitmap avatar) {
        int[] iArr;
        int[] iArr2;
        float f = (2.0f * r) / 6.0f;
        float f2 = cx - r;
        float f3 = cy - r;
        this.plain.setAntiAlias(false);
        int i = 0;
        while (i < 6) {
            int i2 = 0;
            while (i2 < 6) {
                this.plain.setColor((i == 0 || i == 5 || i2 == 0 || i2 == 5) ? -3561396 : (i == i2 || i + i2 == 5) ? -14410742 : -15265276);
                i2++;
                canvas.drawRect(f2 + (i * f), f3 + (i2 * f), ((i + 1) * f) + f2 + 0.6f, (i2 * f) + f3 + 0.6f, this.plain);
            }
            i++;
        }
        int coerceIn = RangesKt.coerceIn((int) (((((spinDeg % 360.0f) + 360.0f) % 360.0f) / 360.0f) * 20.0f), 0, 19);
        if (coerceIn < 6) {
            iArr = new int[]{0, coerceIn};
        } else {
            if (coerceIn < 11) {
                iArr2 = new int[]{coerceIn - 5, 5};
            } else if (coerceIn < 16) {
                iArr2 = new int[]{5, 15 - coerceIn};
            } else {
                iArr = new int[]{20 - coerceIn, 0};
            }
            iArr = iArr2;
        }
        int i3 = iArr[0];
        int i4 = iArr[1];
        this.plain.setColor(-3152);
        canvas.drawRect(f2 + (i3 * f), f3 + (i4 * f), f2 + ((i3 + 1) * f) + 0.6f, f3 + ((i4 + 1) * f) + 0.6f, this.plain);
        this.plain.setAntiAlias(true);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.56f, logoDeg, avatar, -14410742, -15791099, -3561396, r * 0.05f, 0, 2048, null);
        rim(canvas, cx, cy, r, -15462395, 0.07f);
    }

    private final void drawHexagon(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.1f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.path1Key != ck) {
            this.path1.reset();
            for (int i = 0; i < 6; i++) {
                double radians = Math.toRadians((i * 60.0d) - 90.0d);
                double d = 0.96f * r;
                float cos = ((float) (Math.cos(radians) * d)) + cx;
                float sin = ((float) (d * Math.sin(radians))) + cy;
                Path path = this.path1;
                if (i == 0) {
                    path.moveTo(cos, sin);
                } else {
                    path.lineTo(cos, sin);
                }
            }
            this.path1.close();
            this.path1Key = ck;
        }
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            linearGradient = new LinearGradient(cx - r, cy - r, cx + r, cy + r, new int[]{-532340, -3561396, -8758510}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        }
        this.fill.setShader(linearGradient);
        canvas.drawPath(this.path1, this.fill);
        this.fill.setShader(null);
        canvas.save();
        canvas.scale(0.8f, 0.8f, cx, cy);
        this.fill.setShader(null);
        this.fill.setColor(-15265276);
        canvas.drawPath(this.path1, this.fill);
        this.stroke.setColor(Color.argb(140, 255, 243, 196));
        this.stroke.setStrokeWidth(0.035f * r);
        canvas.drawPath(this.path1, this.stroke);
        canvas.restore();
        conicRing(canvas, style, cx, cy, 0.58f * r, 0.06f * r, spinDeg, new int[]{Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(160, PsExtractor.VIDEO_STREAM_MASK, 208, 96), Color.argb(255, 255, 243, 196), Color.argb(160, PsExtractor.VIDEO_STREAM_MASK, 208, 96), Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(0, ComposerKt.providerKey, 168, 76)}, new float[]{0.0f, 0.1f, 0.22f, 0.3f, 0.38f, 0.5f, 1.0f}, 1);
        this.stroke.setShader(null);
        this.stroke.setColor(-14016506);
        this.stroke.setStrokeWidth(0.05f * r);
        canvas.drawPath(this.path1, this.stroke);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.5f, logoDeg, avatar, -14016506, -15594237, -995232, r * 0.045f, 0, 2048, null);
    }

    private final void drawDiamond(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.15f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.path1Key != ck) {
            this.path1.reset();
            float f = r * 0.95f;
            this.path1.moveTo(cx, cy - f);
            float f2 = r * 0.72f;
            this.path1.lineTo(cx + f2, cy);
            this.path1.lineTo(cx, f + cy);
            this.path1.lineTo(cx - f2, cy);
            this.path1.close();
            this.path1Key = ck;
        }
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            float f3 = 0.7f * r;
            float f4 = 0.9f * r;
            linearGradient = new LinearGradient(cx - f3, cy - f4, f3 + cx, cy + f4, new int[]{-2032385, -14494738, -15829872}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        }
        this.fill.setShader(linearGradient);
        canvas.drawPath(this.path1, this.fill);
        this.fill.setShader(null);
        canvas.save();
        canvas.scale(0.76f, 0.76f, cx, cy);
        this.fill.setShader(null);
        this.fill.setColor(-16313320);
        canvas.drawPath(this.path1, this.fill);
        canvas.restore();
        this.stroke.setShader(null);
        this.stroke.setColor(Color.argb(90, 255, 255, 255));
        this.stroke.setStrokeWidth(0.03f * r);
        float f5 = 0.95f * r;
        float f6 = cy - f5;
        float f7 = r * 0.72f;
        float f8 = cx - f7;
        canvas.drawLine(cx, f6, f8, cy, this.stroke);
        float f9 = cx + f7;
        canvas.drawLine(cx, f6, f9, cy, this.stroke);
        float f10 = cy + f5;
        canvas.drawLine(cx, f10, f8, cy, this.stroke);
        canvas.drawLine(cx, f10, f9, cy, this.stroke);
        this.stroke.setColor(Color.argb(210, 255, 255, 255));
        float f11 = r * 0.045f;
        this.stroke.setStrokeWidth(f11);
        canvas.drawPath(this.path1, this.stroke);
        float f12 = r * 0.74f;
        orbitDot(canvas, cx, cy, f12, spinDeg, r * 0.055f, -1);
        orbitDot(canvas, cx, cy, f12, spinDeg + 180.0f, r * 0.04f, Color.argb(200, 255, 255, 255));
        logoBadge$default(this, canvas, style, cx, cy, r * 0.5f, logoDeg, avatar, -16048604, -16511471, -14494738, f11, 0, 2048, null);
    }

    private final void drawTriangle(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.1f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.path1Key != ck) {
            float f2 = 0.88f * r;
            float[] fArr = {cx, cx + f2, cx - f2};
            float f3 = cy + (0.62f * r);
            float[] fArr2 = {cy - (0.92f * r), f3, f3};
            float f4 = 0.22f * r;
            this.path1.reset();
            int i = 0;
            for (int i2 = 3; i < i2; i2 = 3) {
                int i3 = (i + 2) % i2;
                int i4 = i + 1;
                int i5 = i4 % 3;
                float dist = dist(fArr[i], fArr2[i], fArr[i3], fArr2[i3]);
                float dist2 = dist(fArr[i], fArr2[i], fArr[i5], fArr2[i5]);
                float f5 = fArr[i];
                float f6 = f4 / dist;
                float f7 = ((fArr[i3] - f5) * f6) + f5;
                float f8 = fArr2[i];
                float f9 = ((fArr2[i3] - f8) * f6) + f8;
                float f10 = f4 / dist2;
                float f11 = f5 + ((fArr[i5] - f5) * f10);
                float f12 = f8 + ((fArr2[i5] - f8) * f10);
                Path path = this.path1;
                if (i == 0) {
                    path.moveTo(f7, f9);
                } else {
                    path.lineTo(f7, f9);
                }
                this.path1.quadTo(fArr[i], fArr2[i], f11, f12);
                i = i4;
            }
            this.path1.close();
            this.path1Key = ck;
        }
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(cx, cy - r, cx, cy + r, new int[]{-5728, -3561396, -8758510}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        } else {
            f = cx;
        }
        this.fill.setShader(linearGradient);
        canvas.drawPath(this.path1, this.fill);
        this.fill.setShader(null);
        canvas.save();
        canvas.scale(0.74f, 0.74f, f, cy + (0.05f * r));
        this.fill.setShader(null);
        this.fill.setColor(-15265276);
        canvas.drawPath(this.path1, this.fill);
        canvas.restore();
        float f13 = r * 0.055f;
        conicRing(canvas, style, f, cy, r * 0.52f, f13, spinDeg, new int[]{Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(160, PsExtractor.VIDEO_STREAM_MASK, 208, 96), Color.argb(255, 255, 243, 196), Color.argb(160, PsExtractor.VIDEO_STREAM_MASK, 208, 96), Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(0, ComposerKt.providerKey, 168, 76)}, new float[]{0.0f, 0.1f, 0.22f, 0.3f, 0.38f, 0.5f, 1.0f}, 1);
        this.stroke.setShader(null);
        this.stroke.setColor(-14016506);
        this.stroke.setStrokeWidth(f13);
        this.stroke.setStrokeJoin(Paint.Join.ROUND);
        canvas.drawPath(this.path1, this.stroke);
        logoBadge$default(this, canvas, style, cx, cy + (0.06f * r), r * 0.4f, logoDeg, avatar, -14016506, -15594237, -995232, r * 0.045f, 0, 2048, null);
    }

    private final float dist(float x1, float y1, float x2, float y2) {
        float f = x2 - x1;
        float f2 = y2 - y1;
        return RangesKt.coerceAtLeast((float) Math.sqrt((f * f) + (f2 * f2)), 1.0E-4f);
    }

    private final void drawPaw(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        float f2;
        float f3;
        RadialGradient radialGradient;
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.15f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (radialGradient = (RadialGradient) this.shB) == null) {
            f = r;
            f2 = cy;
            f3 = cx;
            radialGradient = new RadialGradient(cx, cy, r, new int[]{-14410742, -15922425}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP);
            this.shB = radialGradient;
            this.shBKey = ck;
        } else {
            f3 = cx;
            f2 = cy;
            f = r;
        }
        this.fill.setShader(radialGradient);
        canvas.drawCircle(f3, f2, f, this.fill);
        this.fill.setShader(null);
        long ck2 = ck(style, f3, f2, sizeKey, 1);
        if (this.shCKey != ck2 || (linearGradient = (LinearGradient) this.shC) == null) {
            linearGradient = new LinearGradient(cx, cy - (0.6f * f), cx, cy + (0.3f * f), new int[]{-19519, -36975}, (float[]) null, Shader.TileMode.CLAMP);
            this.shC = linearGradient;
            this.shCKey = ck2;
        }
        this.fill.setShader(linearGradient);
        float f4 = 0.5f * f;
        float f5 = cy - (0.16f * f);
        float f6 = f * 0.17f;
        canvas.drawCircle(cx - f4, f5, f6, this.fill);
        canvas.drawCircle(cx + f4, f5, f6, this.fill);
        float f7 = cy - (0.46f * f);
        float f8 = 0.2f * f;
        canvas.drawCircle(cx - f6, f7, f8, this.fill);
        canvas.drawCircle(cx + f6, f7, f8, this.fill);
        this.fill.setShader(null);
        dashedRing(canvas, cx, cy, f * 0.92f, f * 0.05f, spinDeg, Color.argb(120, 255, 143, 163), 12);
        logoBadge$default(this, canvas, style, cx, cy + f6, f * 0.43f, logoDeg, avatar, -14020584, -15464692, -28765, f * 0.045f, 0, 2048, null);
    }

    private final void drawPlanet(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        RadialGradient radialGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.15f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (radialGradient = (RadialGradient) this.shB) == null) {
            radialGradient = new RadialGradient(cx - (0.25f * r), cy - (r * 0.3f), r * 1.4f, new int[]{-15068096, -15791322, -16317166}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.shB = radialGradient;
            this.shBKey = ck;
        }
        this.fill.setShader(radialGradient);
        canvas.drawCircle(cx, cy, r, this.fill);
        this.fill.setShader(null);
        this.fill.setColor(Color.argb(210, 255, 255, 255));
        canvas.drawCircle((0.74f * r) + cx, cy - (0.5f * r), 0.03f * r, this.fill);
        canvas.drawCircle(cx - (0.78f * r), (0.44f * r) + cy, 0.025f * r, this.fill);
        canvas.drawCircle((0.52f * r) + cx, (0.72f * r) + cy, 0.02f * r, this.fill);
        this.stroke.setShader(null);
        this.stroke.setColor(-1517174);
        float f = r * 0.09f;
        this.stroke.setStrokeWidth(f);
        canvas.save();
        canvas.rotate(-18.0f, cx, cy);
        float f2 = 0.94f * r;
        float f3 = cx - f2;
        float f4 = 0.3f * r;
        float f5 = cy - f4;
        float f6 = f2 + cx;
        float f7 = f4 + cy;
        this.rectF.set(f3, f5, f6, f7);
        canvas.drawArc(this.rectF, 180.0f, 180.0f, false, this.stroke);
        canvas.restore();
        logoBadge$default(this, canvas, style, cx, cy, r * 0.6f, logoDeg, avatar, -15068096, -16120040, -7635728, 0.045f * r, 0, 2048, null);
        canvas.save();
        canvas.rotate(-18.0f, cx, cy);
        this.stroke.setColor(-661080);
        this.stroke.setStrokeWidth(f);
        this.rectF.set(f3, f5, f6, f7);
        canvas.drawArc(this.rectF, 0.0f, 180.0f, false, this.stroke);
        canvas.restore();
        double radians = Math.toRadians(spinDeg);
        double d = r;
        float cos = (float) (Math.cos(radians) * d * 0.94d);
        float sin = (float) (Math.sin(radians) * d * 0.3d);
        double radians2 = Math.toRadians(-18.0d);
        double d2 = cos;
        double d3 = sin;
        float cos2 = (float) ((Math.cos(radians2) * d2) - (Math.sin(radians2) * d3));
        float sin2 = (float) ((d2 * Math.sin(radians2)) + (d3 * Math.cos(radians2)));
        this.fill.setColor(Color.argb(230, 255, 255, 255));
        canvas.drawCircle(cos2 + cx, sin2 + cy, 0.05f * r, this.fill);
        rim(canvas, cx, cy, r, Color.argb(80, TsExtractor.TS_STREAM_TYPE_DTS_UHD, 124, PsExtractor.VIDEO_STREAM_MASK), 0.03f);
    }

    private final void drawFlame(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.25f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(cx, cy - r, cx, cy + r, new int[]{-14938363, -15923453}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        } else {
            f = cx;
        }
        this.fill.setShader(linearGradient);
        canvas.drawCircle(f, cy, r, this.fill);
        this.fill.setShader(null);
        this.stroke.setShader(null);
        this.stroke.setColor(Color.argb(120, 255, 122, 46));
        this.stroke.setStrokeWidth(0.05f * r);
        float f2 = r * 0.85f;
        canvas.drawCircle(f, cy, f2, this.stroke);
        conicRing(canvas, style, f, cy, f2, r * 0.15f, spinDeg, new int[]{Color.argb(0, 255, 209, 102), Color.argb(0, 255, 209, 102), Color.argb(200, 255, 209, 102), Color.argb(255, 255, 159, 28), Color.argb(230, 255, 107, 46), Color.argb(180, 230, 57, 70), Color.argb(0, 230, 57, 70), Color.argb(0, 230, 57, 70)}, new float[]{0.0f, 0.08f, 0.18f, 0.28f, 0.38f, 0.48f, 0.6f, 1.0f}, 1);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.6f, logoDeg, avatar, -14412792, -15792123, -34258, 0.045f * r, 0, 2048, null);
        rim(canvas, cx, cy, r, Color.argb(200, 255, 122, 46), 0.04f);
    }

    private final void drawHeart(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.15f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(cx, cy - r, cx, cy + r, new int[]{-14020838, -15398896}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        } else {
            f = cx;
        }
        this.fill.setShader(linearGradient);
        canvas.drawCircle(f, cy, r, this.fill);
        this.fill.setShader(null);
        this.stroke.setShader(null);
        this.stroke.setColor(Color.argb(90, 255, 107, 154));
        this.stroke.setStrokeWidth(0.03f * r);
        canvas.drawCircle(f, cy, 0.72f * r, this.stroke);
        conicRing(canvas, style, f, cy, r * 0.88f, r * 0.07f, spinDeg, new int[]{Color.argb(0, 255, 107, 154), Color.argb(0, 255, 107, 154), Color.argb(170, 255, 154, 178), Color.argb(255, 255, 214, 226), Color.argb(170, 255, 154, 178), Color.argb(0, 255, 107, 154), Color.argb(0, 255, 107, 154)}, new float[]{0.0f, 0.12f, 0.24f, 0.31f, 0.38f, 0.5f, 1.0f}, 1);
        float f2 = r * 0.76f;
        drawOrbitGlyph(canvas, style, cx, cy, r, sizeKey, f2, spinDeg, -38006, 0);
        drawOrbitGlyph(canvas, style, cx, cy, r, sizeKey, f2, spinDeg + 180.0f, Color.argb(220, 255, 107, 154), 0);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.6f, logoDeg, avatar, -12971488, -15267824, -38006, r * 0.045f, 0, 2048, null);
    }

    private final void drawStar(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.2f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.path1Key != ck) {
            this.path1.reset();
            float f = 0.95f * r;
            float f2 = 0.47f * r;
            for (int i = 0; i < 10; i++) {
                float f3 = i % 2 == 0 ? f : f2;
                double radians = Math.toRadians((i * 36.0d) - 90.0d);
                double d = f3;
                float cos = cx + ((float) (Math.cos(radians) * d));
                float sin = cy + ((float) (d * Math.sin(radians)));
                Path path = this.path1;
                if (i == 0) {
                    path.moveTo(cos, sin);
                } else {
                    path.lineTo(cos, sin);
                }
            }
            this.path1.close();
            this.path1Key = ck;
        }
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            linearGradient = new LinearGradient(cx, cy - r, cx, cy + r, new int[]{-3408, -997828, -4684277}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        }
        this.fill.setShader(linearGradient);
        canvas.drawPath(this.path1, this.fill);
        this.fill.setShader(null);
        this.stroke.setShader(null);
        this.stroke.setColor(-10862064);
        this.stroke.setStrokeWidth(0.045f * r);
        this.stroke.setStrokeJoin(Paint.Join.ROUND);
        canvas.drawPath(this.path1, this.stroke);
        float f4 = r * 0.7f;
        float f5 = r * 0.05f;
        conicRing(canvas, style, cx, cy, f4, f5, spinDeg, new int[]{Color.argb(0, PsExtractor.VIDEO_STREAM_MASK, 198, 60), Color.argb(0, PsExtractor.VIDEO_STREAM_MASK, 198, 60), Color.argb(160, PsExtractor.VIDEO_STREAM_MASK, 198, 60), Color.argb(255, 255, 243, 176), Color.argb(160, PsExtractor.VIDEO_STREAM_MASK, 198, 60), Color.argb(0, PsExtractor.VIDEO_STREAM_MASK, 198, 60), Color.argb(0, PsExtractor.VIDEO_STREAM_MASK, 198, 60)}, new float[]{0.0f, 0.1f, 0.22f, 0.3f, 0.38f, 0.5f, 1.0f}, 1);
        orbitDot(canvas, cx, cy, f4, spinDeg, r * 0.055f, -3152);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.44f, logoDeg, avatar, -12964336, -15265531, -997828, f5, 0, 2048, null);
    }

    private final void drawBolt(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.2f);
        Canvas canvas2 = canvas;
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(cx, cy - r, cx, cy + r, new int[]{-15722456, -16315628}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        } else {
            f = cx;
        }
        this.fill.setShader(linearGradient);
        canvas2.drawCircle(f, cy, r, this.fill);
        this.fill.setShader(null);
        this.stroke.setShader(null);
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        this.stroke.setStrokeWidth(0.055f * r);
        int save = canvas2.save();
        canvas2.rotate(spinDeg, f, cy);
        float f2 = 0.88f * r;
        this.rectF.set(f - f2, cy - f2, f + f2, f2 + cy);
        int[] iArr = {-14494738, -8521217, -1};
        int i = 0;
        while (i < 3) {
            this.stroke.setColor(iArr[i]);
            Canvas canvas3 = canvas2;
            canvas3.drawArc(this.rectF, 8.0f + (i * 120.0f), 62.0f, false, this.stroke);
            i++;
            canvas2 = canvas3;
        }
        Canvas canvas4 = canvas2;
        canvas4.restoreToCount(save);
        this.stroke.setColor(Color.argb(150, 34, 211, 238));
        this.stroke.setStrokeWidth(0.035f * r);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
        canvas4.drawCircle(f, cy, 0.96f * r, this.stroke);
        logoBadge$default(this, canvas4, style, f, cy, r * 0.6f, logoDeg, avatar, -16051680, -16447473, -14494738, r * 0.045f, 0, 2048, null);
    }

    private final void drawDonut(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        float f2;
        RadialGradient radialGradient;
        float f3;
        float f4;
        RadialGradient radialGradient2;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.1f);
        Canvas canvas2 = canvas;
        int save = canvas2.save();
        canvas2.rotate(spinDeg, cx, cy);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (radialGradient = (RadialGradient) this.shB) == null) {
            f = cx;
            f2 = cy;
            radialGradient = new RadialGradient(f, f2, r, new int[]{-1531558, -3572939, -7713253}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
            this.shB = radialGradient;
            this.shBKey = ck;
        } else {
            f = cx;
            f2 = cy;
        }
        this.stroke.setShader(radialGradient);
        this.stroke.setStrokeWidth(0.42f * r);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
        float f5 = r * 0.72f;
        canvas2.drawCircle(f, f2, f5, this.stroke);
        long ck2 = ck(style, f, f2, sizeKey, 1);
        if (this.shCKey != ck2 || (radialGradient2 = this.shC) == null) {
            f3 = cx;
            f4 = cy;
            radialGradient2 = new RadialGradient(cx, cy, r, new int[]{-22336, -36975, -1555078}, new float[]{0.0f, 0.7f, 1.0f}, Shader.TileMode.CLAMP);
            this.shC = radialGradient2;
            this.shCKey = ck2;
        } else {
            f3 = cx;
            f4 = cy;
        }
        this.stroke.setShader(radialGradient2);
        this.stroke.setStrokeWidth(0.26f * r);
        canvas2.drawCircle(f3, f4, f5, this.stroke);
        this.stroke.setShader(null);
        int[] iArr = {-3152, -8585269, -8600065, -1};
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        this.stroke.setStrokeWidth(0.05f * r);
        int i = 0;
        while (i < 7) {
            double radians = Math.toRadians((i * 51.4d) + 12.0d);
            double d = f5;
            float cos = ((float) (Math.cos(radians) * d)) + f3;
            float sin = ((float) (d * Math.sin(radians))) + f4;
            double d2 = 0.09f * r;
            double d3 = radians + 0.9d;
            float cos2 = (float) (d2 * Math.cos(d3));
            float sin2 = (float) (d2 * Math.sin(d3));
            this.stroke.setColor(iArr[i % 4]);
            Canvas canvas3 = canvas2;
            canvas3.drawLine(cos - cos2, sin - sin2, cos + cos2, sin + sin2, this.stroke);
            i++;
            canvas2 = canvas3;
        }
        Canvas canvas4 = canvas2;
        canvas4.restoreToCount(save);
        logoBadge$default(this, canvas4, style, f3, cy, r * 0.47f, logoDeg, avatar, -14018036, -15595004, Color.argb(180, 90, 50, 20), r * 0.045f, 0, 2048, null);
    }

    private final void drawSun(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        RadialGradient radialGradient;
        Canvas canvas2 = canvas;
        drawGlow(canvas2, style, cx, cy, r, sizeKey, glowAlpha, 1.15f);
        this.stroke.setShader(null);
        this.stroke.setColor(-14020);
        this.stroke.setStrokeWidth(0.13f * r);
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        int save = canvas2.save();
        canvas2.rotate(spinDeg, cx, cy);
        int i = 0;
        while (i < 8) {
            double radians = Math.toRadians(i * 45.0d);
            float cos = ((float) Math.cos(radians)) * r;
            float sin = ((float) Math.sin(radians)) * r;
            Canvas canvas3 = canvas2;
            canvas3.drawLine((cos * 0.62f) + cx, (0.62f * sin) + cy, (cos * 0.95f) + cx, (sin * 0.95f) + cy, this.stroke);
            i++;
            canvas2 = canvas3;
        }
        Canvas canvas4 = canvas2;
        canvas4.restoreToCount(save);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (radialGradient = (RadialGradient) this.shB) == null) {
            radialGradient = new RadialGradient(cx - (0.15f * r), cy - (0.2f * r), r * 1.1f, new int[]{-3152, -11713, -24804}, new float[]{0.0f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
            this.shB = radialGradient;
            this.shBKey = ck;
        }
        this.fill.setShader(radialGradient);
        float f = 0.58f * r;
        canvas4.drawCircle(cx, cy, f, this.fill);
        this.fill.setShader(null);
        this.stroke.setColor(-2062080);
        float f2 = r * 0.04f;
        this.stroke.setStrokeWidth(f2);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
        canvas4.drawCircle(cx, cy, f - (this.stroke.getStrokeWidth() / 2.0f), this.stroke);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.44f, logoDeg, avatar, -8762880, -12966912, -5728, f2, 0, 2048, null);
    }

    private final void drawMoon(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.15f);
        this.fill.setShader(null);
        this.fill.setColor(-15459806);
        canvas.drawCircle(cx, cy, r, this.fill);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.path1Key != ck) {
            this.path1.reset();
            float f = 0.35f * r;
            float f2 = cx + f;
            float f3 = cy - (0.8f * r);
            this.path1.moveTo(f2, f3);
            float f4 = r * 0.3f;
            float f5 = cx - (0.84f * r);
            float f6 = r * 0.02f;
            this.path1.cubicTo(cx - f4, cy - (0.77f * r), f5, cy - (0.36f * r), f5, cy + f6);
            float f7 = r * 0.5f;
            this.path1.cubicTo(f5, cy + (0.42f * r), cx - f7, cy + (0.74f * r), cx + f4, cy + (0.82f * r));
            float f8 = 0.05f * r;
            float f9 = cx - (0.22f * r);
            this.path1.cubicTo(cx - f8, cy + f7, f9, cy + (0.2f * r), f9, cy - f8);
            this.path1.cubicTo(f9, cy - f, cx - f6, cy - (0.64f * r), f2, f3);
            this.path1.close();
            this.path1Key = ck;
        }
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            float f10 = 0.6f * r;
            linearGradient = new LinearGradient(cx - f10, cy - f10, cx + (r * 0.3f), cy + (0.7f * r), new int[]{-1, -1775121, -4603188}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        }
        this.fill.setShader(linearGradient);
        canvas.drawPath(this.path1, this.fill);
        this.fill.setShader(null);
        this.stroke.setShader(null);
        this.stroke.setColor(Color.argb(140, TsExtractor.TS_STREAM_TYPE_DTS, 148, 160));
        this.stroke.setStrokeWidth(0.035f * r);
        canvas.drawPath(this.path1, this.stroke);
        float f11 = 0.78f * r;
        drawOrbitGlyph(canvas, style, cx, cy, r, sizeKey, f11, spinDeg, -661080, 1);
        drawOrbitGlyph(canvas, style, cx, cy, r, sizeKey, f11, spinDeg + 180.0f, Color.argb(210, 255, 255, 255), 1);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.5f, logoDeg, avatar, -15064532, -16052459, -3090465, r * 0.045f, 0, 2048, null);
    }

    private final void drawTarget(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, Bitmap avatar) {
        this.fill.setShader(null);
        this.fill.setColor(-1689274);
        canvas.drawCircle(cx, cy, r, this.fill);
        this.fill.setColor(-460294);
        canvas.drawCircle(cx, cy, 0.78f * r, this.fill);
        this.fill.setColor(-1689274);
        canvas.drawCircle(cx, cy, 0.64f * r, this.fill);
        this.stroke.setShader(null);
        this.stroke.setColor(Color.argb(225, 20, 20, 20));
        float f = r * 0.045f;
        this.stroke.setStrokeWidth(f);
        this.stroke.setStrokeCap(Paint.Cap.BUTT);
        float f2 = r * 0.97f;
        float f3 = r * 0.68f;
        canvas.drawLine(cx, cy - f2, cx, cy - f3, this.stroke);
        canvas.drawLine(cx, cy + f2, cx, cy + f3, this.stroke);
        canvas.drawLine(cx - f2, cy, cx - f3, cy, this.stroke);
        canvas.drawLine(cx + f2, cy, cx + f3, cy, this.stroke);
        int save = canvas.save();
        canvas.rotate(spinDeg, cx, cy);
        this.stroke.setColor(Color.argb(230, 255, 255, 255));
        this.stroke.setStrokeWidth(0.03f * r);
        for (int i = 0; i < 11; i++) {
            double radians = Math.toRadians((i * 360.0d) / 12.0d);
            float cos = ((float) Math.cos(radians)) * r;
            float sin = ((float) Math.sin(radians)) * r;
            canvas.drawLine((cos * 0.85f) + cx, (0.85f * sin) + cy, (cos * 0.93f) + cx, (sin * 0.93f) + cy, this.stroke);
        }
        canvas.restoreToCount(save);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.56f, logoDeg, avatar, -14022134, -15596540, -460294, f, 0, 2048, null);
    }

    private final void drawCarbon(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        Canvas canvas2 = canvas;
        BallStyleRenderer ballStyleRenderer = this;
        long ck = ballStyleRenderer.ck(style, cx, cy, sizeKey, 0);
        float f2 = cy;
        if (ballStyleRenderer.shBKey != ck || (linearGradient = ballStyleRenderer.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(f, f2 - r, cx, f2 + r, new int[]{-14802392, -16119026}, (float[]) null, Shader.TileMode.CLAMP);
            ballStyleRenderer.shB = linearGradient;
            ballStyleRenderer.shBKey = ck;
        } else {
            f = cx;
        }
        ballStyleRenderer.fill.setShader(linearGradient);
        canvas2.drawCircle(f, f2, r, ballStyleRenderer.fill);
        ballStyleRenderer.fill.setShader(null);
        int save = canvas2.save();
        ballStyleRenderer.tmpPath.reset();
        ballStyleRenderer.tmpPath.addCircle(f, f2, r, Path.Direction.CW);
        canvas2.clipPath(ballStyleRenderer.tmpPath);
        ballStyleRenderer.stroke.setShader(null);
        ballStyleRenderer.stroke.setStrokeCap(Paint.Cap.BUTT);
        ballStyleRenderer.stroke.setStrokeWidth(0.1f * r);
        int[] iArr = {45, -45};
        int i = 0;
        while (i < 2) {
            int i2 = iArr[i];
            canvas2.save();
            canvas2.rotate(i2, f, f2);
            int i3 = -6;
            while (i3 < 7) {
                ballStyleRenderer.stroke.setColor(i3 % 2 == 0 ? -14407118 : -15855338);
                float f3 = (i3 * r * 0.24f) + f2;
                float f4 = 1.5f * r;
                Paint paint = ballStyleRenderer.stroke;
                Canvas canvas3 = canvas2;
                canvas3.drawLine(f - f4, f3, f4 + f, f3, paint);
                i3++;
                ballStyleRenderer = this;
                canvas2 = canvas3;
                f2 = cy;
            }
            canvas2.restore();
            i++;
            ballStyleRenderer = this;
            f2 = cy;
        }
        Canvas canvas4 = canvas2;
        canvas4.restoreToCount(save);
        conicRing(canvas4, style, f, cy, r * 0.85f, r * 0.06f, spinDeg, new int[]{Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(160, PsExtractor.VIDEO_STREAM_MASK, 208, 96), Color.argb(255, 255, 243, 196), Color.argb(160, PsExtractor.VIDEO_STREAM_MASK, 208, 96), Color.argb(0, ComposerKt.providerKey, 168, 76), Color.argb(0, ComposerKt.providerKey, 168, 76)}, new float[]{0.0f, 0.1f, 0.22f, 0.3f, 0.38f, 0.5f, 1.0f}, 1);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.6f, logoDeg, avatar, -14802392, -15987182, -3561396, r * 0.045f, 0, 2048, null);
        rim(canvas, cx, cy, r, -3561396, 0.045f);
    }

    private final void drawHolo(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.2f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(cx, cy - r, cx, cy + r, new int[]{-15856110, -16250869}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        } else {
            f = cx;
        }
        this.fill.setShader(linearGradient);
        canvas.drawCircle(f, cy, r, this.fill);
        this.fill.setShader(null);
        conicRing(canvas, style, f, cy, r * 0.84f, r * 0.16f, spinDeg, new int[]{Color.argb(170, 179, TsExtractor.TS_STREAM_TYPE_DTS_HD, 255), Color.argb(210, ComposerImplKt.nodeKey, 249, 255), Color.argb(210, 34, 211, 238), Color.argb(210, 124, 255, ComposerKt.providerValuesKey), Color.argb(210, 255, 214, 109), Color.argb(210, 255, 143, 163), Color.argb(170, 179, TsExtractor.TS_STREAM_TYPE_DTS_HD, 255)}, null, 1);
        this.stroke.setShader(null);
        this.stroke.setColor(Color.argb(190, 255, 255, 255));
        this.stroke.setStrokeWidth(0.03f * r);
        canvas.drawCircle(f, cy, 0.97f * r, this.stroke);
        logoBadge$default(this, canvas, style, f, cy, r * 0.6f, logoDeg, avatar, -15329764, -16119282, Color.argb(210, 255, 255, 255), r * 0.045f, 0, 2048, null);
    }

    private final void drawMagma(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        char c;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.25f);
        Canvas canvas2 = canvas;
        float f2 = r;
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(cx, cy - f2, cx, cy + f2, new int[]{-15067886, -15988472}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        } else {
            f = cx;
        }
        this.fill.setShader(linearGradient);
        canvas2.drawCircle(f, cy, f2, this.fill);
        this.fill.setShader(null);
        this.stroke.setShader(null);
        this.stroke.setColor(Color.argb(200, 255, 122, 46));
        this.stroke.setStrokeWidth(0.035f * f2);
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        float[] fArr = {15.0f, 80.0f, 145.0f, 215.0f, 300.0f};
        int i = 0;
        for (int i2 = 5; i < i2; i2 = 5) {
            double d = fArr[i];
            double radians = Math.toRadians(d);
            double radians2 = Math.toRadians(d + 9.0d);
            double radians3 = Math.toRadians(d - 7.0d);
            int i3 = i;
            double d2 = 0.52f * f2;
            float cos = ((float) (d2 * Math.cos(radians))) + f;
            float sin = cy + ((float) (d2 * Math.sin(radians)));
            double d3 = 0.7f * r;
            float cos2 = ((float) (d3 * Math.cos(radians2))) + f;
            float sin2 = ((float) (d3 * Math.sin(radians2))) + cy;
            double d4 = 0.88f * r;
            float cos3 = ((float) (d4 * Math.cos(radians3))) + f;
            float sin3 = cy + ((float) (d4 * Math.sin(radians3)));
            canvas.drawLine(cos, sin, cos2, sin2, this.stroke);
            canvas.drawLine(cos2, sin2, cos3, sin3, this.stroke);
            i = i3 + 1;
            f2 = r;
            fArr = fArr;
            canvas2 = canvas;
        }
        Canvas canvas3 = canvas2;
        long ck2 = ck(style, f, cy, sizeKey, 1);
        if (this.shCKey != ck2 || this.shC == null) {
            c = 255;
            this.shC = new RadialGradient(0.0f, 0.0f, r * 0.5f, new int[]{Color.argb(170, 255, 122, 46), Color.argb(90, 255, 122, 46), Color.argb(0, 255, 122, 46)}, new float[]{0.0f, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
            this.shCKey = ck2;
        } else {
            c = 255;
        }
        double radians4 = Math.toRadians(spinDeg);
        int save = canvas3.save();
        double d5 = 0.66f * r;
        canvas3.translate(cx + ((float) (Math.cos(radians4) * d5)), cy + ((float) (d5 * Math.sin(radians4))));
        this.fill.setShader(this.shC);
        canvas3.drawCircle(0.0f, 0.0f, 0.5f * r, this.fill);
        this.fill.setShader(null);
        canvas3.restoreToCount(save);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.6f, logoDeg, avatar, -14410214, -15856887, -34258, r * 0.045f, 0, 2048, null);
        rim(canvas, cx, cy, r, Color.argb(230, 255, 122, 46), 0.045f);
    }

    private final void drawAurora(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.15f);
        long ck = ck(style, cx, cy, sizeKey, 0);
        if (this.shBKey != ck || (linearGradient = (LinearGradient) this.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(cx, cy - r, cx, cy + r, new int[]{-15721936, -15068109, -16183780}, (float[]) null, Shader.TileMode.CLAMP);
            this.shB = linearGradient;
            this.shBKey = ck;
        } else {
            f = cx;
        }
        this.fill.setShader(linearGradient);
        canvas.drawCircle(f, cy, r, this.fill);
        this.fill.setShader(null);
        this.stroke.setShader(null);
        this.stroke.setStrokeCap(Paint.Cap.ROUND);
        int save = canvas.save();
        canvas.rotate(0.5f * spinDeg, f, cy);
        this.stroke.setStrokeWidth(0.17f * r);
        this.stroke.setColor(Color.argb(TsExtractor.TS_STREAM_TYPE_E_AC3, ComposerImplKt.nodeKey, 232, 200));
        float f2 = 0.84f * r;
        float f3 = r * 0.52f;
        this.rectF.set(f - f2, cy - (0.8f * r), f2 + f, cy + f3);
        canvas.drawArc(this.rectF, 196.0f, 138.0f, false, this.stroke);
        this.stroke.setColor(Color.argb(115, 150, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 255));
        float f4 = 0.64f * r;
        float f5 = r * 0.78f;
        this.rectF.set(f - f4, cy - (0.58f * r), f4 + f, cy + f5);
        canvas.drawArc(this.rectF, 24.0f, 126.0f, false, this.stroke);
        canvas.restoreToCount(save);
        conicRing(canvas, style, f, cy, r * 0.9f, 0.14f * r, spinDeg, new int[]{Color.argb(0, ComposerImplKt.nodeKey, 232, 200), Color.argb(0, ComposerImplKt.nodeKey, 232, 200), Color.argb(90, ComposerImplKt.nodeKey, 232, 200), Color.argb(150, 140, 170, 255), Color.argb(90, 200, 140, 255), Color.argb(0, 200, 140, 255), Color.argb(0, ComposerImplKt.nodeKey, 232, 200)}, new float[]{0.0f, 0.12f, 0.26f, 0.4f, 0.52f, 0.66f, 1.0f}, 5);
        float f6 = spinDeg * 1.4f;
        drawOrbitGlyph(canvas, style, cx, cy, r, sizeKey, f5, f6, -3145745, 1);
        drawOrbitGlyph(canvas, style, cx, cy, r, sizeKey, f5, f6 + 180.0f, Color.argb(220, 234, 244, 255), 1);
        this.fill.setShader(null);
        this.fill.setColor(Color.argb(200, 255, 246, 216));
        float f7 = r * 0.045f;
        canvas.drawCircle(cx + (0.46f * r), cy - f3, f7, this.fill);
        this.fill.setColor(Color.argb(160, 200, 255, 235));
        canvas.drawCircle(cx - f3, cy + (0.34f * r), 0.038f * r, this.fill);
        logoBadge$default(this, canvas, style, cx, cy, r * 0.6f, logoDeg, avatar, -14998464, -15986400, -8525624, f7, 0, 2048, null);
        rim(canvas, cx, cy, r, Color.argb(200, ComposerImplKt.nodeKey, 232, 200), 0.045f);
    }

    private final void drawDragon(Canvas canvas, BallStyle style, float cx, float cy, float r, int sizeKey, float logoDeg, float spinDeg, float glowAlpha, Bitmap avatar) {
        float f;
        LinearGradient linearGradient;
        float f2;
        int i;
        int i2;
        Canvas canvas2;
        drawGlow(canvas, style, cx, cy, r, sizeKey, glowAlpha, 1.1f);
        Canvas canvas3 = canvas;
        long ck = ck(style, cx, cy, sizeKey, 0);
        BallStyleRenderer ballStyleRenderer = this;
        if (ballStyleRenderer.shBKey != ck || (linearGradient = ballStyleRenderer.shB) == null) {
            f = cx;
            linearGradient = new LinearGradient(cx, cy - r, cx, cy + r, new int[]{-14016240, -15396858, -16054267}, (float[]) null, Shader.TileMode.CLAMP);
            ballStyleRenderer.shB = linearGradient;
            ballStyleRenderer.shBKey = ck;
        } else {
            f = cx;
        }
        ballStyleRenderer.fill.setShader(linearGradient);
        canvas3.drawCircle(f, cy, r, ballStyleRenderer.fill);
        ballStyleRenderer.fill.setShader(null);
        ballStyleRenderer.stroke.setShader(null);
        ballStyleRenderer.stroke.setStrokeCap(Paint.Cap.ROUND);
        ballStyleRenderer.stroke.setStrokeWidth(0.035f * r);
        for (int i3 = 0; i3 < 5; i3++) {
            float f3 = ((i3 * 0.16f) + 0.3f) * r;
            int i4 = (i3 * 4) + 6;
            float f4 = i3 % 2 == 0 ? 0.0f : 180.0f / i4;
            int i5 = 0;
            while (i5 < i4) {
                float f5 = f4 + (i5 * (360.0f / i4));
                double radians = Math.toRadians(f5);
                double d = f3;
                float cos = ((float) (d * Math.cos(radians))) + f;
                float sin = ((float) (d * Math.sin(radians))) + cy;
                if (((float) Math.hypot(cos - f, sin - cy)) <= 0.9f * r) {
                    ballStyleRenderer = this;
                    ballStyleRenderer.stroke.setColor(Color.argb(RangesKt.coerceIn(190 - (i3 * 26), 70, 200), 212, 176, 92));
                    int save = canvas.save();
                    canvas.translate(cos, sin);
                    canvas.rotate(f5 + 90.0f);
                    float f6 = -r;
                    ballStyleRenderer.rectF.set(f6 * 0.085f, f6 * 0.075f, 0.085f * r, 0.075f * r);
                    i2 = i5;
                    i = i4;
                    f2 = f3;
                    canvas.drawArc(ballStyleRenderer.rectF, 180.0f, 180.0f, false, ballStyleRenderer.stroke);
                    canvas2 = canvas;
                    canvas2.restoreToCount(save);
                } else {
                    ballStyleRenderer = this;
                    f2 = f3;
                    i = i4;
                    i2 = i5;
                    canvas2 = canvas;
                }
                i5 = i2 + 1;
                f3 = f2;
                canvas3 = canvas2;
                i4 = i;
            }
        }
        Canvas canvas4 = canvas3;
        BallStyleRenderer ballStyleRenderer2 = ballStyleRenderer;
        ballStyleRenderer2.conicRing(canvas4, style, f, cy, r * 0.88f, 0.12f * r, spinDeg, new int[]{Color.argb(0, 232, 184, 76), Color.argb(0, 232, 184, 76), Color.argb(120, 247, 235, 196), Color.argb(190, 255, 236, 170), Color.argb(110, 200, 150, 60), Color.argb(0, 200, 150, 60), Color.argb(0, 232, 184, 76)}, new float[]{0.0f, 0.1f, 0.24f, 0.34f, 0.46f, 0.6f, 1.0f}, 6);
        double radians2 = Math.toRadians(1.2f * spinDeg);
        ballStyleRenderer2.fill.setShader(null);
        ballStyleRenderer2.fill.setColor(-529468);
        double d2 = 0.8f * r;
        canvas4.drawCircle(cx + ((float) (Math.cos(radians2) * d2)), cy + ((float) (d2 * Math.sin(radians2))), 0.055f * r, ballStyleRenderer2.fill);
        logoBadge$default(ballStyleRenderer2, canvas4, style, cx, cy, r * 0.6f, logoDeg, avatar, -13884654, -15593462, -1525684, 0.045f * r, 0, 2048, null);
        rim(canvas, cx, cy, r, Color.argb(235, 232, 184, 76), 0.05f);
    }
}
