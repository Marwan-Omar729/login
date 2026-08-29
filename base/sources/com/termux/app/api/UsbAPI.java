package com.termux.app.api;

import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbDeviceConnection;
import android.hardware.usb.UsbManager;
import android.net.LocalSocket;
import android.os.Build;
import android.os.Looper;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import android.util.SparseArray;
import androidx.core.view.DifferentialMotionFlingController$$ExternalSyntheticLambda0;
import com.termux.app.TermuxService;
import com.termux.app.api.SAFAPI;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
/* JADX INFO: loaded from: classes.dex */
public abstract class UsbAPI {
    public static final SparseArray openDevices = new SparseArray();

    /* JADX INFO: renamed from: com.termux.app.api.UsbAPI$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-a14768772e22e1877138ffcea5e7ac066bfdca36f9d03ef5daab27c46c6eea21 */
    public final class AnonymousClass2 implements ResultReturner$ResultWriter {
        public LocalSocket outputSocket = null;
        public final ParcelFileDescriptor[] pfds = {null};
        public final /* synthetic */ TermuxService val$context;
        public final /* synthetic */ UsbDevice val$device;
        public final /* synthetic */ Intent val$intent;

        public AnonymousClass2(UsbDevice usbDevice, TermuxService termuxService, Intent intent) {
            this.val$device = usbDevice;
            this.val$context = termuxService;
            this.val$intent = intent;
        }

        @Override // com.termux.app.api.ResultReturner$ResultWriter
        public final void writeResult(PrintWriter printWriter) {
            int i;
            Intent intent = this.val$intent;
            UsbDevice usbDevice = this.val$device;
            TermuxService termuxService = this.val$context;
            if (!UsbAPI.getPermission(usbDevice, termuxService, intent)) {
                printWriter.append("No permission\n");
                return;
            }
            UsbDeviceConnection usbDeviceConnectionOpenDevice = ((UsbManager) termuxService.getSystemService(UsbManager.class)).openDevice(usbDevice);
            if (usbDeviceConnectionOpenDevice == null) {
                i = -2;
            } else {
                int fileDescriptor = usbDeviceConnectionOpenDevice.getFileDescriptor();
                if (fileDescriptor == -1) {
                    usbDeviceConnectionOpenDevice.close();
                    i = -1;
                } else {
                    UsbAPI.openDevices.put(fileDescriptor, usbDeviceConnectionOpenDevice);
                    i = fileDescriptor;
                }
            }
            if (i < 0) {
                printWriter.append("Failed to open device\n");
                return;
            }
            ParcelFileDescriptor[] parcelFileDescriptorArr = this.pfds;
            if (parcelFileDescriptorArr[0] != null) {
                Log.e("ResultReturner", "File descriptor already sent", new Exception());
                return;
            }
            ParcelFileDescriptor parcelFileDescriptorAdoptFd = ParcelFileDescriptor.adoptFd(i);
            parcelFileDescriptorArr[0] = parcelFileDescriptorAdoptFd;
            this.outputSocket.setFileDescriptorsForSend(new FileDescriptor[]{parcelFileDescriptorAdoptFd.getFileDescriptor()});
            printWriter.print("@");
            printWriter.flush();
            this.outputSocket.setFileDescriptorsForSend(null);
        }
    }

    public static UsbDevice getDevice(TermuxService termuxService, Intent intent) {
        UsbDevice usbDevice = ((UsbManager) termuxService.getSystemService("usb")).getDeviceList().get(intent.getStringExtra("device"));
        if (usbDevice == null) {
            SAFAPI.returnData(intent, new DifferentialMotionFlingController$$ExternalSyntheticLambda0(18));
        }
        return usbDevice;
    }

    public static boolean getPermission(UsbDevice usbDevice, TermuxService termuxService, Intent intent) {
        if (!intent.getBooleanExtra("request", false)) {
            return ((UsbManager) termuxService.getSystemService("usb")).hasPermission(usbDevice);
        }
        Looper.prepare();
        final Looper looperMyLooper = Looper.myLooper();
        final boolean[] zArr = new boolean[1];
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.termux.app.api.UsbAPI.3
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent2) {
                if ("com.termux.api.USB_PERMISSION".equals(intent2.getAction())) {
                    synchronized (this) {
                        try {
                            UsbDevice usbDevice2 = (UsbDevice) intent2.getParcelableExtra("device");
                            if (!intent2.getBooleanExtra("permission", false)) {
                                zArr[0] = false;
                                Looper looper = looperMyLooper;
                                if (looper != null) {
                                    looper.quit();
                                }
                            } else if (usbDevice2 != null) {
                                zArr[0] = true;
                                Looper looper2 = looperMyLooper;
                                if (looper2 != null) {
                                    looper2.quit();
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        };
        UsbManager usbManager = (UsbManager) termuxService.getSystemService(UsbManager.class);
        PendingIntent broadcast = PendingIntent.getBroadcast(termuxService, 0, new Intent("com.termux.api.USB_PERMISSION").setPackage(termuxService.getPackageName()), 33554432);
        termuxService.getApplicationContext().registerReceiver(broadcastReceiver, new IntentFilter("com.termux.api.USB_PERMISSION"), Build.VERSION.SDK_INT >= 33 ? 2 : 0);
        usbManager.requestPermission(usbDevice, broadcast);
        Looper.loop();
        return zArr[0];
    }

    public static void onReceive(final TermuxService termuxService, final Intent intent) {
        String action = intent.getAction();
        if (action == null) {
            SAFAPI.returnData(intent, new DifferentialMotionFlingController$$ExternalSyntheticLambda0(16));
        }
        switch (action) {
            case "permission":
                final UsbDevice device = getDevice(termuxService, intent);
                if (device != null) {
                    SAFAPI.returnData(intent, new ResultReturner$ResultWriter() { // from class: com.termux.app.api.UsbAPI$$ExternalSyntheticLambda1
                        @Override // com.termux.app.api.ResultReturner$ResultWriter
                        public final void writeResult(PrintWriter printWriter) {
                            printWriter.append((CharSequence) (UsbAPI.getPermission(device, termuxService, intent) ? "yes\n" : "no\n"));
                        }
                    });
                    break;
                }
                break;
            case "list":
                SAFAPI.returnData(intent, new SAFAPI.AnonymousClass1(termuxService, 3));
                break;
            case "open":
                UsbDevice device2 = getDevice(termuxService, intent);
                if (device2 != null) {
                    SAFAPI.returnData(intent, new AnonymousClass2(device2, termuxService, intent));
                    break;
                }
                break;
            default:
                SAFAPI.returnData(intent, new DifferentialMotionFlingController$$ExternalSyntheticLambda0(17));
                break;
        }
    }
}
