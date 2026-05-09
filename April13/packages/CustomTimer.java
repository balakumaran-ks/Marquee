package packages;

class CustomTimer {
    long startTime;
    long stopTime;
    double duration;

    void start() {
        this.startTime = System.currentTimeMillis();
    }

    void stop() {
        this.stopTime = System.currentTimeMillis();
    }

    double time() {
        // returns the time taken in seconds
        duration = (stopTime - startTime) / 1000.0;
        return duration;
    }

    long timeIntMillis() {
        // return the time taken in milli seconds
        return stopTime - startTime;
    }
}
