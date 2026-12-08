# Z.A Auto Clicker v2.1

Changes:
- Every chosen tap point gets a visible numbered blue crosshair marker.
- Markers remain visible after returning to the floating panel.
- "HAPUS SEMUA TITIK" clears both the point list and all crosshairs.
- "SEMBUNYIKAN PANEL" hides only the control panel; the Z.A bubble remains.
- "KELUAR / TUTUP MELAYANG" stops clicking and stops the overlay service, removing the panel, bubble, picker, and markers. Launch the main app again to show the floating controls.

Build:
1. Replace the repository contents with the files in this ZIP (including hidden `.github` folder).
2. Commit the changes.
3. Run GitHub Actions workflow `Build Z.A Auto Clicker APK`.
4. Download artifact `ZA-Auto-Clicker-v2-debug`.

Use:
1. Enable the Accessibility service and "Display over other apps" permission.
2. Start the floating window from the app.
3. Tap the Z.A bubble to open the panel.
4. Tap "PILIH / TAMBAH TITIK", then tap the desired screen location.
5. A numbered crosshair shows the saved point.
6. Press MULAI or STOP. Clear points with HAPUS SEMUA TITIK.
7. Choose KELUAR / TUTUP MELAYANG to remove the floating controls completely.

This is source code, not a prebuilt APK. It has not been compiled or tested on a physical Redmi 10C. Use automation only where permitted.
