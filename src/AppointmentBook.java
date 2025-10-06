public class AppointmentBook {

    // Simulated schedule data for testing (periods x minutes)
    private boolean[][] free = new boolean[9][60]; // periods 1–8, 60 minutes each

    public AppointmentBook() {
        // Initially mark everything free
        for (int p = 1; p <= 8; p++) {
            for (int m = 0; m < 60; m++) {
                free[p][m] = true;
            }
        }
    }

    private boolean isMinuteFree(int period, int minute) {
        return free[period][minute];
    }

    private void reserveBlock(int period, int startMinute, int duration) {
        for (int i = startMinute; i < startMinute + duration; i++) {
            free[period][i] = false;
        }
    }

    /** (a) findFreeBlock */
    public int findFreeBlock(int period, int duration) {
        for (int start = 0; start <= 60 - duration; start++) {
            boolean blockFree = true;
            for (int m = start; m < start + duration; m++) {
                if (!isMinuteFree(period, m)) {
                    blockFree = false;
                    break;
                }
            }
            if (blockFree) return start;
        }
        return -1;
    }

    /** (b) makeAppointment */
    public boolean makeAppointment(int startPeriod, int endPeriod, int duration) {
        for (int p = startPeriod; p <= endPeriod; p++) {
            int startMinute = findFreeBlock(p, duration);
            if (startMinute != -1) {
                reserveBlock(p, startMinute, duration);
                return true;
            }
        }
        return false;
    }
}
