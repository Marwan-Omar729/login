package com.termux.app.api;

import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ResultReturner$WithInput implements ResultReturner$ResultWriter {
    public InputStream in;

    public void setInput(InputStream inputStream) {
        this.in = inputStream;
    }
}
