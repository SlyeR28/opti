package org.company.IdleTracker.service;

import com.sun.jna.Library;
import com.sun.jna.Native;
import org.springframework.stereotype.Service;

@Service
public class IdleDetectionService {

    public interface IdleTrackerDll extends Library {
        // Assuming the DLL is named 'idle_tracker'
        IdleTrackerDll INSTANCE = Native.load("idle_tracker", IdleTrackerDll.class);

        boolean isSystemIdle(int seconds);
    }

    public boolean checkIdle(int seconds) {
        try {
            System.out.println("Calling DLL with " + seconds + " seconds.");
            return IdleTrackerDll.INSTANCE.isSystemIdle(seconds);
        } catch (UnsatisfiedLinkError e) {
            System.err.println("DLL not found or failed to load: " + e.getMessage());
            System.err.println("Running in MOCK mode (Simulating idle after delay)");
            try {
                Thread.sleep(seconds * 1000L);
            } catch (InterruptedException ex) {
                Thread.currentThread().interrupt();
            }
            return true; // Simulate idle detected
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
