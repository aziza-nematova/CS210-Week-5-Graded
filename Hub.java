public class Hub<T> {
    private T device;

    public void storeDevice(T item) {
        this.device = item;
    }

    public T getDevice() {
        return device;
    }

    public void statusReport() {
        System.out.println("Connected Device " + device);
    }
}