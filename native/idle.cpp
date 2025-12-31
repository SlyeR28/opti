#include <windows.h>
#include <iostream>

#define EXPORT extern "C" __declspec(dllexport)

EXPORT BOOL isSystemIdle(int idleThresholdSeconds) {
    LASTINPUTINFO lastInput;
    lastInput.cbSize = sizeof(LASTINPUTINFO);

    if (!GetLastInputInfo(&lastInput)) {
        return FALSE; // Error
    }

    DWORD currentTime = GetTickCount();
    DWORD idleTime = currentTime - lastInput.dwTime;

    if (idleTime >= (DWORD)(idleThresholdSeconds * 1000)) {
        return TRUE;
    }

    return FALSE;
}