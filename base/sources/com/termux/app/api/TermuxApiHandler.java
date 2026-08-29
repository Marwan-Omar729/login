package com.termux.app.api;

import android.app.Activity;
import android.content.ComponentName;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.system.Os;
import android.util.Log;
import androidx.core.app.NavUtils;
import com.termux.app.TermuxService;
import com.termux.app.api.VolumeAPI;
import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public final class TermuxApiHandler {
    public boolean mServiceConnected;
    public final TermuxService mTermuxService;
    public Messenger mMessenger = null;
    public boolean mServiceBindingInitiated = false;
    public final AnonymousClass1 mConnection = new ServiceConnection() { // from class: com.termux.app.api.TermuxApiHandler.1
        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.e("termux", "Connected to Termux:API service");
            Messenger messenger = new Messenger(iBinder);
            TermuxApiHandler termuxApiHandler = TermuxApiHandler.this;
            termuxApiHandler.mMessenger = messenger;
            termuxApiHandler.mServiceConnected = true;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.e("termux", "Disconnected from Termux:API service");
            TermuxApiHandler termuxApiHandler = TermuxApiHandler.this;
            termuxApiHandler.mMessenger = null;
            termuxApiHandler.mServiceBindingInitiated = false;
            termuxApiHandler.mServiceConnected = false;
        }
    };

    /* JADX WARN: Type inference failed for: r0v2, types: [com.termux.app.api.TermuxApiHandler$1] */
    public TermuxApiHandler(TermuxService termuxService) {
        this.mTermuxService = termuxService;
    }

    public static boolean checkAndRequestPermission(ContextWrapper contextWrapper, Intent intent, String... strArr) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str : strArr) {
            if (NavUtils.checkSelfPermission(contextWrapper, str) == -1) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return true;
        }
        SAFAPI.returnData(intent, new VolumeAPI.AnonymousClass1(2, arrayList));
        if (contextWrapper instanceof Activity) {
            ((Activity) contextWrapper).requestPermissions((String[]) arrayList.toArray(new String[0]), 0);
            return false;
        }
        try {
            contextWrapper.startActivity(new Intent(contextWrapper, (Class<?>) TermuxApiPermissionActivity.class).addFlags(268435456).putStringArrayListExtra("com.termux.permission_extra", arrayList));
            return false;
        } catch (Exception e) {
            Log.e("termux", "Unable to start permission activity", e);
            return false;
        }
    }

    public final void sendToTermuxApi(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("socket_output");
            if (stringExtra == null || stringExtra.isEmpty()) {
                throw new IOException("Missing 'socket_output' extra");
            }
            LocalSocket localSocket = new LocalSocket();
            localSocket.connect(new LocalSocketAddress(stringExtra));
            FileDescriptor fileDescriptor = localSocket.getFileDescriptor();
            ParcelFileDescriptor parcelFileDescriptorDup = ParcelFileDescriptor.dup(fileDescriptor);
            intent.putExtra("com.termux.api.output_socket_fd", parcelFileDescriptorDup);
            Os.close(fileDescriptor);
            String stringExtra2 = intent.getStringExtra("socket_input");
            if (stringExtra2 == null || stringExtra2.isEmpty()) {
                throw new IOException("Missing 'socket_input' extra");
            }
            LocalSocket localSocket2 = new LocalSocket();
            localSocket2.connect(new LocalSocketAddress(stringExtra2));
            FileDescriptor fileDescriptor2 = localSocket2.getFileDescriptor();
            ParcelFileDescriptor parcelFileDescriptorDup2 = ParcelFileDescriptor.dup(fileDescriptor2);
            intent.putExtra("com.termux.api.input_socket_fd", parcelFileDescriptorDup2);
            Os.close(fileDescriptor2);
            if (this.mServiceConnected) {
                try {
                    this.mMessenger.send(Message.obtain(null, 1, 0, 0, intent));
                } catch (RemoteException e) {
                    Log.e("termux", "Exception sending message to termux-api", e);
                }
            } else {
                PrintWriter printWriter = new PrintWriter(new FileOutputStream(parcelFileDescriptorDup.getFileDescriptor()));
                try {
                    if (tryBindIfNecessary()) {
                        printWriter.println("Establishing connection to Termux:API - try again in a few seconds");
                    } else {
                        printWriter.println("Termux:API is not yet available on Google Play - see https://github.com/termux-play-store/termux-apps/issues/29 for updates");
                    }
                    printWriter.close();
                    Log.e("termux", "Not bound to Termux:API yet, ignoring intent");
                } catch (Throwable th) {
                    try {
                        printWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            try {
                parcelFileDescriptorDup.close();
            } catch (IOException e2) {
                Log.e("termux", "Unable to close API file descriptor", e2);
            }
            try {
                parcelFileDescriptorDup2.close();
            } catch (IOException e3) {
                Log.e("termux", "Unable to close API file descriptor", e3);
            }
        } catch (Throwable th3) {
            throw new RuntimeException(th3);
        }
    }

    public final boolean tryBindIfNecessary() {
        if (this.mServiceBindingInitiated) {
            Log.e("termux", "Already started bind, no need to bind again");
            return true;
        }
        Log.e("termux", "Trying to bind to Termux:API...");
        try {
            this.mServiceBindingInitiated = this.mTermuxService.bindService(new Intent().setClassName("com.termux.api", "com.termux.api.TermuxApiService"), this.mConnection, 1);
        } catch (Exception e) {
            Log.e("termux", "Exception binding to Termux:API service", e);
        }
        if (!this.mServiceBindingInitiated) {
            Log.w("termux", "Could not bind to Termux:API");
        }
        return this.mServiceBindingInitiated;
    }
}
