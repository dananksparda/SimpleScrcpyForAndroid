package org.server.scrcpy.wrappers;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.os.IBinder;
import android.view.Surface;


@SuppressLint("PrivateApi")
public final class SurfaceControl {

    // Display power modes, as in android.view.SurfaceControl (hidden API).
    // Ported from Genymobile/scrcpy, which uses them for --turn-screen-off.
    public static final int POWER_MODE_OFF = 0;
    public static final int POWER_MODE_NORMAL = 2;

    private static final Class<?> CLASS;

    static {
        try {
            CLASS = Class.forName("android.view.SurfaceControl");
        } catch (ClassNotFoundException e) {
            throw new AssertionError(e);
        }
    }

    private SurfaceControl() {
        // only static methods
    }

    public static void openTransaction() {
        try {
            CLASS.getMethod("openTransaction").invoke(null);
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    public static void closeTransaction() {
        try {
            CLASS.getMethod("closeTransaction").invoke(null);
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    public static void setDisplayProjection(IBinder displayToken, int orientation, Rect layerStackRect, Rect displayRect) {
        try {
            CLASS.getMethod("setDisplayProjection", IBinder.class, int.class, Rect.class, Rect.class)
                    .invoke(null, displayToken, orientation, layerStackRect, displayRect);
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    public static void setDisplayLayerStack(IBinder displayToken, int layerStack) {
        try {
            CLASS.getMethod("setDisplayLayerStack", IBinder.class, int.class).invoke(null, displayToken, layerStack);
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    public static void setDisplaySurface(IBinder displayToken, Surface surface) {
        try {
            CLASS.getMethod("setDisplaySurface", IBinder.class, Surface.class).invoke(null, displayToken, surface);
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    public static IBinder createDisplay(String name, boolean secure) throws Exception {
        return (IBinder) CLASS.getMethod("createDisplay", String.class, boolean.class).invoke(null, name, secure);
    }

    public static void destroyDisplay(IBinder displayToken) {
        try {
            CLASS.getMethod("destroyDisplay", IBinder.class).invoke(null, displayToken);
        } catch (Exception e) {
            throw new AssertionError(e);
        }
    }

    /**
     * Token of the built-in (physical) display.
     *
     * The hidden method changed in Android 10: before that it is
     * {@code getBuiltInDisplay(int)}, from Android 10 it is
     * {@code getInternalDisplayToken()}. Ported from Genymobile/scrcpy.
     *
     * @return the display token, or null if it could not be resolved
     */
    public static IBinder getBuiltInDisplay() {
        try {
            if (android.os.Build.VERSION.SDK_INT < 29) {
                // call getBuiltInDisplay(0)
                return (IBinder) CLASS.getMethod("getBuiltInDisplay", int.class).invoke(null, 0);
            }
            // call getInternalDisplayToken()
            return (IBinder) CLASS.getMethod("getInternalDisplayToken").invoke(null);
        } catch (Exception e) {
            return null;
        }
    }

    /**
     * Turn the built-in display power on or off. The video capture keeps
     * running while the physical display is off, so mirroring continues
     * with a dark screen. Ported from Genymobile/scrcpy.
     *
     * @return true if the call succeeded
     */
    public static boolean setDisplayPowerMode(IBinder displayToken, int mode) {
        try {
            CLASS.getMethod("setDisplayPowerMode", IBinder.class, int.class).invoke(null, displayToken, mode);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
