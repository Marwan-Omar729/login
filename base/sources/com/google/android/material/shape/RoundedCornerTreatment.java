package com.google.android.material.shape;

import com.google.android.material.shape.ShapePath;
import com.termux.app.api.SAFAPI;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class RoundedCornerTreatment extends SAFAPI {
    @Override // com.termux.app.api.SAFAPI
    public final void getCornerPath(ShapePath shapePath, float f, float f2) {
        float f3 = f2 * f;
        shapePath.reset(f3, 180.0f, 90.0f);
        float f4 = f3 * 2.0f;
        ShapePath.PathArcOperation pathArcOperation = new ShapePath.PathArcOperation(0.0f, 0.0f, f4, f4);
        pathArcOperation.startAngle = 180.0f;
        pathArcOperation.sweepAngle = 90.0f;
        shapePath.operations.add(pathArcOperation);
        ShapePath.AnonymousClass1 anonymousClass1 = new ShapePath.AnonymousClass1(pathArcOperation);
        shapePath.addConnectingShadowIfNecessary(180.0f);
        shapePath.shadowCompatOperations.add(anonymousClass1);
        shapePath.currentShadowAngle = 270.0f;
        float f5 = (0.0f + f4) * 0.5f;
        float f6 = (f4 - 0.0f) / 2.0f;
        shapePath.endX = (((float) Math.cos(Math.toRadians(270.0d))) * f6) + f5;
        shapePath.endY = (f6 * ((float) Math.sin(Math.toRadians(270.0d)))) + f5;
    }
}
