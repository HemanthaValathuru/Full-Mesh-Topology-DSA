public class WorkStation {
    String name;
    String ip;

    public WorkStation(String name, String ip) {
        this.name = name;
        this.ip = ip;
    }

    @Override
    public String toString() {
        return name + " (" + ip + ")";
    }
}
